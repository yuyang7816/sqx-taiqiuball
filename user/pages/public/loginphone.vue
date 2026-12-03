<template>
	<view class="container">
		<view class="wrapper">
			<view class="input-content">
				<view class="cu-form-group"
					style="border: 2rpx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
					<view class="title text-black">账号</view>
					<input type="number" v-model="phone" placeholder="请输入手机号" maxlength="11" data-key="phone" />
				</view>
				<view class="cu-form-group" style="border: 2rpx solid whitesmoke;border-radius: 30px">
					<view class="title text-black">密码</view>
					<input type="password" placeholder="请输入密码" maxlength="20" v-model="password" data-key="password"
						@confirm="toLogin()" />
					<text class="send-msg" @click="forget()">忘记密码</text>
				</view>
			</view>
			<button class="confirm-btn" @click="toLogin()">登录</button>

			<view style="margin-top: 32px;text-align: center">
				<view><text style="color: #333333;font-size: 28upx;">没有账号？</text>
					<text style="color: #3BAF4F" @click="register()">立即注册</text>
				</view>
			</view>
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
	const phone = ref('');
	const password = ref('');
	const invitation = ref('');
	const forget = () => {
		uni.navigateTo({
			url: '/pages/public/forgetPwd'
		});
	};
	const register = () => {
		uni.navigateTo({
			url: '/pages/public/register'
		});
	};
	const toLogin = () => {
		let openid = uni.getStorageSync('openid')
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
		} else if (phone.value.length != 11) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			})
		} else if (!password.value) {
			uni.showToast({
				title: '请输入密码',
				icon: 'none'
			})
		} else {
			uni.showLoading({
				title: '正在登录中...'
			})
			proxy.$http.post("/app/Login/loginApp", {
				password: password.value,
				phone: phone.value,
				openId: openid
			}).then(res => {
				if (res.code == 0) {
					uni.setStorageSync('userId', res.user.userId)
					uni.setStorageSync('token', res.token)
					uni.setStorageSync('phone', res.user.phone)
					uni.setStorageSync('userName', res.user.userName)
					uni.setStorageSync('avatar', res.user.avatar)
					uni.setStorageSync('invitationCode', res.user.invitationCode)
					uni.setStorageSync('inviterCode', res.user.inviterCode)
					uni.hideLoading();
					uni.navigateBack({
						delta: 2
					})
				} else {
					uni.hideLoading();
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			});
		}
	};
</script>

<style lang='scss'>
	page {
		height: 100%;
		background-color: #ffffff;

	}

	.send-msg {
		border-radius: 30px;
		color: black;
		background: white;
		height: 30px;
		font-size: 14px;
		line-height: 30px;
	}

	.container {
		top: 0;
		padding-top: 32upx;
		position: relative;
		width: 100%;
		height: 100%;
		overflow: hidden;

	}

	.wrapper {
		position: relative;
		z-index: 90;

		padding-bottom: 32upx;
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