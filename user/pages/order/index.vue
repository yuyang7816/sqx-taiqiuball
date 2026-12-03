<template>
	<view>
		<!-- #ifndef H5 -->
		<up-navbar :leftIcon="leftIcon" :titleStyle="titleStyle" :bgColor="bgColor" placeholder title="我的报名"
			:autoBack="false">
		</up-navbar>
		<!-- #endif -->

		<!-- #ifdef H5 -->
		<!-- <up-sticky> -->
		<up-sticky customNavHeight="0" :safeAreaInsetTop="false">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky customNavHeight="44px" :offsetTop="offsetTop">
			<!-- #endif -->
				<view class="bgColorTop">
					<view class="tabs flex align-center justify-center">
						<view class="tabs-box">
							<up-tabs :current="current" lineColor="#333333" :activeStyle="activeStyle" :list="tabList"
								@click="clickTab"></up-tabs>
						</view>
					</view>
				</view>
			</up-sticky>
			<view class="lists flex align-center justify-center" v-for="(item,index) in list" :key="index">
				<view class="lists-box">
					<view class="lists-box-info flex">
						<image :src="item.activity && item.activity.coverImg?item.activity.coverImg:'/static/logo.png'"
							mode="aspectFill"></image>
						<view class="lists-box-info-r">
							<view class="lists-box-info-r-title">
								{{item.activity && item.activity.activityName?item.activity.activityName:''}}
							</view>
							<view class="lists-box-info-r-time">
								比赛时间：{{item.activity && item.activity.startTime?item.activity.startTime:''}}
							</view>
							<view style="color: #FF130A;"
								v-if="item.activity && item.activity.price && item.activity.price>0"
								class="lists-box-info-r-price">
								¥{{item.activity.price}}
							</view>
							<view v-else class="lists-box-info-r-price">
								免费
							</view>
						</view>
					</view>
					<view v-if="item.status === 3 && item.activityPk"
						class="lists-box-num flex align-center justify-between">
						<view class="lists-box-num-i">
							<view class="lists-box-num-i-t">
								<text>{{item.activityPk.roundNum}}</text>号
							</view>
							<view class="lists-box-num-i-b">
								参赛码
							</view>
						</view>
						<view class="lists-box-num-i">
							<view class="lists-box-num-i-t">
								<text>{{getWriteNum(item.activityPk.roundNum,item.roundNum)}}</text>人
							</view>
							<view class="lists-box-num-i-b">
								正在等待
							</view>
						</view>
						<view class="lists-box-num-i">
							<view class="lists-box-num-i-t">
								<text>{{getWriteMin(item.activityPk.roundNum,item.roundNum)}}分钟</text>
							</view>
							<view class="lists-box-num-i-b">
								预计时间
							</view>
						</view>
					</view>
					<view class="lists-box-bt flex align-center justify-between">
						<view style="color: #FF130A;" v-if="item.status === 1" class="lists-box-bt-l">
							待付款
						</view>
						<view v-if="item.status === 2" class="lists-box-bt-l">
							待参赛
						</view>
						<view v-if="item.status === 3" class="lists-box-bt-l">
							参赛中
						</view>
						<view v-if="item.status === 4" class="lists-box-bt-l">
							已结束
						</view>
						<view style="color: #999999;" v-if="item.status === 5" class="lists-box-bt-l">
							已取消
						</view>
						<view class="lists-box-bt-r flex align-center">
							<view @click="cancleActive(item)" v-if="item.status === 1 || item.status === 2"
								class="lists-box-bt-r-is">
								取消
							</view>
							<view @click="payOrder(item)" v-if="item.status === 1" class="lists-box-bt-r-i">
								支付
							</view>
							<view
								@click="goNav('/package/order/info?activityApplyId='+item.activityApplyId+'&activityId='+item.activityId)"
								class="lists-box-bt-r-i">
								查看详情
							</view>
						</view>
					</view>

				</view>
			</view>
			<empty v-if="list.length == 0" contont="暂无报名" />
			<!-- 支付弹窗 -->
			<up-popup round="24" :safeAreaInsetBottom="false" closeable :show="showPay" @close="closePay">
				<view class="showPay">
					<view class="payClassify flex align-center justify-center">
						<view class="payClassify-box">
							<view class="payClassify-box-title">
								支付方式
							</view>
							<up-radio-group v-model="payAway" placement="column">
								<view @click="payAway = item.value"
									class="payClassify-box-i flex align-center justify-between"
									v-for="(item,index) in classifyList" :key="index">
									<view class="payClassify-box-i-l flex align-center">
										<image :src="item.img" mode=""></image>
										<text>{{item.name}}</text>
									</view>
									<view class="payClassify-box-i-r">
										<up-radio activeColor="#FF130A" size="22" :name="item.value">
										</up-radio>
									</view>
								</view>
							</up-radio-group>
							<view @click="payOrders()" class="payClassify-box-btn flex align-center justify-center">
								确认支付
							</view>
						</view>
					</view>
				</view>
			</up-popup>
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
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
	const leftIcon = ref('');
	const titleStyle = ref('color:#333333');
	const bgColor = ref('linear-gradient(to right,#F1FDDB,#FFF3EE)');
	const tabList = reactive([{
			name: '全部',
			value: ''
		},
		{
			name: '待付款',
			value: 1
		},
		{
			name: '待参赛',
			value: 2
		},
		{
			name: '参赛中',
			value: 3
		},
		{
			name: '已结束',
			value: 4
		},
		{
			name: '已取消',
			value: 5
		}
	]);
	const current = ref(0);
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const list = reactive([]);
	const activeStyle = reactive({
		color: '#333333',
		fontSize: '28rpx',
		fontWeight: 'bold'

	});
	const inactiveStyle = reactive({
		color: '#666666',
		fontSize: '28rpx'
	})
	const showPay = ref(false); //是否显示支付弹窗
	const payAway = ref(1);
	const classifyList = reactive([{
			img: '/static/image/public/wxIcon.png',
			name: '微信支付',
			value: 1
		},
		{
			img: '/static/image/public/zfbIcon.png',
			name: '支付宝支付',
			value: 2
		}
	]);
	const activityApplyId = ref(''); //选择的报名订单id
	const competitionMin = ref(0);
	const offsetTop = ref(44);
	onShow(() => {
		let sysInfo = uni.getSystemInfoSync();
		offsetTop.value = uni.getSystemInfoSync().statusBarHeight - 1
		// #ifdef H5
		let ua = navigator.userAgent.toLowerCase();
		if (ua.indexOf('micromessenger') !== -1) { //微信公众号
			let payList = [{
				img: '/static/image/public/wxIcon.png',
				name: '微信支付',
				value: 1
			}]
			classifyList.splice(0, classifyList.length, ...payList)
		} else {
			let payList = [{
				img: '/static/image/public/zfbIcon.png',
				name: '支付宝支付',
				value: 2
			}]
			classifyList.splice(0, classifyList.length, ...payList)
			payAway.value = 2
		}
		// #endif
		// #ifdef MP-WEIXIN
		let payList = [{
			img: '/static/image/public/wxIcon.png',
			name: '微信支付',
			value: 1
		}]
		classifyList.splice(0, classifyList.length, ...payList)
		payAway.value = 1
		// #endif
		if (uni.getStorageSync('competitionMin')) {
			competitionMin.value = Number(uni.getStorageSync('competitionMin'))
		}
		if (uni.getStorageSync('token')) {
			page.value = 1
			uni.showLoading({
				title: '加载中'
			})
			if (uni.getStorageSync('orderStatus')) {
				const param = uni.getStorageSync('orderStatus');
				current.value = Number(param)
			}
			// 清除缓存（可选）
			selectActivityApplyList()
			uni.removeStorageSync('orderStatus');
		} else {
			list.splice(0, list.length)
		}
	});
	onPullDownRefresh(() => {
		if (uni.getStorageSync('token')) {
			page.value = 1
			selectActivityApplyList()
		} else {
			uni.stopPullDownRefresh()
		}
	});
	onReachBottom(() => {
		if (uni.getStorageSync('token')) {
			if (page.value < pages.value) {
				page.value += 1
				selectActivityApplyList()
			}
		}
	});
	//预计等待时间
	const getWriteMin = (roundNum1, roundNum2) => {
		return getWriteNum(roundNum1, roundNum2) * competitionMin.value
	};
	//获取等待人数
	const getWriteNum = (roundNum1, roundNum2) => {
		let num = 0
		if (Number(roundNum2) > 0) {
			num = Number(roundNum1) - Number(roundNum2)
		} else {
			num = roundNum1
		}
		return num
	};
	//关闭支付弹窗
	const closePay = () => {
		showPay.value = false
		activityApplyId.value = ''
	};
	//免费报名
	const payOrdersMoney = () => {
		uni.showModal({
			title: '提示',
			content: '确认报名吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityApplyId: activityApplyId.value
					}
					uni.showLoading({
						title: '报名中...'
					})
					proxy.$http.postT('/app/activityApply/payActivityApply', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已报名'
							})
							page.value = 1
							selectActivityApplyList();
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
	//付费报名
	const payOrders = () => {

		let data = {
			activityApplyId: activityApplyId.value,
		}
		if (payAway.value === 1) { //微信
			//公众号支付
			// #ifdef H5
			let ua = navigator.userAgent.toLowerCase();
			if (ua.indexOf('micromessenger') !== -1) {
				data.classify = 2
				proxy.$http.postT('/app/wxPay/payActivityApply', data).then(res => {
					if (res.code == 0) {
						callPay(res.data);
					} else {
						uni.hideLoading()
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			}
			// #endif
			// 小程序
			// #ifdef MP-WEIXIN
			data.classify = 3
			proxy.$http.postT('/app/wxPay/payActivityApply', data).then(res => {
				if (res.code == 0) {
					uni.requestPayment({
						provider: 'wxpay',
						timeStamp: res.data.timestamp,
						nonceStr: res.data.noncestr,
						package: res.data.package,
						signType: res.data.signType,
						paySign: res.data.sign,
						success: function(red) {
							uni.hideLoading()
							uni.showToast({
								title: '已报名'
							})
							page.value = 1
							showPay.value = false
							selectActivityApplyList();
						},
						fail: function(err) {
							uni.hideLoading();
							that.$queue.showToast(
								'支付失败');
						}
					});
				} else {
					uni.hideLoading()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
			// #endif
			// app支付
			// #ifdef APP
			data.classify = 1
			proxy.$http.postT('/app/wxPay/payActivityApply', data).then(res => {
				if (res.code == 0) {
					setPayment('wxpay', JSON.stringify(res.data));
				} else {
					uni.hideLoading()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
			// #endif

		} else { //支付宝
			// #ifdef H5
			data.classify = 5
			proxy.$http.postT('/app/aliPay/payActivityApply', data).then(res => {
				if (res.code == 0) {
					uni.hideLoading()
					const div = document.createElement('div')
					div.innerHTML = res.data //此处form就是后台返回接收到的数据
					document.body.appendChild(div)
					document.forms[0].submit()
				} else {
					uni.hideLoading()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
			// #endif

			// #ifdef APP
			data.classify = 4
			proxy.$http.postT('/app/aliPay/payActivityApply', data).then(res => {
				if (res.code == 0) {
					setPayment('alipay', res.data)
				} else {
					uni.hideLoading()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
			// #endif
		}

	};
	//公众号支付
	const callPay = (response) => {
		if (typeof WeixinJSBridge === "undefined") {
			if (document.addEventListener) {
				document.addEventListener('WeixinJSBridgeReady', onBridgeReady(response), false);
			} else if (document.attachEvent) {
				document.attachEvent('WeixinJSBridgeReady', onBridgeReady(response));
				document.attachEvent('onWeixinJSBridgeReady', onBridgeReady(response));
			}
		} else {
			onBridgeReady(response);
		}
	};
	const onBridgeReady = (response) => {
		if (!response.package) {
			return;
		}
		WeixinJSBridge.invoke(
			'getBrandWCPayRequest', {
				"appId": response.appid, //公众号名称，由商户传入
				"timeStamp": response.timestamp, //时间戳，自1970年以来的秒数
				"nonceStr": response.noncestr, //随机串
				"package": response.package,
				"signType": response.signType, //微信签名方式：
				"paySign": response.sign //微信签名
			},
			function(res) {
				if (res.err_msg === "get_brand_wcpay_request:ok") {
					// 使用以上方式判断前端返回,微信团队郑重提示：
					//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
					uni.hideLoading()
					uni.showToast({
						title: '已报名'
					})
					page.value = 1
					showPay.value = false
					selectActivityApplyList();
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};
	const setPayment = (name, order) => {
		uni.requestPayment({
			provider: name,
			orderInfo: order, //微信、支付宝订单数据
			success: function(res) {
				uni.hideLoading()
				uni.showToast({
					title: '已报名'
				})
				page.value = 1
				showPay.value = false
				selectActivityApplyList();
			},
			fail: function(err) {
				uni.hideLoading();
				uni.showToast({
					title: '支付失败',
					icon: 'none'
				})
				console.log(err, 12)
			}
		});
	};

	//
	const payOrder = (item) => {
		activityApplyId.value = item.activityApplyId
		if (item.activity.price > 0) { //付费
			showPay.value = true
		} else { //免费
			payOrdersMoney();
		}
	};
	const cancleActive = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认取消报名吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityApplyId: item.activityApplyId
					}
					uni.showLoading({
						title: '取消中...'
					})
					proxy.$http.postT('/app/activityApply/cancelActivityApply', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已取消'
							})
							page.value = 1
							selectActivityApplyList()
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
	//获取列表
	const selectActivityApplyList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			status: tabList[current.value].value,
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.getT('/app/activityApply/selectActivityApplyList', data).then(res => {
			uni.hideLoading()
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				page.value = res.data.totalPage
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.list)
				} else {
					list.push(...res.data.list)
				}
			}
		})
	};
	const clickTab = (e) => {
		if (!uni.getStorageSync('token')) {
			return
		}
		current.value = e.index
		page.value = 1
		list.splice(0, list.length)
		uni.showLoading({
			title: '加载中'
		})
		selectActivityApplyList();
	};
	const goNav = (url) => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.navigateTo({
			url: url
		})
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
		/* 确保在垂直渐变之上 */
	}

	.bgColorTop::after {
		content: "";
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(to bottom, transparent, #F7F8FA);
		/* 垂直渐变，结束颜色为透明 */
		z-index: 2;
		/* 确保在水平渐变之上 */
	}

	.tabs {
		position: relative;
		z-index: 3;
		width: 100%;
		height: auto;
		padding: 20rpx 0;

		.tabs-box {
			width: 686rpx;
			height: 100%;
		}
	}

	.lists {
		width: 100%;
		height: auto;
		margin-bottom: 20rpx;

		.lists-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.lists-box-info {
			image {
				width: 230rpx;
				height: 160rpx;
				border-radius: 16rpx;
				margin-right: 20rpx;
			}

			.lists-box-info-r {
				width: calc(100% - 250rpx);

				.lists-box-info-r-title {
					font-weight: bold;
					font-size: 28rpx;
					color: #0F0F0F;
				}

				.lists-box-info-r-time {
					font-weight: 500;
					font-size: 24rpx;
					color: #999999;
					margin-top: 10rpx;
				}

				.lists-box-info-r-price {
					font-weight: bold;
					font-size: 32rpx;
					color: #FF6600;
					margin-top: 10rpx;
				}
			}
		}

		.lists-box-num {
			height: 130rpx;
			margin-top: 30rpx;
			background-color: #F2FCF4;
			border-radius: 24rpx;
			padding: 30rpx;

			.lists-box-num-i {
				.lists-box-num-i-t {
					color: #3BAF4F;
					font-size: 24rpx;

					text {
						font-size: 34rpx;
						font-weight: bold;
					}
				}

				.lists-box-num-i-b {
					color: #999999;
					font-size: 24rpx;
				}
			}
		}

		.lists-box-bt {
			margin-top: 20rpx;

			.lists-box-bt-l {
				color: #3BAF4F;
				font-size: 30rpx;
				font-weight: bold;
			}

			.lists-box-bt-r {

				.lists-box-bt-r-i {
					width: 136rpx;
					height: 52rpx;
					background: #3BAF4F;
					border-radius: 26rpx;
					font-weight: 500;
					font-size: 24rpx;
					color: #FFFFFF;
					margin-left: 20rpx;
					display: flex;
					align-items: center;
					justify-content: center;
				}

				.lists-box-bt-r-is {
					width: 136rpx;
					height: 52rpx;
					background: #CCCCCC;
					border-radius: 26rpx;
					font-weight: 500;
					font-size: 24rpx;
					color: #FFFFFF;
					margin-left: 20rpx;
					display: flex;
					align-items: center;
					justify-content: center;
				}
			}
		}
	}

	.payClassify {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.payClassify-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.payClassify-box-title {
			font-weight: 800;
			font-size: 30rpx;
			color: #333333;
		}

		.payClassify-box-i {
			margin-top: 20rpx;

			.payClassify-box-i-l {
				image {
					width: 58rpx;
					height: 58rpx;
					border-radius: 50%;
					margin-right: 16rpx;
				}

				text {
					font-weight: bold;
					font-size: 30rpx;
					color: #333333;
				}
			}
		}

		.payClassify-box-btn {
			width: 100%;
			height: 80rpx;
			background-color: #3BAF4F;
			border-radius: 40rpx;
			color: #ffffff;
			font-size: 32rpx;
			font-weight: bold;
			margin-top: 40rpx;
		}
	}
</style>