<template>
	<view style="padding-bottom: 160rpx;">
		<!-- #ifdef H5 -->
		<up-sticky customNavHeight="0" :safeAreaInsetTop="false">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky>
			<!-- #endif -->

				<view class="searchs flex align-center justify-center">
					<view class="searchs-box">
						<up-search shape="square" placeholder="请输入手机号/姓名进行搜索" v-model="keyword" :showAction="false"
							@search="search" @clear="search"></up-search>
					</view>
				</view>
				<view class="filter" v-if="activityId">
					<filterBox :activityId="activityId" @clickFilter="clickFilter" />
				</view>
			</up-sticky>
			<view class="lists flex align-center justify-center">
				<view class="lists-box">
					<view class="lists-box-i flex align-center justify-between" v-for="(item,index) in list"
						:key="index">
						<view class="lists-box-i-l flex align-center">
							<image :src="item.applyAvatar?item.applyAvatar:'/static/logo.png'" mode="aspectFill">
							</image>
							<view class="lists-box-i-l-info">
								<view class="lists-box-i-l-info-t flex">
									{{item.applyName?item.applyName:''}}
									<view class="lists-box-i-l-info-t-s flex align-center">
										{{item.registerBatch?item.registerBatch+'报':'1报'}}
									</view>
								</view>
								<view class="lists-box-i-l-info-b">
									{{item.applyPhone?item.applyPhone:''}}
								</view>
							</view>
						</view>
						<image @click="callPhone(item.applyPhone)" class="lists-box-i-r"
							src="/shop/static/image/phone.png" mode=""></image>
					</view>
				</view>
			</view>
			<view class="bottomBtn flex align-center justify-center">
				<view @click="goNav('/shop/competition/addParticipate?activityId='+activityId)"
					class="bottomBtn-box flex align-center justify-center">
					添加报名人
				</view>
			</view>
			<empty v-if="list.length == 0" contont="暂无报名人" />
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import filterBox from '@/shop/components/filterBox/filterBox'
	import {
		reactive,
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onPullDownRefresh,
		onReachBottom,
		onShow
	} from '@dcloudio/uni-app'

	const {
		proxy
	} = getCurrentInstance();
	const keyword = ref('');
	const list = reactive([]);
	const activityId = ref('');
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const current = ref(0);
	const values = ref('');
	onLoad(option => {
		if (option.activityId) {
			activityId.value = option.activityId
			page.value = 1
			uni.showLoading({
				title: '加载中...'
			})
			selectActivityApplyList();
		}
	});
	onShow(() => {
		if (activityId.value) {
			page.value = 1
			uni.showLoading({
				title: '加载中...'
			})
			selectActivityApplyList();
		}
	});
	onPullDownRefresh(() => {
		page.value = 1
		selectActivityApplyList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			selectActivityApplyList();
		}
	});
	const clickFilter = (item) => {
		console.log(item)
		values.value = item.value
		current.value = item.current
		page.value = 1
		list.splice(0, list.length)
		selectActivityApplyList();
	};
	const callPhone = (phone) => {
		if (!phone) {
			uni.showToast({
				title: '暂无电话号码',
				icon: 'none'
			})
			return
		}
		uni.makePhoneCall({
			phoneNumber: phone
		})

	};
	//搜索
	const search = () => {
		page.value = 1
		selectActivityApplyList();
	};
	//获取报名列表
	const selectActivityApplyList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			activityId: activityId.value,
			search: keyword.value,
			status: 10
		}
		if (current.value === 1) {
			data.noPk = 1
		}
		if (current.value === 2) {
			data.registerBatch = values.value
		}
		if (current.value === 3) {
			data.roundNums = values.value
		}
		proxy.$http.getT('/app/activityApply/selectActivityApplyList', data).then(res => {
			uni.hideLoading()
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.totalPage
				if (page.value === 1) {
					list.splice(0, list.length, ...res.data.list)
				} else {
					list.push(...res.data.list)
				}
			}
		})
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
</script>

<style lang="scss" scoped>
	.searchs {
		width: 100%;
		height: auto;
		background-color: #ffffff;

		.searchs-box {
			width: 686rpx;
			height: 100%;
			padding: 20rpx 0;
		}
	}

	.filter {
		width: 100%;
		height: auto;
		background-color: #ffffff;
	}

	.lists {
		width: 100%;
		height: auto;

		.lists-box {
			width: 686rpx;
			height: 100%;
		}

		.lists-box-i {
			margin-top: 20rpx;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;

			.lists-box-i-l {
				image {
					width: 88rpx;
					height: 88rpx;
					border-radius: 50%;
					margin-right: 20rpx;
				}

				.lists-box-i-l-info-t {
					font-weight: bold;
					font-size: 32rpx;
					color: #1C1C1C;

					.lists-box-i-l-info-t-s {
						margin-left: 8rpx;
						background: #9665FC;
						border-radius: 8rpx;
						padding: 0 10rpx;
						font-weight: 400;
						font-size: 24rpx;
						color: #FFFFFF;
					}
				}

				.lists-box-i-l-info-b {
					font-weight: 400;
					font-size: 24rpx;
					color: #666666;
				}
			}

			.lists-box-i-r {
				width: 38rpx;
				height: 36rpx;
			}
		}
	}

	.bottomBtn {
		width: 100%;
		height: auto;
		padding: 20rpx 0;
		position: fixed;
		left: 0;
		bottom: 0;
		background-color: #F7F8FA;

		.bottomBtn-box {
			width: 686rpx;
			height: 90rpx;
			background: #3BAF4F;
			border-radius: 45rpx;
			font-weight: 500;
			font-size: 28rpx;
			color: #FFFFFF;
		}
	}
</style>