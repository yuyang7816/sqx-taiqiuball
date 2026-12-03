<template>
	<view class="activeItem">
		<view class="activeItem-img">
			<image :src="item.coverImg?item.coverImg:'/static/logo.png'" mode="aspectFill"></image>
			<view class="activeItem-img-status flex align-center justify-center">
				{{item.status === 1?'报名进行中':'已结束'}}
			</view>
		</view>
		<view class="activeItem-contont">
			<view class="activeItem-title">
				{{item.activityName?item.activityName:''}}
			</view>
			<view class="activeItem-txt">
				比赛时间：{{item.startTime?item.startTime:''}}
			</view>
			<view class="activeItem-txt">
				报名截至时间：{{item.applyEndTime?item.applyEndTime:''}}
			</view>
			<view class="activeItem-bottom flex align-center justify-between">
				<view class="activeItem-bottom-l flex align-center">
					<up-avatar-group v-if="item.activityApplieList.length>0" keyName="applyAvatar" :maxCount="3"
						:urls="item.activityApplieList" size="23" gap="0.4"></up-avatar-group>
					<text>{{item.activityApplyCount?item.activityApplyCount:0}}人报名</text>
				</view>
				<view v-if="item.status === 1" class="activeItem-bottom-r flex align-center justify-center">
					马上报名
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive
	} from 'vue';

	defineProps({
		item: {
			type: Object,
			default: () => ({})
		},
	});
</script>

<style lang="scss" scoped>
	.activeItem {
		width: 100%;
		background-color: #ffffff;
		border-radius: 24rpx;
		margin-bottom: 20rpx;

		.activeItem-img {
			position: relative;
			display: flex;

			image {
				width: 100%;
				height: 320rpx;
				border-radius: 24rpx 24rpx 0 0;
			}

			.activeItem-img-status {
				position: absolute;
				top: 0;
				left: 0;
				padding: 0 20rpx;
				height: 50rpx;
				background: linear-gradient(to right, #3BAF4F, transparent);
				border-radius: 21rpx 0rpx 0rpx 0rpx;
				font-weight: 500;
				font-size: 24rpx;
				color: #FFFFFF;
			}
		}

		.activeItem-contont {
			padding: 30rpx;
		}

		.activeItem-title {
			font-weight: bold;
			font-size: 32rpx;
			color: #0F0F0F;
		}

		.activeItem-txt {
			font-weight: 500;
			font-size: 24rpx;
			color: #999999;
			margin-top: 10rpx;
		}

		.activeItem-bottom {
			margin-top: 10rpx;

			.activeItem-bottom-l {

				background: linear-gradient(to right, #ffffff, #ECFFE8);
				border-radius: 23rpx;
				padding: 6rpx 0;
				padding-right: 20rpx;

				text {
					font-weight: 400;
					font-size: 24rpx;
					color: #3BAF4F;
					margin-left: 10rpx;
				}
			}

			.activeItem-bottom-r {
				width: 136rpx;
				height: 52rpx;
				background: #3BAF4F;
				border-radius: 26rpx;
				font-weight: 500;
				font-size: 24rpx;
				color: #FFFFFF;
			}
		}
	}
</style>