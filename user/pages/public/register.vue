<template>
	<view class="container">
		<view class="wrapper">
			<view class="input-content">
				<view class="cu-form-group"
					style="border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
					<view class="title text-black">用户名</view>
					<input v-model="userName" placeholder="请输入用户名" data-key="userName" />
				</view>
				<view class="cu-form-group"
					style="border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
					<view class="title text-black">手机号</view>
					<input type="number" v-model="phone" placeholder="请输入手机号" maxlength="11" data-key="phone" />
				</view>
				<view class="cu-form-group padding-right-xs"
					style="border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
					<text class="title text-black">验证码</text>
					<input type="number" v-model="code" placeholder="请输入验证码" maxlength="6" data-key="code"
						@confirm="toLogin" />
					<button class="send-msg" @click="sendMsgs" :disabled="sending">{{ sendTime }}</button>
				</view>

				<view class="cu-form-group"
					style="border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
					<text class="title text-black">设置密码</text>
					<input type="password" v-model="password" placeholder="请设置密码" placeholder-class="input-empty"
						maxlength="20" minlength="6" data-key="password" @confirm="toLogin" />
				</view>
				<!-- <view class="cu-form-group"
					style="border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px"
					v-if="required == '是'">
					<text class="title text-black">邀请码</text>
					<input type="" maxlength="6" :value="invitation" placeholder="请填写邀请码(必填)" data-key="invitation"
						@input="inputChange" @confirm="toLogin" />
				</view> -->
				<!-- v-if="required == '否'" -->
				<view class="cu-form-group"
					style="border: 2upx solid whitesmoke;margin-bottom: 20px;border-radius: 30px">
					<text class="title text-black">邀请码</text>
					<input type="" maxlength="6" v-model="invitation" placeholder="请填写邀请码(选填)" data-key="invitation"
						@confirm="toLogin" />
				</view>
			</view>
			<button class="confirm-btn" @click="toLogin">立即注册</button>
			<view class="footers">
				<u-checkbox-group shape="circle" activeColor="#3BAF4F" v-model="checkboxValue" placement="column"
					@change="checkboxChange">
					<u-checkbox name="xieyi">
					</u-checkbox>
				</u-checkbox-group>
				<view class="flex align-center">
					<!-- 协议地址 -->
					<navigator url="/my/setting/xieyi?type=176" open-type="navigate">《隐私政策》</navigator>
					和
					<navigator url="/my/setting/xieyi?type=177" open-type="navigate">《用户服务协议》</navigator>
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

	const {
		proxy
	} = getCurrentInstance();
	const userName = ref('');
	const showAgree = ref(false);
	const code = ref('');
	const phone = ref('');
	const password = ref('');
	const sending = ref(false);
	const sendTime = ref('获取验证码');
	const count = ref(60);
	const relation = ref('');
	const invitation = ref('');
	const platform = ref('');
	const checkboxValue = reactive([]);

	onLoad(option => {
		invitation.value = uni.getStorageSync('inviterCode') ? uni.getStorageSync('inviterCode') : '';
		// #ifdef APP-PLUS
		platform.value = 'app'
		//#endif
		//#ifdef H5
		platform.value = 'H5'
		// #endif 
	});
	const checkboxChange = (e) => {
		console.log(e)
		if (e.length == 0) {
			showAgree.value = false
		} else {
			showAgree.value = true
		}
	};
	//发送验证码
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
			proxy.$http.get('/app/Login/sendMsg/' + phone + '/1').then(res => {
				console.log(res)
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
			})
		}
	};
	const countDown = () => {
		if (count.value === 1) {
			count.value = 60;
			sending.value = false;
			sendTime.value = '获取验证码';
		} else {
			count.value = count.value - 1;
			sending.value = true;
			sendTime.value = count.value - 1 + '秒后重新获取';
			setTimeout(countDown, 1000);
		}
	};
	const toLogin = () => {
		if (!userName.value) {
			uni.showToast({
				title: '请输入用户名',
				icon: 'none'
			})
		} else if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
		} else if (!code.value) {
			uni.showToast({
				title: '请输入验证码',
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
		} else if (!showAgree.value) {
			uni.showToast({
				title: '请先同意《协议》',
				icon: 'none'
			})
		} else {
			// logining.value = true;
			uni.showLoading({
				title: '注册中...'
			})
			let data = {
				msg: code.value,
				userName: userName.value,
				password: password.value,
				phone: phone.value,
				openId: uni.getStorageSync('openid') ? uni.getStorageSync('openid') : '',
				invitation: invitation.value ? invitation.value : '',
				platform: platform.value
			}
			proxy.$http.post('/app/Login/registApp', data).then(res => {
				uni.hideLoading()
				if (res.code == 0) {
					uni.setStorageSync('token', res.token)
					uni.setStorageSync('userInfo', res.user)
					uni.setStorageSync('userId', res.user.userId)
					uni.showToast({
						title: '注册成功'
					})
					uni.navigateBack({
						delta: 3
					})
				} else {
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
		}
	};
</script>

<style lang="scss">
	page {
		height: 100%;
		background: #ffffff;
	}

	.footers {
		display: flex;
		justify-content: center;
		align-items: center;
		margin-top: 32upx;
		font-size: 24upx;
		color: #666666;
		text-align: center;
		// display: flex;
	}

	.send-msg {
		border-radius: 30px;
		color: white;
		height: 30px;
		font-size: 10px;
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