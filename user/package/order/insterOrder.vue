<template>
	<view>
		<!-- #ifndef H5 -->
		<up-navbar @leftClick="leftClick" :titleStyle="titleStyle" :bgColor="bgColor" placeholder title="确认报名"
			:autoBack="false">
		</up-navbar>
		<!-- #endif -->
		<view class="bgColorTop">
			<view class="infos flex align-center justify-center">
				<view class="infos-box flex">
					<image :src="activInfo.coverImg?activInfo.coverImg:'/static/logo.png'" mode="aspectFill"></image>
					<view class="infos-box-r">
						<view class="infos-box-r-title">
							{{activInfo.activityName?activInfo.activityName:''}}
						</view>
						<view class="infos-box-r-txt">
							比赛时间：{{activInfo.startTime?activInfo.startTime:''}}
						</view>
						<view class="infos-box-r-txt">
							比赛项目：{{activInfo.competitionItem?activInfo.competitionItem:''}}
						</view>
					</view>
				</view>
			</view>
		</view>
		<view class="userInfo flex align-center justify-center">
			<view class="userInfo-box">
				<view class="userInfo-box-i flex align-center justify-between">
					<view class="userInfo-box-i-l">
						姓名
					</view>
					<view class="userInfo-box-i-r">
						<up-input inputAlign="right" placeholder="请输入姓名" border="none" v-model="applyName"></up-input>
					</view>
				</view>
				<view class="userInfo-box-i flex align-center justify-between">
					<view class="userInfo-box-i-l">
						联系手机号
					</view>
					<view class="userInfo-box-i-r">
						<up-input inputAlign="right" type="number" placeholder="请输入联系手机号" border="none"
							v-model="applyPhone"></up-input>
					</view>
				</view>
			</view>
		</view>
		<view class="price flex align-center justify-center">
			<view class="price-box flex align-center justify-between">
				<view class="price-box-l">
					参赛费用
				</view>

				<view v-if="activInfo.price && activInfo.price>0" class="price-box-r">
					￥{{activInfo.price?activInfo.price:0}}
				</view>
				<view v-else style="color: #FF6600;" class="price-box-r">
					免费
				</view>
			</view>
		</view>
		<view v-if="activInfo.price && activInfo.price>0" class="payClassify flex align-center justify-center">
			<view class="payClassify-box">
				<view class="payClassify-box-title">
					支付方式
				</view>
				<up-radio-group v-model="payAway" placement="column">
					<view @click="payAway = item.value" class="payClassify-box-i flex align-center justify-between"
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

			</view>
		</view>
		<view class="bottomBtn flex align-center justify-center">
			<view class="bottomBtn-box flex align-center justify-between">
				<view class="bottomBtn-box-l">
					应付款:
					<text v-if="activInfo.price && activInfo.price>0">¥{{activInfo.price}}</text>
					<text style="color: #FF6600;" v-else>免费</text>
				</view>
				<view @click="insterOrder()" class="bottomBtn-box-r flex align-center justify-center">
					确定并支付
				</view>
			</view>
		</view>


	</view>
</template>

