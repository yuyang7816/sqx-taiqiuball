<template>
	<view style="padding-bottom: 40rpx;">
		<!-- #ifndef H5 -->
		<up-navbar @leftClick="leftClick" :titleStyle="titleStyle" :bgColor="bgColor" placeholder title="参赛详情"
			:autoBack="false">
		</up-navbar>
		<!-- #endif -->

		<view class="bgColorTop">
			<view v-if="activityPk.matchName" class="topNum flex align-center justify-center">
				<view class="topNum-box">
					<view class="topNum-box-title">
						{{activityPk.matchName?activityPk.matchName:''}}({{activityPk.matchResult}}局{{getMatchNum(activityPk.matchResult)}}胜)
					</view>
					<view class="topNum-box-list flex align-center justify-between">
						<view class="topNum-box-list-i">
							<view class="topNum-box-list-i-t">
								<text>{{activityPk.roundNum}}</text>
								号
							</view>
							<view class="topNum-box-list-i-b">
								参赛码
							</view>
						</view>
						<view class="topNum-box-list-i">
							<view class="topNum-box-list-i-t">
								<text>{{getWriteNum()}}</text>
								人
							</view>
							<view class="topNum-box-list-i-b">
								正在等待
							</view>
						</view>
						<view class="topNum-box-list-i">
							<view class="topNum-box-list-i-t">
								<text>{{getWriteMin()}}分钟</text>
							</view>
							<view class="topNum-box-list-i-b">
								预计时间
							</view>
						</view>
					</view>
				</view>
			</view>
			<view class="infos flex align-center justify-center">
				<view class="infos-box flex">
					<image :src="activity.coverImg?activity.coverImg:'/static/logo.png'" mode="aspectFill"></image>
					<view class="infos-box-r">
						<view class="infos-box-r-t">
							{{activity.activityName?activity.activityName:''}}
						</view>
						<view class="infos-box-r-i">
							比赛时间：{{activity.startTime?activity.startTime:''}}
						</view>
						<view class="infos-box-r-i">
							比赛项目：{{activity.competitionItem?activity.competitionItem:''}}
						</view>
					</view>
				</view>
			</view>
			<view class="tabs flex align-center justify-center">
				<view class="tabs-box">
					<up-tabs :current="current" lineColor="#3BAF4F" :inactiveStyle="inactiveStyle"
						:activeStyle="activeStyle" :scrollable="false" :list="tabList" @click="clickTab"></up-tabs>
				</view>
			</view>
		</view>
		<!-- 赛事PK -->
		<block v-if="current===0">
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

							<text v-if="item.status === 1">等待开始...</text>
						</view>
						<block v-if="item.status !=1">
							<view class="ssList-box-info flex align-center justify-between">
								<view class="ssList-box-info-i flex align-center">
									<image :src="item.applyAvatar?item.applyAvatar:'/static/logo.png'"
										mode="aspectFill"></image>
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
								<view class="ssList-box-btn-i">
									<image src="/static/image/info/winLeft.png" mode=""></image>
									<view class="ssList-box-btn-i-txt">
										胜利+{{item.activityApply1IdCount?item.activityApply1IdCount:0}}
									</view>
								</view>
								<view class="ssList-box-btn-i">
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
		</block>
		<!-- 晋级图 -->
		<block v-if="current === 1">
			<view class="flowchart flex align-center justify-center">
				<view class="flowchart-box flex align-center justify-center">
					<bracket :matchesData="matchesData" />
				</view>
			</view>
		</block>
		<!-- 榜单 -->
		<block v-if="current === 2">
			<view class="ranking flex align-center justify-center">
				<view class="ranking-box">
					<view class="ranking-box-title flex align-center justify-between">
						<view class="flex align-center">
							<view class="ranking-box-title-i">
								排名
							</view>
							<view style="margin-left: 40rpx;" class="ranking-box-title-i">
								名称
							</view>
						</view>

						<view class="ranking-box-title-i">
							成绩
						</view>
					</view>
					<view class="ranking-box-list">
						<view class="ranking-box-list-i flex align-center justify-between"
							v-for="(item,index) in rankingList" :key="index">
							<view class="ranking-box-list-i-l flex align-center">
								<image v-if="index===0"
									style="width: 58rpx;height: 58rpx;margin-left: 0;margin-right: 0;"
									src="/package/static/images/info/rank1.png" mode=""></image>
								<image v-else-if="index===1"
									style="width: 58rpx;height: 58rpx;margin-left: 0;margin-right: 0;"
									src="/package/static/images/info/rank2.png" mode=""></image>
								<image v-else-if="index===2"
									style="width: 58rpx;height: 58rpx;margin-left: 0;margin-right: 0;"
									src="/package/static/images/info/rank3.png" mode=""></image>
								<text class="ranking-box-list-i-l-txt1"
									v-else>{{(index+1)<10?"0"+(index+1):(index+1)}}</text>
								<image :src="item.applyAvatar?item.applyAvatar:'/static/logo.png'" mode="aspectFill">
								</image>
								<text class="ranking-box-list-i-l-txt2">{{item.applyName?item.applyName:''}}</text>
							</view>
							<view class="ranking-box-list-i-r">
								{{item.counts?item.counts:0}}
							</view>
						</view>
					</view>
				</view>
			</view>
			<empty v-if="rankingList.length == 0" contont="暂无榜单" />
		</block>
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import bracket from '@/package/components/bracket'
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
			name: '赛事PK'
		},
		{
			name: '晋级图'
		},
		{
			name: '赛事榜单'
		}
	]);
	const current = ref(0);
	const activeStyle = reactive({
		color: '#000000',
		fontSize: '32rpx',
		fontWeight: 'bold'
	});
	const inactiveStyle = reactive({
		color: '#000000',
		fontSize: '32rpx',
		fontWeight: 'bold'
	});

	const ssList = reactive([]); //pk记录
	const activityApplyId = ref(''); //详情id
	const activity = reactive({}); //比赛详情
	const activityPk = reactive({}); //pk信息
	const competitionMin = ref(0); //单局比赛时间
	const activityInfo = reactive({}); //
	const rankingList = reactive([]); //榜单
	const matchesData = reactive({}); //晋级图
	const activityId = ref(''); //活动id
	onLoad(option => {
		if (uni.getStorageSync('competitionMin')) {
			competitionMin.value = Number(uni.getStorageSync('competitionMin'))
		}
		activityApplyId.value = option.activityApplyId
		if (option.activityId) {
			activityId.value = option.activityId;
			uni.showLoading({
				title: '加载中...'
			})
			getInfo();
			selectActivityPkList();
		}
	});
	//赛事榜单
	const selectActivityApplyRoundList = () => {
		let data = {
			page: 1,
			limit: 9999,
			activityId: activityInfo.activityId
		}
		proxy.$http.getT('/app/activityApply/selectActivityApplyRoundList', data).then(res => {
			if (res.code == 0) {
				rankingList.splice(0, rankingList.length, ...res.data.list)
			}
		})
	};
	//查询晋级图
	const selectActivityPkBracketList = () => {
		let data = {
			activityId: activityInfo.activityId
		}
		proxy.$http.getT('/app/activityPk/selectActivityPkBracketList', data).then(res => {
			if (res.code == 0) {
				// res.data.winnersBracket = Object.values(res.data.winnersBracket);
				// res.data.losersBracket = Object.values(res.data.losersBracket);
				// res.data.finalBracket = Object.values(res.data.finalBracket);
				// 提取 winnersBracket 并按 round 顺序排序
				const winnersBracketKeys = Object.keys(res.data.winnersBracket).sort((a, b) => {
					const numA = parseInt(a.replace('round', ''), 10);
					const numB = parseInt(b.replace('round', ''), 10);
					return numA - numB;
				});
				res.data.winnersBracket = winnersBracketKeys.map(key => res.data.winnersBracket[key])
					.reverse();

				// 同样处理 losersBracket 和 finalBracket（如果有）
				if (res.data.losersBracket) {
					const losersBracketKeys = Object.keys(res.data.losersBracket).sort((a, b) => {
						const numA = parseInt(a.replace('round', ''), 10);
						const numB = parseInt(b.replace('round', ''), 10);
						return numA - numB;
					});
					res.data.losersBracket = losersBracketKeys.map(key => res.data.losersBracket[key]);
				}

				if (res.data.finalBracket) {
					const finalBracketKeys = Object.keys(res.data.finalBracket).sort((a, b) => {
						const numA = parseInt(a.replace('round', ''), 10);
						const numB = parseInt(b.replace('round', ''), 10);
						return numA - numB;
					});
					res.data.finalBracket = finalBracketKeys.map(key => res.data.finalBracket[key]);
				}
				console.log(res.data)
				Object.assign(matchesData, res.data)
			}
		})
	};
	//预计等待时间
	const getWriteMin = () => {
		return getWriteNum() * competitionMin.value
	};
	//获取等待人数
	const getWriteNum = () => {
		let num = 0
		if (Number(activityInfo.roundNum) > 0) {
			num = Number(activityPk.roundNum) - Number(activityInfo.roundNum)
		} else {
			num = activityPk.roundNum
		}
		return num
	};
	//获取胜制
	const getMatchNum = (num) => {
		return (Number(num) + 1) / 2
	};
	//获取赛事pk列表
	const selectActivityPkList = () => {
		let data = {
			page: 1,
			limit: 999,
			activityId: activityId.value,
			status: ''
		}
		proxy.$http.getT('/app/activityPk/selectActivityPkList', data).then(res => {
			if (res.code == 0) {
				uni.hideLoading()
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
				ssList.splice(0, ssList.length, ...res.data.list)
			}
		})
	};
	//获取详情
	const getInfo = () => {
		let data = {
			activityApplyId: activityApplyId.value
		}
		proxy.$http.getT('/app/activityApply/selectActivityApplyDetails', data).then(res => {
			if (res.code == 0) {
				uni.hideLoading()
				Object.assign(activityInfo, res.data)
				Object.assign(activity, res.data.activity)
				if (res.data.activityPk) {
					Object.assign(activityPk, res.data.activityPk)
				}
				selectActivityPkBracketList();
				selectActivityApplyRoundList();
			} else {
				uni.hideLoading()
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const clickTab = (e) => {
		current.value = e.index;
		if (current.value === 1) {
			nextTick(() => {
				// drawBracket();
			})

		}
	};

	const leftClick = () => {
		const page = getCurrentPages();
		if (page.length > 1) {
			uni.navigateBack()
		} else {
			uni.switchTab({
				url: '/pages/index/index'
			})
		}
	};
</script>

<style lang="scss" scoped>
	.bgColorTop {
		width: 100%;
		background: #ffffff;
		position: relative;
	}

	.bgColorTop::before {
		content: '';
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(to right, #F1FDDB 0%, #FFF3EE 49%, #FFF3EE 100%);
		z-index: 1;
	}

	.bgColorTop::after {
		content: "";
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(to bottom, transparent, #F7F8FA);
		z-index: 2;
	}

	.topNum {
		width: 100%;
		height: auto;
		padding-top: 20rpx;
		position: relative;
		z-index: 3;
		margin-bottom: 20rpx;

		.topNum-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;
		}

		.topNum-box-title {
			font-weight: 500;
			font-size: 28rpx;
			color: #000000;
		}

		.topNum-box-list {
			margin-top: 10rpx;

			.topNum-box-list-i {
				.topNum-box-list-i-t {
					color: #3BAF4F;
					font-size: 24rpx;

					text {
						font-size: 32rpx;
						font-weight: bold;
					}
				}

				.topNum-box-list-i-b {
					font-weight: 500;
					font-size: 24rpx;
					color: #999999;
				}
			}
		}
	}

	.infos {
		width: 100%;
		height: auto;
		position: relative;
		z-index: 3;

		.infos-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;

			image {
				width: 230rpx;
				height: 160rpx;
				border-radius: 24rpx;
			}
		}

		.infos-box-r {
			width: calc(100% - 250rpx);
			margin-left: 20rpx;

			.infos-box-r-t {
				font-weight: bold;
				font-size: 28rpx;
				color: #0F0F0F;
			}

			.infos-box-r-i {
				font-weight: 500;
				font-size: 24rpx;
				color: #999999;
				margin-top: 10rpx;
			}
		}
	}

	.tabs {
		width: 100%;
		height: auto;
		position: relative;
		z-index: 3;

		.tabs-box {
			width: 686rpx;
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
			width: calc(100% - 40rpx);
			height: 100%;
			padding: 30rpx 20rpx;
			position: relative;

			canvas {
				width: 100%;
				height: 100%;
				background-color: #F7FFE7;
			}
		}
	}

	.ranking {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.ranking-box {
			width: calc(686rpx - 40rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 24rpx 20rpx;
		}

		.ranking-box-title {
			height: 80rpx;
			background: #F2F2F2;
			border-radius: 24rpx;
			padding: 0 30rpx;

			.ranking-box-title-i {
				font-weight: 500;
				font-size: 26rpx;
				color: #999999;
			}
		}

		.ranking-box-list {
			padding: 0 30rpx;

			.ranking-box-list-i {
				margin-top: 40rpx;

				.ranking-box-list-i-l {
					.ranking-box-list-i-l-txt1 {
						width: 58rpx;
						font-weight: 800;
						font-size: 30rpx;
						color: #1F1F1F;
						text-align: center;
					}

					image {
						width: 55rpx;
						height: 55rpx;
						border-radius: 50%;
						margin-left: 40rpx;
						margin-right: 20rpx;
					}

					.ranking-box-list-i-l-txt2 {
						font-weight: 500;
						font-size: 26rpx;
						color: #000000;
					}
				}

				.ranking-box-list-i-r {
					font-weight: 800;
					font-size: 30rpx;
					color: #1F1F1F;
				}
			}
		}
	}
</style>