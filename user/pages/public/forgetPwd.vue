<template>
	<view class="container">
		<view class="wrapper">
			<view class="input-content">
				<view class="cu-form-group"
					style="border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
					<view class="title text-black">手机号</view>
					<input type="number" v-model="phone" placeholder="请输入手机号" maxlength="11" data-key="phone" />
				</view>
				<view class="cu-form-group"
					style="border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
					<text class="title text-black">验证码</text>
					<input type="number" v-model="code" placeholder="请输入验证码" maxlength="6" data-key="code"
						@confirm="toLogin" />
					<button class="send-msg" @click="sendMsgs" :disabled="sending">{{sendTime}}</button>
				</view>
				<view class="cu-form-group"
					style="border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
					<text class="title text-black">设置密码</text>
					<input type="password" v-model="password" placeholder="请设置新密码" placeholder-class="input-empty"
						maxlength="20" minlength="6" data-key="password" @confirm="toLogin" />
				</view>
			</view>
			<button class="confirm-btn" @click="toLogin">立即找回</button>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	const {
		proxy
	} = getCurrentInstance();
	const code = ref('');
	const phone = ref('');
	const password = ref('');
	const sending = ref(false);
	const sendTime = ref('获取验证码');
	const count = ref(60);
	const logining = ref(false);

	const sendMsgs = () => {
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
		} else if (phone.value.length !== 11) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			})
		} else {
			uni.showLoading({
				title: '正在发送验证码...'
			})
			proxy.$http.getT("/app/Login/sendMsg/" + phone.value + "/forget").then(res => {
				console.log(res)
				if (res.code === 0) {
					sending.value = true;
					uni.showToast({
						title: '验证码发送成功请注意查收'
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
			})
		}
	};
	const countDown = () => {
		if (count === 1) {
			count.value = 60;
			sending.value = false;
			sendTime.value = '获取验证码'
		} else {
			count.value = count.value - 1;
			sending.value = true;
			sendTime.value = count.value - 1 + '秒后重新获取';
			setTimeout(countDown, 1000);
		}
	};
	const toLogin = () => {
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
		} else if (!password.value) {
			uni.showToast({
				title: '请设置密码',
				icon: 'none'
			})
		} else if (password.value.length < 6) {
			uni.showToast({
				title: '密码位数必须大于六位',
				icon: 'none'
			})
		} else {
			logining.value = true;
			uni.showLoading({
				title: '正在修改密码中...'
			})
			let data = {
				pwd: password.value,
				phone: phone.value,
				msg: code.value
			}
			proxy.$http.post("/app/Login/forgetPwd", data).then(res => {
				if (res.code == 0) {
					uni.hideLoading()
					uni.showToast({
						title: '已修改'
					})
					uni.navigateBack()
				} else {
					uni.hideLoading()
					uni.showModal({
						showCancel: false,
						title: '密码找回失败',
						content: res.msg,
					});
				}
			})
		}
	};
</script>

<style lang='scss'>
	page {
		height: 100%;
		background: #fff;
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
		padding-top: 32upx;
		position: relative;
		width: 100%;
		height: 100%;
		overflow: hidden;
	}

	.wrapper {
		position: relative;
		z-index: 90;
		padding-bottom: 20px;
	}


	.input-content {
		padding: 32upx 80upx;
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
		/* background-color: #ffffff; */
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