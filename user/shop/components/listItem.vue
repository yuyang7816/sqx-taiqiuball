<template>
	<view class="listItem flex align-center justify-center">
		<view class="listItem-box">
			<view class="listItem-box-t">
				<image :src="item.coverImg?item.coverImg:'/static/logo.png'" mode="aspectFill"></image>
				<view v-if="item.status === 1" class="listItem-box-t-tips flex align-center justify-center">
					比赛报名中
				</view>
				<view v-if="item.status === 2" class="listItem-box-t-tips flex align-center justify-center">
					比赛中
				</view>
				<view style="background: #999999;" v-if="item.status === 3"
					class="listItem-box-t-tips flex align-center justify-center">
					已结束
				</view>
				<view style="background: #999999;" v-if="item.status === 4"
					class="listItem-box-t-tips flex align-center justify-center">
					已取消
				</view>
			</view>
			<view class="listItem-box-info">
				<view class="listItem-box-info-title">
					{{item.activityName?item.activityName:''}}
				</view>
				<view class="listItem-box-info-txt">
					比赛时间：{{item.startTime?item.startTime:''}}
				</view>
				<view class="listItem-box-info-txt">
					报名截至时间：{{item.applyEndTime?item.applyEndTime:''}}
				</view>
			</view>
			<view class="listItem-box-btn flex align-center justify-end flex-wrap">
				<view @click="goNav('/package/referee/list?activityId='+item.activityId)" class="listItem-box-btn-i">
					裁判管理
				</view>
				<view v-if="item.status === 2" @click="goNav('/shop/competition/PK?activityId='+item.activityId)"
					class="listItem-box-btn-i">
					PK组队
				</view>
				<view @click="goNav('/shop/competition/registrationList?activityId='+item.activityId)"
					class="listItem-box-btn-i">
					查看报名人
				</view>
				<view @click="clickItem(item,3)" v-if="item.status === 2"
					class="listItem-box-btn-i listItem-box-btn-in">
					结束比赛
				</view>
				<view class="flex align-center">
					<view @click="clickItem(item,2)" v-if="item.stageType === 0" class="listItem-box-btn-i">
						开始海选赛
					</view>
					<view @click="clickItem(item,4)" v-if="item.stageType === 1" class="listItem-box-btn-i">
						开始正赛
					</view>
				</view>
				<view @click="clickItem(item,1)" v-if="item.status === 1"
					class="listItem-box-btn-i listItem-box-btn-in">
					取消比赛
				</view>
			</view>

		</view>

	</view>
</template>

<script setup>
	import {
		defineProps,
		defineEmits
	} from 'vue'
	const {
		item,
	} = defineProps({
		item: {
			type: Object,
			default: {}
		}
	});
	const emit = defineEmits(['clickItem']);
	/**
	 * status 1:取消比赛 2:开始海选赛 3:结束比赛 4:开始正赛
	 */
	const clickItem = (item, status) => {
		emit('clickItem', {
			item,
			status
		});
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
</script>

<style lang="scss" scoped>
	.listItem {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.listItem-box {
			width: 686rpx;
			height: 100%;
			border-radius: 24rpx;
			background-color: #ffffff;
		}

		.listItem-box-t {
			position: relative;

			image {
				width: 100%;
				height: 320rpx;
				border-radius: 24rpx 24rpx 0 0;
			}

			.listItem-box-t-tips {
				position: absolute;
				left: 0;
				top: 0;
				height: 41rpx;
				background: linear-gradient(to right, #3BAF4F, transparent);
				border-radius: 20rpx 0rpx 20rpx 0rpx;
				padding: 0 16rpx;
				font-weight: 500;
				font-size: 24rpx;
				color: #FFFFFF;
			}
		}

		.listItem-box-info {
			padding: 0 30rpx;

			.listItem-box-info-title {
				font-weight: bold;
				font-size: 32rpx;
				color: #0F0F0F;
				margin-top: 10rpx;
			}

			.listItem-box-info-txt {
				font-weight: 500;
				font-size: 24rpx;
				color: #999999;
				margin-top: 10rpx;
			}
		}

		.listItem-box-btn {

			margin-bottom: 30rpx;
			padding: 0 30rpx;

			.listItem-box-btn-i {
				margin-top: 20rpx;
				height: 60rpx;
				background: #3BAF4F;
				border-radius: 30rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				padding: 0 20rpx;
				font-weight: 500;
				font-size: 24rpx;
				color: #FFFFFF;
				margin-left: 14rpx;
			}

			.listItem-box-btn-in {
				background: #CCCCCC !important;
			}
		}

	}
</style>