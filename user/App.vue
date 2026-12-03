<script setup>
	import {
		getCurrentInstance
	} from 'vue';
	const {
		proxy
	} = getCurrentInstance();
	import {
		onLaunch,
		onShow,
		onHide
	} from '@dcloudio/uni-app';

	onLaunch(() => {
		//单局预计时间 1173 分钟
		proxy.$http.get('/app/common/type/1173').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('competitionMin', res.data.value)
			}
		})
		//客服方式  1手机号 2企业客服 3微信客服  	618
		proxy.$http.getT('/app/common/type/618').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.value) {
					uni.setStorageSync('SelKeFu', res.data.value)
				}
			}
		});
		//客服AppId 617
		proxy.$http.getT('/app/common/type/617').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.value) {
					uni.setStorageSync('kefuAppId', res.data.value)
				}
			}
		});
		//客服链接 616
		proxy.$http.getT('/app/common/type/616').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.value) {
					uni.setStorageSync('SelKeFuLink', res.data.value)
				}
			}
		});
		//客服手机号	619
		proxy.$http.getT('/app/common/type/619').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.value) {
					uni.setStorageSync('kefuPhone', res.data.value)
				}
			}
		});
	});
	onShow(() => {
		console.log('onShow')
	});
	onHide(() => {
		console.log('onHide')
	});
</script>

<style lang="scss">
	/*每个页面公共css */
	//uview-plus公共样式
	@import "@/uni_modules/uview-plus/index.scss";
	//自定义公共样式
	@import "@/static/css/main.css";

	page {
		background-color: #F7F8FA;
	}
</style>