<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app'
	import icon from '../../uni_modules/uview-plus/components/u-icon/icon';
	const {
		proxy
	} = getCurrentInstance();
	const titleStyle = ref('color:#333333');
	const bgColor = ref('linear-gradient(to right,#F1FDDB,#FFF3EE)');
	const applyName = ref('');
	const applyPhone = ref('');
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
	const activityId = ref('');
	const activInfo = reactive({});
	onLoad(option => {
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
		if (option.activityId) {
			activityId.value = option.activityId
			selectActivityDetails();
		}
	});
	//生成订单
	const insterOrder = () => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		if (!applyName.value) {
			uni.showToast({
				title: '请输入姓名',
				icon: 'none'
			})
			return
		}
		if (!applyPhone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		if (applyPhone.value.length != 11) {
			uni.showToast({
				title: '请输入正确手机号',
				icon: 'none'
			})
		}
		uni.showModal({
			title: '提示',
			content: '确认报名吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityId: activityId.value,
						userId: uni.getStorageSync('userId'),
						applyName: applyName.value,
						applyPhone: applyPhone.value
					}
					uni.showLoading({
						title: '加载中...'
					})
					proxy.$http.postJson('/app/activityApply/insertActivityApply', data).then(res => {
						if (res.code == 0) {
							if (Number(activInfo.price) == 0) { //免费
								payNoMoney(res.data.activityApplyId);
							} else { //付费
								payMoney(res.data.activityApplyId)
							}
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
	//花钱支付
	const payMoney = (activityApplyId) => {
		let data = {
			activityApplyId: activityApplyId,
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
							setTimeout(() => {
								uni.switchTab({
									url: '/pages/order/index'
								})
							}, 1000)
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
					setTimeout(() => {
						uni.switchTab({
							url: '/pages/order/index'
						})
					}, 1000)
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};
	//app支付
	const setPayment = (name, order) => {
		uni.requestPayment({
			provider: name,
			orderInfo: order, //微信、支付宝订单数据
			success: function(res) {
				uni.hideLoading()
				uni.showToast({
					title: '已报名'
				})
				setTimeout(() => {
					uni.switchTab({
						url: '/pages/order/index'
					})
				}, 1000)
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
	//0元 余额支付
	const payNoMoney = (activityApplyId) => {
		let data = {
			activityApplyId: activityApplyId
		}
		proxy.$http.postT('/app/activityApply/payActivityApply', data).then(res => {
			if (res.code == 0) {
				uni.hideLoading()
				uni.showToast({
					title: '已报名'
				})
				setTimeout(() => {
					uni.switchTab({
						url: '/pages/order/index'
					})
				}, 1000)
			} else {
				uni.hideLoading()
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//活动详情
	const selectActivityDetails = () => {
		let data = {
			activityId: activityId.value
		}
		proxy.$http.getT('/app/activity/selectActivityDetails', data).then(res => {
			if (res.code == 0) {
				Object.assign(activInfo, res.data.data)
			}
		})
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

	.infos {
		position: relative;
		z-index: 3;
		width: 100%;
		height: auto;
		padding-top: 20rpx;

		.infos-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;

			image {
				width: 200rpx;
				height: 130rpx;
				border-radius: 24rpx;
			}
		}

		.infos-box-r {
			width: calc(100% - 220rpx);
			margin-left: 20rpx;
		}

		.infos-box-r-title {
			font-weight: bold;
			font-size: 28rpx;
			color: #0F0F0F;
		}

		.infos-box-r-txt {
			font-size: 24rpx;
			color: #999999;
			margin-top: 10rpx;
		}
	}

	.userInfo {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.userInfo-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.userInfo-box-i {
			padding: 10rpx;
		}

		.userInfo-box-i-l {
			font-weight: bold;
			font-size: 28rpx;
			color: #333333;
		}
	}

	.price {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.price-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.price-box-l {
			font-weight: bold;
			font-size: 28rpx;
			color: #333333;
		}

		.price-box-r {
			font-weight: 800;
			font-size: 32rpx;
			color: #FF130A;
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
			margin-top: 30rpx;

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
	}

	.bottomBtn {
		width: 100%;
		height: auto;
		position: fixed;
		left: 0;
		bottom: 0;
		background-color: #ffffff;

		.bottomBtn-box {
			width: 686rpx;
			height: 100%;
			padding: 20rpx 0;
		}

		.bottomBtn-box-l {
			color: #333333;
			font-size: 24rpx;

			text {
				color: #F1413D;
				font-size: 38rpx;
				font-weight: bold;
			}
		}

		.bottomBtn-box-r {
			width: 260rpx;
			height: 78rpx;
			background: #3BAF4F;
			border-radius: 39rpx;
			font-weight: 500;
			font-size: 28rpx;
			color: #FFFFFF;
		}
	}
</style>