<template>
	<view>
		<!-- #ifndef H5 -->
		<up-navbar :titleStyle="titleStyle" :leftIcon="leftIcon" :bgColor="bgColor" title="首页" :autoBack="false">
		</up-navbar>
		<!-- #endif -->

		<view class="topImg">
			<swiper class="topImg" indicator-active-color="#ffffff" :indicator-dots="false" :autoplay="true"
				:interval="3000" :duration="300">
				<swiper-item @click="goNavSwiper(item.url)" class="topImg" v-for="(item, index) in swiperList"
					:key="index">
					<image class="topImg" :src="item.imageUrl" mode="aspectFill"></image>
				</swiper-item>
			</swiper>
		</view>
		<!-- #ifdef H5 -->
		<!-- <up-sticky> -->
		<up-sticky customNavHeight="0" :safeAreaInsetTop="false">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky customNavHeight="44px" :offsetTop="offsetTop">
			<!-- #endif -->

				<view class="tabs flex align-center justify-center">
					<view class="tabs-box flex align-center justify-between">
						<view class="tabs-box-l">
							赛事活动
						</view>
						<view class="tabs-box-r flex align-center">
							<view @click="selectTab(index)" :class="tabCur == index ? 'tabs-box-r-i-active' : ''"
								class="tabs-box-r-i flex align-center justify-center" v-for="(item, index) in tabsList"
								:key="index">
								{{ item.name }}
							</view>
						</view>
					</view>
				</view>
			</up-sticky>

			<view class="lists flex align-center justify-center">
				<view class="lists-box">
					<activeItem @tap="goNav('/package/info/info?activityId=' + item.activityId)" :item="item"
						v-for="(item, index) in list" :key="index" />
				</view>
			</view>
			<up-loadmore :status="status" v-if="list.length > 0" />
			<empty v-if="list.length == 0" contont="暂无比赛" />
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import activeItem from '@/components/activeItem/activeItem'
	import {
		ref,
		reactive,
		getCurrentInstance,
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom,
		onPageScroll
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const leftIcon = ref('');
	const bgColor = ref('transparent'); //导航栏背景颜色
	const titleStyle = ref('color:#ffffff');
	const tabCur = ref(0);
	const tabsList = reactive([{
			name: '全部',
			value: ''
		},
		{
			name: '进行中',
			value: 1
		},
		{
			name: '已结束',
			value: 2
		}
	])
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const list = reactive([]);
	const swiperList = reactive([]); //轮播图
	//加载状态
	const status = ref('loadmore');
	const offsetTop = ref(44);
	onPageScroll(event => {
		if (event.scrollTop > 160) { //触顶了
			bgColor.value = '#ffffff'
			titleStyle.value = 'color:#333333'
		} else {
			bgColor.value = 'transparent'
			titleStyle.value = 'color:#ffffff'
		}
	});
	onLoad(option => {
		let sysInfo = uni.getSystemInfoSync();
		offsetTop.value = uni.getSystemInfoSync().statusBarHeight - 1
		uni.showLoading({
			title: '加载中...'
		})
		selectActivityList();
		getBannerList();
	});
	onShow(() => {

	});
	onPullDownRefresh(() => {
		page.value = 1
		selectActivityList();
		getBannerList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			selectActivityList();
		}
	});
	//轮播图跳转
	const goNavSwiper = (url) => {
		// #ifdef MP-WEIXIN
		if (uni.getStorageSync('sendMsg')) {
			console.log('授权+1')
			wx.requestSubscribeMessage({
				tmplIds: this.arr,
				success(re) {
					console.log(JSON.stringify(re), 111111111111)
					var datas = JSON.stringify(re);
					if (datas.indexOf("accept") != -1) {
						console.log(re)
					}
				},
				fail: (res) => {
					console.log(res)
				}
			})
		}
		// #endif

		// 判断是否是应用内链接
		if (url.indexOf('/pages/') !== -1 || url.indexOf('/shop/') !== -1 || url.indexOf('/package/') !== -1 || url
			.indexOf('/my/') !== -1) {
			if (uni.getStorageSync('token')) {
				uni.navigateTo({
					url
				});
			} else {
				uni.navigateTo({
					url: '/pages/public/login'
				})
			}

		} else if (url.indexOf('http') !== -1) {
			//#ifndef H5
			uni.navigateTo({
				url: '/pages/webView/webView?url=' + url
			})
			//#endif
			//#ifdef H5
			window.location.href = url;
			//#endif
		} else if (url.indexOf('客服') !== -1) {
			selectKeFu()
		}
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
	//获取轮播图
	const getBannerList = () => {
		proxy.$http.get("/app/banner/selectBannerList", {
			classify: 1
		}).then(res => {
			if (res.code == 0) {
				swiperList.splice(0, swiperList.length)
				swiperList.splice(0, swiperList.length, ...res.data)
			}
		});
	};
	//切换状态
	const selectTab = (index) => {
		tabCur.value = index
		page.value = 1
		uni.showLoading({
			title: '加载中...'
		})
		list.splice(0, list.length)
		selectActivityList();
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const goNavT = (url) => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.navigateTo({
			url: url
		})
	};
	//获取赛事列表
	const selectActivityList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			status: tabsList[tabCur.value].value
		}
		proxy.$http.getT('/app/activity/selectActivityList', data).then(res => {
			uni.hideLoading()
			if (res.code == 0) {
				pages.value = res.data.totalPage
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					list.splice(0, list.length, ...res.data.list)
				} else {
					list.push(...res.data.list)
				}
			}
		})
	};
</script>

<style lang="scss" scoped>
	.topImg {
		width: 100%;
		height: 475rpx;
	}

	.tabs {
		width: 100%;
		height: auto;
		background: linear-gradient(to bottom, #ffffff, #F7F8FA);
		border-radius: 32rpx 32rpx 0 0;
		padding: 30rpx 0;
		position: relative;
		margin-top: -30rpx;

		.tabs-box {
			width: 686rpx;
			height: 100%;
		}

		.tabs-box-l {
			color: #333333;
			font-size: 40rpx;
			font-weight: 800;
			font-style: italic;
		}

		.tabs-box-r {
			.tabs-box-r-i-active {
				background: #3BAF4F !important;
				color: #ffffff !important;
			}

			.tabs-box-r-i {
				width: 120rpx;
				height: 48rpx;
				background: #F0F0F0;
				border-radius: 24rpx;
				font-weight: 400;
				font-size: 24rpx;
				color: #999999;
				margin-left: 38rpx;
			}
		}
	}

	.lists {
		width: 100%;
		height: auto;

		.lists-box {
			width: 686rpx;
			height: 100%;
		}
	}
</style>