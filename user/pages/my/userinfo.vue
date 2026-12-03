<template>
	<view style="padding-bottom: 60rpx;">
		<view class="box">
			<view class="flex align-center justify-center" style="position: relative;">
				<image :src="avatar?avatar:'../../static/logo.png'"
					style="width: 239rpx;height:239rpx;border-radius: 50%;"></image>
				<!-- #ifdef MP-WEIXIN -->
				<view class="phtone">
					<button open-type="chooseAvatar" @chooseavatar="onChooseAvatar">
						<image src="/static/image/my/avaterIcon.png" style="width: 76rpx;height: 76rpx;"></image>
					</button>
				</view>

				<!-- #endif -->
				<!-- #ifndef MP-WEIXIN -->
				<view class="phtone" @click="uploadImg()">
					<image src="/static/image/my/avaterIcon.png" style="width: 76rpx;height: 76rpx;"></image>
				</view>
				<!-- #endif -->
			</view>

			<view style="padding:25rpx 0">
				<view class="name">昵称</view>
				<view class="from-item ">
					<u--input placeholder="请填写昵称" type="nickname" border="none" v-model="userName"
						color="#333333"></u--input>
				</view>
			</view>
			<view style="padding:25rpx 0">
				<view class="name">年龄</view>
				<view class="from-item">
					<u--input placeholder="请填写年龄" border="none" type="number" v-model="age" color="#333333"></u--input>
				</view>
			</view>
			<view>
				<view class="name">性别</view>
				<view class="flex align-center">
					<image @click="subSex(1)"
						:src="sexs=='男'?'../../static/image/my/manS.png':'../../static/image/my/man.png'"
						style="width: 220rpx;height: 100rpx" mode=""></image>
					<image @click="subSex(2)"
						:src="sexs=='女'?'../../static/image/my/womanS.png':'../../static/image/my/woman.png'"
						style="width: 220rpx;height: 100rpx;margin-left: 20rpx" mode=""></image>
				</view>
			</view>
			<view v-if=" phone" style=";padding:25rpx 0">
				<view class="name">联系电话</view>
				<view class="from-item flex align-center ">
					<!-- #ifdef MP-WEIXIN -->
					<u--input placeholder="请填写联系电话" border="none" :readonly="true" v-model="phone"
						color="#333333"></u--input>
					<!-- #endif -->
					<!-- #ifndef MP-WEIXIN -->
					<u--input placeholder="请填写联系电话" border="none" :readonly="true" v-model="phone"
						color="#333333"></u--input>
					<!-- #endif -->
				</view>
			</view>
			<view v-else style=";padding:25rpx 0">
				<view class="name">联系电话</view>
				<view class="flex align-center ">
					<!-- #ifdef MP-WEIXIN -->
					<view class="flex align-center justify-center"
						style="background: #000000;width: 100%;height: 96rpx;border-radius: 18rpx;margin-top: 20rpx;">
						<button class="bottom" open-type="getPhoneNumber" @getphonenumber="getPhoneNumber">
							授权手机号
						</button>
					</view>
					<!-- #endif -->
					<!-- #ifndef MP-WEIXIN -->
					<u--input placeholder="请填写联系电话" border="none" :readonly="true" v-model="phone"
						color="#333333"></u--input>
					<!-- #endif -->
				</view>
			</view>
		</view>
		<view class="btn" @click="updeteUsInfo()">保存</view>
	</view>
</template>

