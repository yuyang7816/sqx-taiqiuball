<template>
	<view style="padding-bottom: 180rpx;">
		<view class="topInfo flex align-center justify-center">
			<view class="topInfo-box">
				<view class="topInfo-box-img">
					<image @click="chooseImg(1,[activInfo.coverImg])"
						:src="activInfo.coverImg?activInfo.coverImg:'/static/logo.png'" mode="aspectFill"></image>
				</view>
				<view class="topInfo-box-info">
					<view class="topInfo-box-title">
						{{activInfo.activityName?activInfo.activityName:''}}
					</view>
					<view class="topInfo-box-txt">
						比赛时间：<text>{{activInfo.startTime?activInfo.startTime:''}}</text>
					</view>
					<view class="topInfo-box-txt">
						比赛项目：<text>{{activInfo.competitionItem?activInfo.competitionItem:''}}</text>
					</view>

					<view style="color: #FF130A;" v-if="activInfo.price && activInfo.price>0" class="topInfo-box-price">
						¥{{activInfo.price}}
					</view>
					<view v-else class="topInfo-box-price">
						免费
					</view>
					<view v-if="activityApplieList.length>0"
						class="topInfo-box-people flex align-center justify-between">
						<up-avatar-group keyName="applyAvatar" :maxCount="5" :urls="activityApplieList" size="23"
							gap="0.2"></up-avatar-group>
						<text>{{activInfo.activityApplyCount?activInfo.activityApplyCount:0}}人报名</text>
					</view>
				</view>
			</view>
		</view>
		<view class="address flex align-center justify-center">
			<view @click="goMap()" class="address-box">
				<image class="address-box-bg" src="/package/static/images/info/mapBg.png" mode=""></image>
				<view class="address-box-txt">
					{{activInfo.address?activInfo.address:'暂无'}}
				</view>
				<image class="address-box-btn" src="/package/static/images/info/dhIcon.png" mode=""></image>
			</view>
		</view>
		<!-- 说明 -->
		<view class="instructions flex align-center justify-center">
			<view class="instructions-box">
				<view class="instructions-box-title">
					赛事说明
				</view>
				<view class="instructions-box-contont">
					{{activInfo.explains?activInfo.explains:'暂无'}}
				</view>
			</view>
		</view>
		<!-- 简介 -->
		<view v-if="details.length>0" class="instructions flex align-center justify-center">
			<view class="instructions-box">
				<view class="instructions-box-title">
					赛事简介
				</view>
				<view class="instructions-box-parse flex flex-wrap">
					<image @click="chooseImg(index,details)" v-for="(item,index) in details" :key="index" :src="item"
						mode="widthFix"></image>
				</view>
			</view>
		</view>
		<!-- 底部按钮 -->
		<view class="bottomBtn flex align-center justify-center">
			<view class="bottomBtn-box flex align-center justify-between">
				<view class="flex align-center">
					<!-- #ifdef MP-WEIXIN -->
					<view class="bottomBtn-box-i">
						<button class="bottomBtn-box-i-ls" open-type="share">
							<image src="/package/static/images/info/shareIcon.png" mode=""></image>
							<view class="bottomBtn-box-i-ls-t">
								分享
							</view>
						</button>
					</view>
					<!-- #endif -->
					<!-- #ifdef H5 -->
					<view class="bottomBtn-box-i">
						<button class="bottomBtn-box-i-ls" @click="share()">
							<image src="/package/static/images/info/shareIcon.png" mode=""></image>
							<view class="bottomBtn-box-i-ls-t">
								分享
							</view>
						</button>
					</view>
					<!-- #endif -->
					<view class="bottomBtn-box-i">
						<button class="bottomBtn-box-i-ls" @tap="selectKeFu()">
							<image src="/package/static/images/info/kefuIcon.png" mode=""></image>
							<view class="bottomBtn-box-i-ls-t">
								客服
							</view>
						</button>
					</view>
				</view>
				<view :style="{background:activInfo.status!=1?'#999999':''}"
					@click="goNav('/package/order/insterOrder?activityId='+activityId)"
					class="bottomBtn-box-r flex align-center justify-center">
					立即报名
				</view>
			</view>
		</view>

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
	const activityApplieList = reactive([]);
	const activityId = ref(''); //详情id
	const activInfo = reactive({});
	const details = reactive([]);
	onLoad(option => {
		if (option.activityId) {
			activityId.value = option.activityId
			uni.showLoading({
				title: '加载中...'
			})
			selectActivityDetails();
		}
	});
	const share = () => {
		const pages = getCurrentPages();
		const currentPage = pages[pages.length - 1]; // 获取当前页面实例
		const route = currentPage.route; // 当前页面的路径（不含参数）
		const fullPath = currentPage.fullPath; // 当前页面的完整路径（含参数）

		console.log('当前页面路由:', route);
		uni.setClipboardData({
			data: proxy.$publicYuMing() + '/' + route + '?activityId=' + activityId.value,
			success: () => {
				uni.showToast({
					title: '分享链接已复制'
				})
			}
		})
	};
	//联系客服
	const selectKeFu = () => {
		let SelKeFu = uni.getStorageSync('SelKeFu');
		if (SelKeFu + '' == '1') { //手机号
			uni.makePhoneCall({
				phoneNumber: uni.getStorageSync('kefuPhone')
			});
		} else if (SelKeFu + '' == '2') { //企业微信
			let that = this
			// #ifdef MP-WEIXIN
			wx.openCustomerServiceChat({
				extInfo: {
					url: uni.getStorageSync('SelKeFuLink')
				},
				corpId: uni.getStorageSync('kefuAppId'),
				success(res) {}
			})
			// #endif
			// #ifdef H5
			window.location.href = uni.getStorageSync('SelKeFuLink');
			// #endif
			// #ifdef APP
			let kefu = uni.getStorageSync('SelKeFuLink')
			console.log(kefu)
			plus.runtime.openURL(kefu, function(res) {});
			// #endif
		} else { //客服二维码页面
			uni.navigateTo({
				url: '/my/setting/customer'
			})
		}
	};
	//预览图片
	const chooseImg = (index, urls) => {
		uni.previewImage({
			urls: urls,
			current: index
		})
	};
	//导航
	const goMap = () => {
		uni.openLocation({
			latitude: Number(activInfo.latitude),
			longitude: Number(activInfo.longitude),
			address: activInfo.address,
			name: activInfo.address
		})
	};
	//活动详情
	const selectActivityDetails = () => {
		let data = {
			activityId: activityId.value
		}
		proxy.$http.getT('/app/activity/selectActivityDetails', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				Object.assign(activInfo, res.data.data)
				if (res.data.data.details) {
					details.splice(0, details.length, ...res.data.data.details.split(','))
				}
				if (res.data.data.activityApplieList && res.data.data.activityApplieList.length > 0) {
					activityApplieList.splice(0, activityApplieList.length, ...res.data.data
						.activityApplieList)
				}

			}
		})
	};
	const goNav = (url) => {
		if (activInfo.status != 1) {
			return
		}
		uni.navigateTo({
			url: url
		})
	};
