<!-- bracket.vue -->
<template>
	<view class="bracket">
		<scroll-view class="scroll-view_H" scroll-x="true">
			<view class="bracketCon">
				<!-- 胜利 -->
				<view class="center flex justify-center" v-for="(item,index) in matchesData.finalBracket" :key="index">
					<view class="center-i flex align-center" v-for="(ite,ind) in item" :key="ind">
						<view class="center-is">
							{{ getUserName(ite, 'top') }}
							<!--  {{ite.applyName}} -->
						</view>
					</view>
				</view>
				<!-- 胜利 -->
				<view class="center flex justify-center" v-for="(item,index) in matchesData.winnersBracket"
					:key="index">
					<view class="center-i flex align-center" v-for="(ite,ind) in item" :key="ind">
						<view class="center-is">
							{{ite.applyName}}
						</view>
						<text>vs</text>
						<view class="center-is">
							{{ite.applyName2}}
						</view>
					</view>
				</view>
				<view class="center flex justify-center" v-for="(item,index) in matchesData.losersBracket" :key="index">
					<view class="center-i flex align-center" v-for="(ite,ind) in item" :key="ind">
						<view class="center-is">
							{{ite.applyName}}
						</view>
						<text>vs</text>
						<view class="center-is">
							{{ite.applyName2}}
						</view>
					</view>
				</view>
				<view class="center flex justify-center" v-for="(item,index) in matchesData.finalBracket" :key="index">
					<view class="center-i flex align-center" v-for="(ite,ind) in item" :key="ind">
						<view class="center-is">
							{{ getUserName(ite, 'bottom') }}
						</view>
					</view>
				</view>

			</view>
		</scroll-view>
	</view>
</template>

<script setup>
	import {
		ref,
		onMounted,
	} from 'vue';
	const {
		matchesData,
	} = defineProps({
		matchesData: {
			type: Object,
			required: true
		}
	});
	const getUserName = (ite, position) => {
		// 获取决赛数据
		const finalMatch = matchesData.finalBracket?.[0]?.[0]; // 假设决赛数据只有一条
		if (!finalMatch) return '';
		// 获取败者数据的最后一条
		const lastLosersRound = matchesData.winnersBracket[0];
		if (!lastLosersRound || !Array.isArray(lastLosersRound)) return '';
		// 提取决赛中的两个选手 ID
		const finalPlayer1Id = finalMatch.activityApply1Id;
		const finalPlayer2Id = finalMatch.activityApply2Id;

		// 查找败者数据中与决赛选手匹配的人
		let loserWinner = null;
		for (const match of lastLosersRound) {
			if (
				match.activityApply1Id === finalPlayer1Id ||
				match.activityApply1Id === finalPlayer2Id ||
				match.activityApply2Id === finalPlayer1Id ||
				match.activityApply2Id === finalPlayer2Id
			) {
				loserWinner = match;
				break;
			}
		}
		// 判断当前显示的是败者胜出者还是决赛另一人
		if (position === 'top') {
			// 最上面显示败者胜出者
			if (loserWinner) {
				if (loserWinner.activityApply1Id === finalPlayer1Id) {
					return finalMatch.applyName; // 决赛选手1是败者胜出者
				} else if (loserWinner.activityApply2Id === finalPlayer2Id) {
					return finalMatch.applyName2; // 决赛选手2是败者胜出者
				}
			}
		} else if (position === 'bottom') {
			// 最下面显示决赛另一人
			if (loserWinner) {
				if (loserWinner.activityApply1Id === finalPlayer1Id) {
					return finalMatch.applyName2; // 决赛选手2是另一人
				} else if (loserWinner.activityApply2Id === finalPlayer2Id) {
					return finalMatch.applyName; // 决赛选手1是另一人
				}
			}
		}

		return '';
	};
</script>

<style lang="scss" scoped>
	.bracket {
		width: 100%;
		background-color: #F7FFE7;
		min-height: 800rpx;
	}

	.bracketCon {
		// width: auto;
		display: inline-block;
		width: 100%;
	}

	.scroll-view_H {
		white-space: nowrap;
		width: 100%;
	}

	.center {
		margin-bottom: 20rpx;

		.center-i {
			// margin-right: 40rpx;
			margin: 0 20rpx;

			text {
				font-size: 32rpx;
				font-weight: bold;
				margin: 0 10rpx;
			}

			.center-is {
				width: 100rpx;
				min-height: 60rpx;
				padding: 10rpx;
				// padding: 0 10rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				white-space: normal;
				word-break: break-all;
				font-size: 26rpx;
				background: #FFFFFF;
				border-radius: 8rpx;
				border: 1px solid #1E1E1E;
			}
		}
	}
</style>