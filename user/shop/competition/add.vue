<template>
	<view style="padding-bottom: 100rpx;">
		<view class="froms flex align-center justify-center">
			<view class="froms-box">
				<up-form :labelStyle="labelStyle" labelWidth="150" labelPosition="left" :model="from">
					<up-form-item label="赛事标题" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.activityName" border="none"
							placeholder="请输入赛事标题"></up-input>
					</up-form-item>
					<up-form-item @click="showTimesFun(1)" label="比赛时间" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.startTime" disabled disabledColor="#ffffff"
							placeholder="请选择比赛时间" border="none"></up-input>
						<template #right>
							<up-icon name="arrow-right"></up-icon>
						</template>
					</up-form-item>
					<up-form-item @click="showTimesFun(2)" label="比赛报名截至时间" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.applyEndTime" disabled disabledColor="#ffffff"
							placeholder="请选择比赛报名截至时间" border="none"></up-input>
						<template #right>
							<up-icon name="arrow-right"></up-icon>
						</template>
					</up-form-item>
					<up-form-item label="比赛项目" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.competitionItem" border="none"
							placeholder="请输入比赛项目"></up-input>
					</up-form-item>
					<up-form-item label="晋级正赛人数" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.advanceNum" type="number" border="none"
							placeholder="晋级正赛人数(例如16强)"></up-input>
					</up-form-item>

					<up-form-item @click="getAddress()" label="比赛地址" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.address" disabled disabledColor="#ffffff"
							placeholder="请选择比赛地址" border="none"></up-input>
						<template #right>
							<up-icon name="arrow-right"></up-icon>
						</template>
					</up-form-item>
					<up-form-item label="参赛价格" :borderBottom="false">
						<up-input inputAlign="right" v-model="from.price" disabledColor="#ffffff" placeholder="请输入参赛价格"
							border="none"></up-input>
						<template #right>
							<text style="font-weight: bold;font-size: 30rpx;color: #0D0D0D;margin-left: 10rpx;">元</text>
						</template>
					</up-form-item>
				</up-form>
			</view>
		</view>
		<view class="instructions flex align-center justify-center">
			<view class="instructions-box">
				<view class="instructions-box-title">
					比赛说明
				</view>
				<view class="instructions-box-contont">
					<up-textarea height="150" border="none" maxlength="-1" v-model="from.explains"
						placeholder="请输入比赛说明"></up-textarea>
				</view>
			</view>
		</view>
		<view class="images flex align-center justify-center">
			<view class="images-box">
				<view class="images-box-title">
					比赛封面图
				</view>
				<view class="images-box-list">
					<view @click="upImgOne()" v-if="!from.coverImg" class="images-box-list-i">
						<up-icon name="camera" color="#0D0D0D" size="28"></up-icon>
						<text>添加图片</text>
					</view>
					<view @click="upImgOne()" v-else class="images-box-list-i">
						<image :src="from.coverImg" mode="aspectFill"></image>
					</view>

				</view>
				<view class="images-box-title" style="margin-top: 30rpx;">
					比赛详情图
				</view>
				<view class="images-box-list flex flex-wrap">
					<view class="images-box-list-i" v-for="(item,index) in details" :key="index">
						<image :src="item" mode="aspectFill"></image>
						<view @click="removeImg(index)" class="images-box-list-i-close">
							<up-icon name="close-circle" color="red" size="28"></up-icon>
						</view>
					</view>
					<view @click="upImg()" class="images-box-list-i">
						<up-icon name="camera" color="#0D0D0D" size="28"></up-icon>
						<text>添加图片</text>
					</view>
					<view class="images-box-list-i" style="height: 0;"></view>
				</view>
			</view>
		</view>
		<view class="bottomBtn flex align-center justify-center">
			<view @click="submit()" class="bottomBtn-box flex align-center justify-center">
				立即发布
			</view>
		</view>
		<!-- 选择时间 -->
		<up-datetime-picker @confirm="confirmType" @cancel="cancelTime" :show="showTime" v-model="times"
			mode="datetime"></up-datetime-picker>
	</view>
</template>

