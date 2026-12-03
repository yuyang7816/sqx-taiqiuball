<template>
	<view>
		<!-- #ifndef H5 -->
		<up-navbar :leftIcon="leftIcon" :titleStyle="titleStyle" :bgColor="bgColor" placeholder title="我的"
			:autoBack="false">
		</up-navbar>
		<!-- #endif -->

		<view class="bgColorTop">
			<view class="userInfo flex align-center justify-center">
				<view @click="goNav('/pages/my/userinfo')" class="userInfo-box flex align-center">
					<image :src="avatar ? avatar : '/static/logo.png'" mode="aspectFill"></image>
					<view class="userInfo-box-r">
						<view class="userInfo-box-r-t">
							{{ token ? userName : '登录' }}
						</view>
						<view v-if="token" class="userInfo-box-r-b">
							ID：{{ invitationCode ? invitationCode : '' }}
						</view>
					</view>
				</view>
			</view>
			<view class="myOrder flex align-center justify-center">
				<view class="myOrder-box">
					<view class="myOrder-box-title">我的报名</view>
					<view class="myOrder-box-list flex align-center justify-between">
						<view @click="goSwitchLogin(1)" class="myOrder-box-list-i">
							<image src="/static/image/my/dfk.png" mode="aspectFill"></image>
							<text>待付款</text>
						</view>
						<view @click="goSwitchLogin(2)" class="myOrder-box-list-i">
							<image src="/static/image/my/dcs.png" mode="aspectFill"></image>
							<text>待参赛</text>
						</view>
						<view @click="goSwitchLogin(3)" class="myOrder-box-list-i">
							<image src="/static/image/my/csz.png" mode="aspectFill"></image>
							<text>参赛中</text>
						</view>
						<view @click="goSwitchLogin(4)" class="myOrder-box-list-i">
							<image src="/static/image/my/yjs.png" mode="aspectFill"></image>
							<text>已结束</text>
						</view>
					</view>
				</view>
			</view>
		</view>

		<view class="tools flex align-center justify-center">
			<view class="tools-box">
				<view class="tools-box-i flex align-center justify-between" @click="goNav(item.url, item.name)"
					v-for="(item, index) in allTools" :key="index" v-show="shouldShow(item)">
					<view class="tools-box-i-l flex align-center">
						<image :src="item.img" mode=""></image>
						<text>{{ item.name }}</text>
					</view>
					<up-icon name="arrow-right" color="#1A1A1A" size="14"></up-icon>
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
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

	// 导航栏相关
	const leftIcon = ref('');
	const titleStyle = ref('color:#333333');
	const bgColor = ref('linear-gradient(to right,#F1FDDB,#FFF3EE)');

	// 用户信息
	const token = ref('');
	const userName = ref('');
	const userInfo = reactive({});
	const avatar = ref('');
	const invitationCode = ref('');
	const isShop = ref(''); // 是否是商家 1:是

	// 所有可能的工具项（静态定义）
	const allTools = ref([{
			name: '赛事管理',
			img: '/static/image/my/ssgl.png',
			url: '/shop/index/index'
		},
		{
			name: '赛事裁判',
			img: '/static/image/my/cp.png',
			url: '/package/userReferee/list'
		}, {
			name: '邀请好友',
			img: '/static/image/my/yqhy.png',
			url: '/pages/my/invitationUser'
		}, {
			name: '联系客服',
			img: '/static/image/my/lxkf.png',
			url: ''
		}, {
			name: '隐私协议',
			img: '/static/image/my/ysxy.png',
			url: '/my/setting/xieyi?type=176'
		}, {
			name: '用户协议',
			img: '/static/image/my/yhxy.png',
			url: '/my/setting/xieyi?type=177'
		}, {
			name: '关于我们',
			img: '/static/image/my/gywm.png',
			url: '/my/setting/xieyi?type=187'
		}, {
			name: '设置中心',
			img: '/static/image/my/setting.png',
			url: '/my/setting/index'
		}
	]);

	// 条件渲染逻辑
	const shouldShow = (item) => {
		if (item.name === '赛事管理') {
			return isShop.value === 1; // 仅商家可见
		}
		if (item.name === '赛事裁判') {
			return hasRefereeRole.value; // 仅裁判可见
		}
		return true; // 默认显示
	};

	// 裁判角色标识
	const hasRefereeRole = ref(false);

	// 页面加载
	onLoad(() => {
		if (!uni.getStorageSync('token')) {
			avatar.value = '';
			isShop.value = '';
			hasRefereeRole.value = false;
		}
	});

	// 页面显示
	onShow(() => {
		token.value = uni.getStorageSync('token');
		if (token.value) {
			getUserInfo();
			checkRefereeRole();
		} else {
			avatar.value = '';
			isShop.value = '';
			hasRefereeRole.value = false;
		}
	});

	// 下拉刷新
	onPullDownRefresh(() => {});

	// 上拉触底
	onReachBottom(() => {});

	// 获取用户信息
	const getUserInfo = () => {
		proxy.$http.getT('/app/user/selectUserById').then((res) => {
			if (res.code === 0) {
				Object.assign(userInfo, res.data);
				userName.value = res.data.userName;
				avatar.value = res.data.avatar;
				invitationCode.value = res.data.invitationCode;

				// 判断是否是商家
				isShop.value = res.data.isShop ? Number(res.data.isShop) : '';

				// 判断是否是裁判
				checkRefereeRole();
			}
		});
	};

	// 检查是否是裁判
	const checkRefereeRole = () => {
		const userId = uni.getStorageSync('userId');
		if (!userId) return;

		const data = {
			page: 1,
			limit: 1,
			refereesUserId: userId
		};

		proxy.$http.getT('/app/activity/selectActivityList', data).then((res) => {
			hasRefereeRole.value = res.code === 0 && res.data.list?.length > 0;
		});
	};

	// 跳转订单页面
	const goSwitchLogin = (status) => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			});
			return;
		}
		uni.setStorageSync('orderStatus', status);
		uni.switchTab({
			url: '/pages/order/index'
		});
	};

	// 跳转页面
	const goNav = (url, name) => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			});
			return;
		}
		if (name === '联系客服') {
			selectKeFu();
			return;
		}
		uni.navigateTo({
			url
		});
	};

	// 联系客服
	const selectKeFu = () => {
		const SelKeFu = uni.getStorageSync('SelKeFu');
		if (SelKeFu === '1') {
			uni.makePhoneCall({
				phoneNumber: uni.getStorageSync('kefuPhone')
			});
		} else if (SelKeFu === '2') {
			// #ifdef MP-WEIXIN
			wx.openCustomerServiceChat({
				extInfo: {
					url: uni.getStorageSync('SelKeFuLink')
				},
				corpId: uni.getStorageSync('kefuAppId'),
				success() {}
			});
			// #endif
			// #ifdef H5
			window.location.href = uni.getStorageSync('SelKeFuLink');
			// #endif
			// #ifdef APP
			const kefu = uni.getStorageSync('SelKeFuLink');
			plus.runtime.openURL(kefu, () => {});
			// #endif
		} else {
			uni.navigateTo({
				url: '/my/setting/customer'
			});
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
		background: linear-gradient(to right, #f1fddb 0%, #fff3ee 49%, #fff3ee 100%);
		z-index: 1;
	}

	.bgColorTop::after {
		content: '';
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(to bottom, transparent, #f7f8fa);
		z-index: 2;
	}

	.userInfo {
		width: 100%;
		height: auto;
		position: relative;
		z-index: 3;

		.userInfo-box {
			width: 686rpx;
			height: 100%;
			padding-top: 40rpx;

			image {
				width: 90rpx;
				height: 90rpx;
				border-radius: 50%;
				margin-right: 20rpx;
			}
		}

		.userInfo-box-r {
			.userInfo-box-r-t {
				font-weight: 800;
				font-size: 32rpx;
				color: #1d1d1d;
			}

			.userInfo-box-r-b {
				font-weight: 400;
				font-size: 24rpx;
				color: #1d1d1d;
			}
		}
	}

	.myOrder {
		width: 100%;
		height: auto;
		margin-top: 50rpx;
		position: relative;
		z-index: 3;

		.myOrder-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.myOrder-box-title {
			font-weight: 800;
			font-size: 28rpx;
			color: #161616;
		}

		.myOrder-box-list {
			.myOrder-box-list-i {
				margin-top: 30rpx;

				image {
					width: 50rpx;
					height: 50rpx;
				}

				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;

				text {
					margin-top: 10rpx;
					font-weight: 500;
					font-size: 24rpx;
					color: #161616;
				}
			}
		}
	}

	.tools {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.tools-box {
			width: 686rpx;
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding-bottom: 40rpx;
		}

		.tools-box-i {
			padding: 0 30rpx;
			margin-top: 40rpx;

			.tools-box-i-l {
				image {
					width: 44rpx;
					height: 44rpx;
					margin-right: 20rpx;
				}

				text {
					font-weight: 500;
					font-size: 26rpx;
					color: #1a1a1a;
				}
			}
		}
	}
</style>