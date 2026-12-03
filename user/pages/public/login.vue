<template>
	<view class="container">
		<!-- 小程序状态下登录 -->
		<!-- #ifdef MP-WEIXIN -->
		<view class="mp_wxBox">
			<view>
				<view class="headers">
					<image src="../../static/logo.png" style="border-radius: 50%;"></image>
				</view>
				<view class="content">
					<view>申请获取以下权限</view>
					<text>获得你的公开信息(昵称，头像、地区等)</text>
				</view>
				<button v-if="weixinPhone == true || weixinPhone == 'true'" style="background: #3BAF4F;color: #FFFFFF;"
					class="bottom" open-type="getPhoneNumber" @getphonenumber="getPhoneNumber">
					授权手机号
				</button>
				<button v-else style="background: #3BAF4F;color: #FFFFFF;" class='bottom' bindtap="getUserProfile"
					@tap="login()">
					授权登录
				</button>
			</view>
		</view>
		<view style="text-align: center;">
			<view class="footers">
				<u-checkbox-group shape="circle" activeColor="#3BAF4F" v-model="checkboxValue" placement="column"
					@change="checkboxChange">
					<u-checkbox name="xieyi">
					</u-checkbox>
				</u-checkbox-group>
				<text>同意</text>
				<!-- 协议地址 -->
				<navigator url="/my/setting/xieyi?type=176" open-type="navigate">《隐私政策》</navigator>
				和
				<navigator url="/my/setting/xieyi?type=177" open-type="navigate">《用户服务协议》</navigator>
			</view>
		</view>
		<!-- #endif -->
		<!-- #ifndef MP-WEIXIN -->
		<view style="text-align: center;">
			<image style="width: 120upx;height: 120upx;margin-top: 140upx;border-radius:20upx"
				src="../../static/logo.png"></image>
			<view style="font-size: 28upx;margin-top: 32upx">欢迎使用比赛报名</view>

			<view v-if="isLoginGzh">
				<button class='confirm-btn' v-if="!isopen" @click="register">手机号登录</button>
				<button v-if="isopen" class="confirm-btn" @click="bingwx">微信登录</button>
			</view>
			<button class='confirm-btn' v-else @click="register">手机号登录</button>
			<!-- 底部信息 -->
			<view class="footers">
				<u-checkbox-group shape="circle" activeColor="#3BAF4F" v-model="checkboxValue" placement="column"
					@change="checkboxChange">
					<u-checkbox name="xieyi">
					</u-checkbox>
				</u-checkbox-group>
				<view class="flex align-center">
					<!-- 协议地址 -->
					<navigator url="/my/setting/xieyi?type=176" open-type="navigate">《隐私政策》</navigator>
					和
					<navigator url="/my/setting/xieyi?type=177" open-type="navigate">《用户服务协议》</navigator>
				</view>

			</view>
		</view>
		<!-- #endif -->
	</view>
