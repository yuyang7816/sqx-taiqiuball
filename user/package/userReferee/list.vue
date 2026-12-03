<template>
	<view>
		<listItem @clickItem="clickItem" :item="item" v-for="(item,index) in list" :key="index" />
		<empty v-if="list.length == 0" contont="暂无比赛" />
	</view>
</template>

<script setup>
	import listItem from '@/package/components/listItem'
	import empty from '@/components/empty/empty'
	import {
		reactive,
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const list = reactive([]);
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	onLoad(option => {
		uni.showLoading({
			title: '加载中...'
		})
		selectActivityList();
	});
	onPullDownRefresh(() => {
		page.value = 1
		list.splice(0, list.length);
		selectActivityList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			selectActivityList();
		}
	});
	//开始海选赛
	const startActivity = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认开始海选赛吗?',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityId: item.activityId
					}
					uni.showLoading({
						title: '开始中...'
					})
					proxy.$http.postT('/app/activity/startActivity', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已开始'
							})
							page.value = 1
							selectActivityList();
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
	//结束比赛
	const closeActivity = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认结束比赛吗?',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityId: item.activityId
					}
					uni.showLoading({
						title: '结束中...'
					})
					proxy.$http.postT('/app/activity/closeActivity', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已结束'
							})
							page.value = 1
							selectActivityList();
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
	const clickItem = (event) => {
		console.log(event)
		switch (event.status) {
			case 1: //取消比赛
				// cancelActivity(event.item);
				break;
			case 2: //开始海选赛
				startActivity(event.item);
				break;
			case 3: //结束比赛
				closeActivity(event.item);
				break;
			case 4: //开始正赛
				startActivity2(event.item);
				break;
			default:
				break;
		}
	};
	//开始正赛
	const startActivity2 = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认开始正赛吗?',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						activityId: item.activityId
					}
					uni.showLoading({
						title: '开始中...'
					})
					proxy.$http.postT('/app/activity/startActivity2', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已开始'
							})
							page.value = 1
							selectActivityList();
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
	const selectActivityList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			refereesUserId: uni.getStorageSync('userId'),
			// status: 2
		}
		proxy.$http.getT('/app/activity/selectActivityList', data).then(res => {
			uni.hideLoading()
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.totalPage
				if (page.value === 1) {
					list.splice(0, list.length, ...res.data.list)
				} else {
					list.push(...res.data.list)
				}
			}
		})
	};
</script>

<style lang="scss">

</style>