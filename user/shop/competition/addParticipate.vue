<template>
	<view>
		<view class="from flex align-center justify-center">
			<view class="from-box">
				<up-form :labelStyle="labelStyle" labelWidth="150" labelPosition="left" :model="from">
					<up-form-item label="姓名" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.applyName" border="none"
							placeholder="请输入姓名"></up-input>
					</up-form-item>
					<up-form-item label="联系方式" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.applyPhone" border="none"
							placeholder="请输入联系方式"></up-input>
					</up-form-item>
					<up-form-item @click="show = true" label="报名方式" :borderBottom="true">
						<up-input inputAlign="right" v-model="from.registerBatchName" disabled disabledColor="#ffffff"
							placeholder="请选择报名方式" border="none"></up-input>
						<template #right>
							<up-icon name="arrow-right"></up-icon>
						</template>
					</up-form-item>
					<up-form-item labelPosition="top" label="添加头像" :borderBottom="false">
						<view v-if="!from.applyAvatar" @click="uploadImg()"
							class="avatar flex align-center justify-center">
							<up-icon name="camera" color="#0D0D0D" size="28"></up-icon>
							<text>添加图片</text>
						</view>
						<view v-else @click="uploadImg()" class="avatar flex align-center justify-center">
							<image :src="from.applyAvatar" mode="aspectFill"></image>
						</view>
					</up-form-item>
				</up-form>
			</view>
		</view>
		<view class="bottomBtn flex align-center justify-center">
			<view @click="saveUser()" class="bottomBtn-box flex align-center justify-center">
				确认添加
			</view>
		</view>

		<up-picker :show="show" keyName="label" valueName="value" :columns="selectList" @cancel="show=false"
			@confirm="confirm"></up-picker>
	</view>
</template>

<script setup>
	import config from '../../common/config.js';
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
	const from = reactive({
		applyName: '',
		applyPhone: '',
		applyAvatar: '',
		registerBatch: '',
		registerBatchName: ''
	})
	const labelStyle = reactive({
		color: '#0D0D0D',
		fontSize: '30rpx',
		fontWeight: 'bold'
	});
	const activityId = ref('');
	const selectList = reactive([]);
	const show = ref(false);
	onLoad(option => {
		if (option.activityId) {
			activityId.value = option.activityId
			selectNewActivityApply();
		}
	})
	//添加
	const saveUser = () => {
		if (!from.applyName) {
			uni.showToast({
				title: '请输入姓名',
				icon: 'none'
			})
			return
		}
		if (!from.applyPhone) {
			uni.showToast({
				title: '请输入联系电话',
				icon: 'none'
			})
			return
		}
		if (!from.registerBatch) {
			uni.showToast({
				title: '请选择报名方式',
				icon: 'none'
			})
			return
		}
		if (!from.applyAvatar) {
			uni.showToast({
				title: '请上传头像',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认添加参赛者吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = JSON.parse(JSON.stringify(from))
					data.activityId = activityId.value
					proxy.$http.postJson('/app/activityApply/shopInsertActivityApply', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '添加成功'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 1000)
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
	const uploadImg = () => {
		uni.chooseImage({
			count: 1, //默认9
			sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
			sourceType: ['album'], //从相册选择
			success: function(res) {
				uni.showLoading({
					title: '上传中...'
				});
				let token = uni.getStorageSync('token');
				let userId = uni.getStorageSync('userId');
				uni.uploadFile({
					url: config.APIHOST + '/alioss/upload', //真实的接口地址
					// url: 'https://wap.mianyazhiyu.com/sqx_fast/alioss/upload', //真实的接口地址
					filePath: res.tempFilePaths[0],
					header: {
						token: token
					},
					name: 'file',
					success: uploadFileRes => {
						uni.hideLoading();
						let url = JSON.parse(uploadFileRes.data)
						if (url.code == 0) {
							from.applyAvatar = url.data
						} else {
							uni.showToast({
								title: url.msg,
								icon: 'none'
							})
						}
					}
				});
			}
		});
	};
	const confirm = (e) => {
		console.log(e.value[0])
		from.registerBatchName = e.value[0].label
		from.registerBatch = e.value[0].value
		show.value = false
	};
	//查询最新的报名批次
	const selectNewActivityApply = () => {
		let data = {
			activityId: activityId.value
		}
		proxy.$http.get('/app/activityApply/selectNewActivityApply', data).then(res => {
			if (res.code == 0) {
				if (res.data && res.data.registerBatch) {
					let arr = []
					for (let i = 0; i < res.data.registerBatch + 1; i++) {
						let obj = {
							label: (i + 1) + '报参赛者',
							value: i + 1
						}
						arr.push(obj)
					}
					selectList.splice(0, selectList.length, arr)
				} else {
					let arr = [{
						label: '1报参赛者',
						value: 1
					}]
					selectList.splice(0, selectList.length, arr)
				}


				console.log(selectList)
			}
		})

	};
</script>

<style lang="scss">
	.from {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.from-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 0 30rpx;
			border-radius: 24rpx;
			background-color: #ffffff;
		}
	}

	.avatar {
		width: 200rpx;
		height: 200rpx;
		background: #F2F2F2;
		margin-top: 10rpx;
		background: #F2F2F2;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-direction: column;
		border-radius: 24rpx;
		position: relative;
		margin-top: 20rpx;

		image {
			width: 100%;
			height: 100%;
			border-radius: 24rpx;
		}

		text {
			font-weight: 500;
			font-size: 20rpx;
			color: #999999;
		}
	}

	.bottomBtn {
		width: 100%;
		height: auto;
		padding: 20rpx 0;
		position: fixed;
		left: 0;
		bottom: 0;
		background-color: #F7F8FA;

		.bottomBtn-box {
			width: 686rpx;
			height: 100rpx;
			background: #3BAF4F;
			border-radius: 24rpx;
			font-weight: 500;
			font-size: 28rpx;
			color: #FFFFFF;
		}
	}
</style>