</template>
<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance
	} from 'vue';

	import {
		onLoad
	} from '@dcloudio/uni-app'
	const {
		proxy
	} = getCurrentInstance();
	const weixinPhone = ref(false);
	const sendDataList = reactive({});
	const sessionkey = ref('');
	const phoneNum = ref('');
	const showAgree = ref(false);
	const checkboxValue = reactive([]);
	const flag = ref('');
	const phone = ref('');
	const isopen = ref(false);
	const isLoginGzh = ref(false); //是否开启公众号登录

	onLoad(e => {
		if (e.inviterCode) {
			uni.setStorageSync('inviterCode', e.inviterCode)
		}
		// #ifdef H5
		let ua = navigator.userAgent.toLowerCase();
		if (ua.indexOf('micromessenger') !== -1) {
			isopen.value = true;
			selbindwx()
		} else {
			isopen.value = false;
		}
		// #endif
		sessionkey.value = uni.getStorageSync('sessionkey')
		weixinPhone.value = uni.getStorageSync('weixinPhone')
		if (uni.getStorageSync('isCheckXy') == '是') {
			if (weixinPhone.value == true || weixinPhone.value == 'true') {
				checkboxValue.splice(0, checkboxValue.length, 'xieyi')
				showAgree.value = true
			} else {
				checkboxValue.splice(0, checkboxValue.length)
				showAgree.value = false
			}
		}

		if (uni.getStorageSync('sendDataList')) {
			Object.assign(sendDataList, uni.getStorageSync('sendDataList'))
		}
		//微信公众号登录开启 108
		proxy.$http.getT('/app/common/type/108').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.value && res.data.value == '是') {
					// this.weixinLogin = true;
					isLoginGzh.value = true
				} else {
					isLoginGzh.value = false
				}
			}
		});
		proxy.$http.getT('/app/common/type/188').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.value && res.data.value == '是') {
					phoneNum.value = true;
				}
			}
		});
	});
	const bingwx = () => {
		if (!showAgree.value) {
			uni.showToast({
				title: '请阅读并同意《隐私政策》和《用户服务协议》',
				icon: 'none'
			})
			return
		}
		let ua = navigator.userAgent.toLowerCase();
		if (ua.indexOf('micromessenger') !== -1) {
			let openid = uni.getStorageSync('openid');
			let userId = uni.getStorageSync('userId');
			if (window.location.href.indexOf('?code=') !== -1 || window.location.href.indexOf('&code=') !==
				-1) {
				let code;
				if (window.location.href.indexOf('?code=') !== -1) {
					code = window.location.href.split('?code=')[1].split('&')[0];
				} else {
					code = window.location.href.split('&code=')[1].split('&')[0];
				}
				proxy.$http.get('/app/Login/getOpenId?code=' + code).then(ret => {
					uni.setStorageSync('openid', ret.data)
					proxy.$http.get('/app/Login/wxOpenIdLogin?openId=' + ret.data).then(res => {
						if (res.code == 0) {
							uni.setStorageSync("phone", res.user.phone);
							uni.setStorageSync("userId", res.user.userId);
							uni.setStorageSync("token", res.token);
							uni.setStorageSync('sex', res.user.sex)
							uni.setStorageSync('openId', res.user.openId)
							uni.setStorageSync("userName", res.user.userName);
							uni.setStorageSync("avatar", res.user.avatar);
							uni.setStorageSync("invitationCode", res.user.invitationCode);
							uni.setStorageSync("inviterCode", res.user.inviterCode);
							uni.navigateBack()
							uni.setStorageSync('refer', 'refer')
						} else {
							uni.navigateTo({
								url: '/pages/public/bind'
							});
						}
					});
				});
			} else {
				window.location.href =
					'https://open.weixin.qq.com/connect/oauth2/authorize?appid=' +
					proxy.getWxAppid() +
					'&redirect_uri=' +
					window.location.href.split('#')[0] +
					'&response_type=code&scope=snsapi_userinfo#wechat_redirect';
			}
		}
	};
	const selbindwx = () => {
		let ua = navigator.userAgent.toLowerCase();
		if (ua.indexOf('micromessenger') !== -1) {
			let openid = uni.getStorageSync('openid');
			let userId = uni.getStorageSync('userId');
			if (window.location.href.indexOf('?code=') !== -1 || window.location.href.indexOf('&code=') !==
				-1) {
				let code;
				if (window.location.href.indexOf('?code=') !== -1) {
					code = window.location.href.split('?code=')[1].split('&')[0];
				} else {
					code = window.location.href.split('&code=')[1].split('&')[0];
				}
				proxy.$http.get('/app/Login/getOpenId?code=' + code).then(ret => {
					uni.setStorageSync('openid', ret.data)
					proxy.$http.get('/app/Login/wxOpenIdLogin?openId=' + ret.data).then(res => {
						if (res.code == 0) {
							uni.setStorageSync("phone", res.user.phone);
							uni.setStorageSync("userId", res.user.userId);
							uni.setStorageSync("token", res.token);
							uni.setStorageSync("userName", res.user.userName);
							uni.setStorageSync("avatar", res.user.avatar);
							uni.setStorageSync("invitationCode", res.user.invitationCode);
							uni.setStorageSync("inviterCode", res.user.inviterCode);
							uni.navigateBack();
							uni.setStorageSync('refer', 'refer')
						} else {
							uni.navigateTo({
								url: '/pages/public/bind'
							});
						}
					});
				});
			}
		}
	};
	const checkboxChange = (e) => {
		if (e.length == 0) {
			showAgree.value = false
		} else {
			showAgree.value = true
		}
	};
	const wxGetUserInfo = (e) => {
		if (!showAgree.value) {
			uni.showToast({
				title: '请阅读并同意《隐私政策》和《用户服务协议》',
				icon: 'none'
			})
			return
		}
		wx.getUserProfile({
			desc: '业务需要',
			success: infoRes => {
				console.log("infoRes.encryptedData__________:" + JSON.stringify(infoRes.userInfo))
				let nickName = infoRes.userInfo.nickName; //昵称
				let avatarUrl = infoRes.userInfo.avatarUrl; //头像
				let sex = infoRes.userInfo.gender; //头像
				try {
					uni.showLoading({
						title: '正在登录中...'
					})
					login(nickName, avatarUrl, sex);
				} catch (e) {}
			}
		})
	};
	//登录
	const login = (nickName, avatarUrl, sex) => {
		if (!showAgree.value) {
			uni.showToast({
				title: '请阅读并同意《隐私政策》和《用户服务协议》',
				icon: 'none'
			})
			return
		}
		// 1.wx获取登录用户code
		uni.login({
			provider: 'weixin',
			success: function(loginRes) {
				let data = {
					code: loginRes.code,
					type: 1
				}
				uni.showLoading({
					title: '登录中...'
				});
				proxy.$http.get('/app/Login/wxLogin', data).then(res => {
					if (res.code == 0) {
						uni.hideLoading()
						uni.setStorageSync('openId', res.data.open_id)
						uni.setStorageSync('unionId', res.data.unionId)
						sessionkey.value = res.data.session_key;

						let inviterCode = '';
						if (uni.getStorageSync('inviterCode')) {
							inviterCode = uni.getStorageSync('inviterCode')
						}
						let sendData = {
							openId: uni.getStorageSync('openId'),
							unionId: uni.getStorageSync('unionId'),
							userName: '游客',
							avatar: '',
							sex: 1, //性别
							inviterCode: inviterCode //别人登录进来携带你的邀请码
						};
						Object.assign(sendDataList, sendData)
						flag.value = res.data.flag;
						// 第一次登录获取手机号
						if (flag.value == '1' && phoneNum.value) {
							weixinPhone.value = true;
						} else {
							getWeixinInfo(sendData);
						}
					} else {
						uni.hideLoading()
						uni.showToast({
							icon: 'none',
							title: res.msg,
							duration: 2000
						});
					}
				})

			}
		});
	};
	//小程序微信登录后获取手机号
	const getPhoneNumber = (e) => {
		if (!showAgree.value) {
			uni.showToast({
				title: '请阅读并同意《隐私政策》和《用户服务协议》',
				icon: 'none'
			})
			return
		}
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
		let data = {
			decryptData: decryptData,
			key: sessionkey.value,
			iv: iv
		};

		proxy.$http.postJson('/app/Login/selectPhone', data).then(res => {
			if (res.code == 0) {
				phone.value = res.data.phoneNumber;
				getWeixinInfo(sendDataList);
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none',
					duration: 2000
				});
			}
		})
	};
	//获取个人信息
	const getWeixinInfo = (sendData) => {
		uni.showLoading({
			title: '登录中...'
		});
		let postData = {
			openId: sendData.openId, //小程序openId
			unionId: sendData.unionId, //unionId
			userName: sendData.userName, //微信名称
			avatar: sendData.avatar, //头像
			sex: sendData.sex, //性别
			phone: phone.value,
			inviterCode: sendData.inviterCode ? sendData.inviterCode : '',
			type: 1
		};
		proxy.$http.postJson('/app/Login/insertWxUser', postData).then(async res => {
			if (res.code == 0) {
				uni.hideLoading()
				uni.setStorageSync('token', res.token)
				uni.setStorageSync('userName', res.user.userName)
				uni.setStorageSync('avatar', res.user.avatar)
				uni.setStorageSync('phone', res.user.phone)
				uni.setStorageSync('invitationCode', res.user.invitationCode)
				uni.setStorageSync('sex', res.user.sex)
				uni.setStorageSync('userId', res.user.userId)
				uni.setStorageSync('openId', res.user.openId)
				uni.hideLoading();
				uni.navigateBack();
			} else {
				uni.hideLoading()
				uni.showModal({
					title: '登录失败',
					content: res.msg,
					confirmColor: '#3BAF4F',
					success: function(res) {
						if (res.confirm) {
							console.log('用户点击确定');
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});
			}
		})
	};
	const register = () => {
		if (showAgree.value) {
			uni.navigateTo({
				url: '/pages/public/loginphone'
			});
		} else {
			uni.showToast({
				title: '请阅读并同意《隐私政策》和《用户服务协议》',
				icon: 'none'
			})
		}

	};
	const getUserInfo = (userId, token) => {
		proxy.$http.postJson('/app/selectUserById?userId=' + userId).then(res => {
			if (res.code === 0) {
				uni.setStorageSync('token', res.data.uuid)
				uni.setStorageSync('image_url', res.data.imageUrl ? res.data.imageUrl :
					'/static/logo.png');
				uni.setStorageSync('inviterCode', res.data.inviterCode)
				uni.setStorageSync('invitationCode', res.data.invitationCode);
				uni.setStorageSync('grade', res.data.grade);
				uni.setStorageSync('mobile', res.data.mobile);
				uni.setStorageSync('isInvitation', res.data.isInvitation);
				uni.setStorageSync('nickName', res.data.nickName ? res.data.nickName : res.data.phone);
				uni.setStorageSync('gender', parseInt(res.data.gender));
				uni.navigateBack()
			} else {
				uni.showModal({
					title: '登录失败',
					content: res.msg,
					confirmColor: '#A375FF',
					success: function(res) {
						if (res.confirm) {
							console.log('用户点击确定');
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});
			}
			uni.hideLoading();
		});
	};
</script>

<style lang="scss">
	page {
		height: 100%;
		background: #FFFFFF !important;
	}

	::v-deep .u-checkbox {
		display: block !important;
	}

	.footers {
		display: flex;
		justify-content: center;
		align-items: center;
		margin-top: 32upx;
		font-size: 24upx;
		color: #666666;
		text-align: center;
		// display: flex;
	}


	.container {
		top: 0;
		padding-top: 50px;
		position: relative;
		width: 100%;
		height: 100%;
		overflow: hidden;
		color: #FFF;
	}



	.confirm-btn-weixin {
		width: 200px;
		height: 42px;
		line-height: 42px;
		border-radius: 30px;
		margin-top: 40upx;
		background: -moz-linear-gradient(left, #f15b6c, #e10a07 100%);
		background: -webkit-gradient(linear, left top, left right, color-stop(0, #f15b6c), color-stop(100%, #e10a07));
		background: -webkit-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: -o-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: -ms-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: linear-gradient(to left, #f15b6c 0, #e10a07 100%);
		color: #fff;
		font-size: 32upx;

		&:after {
			border-radius: 60px;
		}
	}

	.confirm-btn {
		width: 200px;
		height: 42px;
		line-height: 42px;
		border-radius: 30px;
		margin-top: 300upx;
		background: -moz-linear-gradient(left, #f15b6c, #e10a07 100%);
		background: -webkit-gradient(linear, left top, left right, color-stop(0, #f15b6c), color-stop(100%, #e10a07));
		background: -webkit-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: -o-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: -ms-linear-gradient(left, #f15b6c 0, #e10a07 100%);
		background: linear-gradient(to left, #f15b6c 0, #e10a07 100%);
		color: #fff;
		font-size: 32upx;

		&:after {
			border-radius: 60px;
		}
	}

	.headers {
		text-align: center;
	}

	.headers>image {
		width: 400upx;
		height: 400upx;
	}

	.footer {
		padding-left: 100upx;
		margin-top: 32upx;
		font-size: 24upx;
		color: #666666;
		text-align: center;
		display: flex;
	}

	page {
		background: #fff;
	}

	.send-msg {
		border-radius: 30px;
		color: black;
		background: #1a1a1a !important;
		height: 30px;
		font-size: 14px;
		line-height: 30px;
	}

	.container {
		top: 0;
		padding-top: 32upx;
		position: relative;
		width: 100%;
		height: 100%;
		overflow: hidden;
		color: #333333;

		.mp_wxBox {
			.headers {
				margin: 35% auto 50rpx;
				text-align: center;
				border-radius: 60rpx;
				width: 650rpx;
				height: 300rpx;
				line-height: 450rpx;

				image {
					width: 300rpx;
					height: 300rpx;
				}
			}

			.content {
				text-align: center;
			}

			text {
				display: block;
				color: #9d9d9d;
				margin-top: 40rpx;
			}

			.bottom {
				line-height: 80upx;
				border-radius: 80upx;
				margin: 70rpx 50rpx;
				height: 80upx;
				font-size: 35rpx;
			}
		}
	}

	.wrapper {
		position: relative;
		z-index: 90;
		background: #fff;
		padding-bottom: 20px;
	}

	.input-content {
		padding: 0 20px;
	}

	.confirm-btn {
		width: 300px;
		height: 42px;
		line-height: 42px;
		border-radius: 30px;
		margin-top: 40px;
		background: #3BAF4F;
		color: #fff;
		// font-size: $font-lg;

		&:after {
			border-radius: 60px;
		}
	}
</style>