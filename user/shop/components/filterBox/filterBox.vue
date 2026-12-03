<template>
	<view>
		<view class="filter flex align-center justify-center">
			<view class="filter-box flex align-center justify-between flex-wrap">
				<view @click="selectTab(index)" :class="current===index?'actives':''"
					class="filter-box-i flex align-center" v-for="(item,index) in tabList" :key="index">
					<!-- <view class="" v-if="index === 0 || index === 1 || index === 3">
						{{item.name}}
					</view> -->
					{{item.name}}
					<!-- <view v-if="index === 2 && item.list.length>0">
						{{item.list[currents].value}}{{item.name}}
					</view> -->
					<view v-if="item.value == 3" class="filter-box-i-icon">
						<up-icon v-if="tabList[2].isShow==false" name="arrow-down-fill"
							:color="current===index?'#3BAF4F':'#999999'" size="12"></up-icon>
						<up-icon v-else name="arrow-up-fill" :color="current===index?'#3BAF4F':'#999999'"
							size="12"></up-icon>
					</view>
					<view v-if="item.value == 4" class="filter-box-i-icon">
						<up-icon v-if="tabList[3].isShow==false" name="arrow-down-fill"
							:color="current===index?'#3BAF4F':'#999999'" size="12"></up-icon>
						<up-icon v-else name="arrow-up-fill" :color="current===index?'#3BAF4F':'#999999'"
							size="12"></up-icon>
					</view>
				</view>
			</view>
			<view class="filter-box-contont" v-if="(current == 2 || current == 3) && tabList[current].isShow">
				<view class="filter-box-contont-item" v-if="current == 2">
					<view @click="selectTbaChild(index)" :class="currents == index?'actives':''"
						class="filter-box-contont-item-i" v-for="(item,index) in tabList[current].list">
						{{item.label}}
					</view>
				</view>
				<scroll-view v-if="current == 3" scroll-y="true" style="width: 100%;height: 500rpx;">
					<view class="filter-box-contont-list flex align-center justify-between flex-wrap">
						<view @click="selectTbaChilds(index)" :class="currentss == index?'activess':''"
							class="filter-box-contont-list-i" v-for="(item,index) in tabList[current].list">
							{{item.label}}
						</view>
						<view class="filter-box-contont-list-i" style="height: 0;border: none;"></view>
						<view class="filter-box-contont-list-i" style="height: 0;border: none;"></view>
						<view class="filter-box-contont-list-i" style="height: 0;border: none;"></view>
					</view>
				</scroll-view>

			</view>
			<view class="filter-box-mask" v-if="(current == 2 || current == 3) && tabList[current].isShow"></view>
		</view>
	</view>
</template>

