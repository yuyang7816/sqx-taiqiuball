<template>
	<view style="padding-bottom: 140rpx;">
		<!-- #ifdef H5 -->
		<!-- <up-sticky> -->
		<up-sticky customNavHeight="0" :safeAreaInsetTop="false">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky>
			<!-- #endif -->

				<view style="background-color: #ffffff;padding-top: 20rpx;"
					class="showPeople flex align-center justify-center">
					<view class="showPeople-search">
						<up-search shape="square" placeholder="请输入手机号/姓名进行搜索" v-model="keyword" :showAction="false"
							@search="search" @clear="search"></up-search>
					</view>
				</view>
				<view class="showPeople-filter">
					<filterBox :activityId="activityId" @clickFilter="clickFilter" />
				</view>
			</up-sticky>
			<up-checkbox-group shape="circle" activeColor="#3BAF4F" v-model="checkbox" placement="row"
				@change="checkboxChange">
				<view class="showPeople flex align-center justify-center">
					<view class="showPeople-list">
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
							<view class="flex align-center">
								<image @click="callPhone(item.applyPhone)" class="lists-box-i-r"
									src="/shop/static/image/phone.png" mode=""></image>
								<up-checkbox :labelSize="14" :name="item.activityApplyId">
								</up-checkbox>
							</view>

						</view>

					</view>
				</view>
			</up-checkbox-group>


			<empty v-if="list.length == 0" paddIngTop="100rpx" />
			<view class="bottomBtn flex align-center justify-center">
				<view class="bottomBtn-box flex align-center justify-between">
					<up-checkbox-group shape="circle" activeColor="#3BAF4F" v-model="checkboxAll" placement="row"
						@change="checkboxChangeAll">
						<up-checkbox :labelSize="14" label="全选" :name="true">
						</up-checkbox>
					</up-checkbox-group>
					<view @click="moreAddSubmit()" class="bottomBtn-box-btn flex align-center justify-center">
						确认添加
					</view>
				</view>
			</view>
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
	const checkboxAll = reactive([]); //是否全选
	const checkbox = reactive([]); //是否选择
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
	onPullDownRefresh(() => {
		page.value = 1
		selectActivityApplyList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			checkboxAll.splice(0, checkboxAll.length)
			selectActivityApplyList();
		}
	});
	const moreAddSubmit = () => {
		if (checkbox.length == 0) {
			uni.showToast({
				title: '请选择参赛者',
				icon: 'none'
			})
			return
		}
		if (checkbox.length == 1) {
			uni.showToast({
				title: '至少选择两个参赛者',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认批量添加PK吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityApplyIds: checkbox.join(',')
					}
					uni.showLoading({
						title: '添加中...'
					})
					proxy.$http.postT('/app/activityPk/insertActivityPkList', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '添加成功'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 1000)
						} else {
							uni.hideLoading();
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
	const checkboxChange = (e) => {
		checkbox.splice(0, checkbox.length, ...e)
		if (checkbox.length == list.length) {
			checkboxAll.splice(0, checkboxAll.length, true)
		} else {
			checkboxAll.splice(0, checkboxAll.length)
		}
	};
	const checkboxChangeAll = (e) => {
		checkboxAll.splice(0, checkboxAll.length, ...e)
		if (checkboxAll.length > 0) { //全选
			let arr = []
			list.map(item => {
				arr.push(item.activityApplyId)
			})
			checkbox.splice(0, checkbox.length, ...arr)
		} else { //取消全选
			checkbox.splice(0, checkbox.length)
		}
	};
</script>

<style lang="scss" scoped>
	.showPeople {
		width: 100%;
		height: auto;

		.showPeople-search {
			width: 686rpx;
		}

		.showPeople-list {
			width: 686rpx;

			.showPeople-lists {
				width: 100%;
				height: 500rpx;
			}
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
				margin-right: 40rpx;
			}
		}
	}

	.showPeople-filter {
		width: 100%;
		background-color: #ffffff;
	}

	.bottomBtn {
		width: 100%;
		height: auto;
		background-color: #ffffff;
		position: fixed;
		left: 0;
		bottom: 0;
		z-index: 100;

		.bottomBtn-box {
			width: 686rpx;
			height: 100%;
			padding: 20rpx 0;
		}

		.bottomBtn-box-btn {
			width: 548rpx;
			height: 80rpx;
			background: #3BAF4F;
			border-radius: 24rpx;
			font-weight: bold;
			font-size: 28rpx;
			color: #FFFFFF;
		}
	}
</style>