<script setup>
	import {
		getCurrentInstance,
		reactive,
		ref
	} from 'vue';
	import {
		onLoad,
		onShow
	} from '@dcloudio/uni-app'
	import config from '../../common/config.js';
	const {
		proxy
	} = getCurrentInstance()
	const avatar = ref('');
	const phone = ref('');
	const age = ref('');
	const sex = ref('');
	const sexs = ref('');
	const userName = ref('');

	onLoad(() => {
		getUserInfo()
	});
	const subSex = (index) => {
		if (index == 1) {
			sexs.value = '男'
			sex.value = 1
		} else {
			sexs.value = '女'
			sex.value = 2
		}
	};
	//小程序微信登录后获取手机号
	const getPhoneNumber = (e) => {
		if (e.detail.errMsg == 'getPhoneNumber:fail user deny') {
			console.log('用户拒绝提供手机号');
		} else {
			console.log('用户同意提供手机号');
			console.log(e)
			setPhoneByInsert(e.detail.encryptedData, e.detail.iv);
		}
	};
	//小程序微信登录后获取手机号
	const setPhoneByInsert = (decryptData, iv) => {
		let sessionkey = uni.getStorageSync('sessionkey')
		let data = {
			decryptData: decryptData,
			key: sessionkey,
			iv: iv
		};

		proxy.$http.postJson('/app/Login/selectPhone', data).then(res => {
			if (res.code == 0) {
				phone.value = res.data.phoneNumber;
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				});
			}
		})
	};
	const auditContent = async (content) => {
		let data = {
			content
		};
		let result = await proxy.$http.post('/app/user/auditContent', data);
		if (result.code === 0) {
			return true; // 审核成功，返回true
		} else if (result.code === 501) {
			clear()
			uni.showToast({
				title: '你的昵称不合格，请重新设置'
			})
			return false; // 审核失败，返回false
		} else {
			uni.showToast({
				title: result.msg,
				icon: 'none'
			});
			return false; // 审核失败，返回false
		}
	};
	const updeteUsInfo = async () => {
		if (!avatar.value) {
			uni.showToast({
				title: '请设置你的头像',
				icon: "none"
			})
			return;
		}
		if (userName.value == '微信用户') {
			uni.showToast({
				title: '请设置你的昵称',
				icon: "none"
			})
			return;
		}
		//调用接口判断发送的内容是否违规
		// let result = await auditContent(userName.value); // 需要传入实际的内容参数
		// if (result === false) {
		// 	return; // 停止执行 sendMessage 方法的剩余部分
		// }
		if (!age.value) {
			uni.showToast({
				title: '请输入年龄',
				icon: "none"
			})
			return;
		}
		if (!sex.value) {
			uni.showToast({
				title: '请设置你的性别',
				icon: "none"
			})
			return;
		}
		if (!phone.value) {
			uni.showToast({
				title: '请设置你的联系电话',
				icon: "none"
			})
			return;
		}
		uni.showLoading({
			title: '修改中...'
		})
		proxy.$http.postJson("/app/user/updateUser", {
			userName: userName.value,
			avatar: avatar.value,
			phone: phone.value,
			sex: sex.value,
			age: age.value,
		}).then(res => {
			if (res.code === 0) {
				uni.hideLoading()
				uni.showToast({
					title: '保存成功',
					icon: "none"
				})
				getUserInfo()
				setTimeout(function() {
					uni.navigateBack()
				}, 1000)
			} else {
				uni.hideLoading()
				uni.showToast({
					title: res.msg,
					icon: "none"
				})
			}
		})
	};
	const getUserInfo = () => {
		let userId = uni.getStorageSync('userId')
		proxy.$http.get("/app/user/selectUserById").then(res => {
			if (res.code == 0) {
				if (res.data.sex == 1) {
					sexs.value = '男'
				} else if (res.data.sex == 2) {
					sexs.value = '女'
				} else {
					sexs.value = ''
				}
				sex.value = res.data.sex ? res.data.sex : ''
				age.value = res.data.age
				phone.value = res.data.phone;
				avatar.value = res.data.avatar
				userName.value = res.data.userName;
			}
			uni.hideLoading();
		});
	};
	const uploadImg = () => {
		let token = uni.getStorageSync('token')
		var url = null;
		uni.showActionSheet({
			// itemList按钮的文字接受的是数组
			itemList: ["查看头像", "从相册选择图片"],
			success(e) {
				var index = e.tapIndex
				if (index === 0) {
					// 用户点击了预览当前图片
					// 可以自己实现当前头像链接的读取
					let url = avatar.value;
					let arr = []
					arr.push(url)
					uni.previewImage({
						// 预览功能图片也必须是数组的
						urls: arr
					})
				} else if (index === 1) {
					uni.chooseImage({
						count: 1, //默认9
						sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
						sourceType: ['album'], //从相册选择
						success: function(res) {
							uni.showLoading({
								title: '上传中...'
							});
							let token = uni.getStorageSync('token');
							let userId = uni.getStorageSync('userId');
							uni.uploadFile({
								url: config.APIHOST + '/alioss/upload', //真实的接口地址
								// url: 'https://wap.mianyazhiyu.com/sqx_fast/alioss/upload', //真实的接口地址
								filePath: res.tempFilePaths[0],
								header: {
									token: token
								},
								name: 'file',
								success: uploadFileRes => {
									uni.hideLoading();
									let url = JSON.parse(uploadFileRes.data)
									if (url.code == 0) {
										avatar.value = url.data
									} else {
										uni.showToast({
											title: url.msg,
											icon: 'none'
										})
									}
								}
							});
						}
					});
				}
			}
		})
	};
	const onChooseAvatar = (e) => {
		console.log(e.detail.avatarUrl)
		var url = null;
		let token = uni.getStorageSync('token');
		uni.showLoading({
			title: '上传中...'
		});
		uni.uploadFile({
			url: config.APIHOST + '/alioss/upload', //真实的接口地址
			// url: 'https://wap.mianyazhiyu.com/sqx_fast/alioss/upload', //真实的接口地址
			filePath: e.detail.avatarUrl,
			// filePath: res.tempFilePaths[0],
			header: {
				token: token
			},
			name: 'file',
			success: uploadFileRes => {
				// let url = JSON.parse(uploadFileRes.data).data;
				uni.hideLoading();
				let url = JSON.parse(uploadFileRes.data)
				if (url.code == 0) {
					avatar.value = url.data
				} else {
					uni.showToast({
						title: url.msg,
						icon: 'none',
						duration: 2000
					})
				}
			}
		});

	};