</script>

<style lang="scss" scoped>
	.topInfo {
		width: 100%;
		height: auto;
		margin-top: 30rpx;

		.topInfo-box {
			width: 686rpx;
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.topInfo-box-img {
			display: flex;

			image {
				width: 100%;
				height: 320rpx;
				border-radius: 24rpx 24rpx 0 0;
			}
		}

		.topInfo-box-info {
			padding: 30rpx;
		}

		.topInfo-box-title {
			font-weight: bold;
			font-size: 32rpx;
			color: #0F0F0F;
		}

		.topInfo-box-txt {
			font-weight: 500;
			font-size: 24rpx;
			color: #999999;
			margin-top: 10rpx;

			text {
				color: #333333;
			}
		}

		.topInfo-box-price {
			font-weight: bold;
			font-size: 32rpx;
			color: #FF6600;
			margin-top: 10rpx;
		}

		.topInfo-box-people {
			padding: 14rpx 30rpx;
			background-color: #F7F8F8;
			border-radius: 24rpx;
			margin-top: 10rpx;

			text {
				font-weight: 500;
				font-size: 26rpx;
				color: #333333;
			}
		}
	}

	.address {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.address-box {
			width: 686rpx;
			height: 100%;
			position: relative;
		}

		.address-box-bg {
			width: 100%;
			height: 100rpx;
		}

		.address-box-txt {
			width: 450rpx;
			position: absolute;
			top: 50%;
			left: 30rpx;
			transform: translate(0, -50%);
			font-weight: bold;
			font-size: 32rpx;
			color: #333333;
			overflow: hidden;
			white-space: nowrap;
			text-overflow: ellipsis;
			-o-text-overflow: ellipsis;
		}

		.address-box-btn {
			width: 128rpx;
			height: 57rpx;
			position: absolute;
			top: 50%;
			right: 30rpx;
			transform: translate(0, -50%);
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
			color: #333333;
		}

		.instructions-box-contont {
			font-weight: normal;
			font-size: 26rpx;
			color: #666666;
			margin-top: 10rpx;
		}

		.instructions-box-parse {
			margin-top: 10rpx;

			image {
				width: 100%;
			}
		}
	}

	.bottomBtn {
		width: 100%;
		height: auto;
		position: fixed;
		left: 0;
		bottom: 0;
		background-color: #ffffff;
		padding: 20rpx 0;

		.bottomBtn-box {
			width: 686rpx;
			height: 100%;
		}

		.bottomBtn-box-i {
			.bottomBtn-box-i-ls {
				background-color: #ffffff !important;
				border: none !important;
				width: auto !important;
				line-height: normal !important;

				image {
					width: 40rpx;
					height: 36rpx;
				}

				.bottomBtn-box-i-ls-t {
					font-size: 24rpx;
					color: #333333;
				}
			}

			.bottomBtn-box-i-ls:after {
				border: none !important;
				height: 100%;
			}
		}

		.bottomBtn-box-r {
			width: 387rpx;
			height: 76rpx;
			background: #3BAF4F;
			border-radius: 16rpx;
			font-weight: 500;
			font-size: 26rpx;
			color: #FFFFFF;
		}
	}
</style>