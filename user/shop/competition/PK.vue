<template>
	<view style="padding-bottom: 40rpx;">
		<!-- #ifdef H5 -->
		<up-sticky bg-color="#ffffff" customNavHeight="0" :safeAreaInsetTop="false">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bg-color="#ffffff">
			<!-- #endif -->

				<view class="searchs flex align-center justify-center">
					<view class="searchs-box">
						<up-search shape="square" placeholder="请输入手机号/姓名/组队进行搜索" v-model="keyword" :showAction="false"
							@clear="search()" @search="search()"></up-search>
					</view>
				</view>
				<view class="selectAdd flex align-center justify-center">
					<view class="selectAdd-box flex align-center justify-between">
						<view @click="goNav('/shop/competition/addPk?activityId='+activityId)"
							class="selectAdd-box-i flex align-center justify-center">
							<view style="margin-right: 10rpx;">
								<up-icon name="plus-circle" color="#41B055" size="20"></up-icon>
							</view>
							手动添加
						</view>
						<view @click="goNav('/shop/competition/moreAdd?activityId='+activityId)"
							class="selectAdd-box-i flex align-center justify-center">
							<view style="margin-right: 10rpx;">
								<up-icon name="plus-circle" color="#41B055" size="20"></up-icon>
							</view>
							批量添加
						</view>
					</view>
				</view>
				<view class="tabs flex align-center justify-center">
					<view class="tabs-box">
						<up-tabs :current="current" lineColor="#000000" :inactiveStyle="inactiveStyle"
							:activeStyle="activeStyle" :scrollable="false" :list="tabList" @click="clickTab"></up-tabs>
					</view>
				</view>
			</up-sticky>

			<!-- 赛事PK -->
			<view class="ssList flex align-center justify-center" v-for="(item,index) in ssList" :key="index">
				<view class="ssList-box flex align-center justify-center">
					<view class="ssList-boxs">
						<view class="ssList-box-title flex align-center justify-between">
							<view class="flex align-center justify-center">
								{{item.matchName}}
								<view v-if="item.pkNum">第{{item.pkNum}}轮</view>
								<view v-if="item.matchResult && item.matchResult>0">
									({{item.matchResult}}局{{getMatchNum(item.matchResult)}}胜)
								</view>
							</view>


							<view v-if="item.status === 1" class="flex align-center">
								<text>等待开始...</text>
								<view @click="srartBs(item)"
									class="ssList-box-title-btn flex align-center justify-center">
									开始
								</view>
							</view>
						</view>
						<block v-if="item.status !=1">
							<view class="ssList-box-info flex align-center justify-between">
								<view class="ssList-box-info-i flex align-center">
									<image :src="item.applyAvatar?item.applyAvatar:'/static/logo.png'"
										mode="aspectFill">
									</image>
									<view style="margin-left: 20rpx;" class="ssList-box-info-i-t">
										{{item.applyName?item.applyName:''}}
									</view>
								</view>
								<view class="ssList-box-info-img">
									<image v-if="item.winnerId && item.winnerId == item.activityApply1Id"
										style="width: 160rpx;height: 106rpx;" src="/static/image/info/win.png" mode="">
									</image>
									<image v-if="!item.winnerId" style="width: 63rpx;height: 58rpx;"
										src="/static/image/info/vs.png" mode=""></image>
									<image v-if="item.winnerId && item.winnerId != item.activityApply1Id"
										style="width: 160rpx;height: 106rpx;" src="/static/image/info/fail.png" mode="">
									</image>
								</view>
								<view class="ssList-box-info-i flex align-center">
									<view style="text-align: right;" class="ssList-box-info-i-t">
										{{item.applyName2?item.applyName2:''}}
									</view>
									<image style="margin-left: 20rpx;"
										:src="item.applyAvatar2?item.applyAvatar2:'/static/logo.png'" mode="aspectFill">
									</image>
								</view>
							</view>
							<view class="ssList-box-btn flex align-center justify-between">
								<view @click="isWin(item,1)" class="ssList-box-btn-i">
									<image src="/static/image/info/winLeft.png" mode=""></image>
									<view class="ssList-box-btn-i-txt">
										胜利+{{item.activityApply1IdCount?item.activityApply1IdCount:0}}
									</view>
								</view>
								<view @click="isWin(item,2)" class="ssList-box-btn-i">
									<image src="/static/image/info/winRight.png" mode=""></image>
									<view class="ssList-box-btn-i-txt">
										胜利+{{item.activityApply2IdCount?item.activityApply2IdCount:0}}
									</view>
								</view>
							</view>
							<view class="ssList-box-list" v-if="item.isShow == true">
								<view class="ssList-box-list-i flex align-center justify-between"
									v-for="(ite,ind) in item.pkDetails" :key="ind">
									<view class="ssList-box-list-i-l flex align-center">
										<view v-if="ind!=(item.pkDetails.length-1)" class="ssList-box-list-i-l-l">
										</view>
										<view class="ssList-box-list-i-l-d"></view>
										<image :src="item.applyAvatar?item.applyAvatar:'/static/logo.png'"
											mode="aspectFill">
										</image>
										<view class="ssList-box-list-i-l-n">
											第{{ind+1}}局
										</view>
										<view v-if="ite.userId == item.activityApply1Id" class="ssList-box-list-i-l-w">
											胜利
										</view>
										<view v-else class="ssList-box-list-i-l-f">
											失败
										</view>
									</view>
									<view class="ssList-box-list-i-r">
										{{ite.time}}
									</view>
								</view>
							</view>
							<view v-if="item.pkDetails && item.pkDetails.length>0" @click="item.isShow = !item.isShow"
								class="ssList-box-btn flex align-center justify-center">
								{{item.isShow?'收起':'查看全部'}}
								<view style="margin-left: 10rpx;"><up-icon
										:name="item.isShow?'arrow-up-fill':'arrow-down-fill'" color="#999999"
										size="12"></up-icon></view>
							</view>
						</block>
					</view>
				</view>
			</view>
			<empty v-if="ssList.length == 0" contont="暂无PK" />
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import {
		ref,
		reactive,
		getCurrentInstance,
		onMounted,
		nextTick
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';

	const {
		proxy
	} = getCurrentInstance();
	const leftIcon = ref('');
	const titleStyle = ref('color:#333333');
	const bgColor = ref('linear-gradient(to right,#F1FDDB,#FFF3EE)');
	const tabList = reactive([{
			name: '全部',
			value: ''
		},
		{
			name: 'PK中',
			value: 2
		},
		{
			name: '已结束',
			value: 3
		}
	]);
	const current = ref(0);
	const activeStyle = reactive({
		color: '#000000',
		fontSize: '32rpx',
		fontWeight: 'bold'
	});
	const inactiveStyle = reactive({
		color: '#666666',
		fontSize: '32rpx',
		fontWeight: 'bold'
	});

	const ssList = reactive([]);
	const activityId = ref('');
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(32);
	const keyword = ref('');
	onLoad(option => {
		if (option.activityId) {
			activityId.value = option.activityId
			uni.showLoading({
				title: '加载中...'
			})
			// page.value = 1

			// selectActivityPkList();
		}
	})
	onShow(() => {
		if (activityId.value) {
			page.value = 1
			ssList.splice(0, ssList.length)
			selectActivityPkList();
		}
	})
	onPullDownRefresh(() => {
		page.value = 1
		ssList.splice(0, ssList.length)
		selectActivityPkList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			selectActivityPkList();
		}
	});
	const isWin = (item, type) => {
		let content = ''
		if (type === 1) { //左边
			content = '确认' + item.applyName + '胜利吗？'
		} else { //右边
			content = '确认' + item.applyName2 + '胜利吗？'
		}
		uni.showModal({
			title: '提示',
			content: content,
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityPkId: item.activityPkId,
						winnerId: type === 1 ? item.activityApply1Id : item.activityApply2Id
					}
					uni.showLoading({
						title: '确认中...'
					})
					proxy.$http.post('/app/activityPk/updateActivityPkDetails', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已确认'
							})
							page.value = 1
							ssList.splice(0, ssList.length)
							selectActivityPkList();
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
	//开始比赛
	const srartBs = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认开始比赛吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityPkId: item.activityPkId,
						activityId: item.activityId,
						status: 2
					}
					uni.showLoading({
						title: '开始中...'
					})
					proxy.$http.postJson('/app/activityPk/updateActivityPk', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已开始'
							})
							page.value = 1
							ssList.splice(0, ssList.length)
							selectActivityPkList();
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
	//获取胜制
	const getMatchNum = (num) => {
		return (Number(num) + 1) / 2
	};
	//搜索
	const search = () => {
		page.value = 1
		ssList.splice(0, ssList.length)
		selectActivityPkList();
	};
	//获取赛事pk列表
	const selectActivityPkList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			activityId: activityId.value,
			status: tabList[current.value].value,
			search: keyword.value
		}
		proxy.$http.getT('/app/activityPk/selectActivityPkList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				uni.hideLoading()
				pages.value = res.data.totalPage
				res.data.list.map(item => {
					item.isShow = false
					if (item.pkDetails) {
						let arr1 = []
						let arr2 = []
						let arr3 = []
						arr1 = item.pkDetails.split(';')
						arr1.map(ite => {
							arr2 = ite.split(',')
							let obj1 = {
								userId: arr2[0],
								time: arr2[1]
							}
							arr3.push(obj1)
						})
						item.pkDetails = arr3
					}
				})
				if (page.value === 1) {
					ssList.splice(0, ssList.length, ...res.data.list)
				} else {
					ssList.push(...res.data.list)
				}

			}
		})
	};
	const clickTab = (e) => {
		current.value = e.index;
		page.value = 1
		ssList.splice(0, ssList.length)
		selectActivityPkList();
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

	.selectAdd {
		width: 100%;
		height: auto;
		background-color: #ffffff;
		padding: 20rpx 0;

		.selectAdd-box {
			width: 686rpx;
			height: 100%;
		}

		.selectAdd-box-i {
			width: 330rpx;
			height: 70rpx;
			background: #ECFFE8;
			border-radius: 16rpx;
			border: 1px solid #80E469;
			font-weight: bold;
			font-size: 26rpx;
			color: #41B055;
		}
	}

	.tabs {
		width: 100%;
		height: auto;
		padding-bottom: 20rpx;

		.tabs-box {
			width: 100%;
			height: 100%;
		}
	}

	.ssList {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.ssList-box {
			width: 686rpx;
			height: 100%;
			background: linear-gradient(90deg, #D2E9FF 0%, #FFE7E9 100%);
			border-radius: 24rpx;
			padding: 2rpx;
		}

		.ssList-boxs {
			width: calc(100% - 62rpx);
			border-radius: 24rpx;
			height: calc(100% - 62rpx);
			padding: 30rpx;
			background: linear-gradient(90deg, #F1F9FF 0%, #FFF3F5 100%);
		}

		.ssList-box-title {
			font-weight: 500;
			font-size: 30rpx;
			color: #000000;

			text {
				font-weight: 500;
				font-size: 30rpx;
				color: #3BAF4F;
			}

			.ssList-box-title-btn {
				margin-left: 20rpx;
				width: 100rpx;
				height: 50rpx;
				font-size: 24rpx;
				background-color: #3BAF4F;
				color: #ffffff;
				border-radius: 14rpx;
			}
		}

		.ssList-box-info {
			margin-top: 10rpx;

			.ssList-box-info-i {
				image {
					width: 60rpx;
					height: 60rpx;
					border-radius: 50%;
				}

				.ssList-box-info-i-t {
					width: 150rpx;
					font-weight: 500;
					font-size: 26rpx;
					color: #1C1C1C;
				}
			}
		}

		.ssList-box-btn {
			margin-top: 10rpx;

			.ssList-box-btn-i {
				width: 310rpx;
				height: 68rpx;
				position: relative;

				image {
					width: 100%;
					height: 100%;
				}

				.ssList-box-btn-i-txt {
					position: absolute;
					top: 50%;
					left: 50%;
					transform: translate(-50%, -50%);
					font-weight: bold;
					font-size: 28rpx;
					color: #FFFFFF;
				}
			}
		}

		.ssList-box-list {
			.ssList-box-list-i {
				margin-top: 50rpx;

				.ssList-box-list-i-l {
					position: relative;

					.ssList-box-list-i-l-l {
						position: absolute;
						width: 3rpx;
						height: 110rpx;
						background-color: #D2E9FF;
						left: 6rpx;
						top: 60%;
					}

					image {
						width: 60rpx;
						height: 60rpx;
						border-radius: 50%;
						margin: 0 20rpx;
					}
				}

				.ssList-box-list-i-l-d {
					width: 15rpx;
					height: 15rpx;
					background: #2AA3F9;
					border-radius: 50%;
				}

				.ssList-box-list-i-l-n {
					font-weight: 500;
					font-size: 28rpx;
					color: #000000;
					margin-right: 20rpx;
				}

				.ssList-box-list-i-l-w {
					font-weight: 500;
					font-size: 28rpx;
					color: #18C05F;
				}

				.ssList-box-list-i-l-f {
					font-weight: 500;
					font-size: 28rpx;
					color: #F2813F;
				}

				.ssList-box-list-i-r {
					font-weight: 400;
					font-size: 26rpx;
					color: #999999;
				}
			}
		}

		.ssList-box-btn {
			font-weight: 400;
			font-size: 22rpx;
			color: #999999;
			margin-top: 20rpx;
		}
	}

	.flowchart {
		width: 100%;
		height: auto;
		margin-top: 20rpx;
		background-color: #F7FFE7;

		.flowchart-box {
			width: calc(686rpx - 60rpx);
			height: 1000rpx;
			padding: 30rpx;
			position: relative;

			canvas {
				width: 100%;
				height: 100%;
				background-color: #F7FFE7;
			}
		}
	}
</style>