</script>

<style lang="scss">
	page {
		background: #F7F7F7;
	}

	.upTips {
		width: 100%;
		margin-top: 20rpx;

		.upTips-tips {
			background: rgba(74, 188, 96, 0.1);
			color: #4ABC60;
			padding: 20rpx 10rpx;
			border-radius: 8rpx;

			text {
				margin-left: 10rpx;
				font-size: 26rpx;

			}
		}

		.upTips-zq {
			margin-top: 40rpx;

			.upTips-zq-img {
				width: 200rpx;
				height: 240rpx;
				border-radius: 8rpx;
			}

			.upTips-zq-txt {
				width: 400rpx;
				margin-left: 40rpx;
				color: #ffffff;

				.upTips-zq-txt-title {
					font-size: 32rpx;
					font-weight: bold;
				}

				.upTips-zq-txt-tips {
					margin-top: 20rpx;
					color: #999999;
				}
			}
		}

		.upTips-cwt {
			font-size: 32rpx;
			font-weight: bold;
			color: #ffffff;
			margin-top: 40rpx;
		}

		.upTips-list {
			width: 100%;
			margin-top: 30rpx;

			.upTips-list-item {
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;

				.upTips-list-item-img {
					position: relative;

					image {
						width: 130rpx;
						height: 170rpx;
						border-radius: 8rpx;
					}

					.upTips-list-item-img-no {
						position: absolute;
						right: 0;
						bottom: 0;
						width: 30rpx;
						height: 30rpx;
					}
				}


				.upTips-list-item-txt {
					color: #ffffff;
					margin-top: 10rpx;
				}
			}
		}
	}

	.showSelect {
		background-color: #2F302B;
		border-radius: 24rpx 24rpx 0 0;
		padding: 40rpx 0 80rpx 0;

		.showSelect-title {
			text-align: center;
			color: #ffffff;
			font-size: 30rpx;
			font-weight: bold;
		}

		.showSelect-list {
			margin-top: 30rpx;
			width: 100%;
			height: 600rpx;
		}
	}

	.tipsActive {
		border: 1px solid #000000 !important;
		color: #ffffff !important;
		background-color: #000000 !important;
	}

	::v-deep .u-textarea {
		padding: 0 !important;
		background: #F7F7F7 !important;
	}

	::v-deep .u-textarea__field {
		color: #333333 !important;
	}

	button::after {
		border: none;
		background-color: none;
	}

	button {
		display: flex;
		align-items: center;
		position: relative;
		display: block;
		margin-left: auto;
		margin-right: auto;
		padding-left: 0px;
		padding-right: 0px;
		box-sizing: border-box;
		text-decoration: none;
		line-height: 96rpx;
		overflow: hidden;
		color: #FFFFFF;
		background-color: rgba(255, 255, 255, 0) !important;
		font-size: 28rpx;
		width: 100%;
		height: 100%;
	}

	.box {
		border-radius: 24rpx;
		padding: 30rpx;
		margin: 30rpx;
		background: #FFFFFF;
		position: relative;

		.from-item {
			border: 1px solid #A8A8A8;
			border-radius: 18rpx;
			padding: 20rpx 30rpx;
			margin-top: 20rpx;
		}

		.name {
			font-size: 32rpx;
			font-family: PingFang SC;
			font-weight: bold;
			color: #333333;
		}
	}


	.phtone {
		position: absolute;

		right: 30%;
		/* #ifdef H5 */
		bottom: -10rpx;
		transform: translate(-20%, 0);
		/* #endif */
		/* #ifndef H5 */
		bottom: -40rpx;
		transform: translate(0, 0);
		/* #endif */

	}



	.btn {
		width: 686rpx;
		height: 100rpx;
		background: #3BAF4F;
		border-radius: 24rpx;
		font-size: 32rpx;
		font-family: PingFang SC;
		font-weight: bold;
		color: #FFFFFF;
		margin: 0 auto;
		text-align: center;
		line-height: 100rpx;
	}

	.labebtn {
		background-color: #eeeeee;
		color: #333333;
		margin-right: 15rpx;
		border-radius: 55rpx;
		padding: 8rpx 30rpx;
	}
</style>