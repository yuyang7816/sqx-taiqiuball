<template>
	<view style="padding-bottom: 160rpx;">
		<view class="list flex align-center justify-center">
			<view class="list-box">
				<view class="list-box-i flex align-center justify-between" v-for="(item,index) in userList"
					:key="index">
					<view class="list-box-i-l flex align-center">
						<image :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"></image>
						<text>{{item.userName}}</text>
					</view>
					<view @click="deleteUsers(item)" class="list-box-i-r flex align-center justify-center">
						删除
					</view>

				</view>
			</view>
		</view>

		<empty v-if="userList.length == 0" contont="暂无裁判" />
		<view class="bottomBtn flex align-center justify-center">
			<view @click="showUser = true" class="bottomBtn-box flex align-center justify-center">
				添加裁判
			</view>
		</view>
		<!-- 添加用户 -->
		<up-popup z-index="100" :show="showUser" round="24" closeable @close="closeUser">
			<view class="showUser">
				<view class="showUser-title">
					添加裁判
				</view>
				<view class="showUser-inp flex align-center">
					<up-input @confirm="searchUser()" placeholder="请输入手机号" border="surround" v-model="phone"></up-input>
					<view @click="searchUser()" class="showUser-inp-btn flex align-center justify-center">
						搜索
					</view>
				</view>
				<view v-if="byUserId" class="showUser-user flex align-center">
					<image :src="byAvatar?byAvatar:'/static/logo.png'" mode="aspectFill"></image>
					<text>{{byUserName}}</text>
				</view>
				<view @click="addBtn()" class="showUser-btn flex align-center justify-center">
					确认添加
				</view>
			</view>
		</up-popup>
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import {
		onLoad,
		onPullDownRefresh
	} from '@dcloudio/uni-app';
	import {
		ref,
		getCurrentInstance,
		reactive
	} from 'vue';

	const {
		proxy
	} = getCurrentInstance()
	const activityId = ref('');
	const userList = reactive([]);
	const showUser = ref(false);
	const phone = ref(''); //手机号
	const byUserId = ref(''); //用户id
	const byUserName = ref('');
	const byAvatar = ref('');
	onLoad(option => {
		if (option.activityId) {
			activityId.value = option.activityId
			uni.showLoading({
				title: '加载中...'
			})
			selectActivityDetails()
		}
	});
	onPullDownRefresh(() => {
		selectActivityDetails();
	});
	//删除裁判
	const deleteUsers = (info) => {
		let ids = []
		userList.map(item => {
			ids.push(item.userId)
		})
		let indexs = ids.findIndex(item => item == info.userId)
		ids.splice(indexs, 1)
		uni.showModal({
			title: '提示',
			content: '确认删除该裁判吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityId: activityId.value,
						refereesUserIds: ids.join(',')
					}
					uni.showLoading({
						title: '删除中...'
					})
					proxy.$http.postJson('/app/activity/updateActivity', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading();
							uni.showToast({
								title: '已删除',
							})
							selectActivityDetails();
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
	const searchUser = () => {
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号搜索',
				icon: 'none'
			})
			return
		}
		if (phone.value.length != 11) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			})
			return
		}
		let data = {
			phone: phone.value
		}
		uni.showLoading({
			title: '搜索中...'
		})
		proxy.$http.getT('/app/user/selectUserByPhone', data).then(res => {
			if (res.code == 0) {
				uni.hideLoading();
				if (res.data && res.data.userId) {
					byUserId.value = res.data.userId
					if (res.data.avatar) {
						byAvatar.value = res.data.avatar
					}
					if (res.data.userName) {
						byUserName.value = res.data.userName
					} else {
						byUserName.value = res.data.phone
					}

				} else {
					byUserId.value = ''
					byAvatar.value = ''
					byUserName.value = ''
					uni.showToast({
						title: '暂无该用户',
						icon: 'none'
					})
				}
			} else {
				uni.hideLoading()
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const addBtn = () => {
		if (!byUserId.value) {
			uni.showToast({
				title: '请搜索用户',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认添加为裁判吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let ids = []
					userList.map(item => {
						ids.push(item.userId)
					})
					ids.push(byUserId.value)
					let data = {
						activityId: activityId.value,
						refereesUserIds: ids.join(',')
					}
					uni.showLoading({
						title: '添加中...'
					})
					proxy.$http.postJson('/app/activity/updateActivity', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading();
							uni.showToast({
								title: '已添加',
							})
							closeUser();
							selectActivityDetails();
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
	const closeUser = () => {
		showUser.value = false
		byAvatar.value = ''
		byUserId.value = ''
		byUserName.value = ''
	};
	const selectActivityDetails = () => {
		let data = {
			activityId: activityId.value
		}
		proxy.$http.getT('/app/activity/selectActivityDetails', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading()
			if (res.code == 0) {
				userList.splice(0, userList.length)
				if (res.data.data.refereesUserIdList && res.data.data.refereesUserIdList.length > 0) {
					userList.push(...res.data.data.refereesUserIdList)
				}
			}
		})
	};
</script>

<style lang="scss" scoped>
	.list {
		width: 100%;
		height: auto;

		.list-box {
			width: 686rpx;

		}

		.list-box-i {
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 16rpx;
			margin-top: 20rpx;
		}

		.list-box-i-l {
			image {
				width: 100rpx;
				height: 100rpx;
				border-radius: 50%;
				margin-right: 20rpx;
			}

			text {
				font-size: 28rpx;
				color: #333333;
			}
		}

		.list-box-i-r {
			width: 100rpx;
			font-size: 26rpx;
			height: 60rpx;
			border-radius: 16rpx;
			background-color: #3BAF4F;
			color: #ffffff;
		}
	}

	.bottomBtn {
		width: 100%;
		height: auto;
		background-color: #F7F8FA;
		padding: 20rpx 0;
		position: fixed;
		left: 0;
		bottom: 0;

		.bottomBtn-box {
			width: 686rpx;
			height: 80rpx;
			border-radius: 40rpx;
			background-color: #3BAF4F;
			color: #ffffff;
		}
	}

	.showUser {
		width: calc(100% - 64rpx);
		padding: 32rpx;

		.showUser-title {
			text-align: center;
			font-size: 32rpx;
			font-weight: bold;
		}

		.showUser-inp {
			margin-top: 40rpx;
		}

		.showUser-inp-btn {
			width: 100rpx;
			height: 70rpx;
			border-radius: 8rpx;
			background-color: #3BAF4F;
			color: #ffffff;
			font-size: 26rpx;
			margin-left: 20rpx;
		}

		.showUser-user {
			margin-top: 40rpx;

			image {
				width: 80rpx;
				height: 80rpx;
				border-radius: 50%;
				margin-right: 20rpx;
			}

			text {
				font-size: 28rpx;
				font-weight: bold;
				color: #333333;
			}
		}

		.showUser-btn {
			width: 100%;
			height: 88rpx;
			border-radius: 16rpx;
			background-color: #3BAF4F;
			color: #ffffff;
			font-weight: bold;
			margin-top: 40rpx;
		}
	}
</style>