<script setup>
	import {
		defineProps,
		defineEmits,
		getCurrentInstance,
		onMounted,
		ref,
		reactive,
	} from 'vue'
	const {
		activityId,
	} = defineProps({
		activityId: {
			type: String,
			default: ''
		}
	});
	const {
		proxy
	} = getCurrentInstance();
	const current = ref(0);
	const currents = ref(-1);
	const currentss = ref(-1);
	const tabList = reactive([{
			name: '全部',
			value: 1
		},
		{
			name: '未参赛者',
			value: 2
		},
		{
			name: '报名参赛者',
			value: 3,
			isShow: false,
			list: [],
		},
		{
			name: '晋级赛者',
			value: 4,
			isShow: false,
			list: [],
		}
	])
	const emit = defineEmits(['clickFilter']);
	onMounted(() => {
		console.log(activityId)
		if (activityId) {
			selectNewActivityApply()
			selectNewActivityApplyZ();
		}
	})
	const selectTbaChilds = (index) => {
		currentss.value = index
		tabList[current.value].isShow = false
		emit('clickFilter', {
			current: current.value,
			value: tabList[current.value].list[currentss.value].value
		});
	};
	//组
	const selectNewActivityApplyZ = () => {
		let data = {
			activityId: activityId
		}
		proxy.$http.get('/app/activityPk/selectNewActivityApply', data).then(res => {
			if (res.code == 0) {
				let arr = []
				for (let i = 0; i < res.data.roundNum; i++) {
					let obj = {
						label: '第' + (i + 1) + '组',
						value: i + 1
					}
					arr.push(obj)
				}
				tabList[3].list = arr
			}
		})

	};
	const selectTbaChild = (index) => {
		currents.value = index
		tabList[current.value].isShow = false
		emit('clickFilter', {
			current: current.value,
			value: tabList[current.value].list[currents.value].value
		});
	};
	const selectTab = (index) => {
		current.value = index
		if (index === 2 || index === 3) {
			if (index === 2) {
				tabList[3].isShow = false
				// emit('clickFilter', {
				// 	current: current.value,
				// 	value: tabList[current.value].list[currents.value].value
				// });
				currentss.value = -1
			} else {
				tabList[2].isShow = false
				// emit('clickFilter', {
				// 	current: current.value,
				// 	value: tabList[current.value].list[currentss.value].value
				// });
				currents.value = -1
			}
			tabList[current.value].isShow = !tabList[current.value].isShow

		} else {
			currentss.value = -1
			currents.value = -1
			tabList[2].isShow = false
			tabList[3].isShow = false
			emit('clickFilter', {
				current: current.value,
				value: ''
			});
		}
	};
	//查询最新的报名批次
	const selectNewActivityApply = () => {
		let data = {
			activityId: activityId
		}
		proxy.$http.get('/app/activityApply/selectNewActivityApply', data).then(res => {
			if (res.code == 0) {
				if (res.data && res.data.registerBatch) {
					let arr = []
					for (let i = 0; i < res.data.registerBatch; i++) {
						let obj = {
							label: (i + 1) + '报参赛者',
							value: i + 1
						}
						arr.push(obj)
					}
					tabList[2].list = arr
				} else {
					let arr = [{
						label: '1报参赛者',
						value: 1
					}]
					tabList[2].list = arr
				}
				// options1.splice(0, options1.length, ...arr)
			}
		})

	};
</script>

<style lang="scss" scoped>
	.filter {
		width: 100%;
		height: auto;
		// background-color: #ffffff;
		position: relative;

		.filter-box {
			width: 686rpx;
			height: 100%;
			padding: 20rpx 0;

		}

		.filter-box-i {
			font-size: 26rpx;
			color: #999999;
		}

		.filter-box-i-icon {
			margin-left: 6rpx;
		}

		.filter-box-mask {
			width: 100%;
			height: 100vh;
			position: absolute;
			top: 80rpx;
			left: 0;
			background: rgba(0, 0, 0, 0.5);
			z-index: 10;
		}

		.filter-box-contont {
			position: absolute;
			top: 80rpx;
			left: 0;
			width: 100%;
			min-height: 500rpx;
			background-color: #ffffff;
			z-index: 100;
		}

		.filter-box-contont-item {
			padding: 32rpx;

			.filter-box-contont-item-i {
				margin-bottom: 20rpx;
				font-size: 26rpx;
				color: #999999;
			}
		}

		.filter-box-contont-list {
			width: calc(100% - 64rpx);
			padding: 30rpx;

			.filter-box-contont-list-i {
				width: 150rpx;
				height: 50rpx;
				border: 1px solid #BABDBB;
				font-weight: 400;
				font-size: 25rpx;
				color: #BABDBB;
				display: flex;
				align-items: center;
				justify-content: center;
				background-color: #ffffff;
				margin-bottom: 20rpx;
			}
		}
	}

	.activess {
		color: #3BAF4F !important;
		border-color: #3BAF4F !important;
		background-color: #D4F5E3 !important;
	}

	.actives {
		color: #3BAF4F !important;
	}
</style>