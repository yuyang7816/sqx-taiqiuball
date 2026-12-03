<template>
	<view class="container">
		<view class="cu-form-group"
			style="margin: 30upx;border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
			<view class="title">手机号</view>
			<input type="number" v-model="mobile" placeholder="请输入手机号" maxlength="11" data-key="mobile" />
		</view>
		<view class="cu-form-group"
			style="margin: 30upx;border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
			<text class="title">验证码</text>
			<input type="number" v-model="code" placeholder="请输入验证码" maxlength="6" data-key="code" @confirm="toLogin" />
			<button class="send-msg" @click="sendMsg" :disabled="sending">{{ sendTime }}</button>
		</view>

		<button class="confirm-btn" @click="toLogin" :disabled="logining">立即绑定</button>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import listCell from '@/components/com-input';
	const {
		proxy
	} = getCurrentInstance()
	const mobile = ref('');
	const code = ref('');
	const logining = ref(false);
	const sending = ref(false);
	const sendTime = ref('获取验证码');
	const count = ref(60)
	const countDown = () => {
		if (count.value === 1) {
			count.value = 60;
			sending.value = false;
			sendTime.value = '获取验证码'
		} else {
			count.value = count - 1;
			sending.value = true;
			sendTime.value = count - 1 + '秒后重新获取';
			setTimeout(countDown, 1000);
		}
	};
	const sendMsg = () => {
		if (!mobile.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
		} else if (mobile.value.length !== 11) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			})
		} else {
			uni.showLoading({
				title: '正在发送验证码...'
			})
			proxy.$http.getT('/app/Login/sendMsg/' + mobile + '/gzg').then(res => {
				if (res.code === 0) {
					sending.value = true;
					uni.showToast({
						title: '验证码发送成功请注意查收',
						icon: 'none'
					})
					countDown();
					uni.hideLoading();
				} else {
					uni.hideLoading();
					uni.showModal({
						showCancel: false,
						title: '短信发送失败',
						content: res.msg ? res.msg : '请一分钟后再获取验证码'
					});
				}
			});
		}
	};
	const toLogin = () => {
		if (!mobile.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
		} else if (mobile.value.length !== 11) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			})
		} else if (!code.value) {
			uni.showToast({
				title: '请输入验证码',
				icon: 'none'
			})
		} else {
			uni.showLoading({
				title: '正在绑定中...'
			})
			let openId = uni.getStorageSync('openid') ? uni.getStorageSync('openid') : '';
			let openidnickname = uni.getStorageSync('openidnickname') ? uni.getStorageSync('openidnickname') :
				'';
			let openidheadimgurl = uni.getStorageSync('openidheadimgurl') ? uni.getStorageSync(
				'openidheadimgurl') : '';
			let invitation = uni.getStorageSync('inviterCode') ? uni.getStorageSync('inviterCode') : '';
			proxy.$http.post(`/app/Login/registerCode`, {
				phone: mobile.value,
				accountOpenId: openId,
				inviterCode: invitation ? invitation : '',
				avatar: openidheadimgurl,
				userName: openidnickname,
				msg: code.value
			}).then(res => {
				if (res.code === 0) {

					uni.setStorageSync("token", res.token);
					uni.setStorageSync('userId', res.user.userId);
					uni.setStorageSync('userName', res.user.userName);
					uni.setStorageSync('phone', res.user.phone);
					uni.setStorageSync('avatar', res.user.avatar ? res.user.avatar :
						'../../static/logo.png');
					this.$queue.showToast('绑定成功');
					setTimeout(function() {
						uni.navigateBack({
							delta: 2
						})
						uni.setStorageSync('refer', 'refer')
					}, 1000)
				} else {
					uni.showModal({
						showCancel: false,
						title: '绑定失败',
						content: res.msg,
					});
				}
				uni.hideLoading();
			});
		}
	};
</script>

<style lang='scss' scoped>
	page {
		background-color: #ffffff;
	}

	.send-msg {
		border-radius: 30px;
		color: white;
		height: 30px;
		font-size: 14px;
		line-height: 30px;
		background: #3BAF4F;
	}

	.container {
		top: 0;
		padding-top: 32upx;
		position: relative;
		width: 100%;
		height: 100%;
		overflow: hidden;
		background: #ffffff;
	}




	.confirm-btn {
		width: 600upx;
		height: 80upx;
		line-height: 80upx;
		border-radius: 60upx;
		margin-top: 32upx;
		background: #3BAF4F;
		color: #fff;
		font-size: 32upx;

		&:after {
			border-radius: 60px;
		}
	}

	.cu-form-group {
		background-color: #ffffff;
		padding: 1upx 30upx;
		display: flex;
		align-items: center;
		min-height: 80upx;
		justify-content: space-between;
	}

	.cu-form-group+.cu-form-group {
		/* border-top: 1upx solid #eee; */
	}

	.cu-form-group .title {
		text-align: justify;
		padding-right: 30upx;
		font-size: 30upx;
		position: relative;
		height: 60upx;
		line-height: 60upx;
	}

	.cu-form-group input {
		flex: 1;
		font-size: 30upx;
		color: #555;
		padding-right: 20upx;
	}

	.cu-form-group>text[class*="cuIcon-"] {
		font-size: 36upx;
		padding: 0;
		box-sizing: border-box;
	}

	.cu-form-group textarea {
		margin: 32upx 0 30upx;
		height: 4.6em;
		width: 100%;
		line-height: 1.2em;
		flex: 1;
		font-size: 28upx;
		padding: 0;
	}

	.cu-form-group.align-start .title {
		height: 1em;
		margin-top: 32upx;
		line-height: 1em;
	}

	.cu-form-group picker {
		flex: 1;
		padding-right: 40upx;
		overflow: hidden;
		position: relative;
	}

	.cu-form-group picker .picker {
		line-height: 100upx;
		font-size: 28upx;
		text-overflow: ellipsis;
		white-space: nowrap;
		overflow: hidden;
		width: 100%;
		text-align: right;
	}

	.cu-form-group picker::after {
		font-family: cuIcon;
		display: block;
		content: "\e6a3";
		position: absolute;
		font-size: 34upx;
		color: #8799a3;
		line-height: 100upx;
		width: 60upx;
		text-align: center;
		top: 0;
		bottom: 0;
		right: -20upx;
		margin: auto;
	}

	.cu-form-group textarea[disabled],
	.cu-form-group textarea[disabled] .placeholder {
		color: transparent;
	}
</style>