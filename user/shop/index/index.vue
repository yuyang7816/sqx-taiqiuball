<template>
	<view style="padding-bottom: 40rpx;">
		<!-- <view class="topInfo flex align-center justify-center">
			<view class="topInfo-box flex align-center">
				<image src="/shop/static/image/shopIcon.png" mode=""></image>
				<text>码上台球俱乐部</text>
			</view>
		</view> -->
		<view class="nums flex align-center justify-center">
			<view class="nums-box flex align-center justify-between">
				<view class="nums-box-i">
					<view class="nums-box-i-t">
						{{activityCount?activityCount:0}}
					</view>
					<view class="nums-box-i-b">
						总活动
					</view>
				</view>
				<view class="nums-box-i">
					<view class="nums-box-i-t">
						{{activityApplyCount?activityApplyCount:0}}
					</view>
					<view class="nums-box-i-b">
						总参赛人
					</view>
				</view>
				<view class="nums-box-i">
					<view class="nums-box-i-t">
						{{activityApplyMoney?activityApplyMoney:0}}
					</view>
					<view class="nums-box-i-b">
						总收益
					</view>
				</view>
			</view>
		</view>
		<view class="titles flex align-center justify-center">
			<view class="titles-box flex align-center justify-between">
				<view class="titles-box-l">
					赛事管理
				</view>
				<!-- <view class="titles-box-r flex align-center">
					查看全部
					<view style="margin-left: 10rpx;">
						<up-icon name="arrow-right" color="#666666" size="12"></up-icon>
					</view>
				</view> -->
			</view>
		</view>
		<view style="background: transparent;margin-top: 20rpx;" class="nums flex align-center justify-center">
			<view class="nums-box flex align-center justify-between">
				<view class="nums-box-i">
					<view class="nums-box-i-t">
						{{activityCount1?activityCount1:0}}
					</view>
					<view class="nums-box-i-b">
						报名中
					</view>
				</view>
				<view class="nums-box-i">
					<view class="nums-box-i-t">
						{{activityCount4?activityCount4:0}}
					</view>
					<view class="nums-box-i-b">
						已结束
					</view>
				</view>
				<view @click="goNav('/shop/competition/add')" class="nums-box-i">
					<view class="flex align-center justify-center">
						<up-icon name="plus-circle-fill" color="#3BAF4F" size="28"></up-icon>
					</view>
					<view class="nums-box-i-b" style="margin-top: 8rpx;">
						添加赛事
					</view>
				</view>
			</view>
		</view>
		<up-sticky bgColor="#F7F8FA">
			<view class="tabs flex align-center justify-center">
				<view class="tabs-box">
					<up-tabs :current="current" lineColor="#000000" :inactiveStyle="inactiveStyle"
						:activeStyle="activeStyle" :scrollable="false" :list="tabList" @click="clickTab"></up-tabs>
				</view>
			</view>
		</up-sticky>

		<listItem @clickItem="clickItem" :item="item" v-for="(item,index) in list" :key="index" />
		<empty v-if="list.length == 0" contont="暂无比赛" />
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import listItem from '@/shop/components/listItem'
	import {
		reactive,
		getCurrentInstance,
		ref
	} from 'vue';
	import {
		onLoad,
		onShow,
		onReachBottom,
		onPullDownRefresh
	} from '@dcloudio/uni-app'
	const {
		proxy
	} = getCurrentInstance()
	const activeStyle = reactive({
		color: '#333333',
	})
	const inactiveStyle = reactive({
		color: '#666666',
	})
	const current = ref(0);
	const tabList = reactive([{
			name: '全部',
			value: ''
		},
		{
			name: '报名中',
			value: 1
		},
		{
			name: '比赛中',
			value: 2
		},
		{
			name: '已结束',
			value: 3
		},
		{
			name: '已取消',
			value: 4
		}
	]);
	const activityApplyCount = ref(0); //总活动
	const activityApplyMoney = ref(0); //总收益
	const activityCount = ref(0); //总参赛人
	const activityCount1 = ref(0); //报名中
	const activityCount4 = ref(0); //已结束
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const list = reactive([]);
	onLoad(option => {
		uni.showLoading({
			title: '加载中...'
		})

	});
	onShow(() => {
		page.value = 1
		list.splice(0, list.length)
		selectShopData()
		selectActivityList();
	});
	onPullDownRefresh(() => {
		selectShopData()
		page.value = 1
		list.splice(0, list.length)
		selectActivityList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			selectActivityList();
		}
	});
	const clickItem = (event) => {
		console.log(event)
		switch (event.status) {
			case 1: //取消比赛
				cancelActivity(event.item);
				break;
			case 2: //开始海选赛
				startActivity(event.item);
				break;
			case 3: //结束比赛
				closeActivity(event.item);
				break;
			case 4: //开始正赛
				startActivity2(event.item);
				break;
			default:
				break;
		}
	};
	//开始正赛
	const startActivity2 = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认开始正赛吗?',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityId: item.activityId
					}
					uni.showLoading({
						title: '开始中...'
					})
					proxy.$http.postT('/app/activity/startActivity2', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已开始'
							})
							page.value = 1
							selectActivityList();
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
	//开始海选赛
	const startActivity = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认开始海选赛吗?',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityId: item.activityId
					}
					uni.showLoading({
						title: '开始中...'
					})
					proxy.$http.postT('/app/activity/startActivity', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已开始'
							})
							page.value = 1
							selectActivityList();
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
	//结束比赛
	const closeActivity = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认结束比赛吗?',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityId: item.activityId
					}
					uni.showLoading({
						title: '结束中...'
					})
					proxy.$http.postT('/app/activity/closeActivity', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已结束'
							})
							page.value = 1
							selectActivityList();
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
	//取消比赛
	const cancelActivity = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认取消比赛吗?',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityId: item.activityId
					}
					uni.showLoading({
						title: '取消中...'
					})
					proxy.$http.postT('/app/activity/cancelActivity', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已取消'
							})
							page.value = 1
							selectActivityList();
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
	//获取比赛列表
	const selectActivityList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			status: tabList[current.value].value,
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.getT('/app/activity/selectActivityList', data).then(res => {
			uni.hideLoading()
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.totalPage
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.list)
				} else {
					list.push(...res.data.list)
				}
			}
		})
	};
	const clickTab = (e) => {
		uni.showLoading({
			title: '加载中...'
		})
		current.value = e.index
		page.value = 1
		list.splice(0, list.length)
		selectActivityList()
	};
	//统计数据
	const selectShopData = () => {
		proxy.$http.getT('/app/activity/selectShopData').then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				activityApplyCount.value = res.data.activityApplyCount
				activityApplyMoney.value = res.data.activityApplyMoney
				activityCount.value = res.data.activityCount
				activityCount1.value = res.data.activityCount1
				activityCount4.value = res.data.activityCount4
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
</script>

<style lang="scss">
	.topInfo {
		width: 100%;
		height: auto;
		background-color: #EEFFCF;

		.topInfo-box {
			width: 686rpx;
			height: 100%;
			padding: 36rpx 0;

			image {
				width: 44rpx;
				height: 40rpx;
				margin-right: 10rpx;
			}

			text {
				font-weight: bold;
				font-size: 34rpx;
				color: #000000;
			}
		}
	}

	.nums {
		width: 100%;
		height: auto;
		background: linear-gradient(to bottom, #EEFFCF, #F7F8FA);
		padding-top: 20rpx;

		.nums-box {
			width: calc(686rpx - 80rpx);
			height: 100%;
			padding: 40rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.nums-box-i {
			text-align: center;

			.nums-box-i-t {
				font-weight: 500;
				font-size: 42rpx;
				color: #333333;
			}

			.nums-box-i-b {
				font-weight: 500;
				font-size: 24rpx;
				color: #333333;
			}
		}
	}

	.titles {
		width: 100%;
		height: auto;
		margin-top: 30rpx;

		.titles-box {
			width: 686rpx;
			height: 100%;
		}

		.titles-box-l {
			font-weight: bold;
			font-size: 28rpx;
			color: #333333;
		}

		.titles-box-r {
			font-weight: 500;
			font-size: 24rpx;
			color: #666666;
		}
	}

	.tabs {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.tabs-box {
			width: 686rpx;
			height: 100%;
		}
	}
</style>