<script setup>
	import {
		timeFormat
	} from '@/uni_modules/uview-plus';
	import config from '@/common/config.js'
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
	const labelStyle = reactive({
		color: '#0D0D0D',
		fontSize: '30rpx',
		fontWeight: 'bold'
	});
	const from = reactive({
		activityName: '', //赛事标题
		startTime: '', //比赛时间
		applyEndTime: '', //截止时间
		competitionItem: '', //比赛项目
		address: '', //详细地址
		province: '', //省
		city: '', //市
		district: '', //区
		longitude: '', //经度
		latitude: '', //纬度
		price: '', //价格
		explains: '', //赛事说明
		advanceNum: '', //晋级正赛人数
		coverImg: '', //封面图
		// details: '', //比赛详情图
	});
	const details = reactive([]); //比赛详情图
	const showTime = ref(false)
	const times = ref(Date.now());
	const timeType = ref(-1); //1:开始 2:结束
	onLoad(option => {

	});
	// 判断是否为2的整数次幂
	const isPowerOfTwo = (num) => {
		const number = parseInt(num, 10);
		return number > 0 && (number & (number - 1)) === 0;
	};
	//提交
	const submit = () => {
		if (!from.activityName) {
			uni.showToast({
				title: '请输入赛事标题',
				icon: 'none'
			})
			return
		}
		if (!from.startTime) {
			uni.showToast({
				title: '请选择比赛时间',
				icon: 'none'
			})
			return
		}
		if (!from.applyEndTime) {
			uni.showToast({
				title: '请选择报名截止日期',
				icon: 'none'
			})
			return
		}
		if (!from.competitionItem) {
			uni.showToast({
				title: '请输入比赛项目',
				icon: 'none'
			})
			return
		}

		// if (!from.advanceNum) {
		// 	uni.showToast({
		// 		title: '请输入晋级正赛人数',
		// 		icon: 'none'
		// 	})
		// 	return
		// }
		// 校验 advanceNum 是否为2的整数次幂
		if (!from.advanceNum || !isPowerOfTwo(from.advanceNum)) {
			uni.showToast({
				title: '晋级正赛人数必须是4/8/16/32等2的整数次幂',
				icon: 'none'
			});
			return;
		}


		if (!from.address) {
			uni.showToast({
				title: '请选择比赛地址',
				icon: 'none'
			})
			return
		}
		if (!from.price) {
			uni.showToast({
				title: '请输入参赛价格',
				icon: 'none'
			})
			return
		}
		if (!from.explains) {
			uni.showToast({
				title: '请输入比赛说明',
				icon: 'none'
			})
			return
		}
		if (!from.coverImg) {
			uni.showToast({
				title: '请上传封面图',
				icon: 'none'
			})
			return
		}
		if (details.length == 0) {
			uni.showToast({
				title: '请上传详情图',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认发布比赛吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = JSON.parse(JSON.stringify(from))
					data.details = details.join(',')
					uni.showLoading({
						title: '发布中...'
					})
					proxy.$http.postJson('/app/activity/insertActivity', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已发布'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 1000)
						} else {
							uni.hideLoading()
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	};
	//获取位置
	const getAddress = () => {
		uni.chooseLocation({
			success: (res) => {
				console.log(res)
				from.address = res.name
				from.longitude = res.longitude
				from.latitude = res.latitude
				getCity()
			},
		})
	};
	const getCity = () => {
		let data = {
			lng: from.longitude,
			lat: from.latitude
		}
		proxy.$http.getT('/app/Login/selectCity', data).then(res => {
			if (res.code == 0) {
				// this.city = res.data && res.data.city ? res.data.city : '未知'
				from.province = res.data.province
				from.city = res.data.city
				from.district = res.data.district
			}
		})
	};
	//确认时间
	const confirmType = (e) => {
		console.log(times.value)
		if (timeType.value === 1) { //开始时间
			from.startTime = timeFormat(times.value, 'yyyy-mm-dd hh:MM:ss');
		} else { //结束时间
			from.applyEndTime = timeFormat(times.value, 'yyyy-mm-dd hh:MM:ss');
		}
		cancelTime();
	};
	const showTimesFun = (type) => {
		timeType.value = type
		showTime.value = true
	};
	const cancelTime = () => {
		timeType.value = -1
		showTime.value = false
	};
	const removeImg = (index) => {
		details.splice(index, 1)
	};
	const upImg = () => {
		uni.chooseImage({
			count: 9, //默认9
			sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
			sourceType: ['album'], //从相册选择
			success: function(res) {
				uni.showLoading({
					title: '上传中...'
				});
				let token = uni.getStorageSync('token');
				let userId = uni.getStorageSync('userId');
				for (let i = 0; i < res.tempFilePaths.length; i++) {
					uni.uploadFile({
						url: config.APIHOST + '/alioss/upload', //真实的接口地址
						// url: 'https://wap.mianyazhiyu.com/sqx_fast/alioss/upload', //真实的接口地址
						filePath: res.tempFilePaths[i],
						header: {
							token: token
						},
						name: 'file',
						success: uploadFileRes => {
							uni.hideLoading();
							let url = JSON.parse(uploadFileRes.data)
							if (url.code == 0) {
								details.push(url.data)
							} else {
								uni.showToast({
									title: url.msg,
									icon: 'none'
								})
							}
						}
					});
				}

			}
		});
	};
	const upImgOne = () => {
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
							from.coverImg = url.data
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
	};
</script>

<style lang="scss" scoped>
	.froms {
		width: 100%;
		height: auto;
		padding-top: 30rpx;
		background: linear-gradient(to bottom, #EEFFCF, #F7F8FA);

		.froms-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 0 30rpx;
		}
	}

	.instructions {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.instructions-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.instructions-box-title {
			font-weight: bold;
			font-size: 30rpx;
			color: #0D0D0D;
		}

		.instructions-box-contont {
			margin-top: 10rpx;
		}
	}

	.images {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.images-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;
		}

		.images-box-title {
			font-weight: bold;
			font-size: 30rpx;
			color: #0D0D0D;
		}

		.images-box-list {


			.images-box-list-i {
				width: 185rpx;
				height: 185rpx;
				background: #F2F2F2;
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;
				border-radius: 24rpx;
				margin-right: 20rpx;
				margin-top: 20rpx;
				position: relative;

				image {
					width: 100%;
					height: 100%;
					border-radius: 24rpx;
				}

				text {
					font-weight: 500;
					font-size: 20rpx;
					color: #999999;
				}

				.images-box-list-i-close {
					position: absolute;
					top: -10rpx;
					right: -10rpx;
				}
			}
		}
	}

	.bottomBtn {
		width: 100%;
		height: auto;
		margin-top: 56rpx;

		.bottomBtn-box {
			width: 686rpx;
			height: 90rpx;
			background: #3BAF4F;
			border-radius: 45rpx;
			font-weight: 500;
			font-size: 26rpx;
			color: #FFFFFF;
		}
	}
</style>