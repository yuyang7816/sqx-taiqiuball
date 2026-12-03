<template>
	<view>
		<view class="from flex align-center justify-center">
			<view class="from-box">
				<up-form :labelStyle="labelStyle" labelWidth="150" labelPosition="left" :model="from">
					<up-form-item label="PK组队名称" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.matchName" border="none"
							placeholder="请输入PK组队名称"></up-input>
					</up-form-item>
					<up-form-item @click="showPeopleComp(1)" label="蓝方" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.applyName" disabled disabledColor="#ffffff"
							placeholder="请选择蓝方参赛者" border="none"></up-input>
						<template #right>
							<up-icon name="arrow-right"></up-icon>
						</template>
					</up-form-item>
					<up-form-item @click="showPeopleComp(2)" label="红方" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.applyName2" disabled disabledColor="#ffffff"
							placeholder="请选择红方参赛者" border="none"></up-input>
						<template #right>
							<up-icon name="arrow-right"></up-icon>
						</template>
					</up-form-item>

					<up-form-item label="比赛局数" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.matchResult" type="number" border="none"
							placeholder="请输入比赛局数"></up-input>
					</up-form-item>
				</up-form>
			</view>
		</view>
		<view class="bottomBtn flex align-center justify-center">
			<view @click="addPk()" class="bottomBtn-box flex align-center justify-center">
				确认添加
			</view>
		</view>
		<up-popup :safeAreaInsetBottom="false" bgColor="#F5F5F5" :show="showPeople" @close="closePop" round="24">
			<view class="showPeople">
				<view class="showPeople-title">
					选择参赛者
				</view>
				<view class="showPeople-search">
					<up-search bgColor="#ffffff" shape="square" :showAction="false" placeholder="请输入手机号/姓名进行搜索"
						v-model="keyword" @clear="search()" @search="search()"></up-search>
				</view>
				<view class="showPeople-filter">
					<filterBox :activityId="activityId" @clickFilter="clickFilter" />
				</view>
				<view class="showPeople-list">
					<scroll-view scroll-y="true" @scrolltolower="scrolltolower" class="showPeople-lists">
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
								<view @click="selectPeople(item)"
									class="lists-box-i-btn flex align-center justify-center">
									选择
								</view>
							</view>

						</view>
						<empty v-if="list.length == 0" paddIngTop="100rpx" />
					</scroll-view>
				</view>
			</view>

		</up-popup>
	</view>
</template>

<script setup>
	import filterBox from '@/shop/components/filterBox/filterBox'
	import empty from '@/components/empty/empty'
	import {
		reactive,
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app'
	const {
		proxy
	} = getCurrentInstance();
	const from = reactive({
		matchName: '', //比赛名称
		applyName: '', //蓝方
		activityApply1Id: '', //蓝方id
		applyName2: '', //红方
		activityApply2Id: '', //红方id
		matchResult: '', //比赛局数
	})
	const labelStyle = reactive({
		color: '#0D0D0D',
		fontSize: '30rpx',
		fontWeight: 'bold'
	});
	const showPeople = ref(false);
	const keyword = ref('');
	const activityId = ref('');
	const values = ref(''); //筛选内容
	const current = ref(''); //筛选类型
	const list = reactive([]);
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const selectCur = ref(0); // 1:蓝方 2:红方
	onLoad(option => {
		if (option.activityId) {
			activityId.value = option.activityId
		}
	});
	//添加pk
	const addPk = () => {
		if (!from.matchName) {
			uni.showToast({
				title: '请输入pk组队名称',
				icon: 'none'
			})
			return
		}
		if (!from.activityApply1Id) {
			uni.showToast({
				title: '请选择蓝方',
				icon: 'none'
			})
			return
		}
		if (!from.activityApply2Id) {
			uni.showToast({
				title: '请选择红方',
				icon: 'none'
			})
			return
		}
		if (from.activityApply1Id === from.activityApply2Id) {
			uni.showToast({
				title: '蓝方与红方不能相同',
				icon: 'none'
			})
			return
		}
		if (!from.matchResult) {
			uni.showToast({
				title: '请输入比赛局数',
				icon: 'none'
			})
			return
		}
		if (Number(from.matchResult) <= 1) {
			uni.showToast({
				title: '比赛局数必须大于1',
				icon: 'none'
			})
			return
		}
		if (isOdd(Number(from.matchResult)) == false) {
			uni.showToast({
				title: '比赛局数必须为奇数',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认添加PK吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = JSON.parse(JSON.stringify(from))
					data.activityId = activityId.value
					uni.showLoading({
						title: '添加中...'
					})
					proxy.$http.postJson('/app/activityPk/insertActivityPk', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已添加'
							})
							uni.navigateBack()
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
	const isOdd = (num) => {
		return num % 2 !== 0;
	};
	const selectPeople = (item) => {
		console.log(item)
		if (selectCur.value === 1) {
			from.applyName = item.applyName
			from.activityApply1Id = item.activityApplyId
		} else {
			from.applyName2 = item.applyName
			from.activityApply2Id = item.activityApplyId
		}
		closePop();
	};
	const scrolltolower = () => {
		if (page.value < pages.value) {
			page.value += 1
			selectActivityApplyList();
		}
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
	const clickFilter = (item) => {
		values.value = item.value
		current.value = item.current
		page.value = 1
		list.splice(0, list.length)
		selectActivityApplyList();
	};
	const showPeopleComp = (select) => {
		selectCur.value = select
		page.value = 1
		list.splice(0, list.length)
		selectActivityApplyList();
		showPeople.value = true
	};
	//获取报名列表
	const closePop = () => {
		showPeople.value = false
		selectCur.value = 0
		values.value = '' //筛选内容
		current.value = '' //筛选类型
	};
	const search = () => {
		page.value = 1
		list.splice(0, list.length)
		selectActivityApplyList();
	};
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
</script>

<style lang="scss">
	.from {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.from-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 0 30rpx;
			border-radius: 24rpx;
			background-color: #ffffff;
		}
	}

	.avatar {
		width: 200rpx;
		height: 200rpx;
		background: #F2F2F2;
		margin-top: 10rpx;
		background: #F2F2F2;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-direction: column;
		border-radius: 24rpx;
		position: relative;

		image {
			width: 100%;
			height: 100%;
			border-radius: 24rpx;
		}

		text {
			font-weight: 500;
			font-size: 20rpx;
			color: #999999;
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
			height: 100rpx;
			background: #3BAF4F;
			border-radius: 24rpx;
			font-weight: 500;
			font-size: 28rpx;
			color: #FFFFFF;
		}
	}

	.showPeople {


		.showPeople-title {
			text-align: center;
			font-weight: bold;
			font-size: 32rpx;
			color: #000000;
			padding-top: 30rpx;
		}

		.showPeople-search {
			margin-top: 20rpx;
			padding: 0 30rpx;
		}

		.showPeople-list {
			margin-bottom: 20rpx;
			padding: 0 30rpx;

			.showPeople-lists {
				width: 100%;
				height: 800rpx;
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
			}

			.lists-box-i-btn {
				width: 100rpx;
				height: 50rpx;
				border-radius: 14rpx;
				background-color: #3BAF4F;
				color: #ffffff;
				margin-left: 20rpx;
				font-size: 24rpx;
			}
		}
	}
</style>