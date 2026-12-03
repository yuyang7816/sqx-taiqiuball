<template>
	<view style="height: 100vh;margin: 32upx;">
		<view style="text-align: center;background: #FFFFFF;padding: 40upx;border-radius: 32upx;">
			<view style="font-size: 38upx;">添加客服微信咨询</view>
			<view style="font-size: 32upx;margin-top: 32upx;">微信号：{{weixin}}</view>
			<view class="btns" @click="copyHref" style="">
				一键复制</view>

			<image @click="saveImg" mode="aspectFit" style="margin-top: 32upx" :src="image"></image>
			<view style="font-size: 28upx;margin-top: 32upx" v-if="isWeiXin">{{ isWeiXin ? '长按识别上方二维码' : '' }}</view>
			<view v-if="isWeiXin" style="font-size: 24upx;margin-top: 80upx" @click="rests">无法识别？</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app'
	const {
		proxy
	} = getCurrentInstance()
	const image = ref('');
	const isWeiXin = ref(false);
	const weixin = ref('')

	onLoad(option => {
		// #ifdef H5
		let ua = navigator.userAgent.toLowerCase();
		if (ua.indexOf('micromessenger') !== -1) {
			this.isWeiXin = true;
		}
		// #endif
		//获取客服二维码
		proxy.$http.get('/app/common/type/1').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.value) {
					image.value = res.data.value;
				}
			}
		})
		//获取客服
		proxy.$http.get('/app/common/type/44').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.value) {
					weixin.value = res.data.value;
				}
			}
		})
	});
	//邀请码复制
	const copyHref = () => {
		uni.setClipboardData({
			data: weixin.value,
			success: r => {
				uni.showToast({
					title: '复制成功'
				})
			}
		});
	};
	const saveImg = () => {
		let imgArr = []
		imgArr.push(image.value);
		//预览图片
		uni.previewImage({
			urls: imgArr,
			current: imgArr[0]
		});
	};
	const rests = () => {
		uni.showToast({
			title: '已刷新请再次长按识别',
			mask: false,
			duration: 1500,
			icon: 'none'
		});
		window.location.reload();
	};
</script>

<style lang="scss" scoped>
	.btns {
		background: #3BAF4F;
		width: 200rpx;
		margin-top: 32rpx;
		font-size: 30rpx;
		color: #FFFFFF;
		padding: 4rpx 20rpx;
		border-radius: 24rpx;
		margin: 0 auto;
	}
</style>