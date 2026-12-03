<template>
	<nav class="site-navbar" :class="'site-navbar--' + navbarLayoutType">
		<div class="site-navbar__header">
			<h1 class="site-navbar__brand">

				<a class="site-navbar__brand-lg" href="javascript:;">{{entryName}}
				</a>
				<a class="site-navbar__brand-mini" href="javascript:;">
					<img src="~@/assets/img/avatar.png" style="width: 30px;height: 30px; border-radius: 50%;">
				</a>
			</h1>
		</div>
		<div class="site-navbar__body clearfix">
			<el-menu class="site-navbar__menu" mode="horizontal">
				<el-menu-item class="site-navbar__switch" index="0" @click="sidebarFold = !sidebarFold">
					<icon-svg name="zhedie"></icon-svg>
				</el-menu-item>
			</el-menu>
			<el-menu class="site-navbar__menu site-navbar__menu--right" mode="horizontal">
				<!-- <el-menu-item index="1" style="position: relative;" @click="$router.push({ name: 'vueMchat' })">
          <template slot="title">
            <span class="left-number" v-if="chatNum">{{chatNum}}</span>
            <icon-svg name="tixing" class="el-icon-setting" style="font-size: 28px;"></icon-svg>
            消息提示
            <audio id="audio" controls  preload hidden="hidden" autoplay="autoplay" v-if="chatNum>0">
              <source src="https://pw.xianmxkj.com/file/uploadPath/2022/01/19/0753211f78d718d44ee6372e33eae9ee.mp3" type="audio/mpeg"></audio>
          </template>
        </el-menu-item> -->
				<el-menu-item class="site-navbar__avatar" index="3">
					<el-dropdown :show-timeout="0" placement="bottom">
						<span class="el-dropdown-link">
							<span style="margin-right: 10px;">{{ username ? username : '' }} <span
									v-if="username">,欢迎您登录</span></span>
							<img src="~@/assets/img/avatar.png" :alt="userName">
						</span>
						<el-dropdown-menu slot="dropdown">
							<!-- <el-dropdown-item @click.native="updatePasswordHandle()">修改密码</el-dropdown-item> -->
							<el-dropdown-item @click.native="logoutHandle()">退出</el-dropdown-item>
						</el-dropdown-menu>
					</el-dropdown>
				</el-menu-item>
			</el-menu>
		</div>

		<!-- 弹窗, 修改密码 -->
		<update-password v-if="updatePassowrdVisible" ref="updatePassowrd"></update-password>
	</nav>
</template>

<script>
	import UpdatePassword from './main-navbar-update-password'
	import {
		clearLoginInfo
	} from '@/utils'
	import {
		entryName
	} from '@/utils/httpRequest'
	export default {
		data() {
			return {
				updatePassowrdVisible: false,
				username: '',
				intervalId: 0,
				storeId: 0,
				isshow: false,
				chatNum: 0,
				errCount: 0,
				code: 0,
				entryName: '',
				chatNumZx: 0,
				chatNumTs: 0,
				chatNumRz: 0,
				chatNumTx: 0,
				chatNumZydd: 0,
				chatNumDt: 0,
				chatNumHd: 0,
			}
		},
		components: {
			UpdatePassword
		},
		computed: {
			navbarLayoutType: {
				get() {
					return this.$store.state.common.navbarLayoutType
				}
			},
			sidebarFold: {
				get() {
					return this.$store.state.common.sidebarFold
				},
				set(val) {
					this.$store.commit('common/updateSidebarFold', val)
				}
			},
			mainTabs: {
				get() {
					return this.$store.state.common.mainTabs
				},
				set(val) {
					this.$store.commit('common/updateMainTabs', val)
				}
			},
			userName: {
				get() {
					return this.$store.state.user.name
				}
			},
		},
		methods: {
			// 修改密码
			updatePasswordHandle() {
				this.updatePassowrdVisible = true
				this.$nextTick(() => {
					this.$refs.updatePassowrd.init()
				})
			},
			// 退出
			logoutHandle() {
				this.$confirm(`确定进行[退出]操作?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$cookie.set('token', '')
					this.$cookie.set('userId', '')
					// sessionStorage.clear()
					clearInterval(this.chatNum2)
					clearInterval(this.chatNum)
					this.delAllCookie()
					//router.options.isAddDynamicMenuRoutes = false;
					this.$router.push({
						name: 'login'
					})

				}).catch(() => {})
			},
			// 清空全部cookie
			delAllCookie() {
				//清空全部cookie
				var keys = document.cookie.match(/[^ =;]+(?=\=)/g);
				if (keys) {
					for (var i = keys.length; i--;) {
						document.cookie =
							keys[i] + "=0;path=/;expires=" + new Date(0).toUTCString(); //清除当前域名下
						document.cookie =
							keys[i] +
							"=0;path=/;domain=" +
							document.domain +
							";expires=" +
							new Date(0).toUTCString();
						document.cookie =
							keys[i] +
							"=0;path=/;expires=" +
							new Date(0).toUTCString();
						// path=示例：/index.vue（不同域的path,也就是你清除不了的cookie）;domain=示例：10.10.10.208（不同域的domain,也就是你清除不了的cookie）
					}
				}
			},
			// 获取用户信息
			userSelect() {
				let userId = this.$cookie.get('userId')
				this.$http({
					url: this.$http.adornUrl(`sys/user/info`),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					let returnData = data.user;
					// if (returnData == null) {
					//   this.$cookie.set('token', '')
					//   this.$cookie.set('userId', '')
					//   sessionStorage.clear()
					//   this.$notify({
					//     title: '提示',
					//     duration: 1800,
					//     message: '用户信息失效，退出登录',
					//     type: 'warning'
					//   });
					//   this.$router.push({
					//     path: '/login'
					//   });
					// } else {
					this.username = returnData.username
					// }
				})
			},
			// 获取聊天消息
			chatSelect() {
				this.$http({
					url: this.$http.adornUrl('chats/count'),
					method: 'get',
					params: this.$http.adornParams({
						'storeId': this.storeId
					})
				}).then(({
					data
				}) => {
					this.code = data.code
					console.log('this.chatNum', data.data)
					if (data.data > 0) {
						if (this.errCount != data.data) {
							this.$notify.info({
								title: '消息',
								dangerouslyUseHTMLString: true,
								message: '您有' + data.data + '条未读消息。',
								offset: 80,
								duration: 2500,
								type: "warning"
							});
							this.chatNum = data.data
							this.errCount = data.data
						}
					} else {
						this.chatNum = 0
						this.errCount = 0
					}
					if (this.chatNum == 0) {
						this.isshow = false
					} else {
						this.isshow = true
					}

				})
			},
			//申请浏览器通知权限，具体参见上面文档链接
			notification() {
				let that = this;
				if (!("Notification" in window)) {
					console.log("浏览器不支持消息通知");
					return;
				}
				Notification.requestPermission(function(permission) {});
			},
			// 获取聊天消息
			chatSelect2() {
				this.$http({
					url: this.$http.adornUrl('chats/count'),
					method: 'get',
					params: this.$http.adornParams({
						'storeId': this.storeId
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					if (data.data > 0) {
						this.$notify.info({
							title: '消息',
							dangerouslyUseHTMLString: true,
							message: '您有' + data.data + '条未读消息。',
							offset: 80,
							duration: 2500,
							type: "warning"
						});
					}
				})
			},
			aplayAudio() {
				console.log('语音提示')
				document.getElementById('audio').play()

			},

			// 注销 待审核
			dataSelectZx() {
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByType'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 10,
						'state': 4,
						'platform': '',
						'status': 0,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$cookie.set('numberZx', data.data.totalCount)
					}
				})
			},
			// 投诉 待审核
			dataSelectTs() {
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByType'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 10,
						'state': 3,
						'platform': '',
						'status': 0,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$cookie.set('numberTs', data.data.totalCount)
					}
				})
			},
			// 实名认证 待审核
			dataSelectRz() {
				this.$http({
					url: this.$http.adornUrl('userCertification/queryCertification'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 10,
						'status': 0,
						'userName': '',
						'name': '',
						'phone': '',
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$cookie.set('numberRz', data.data.totalCount)
					}
				})
			},
			// 提现 待审核
			dataSelectTx() {
				this.$http({
					url: this.$http.adornUrl('cash/selectPayDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 10,
						'state': 0,
						'classify': '',
						'zhifubaoName': '',
						'zhifubao': '',
						'userType': '',
						'startTime': '',
						'endTime': '',
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$cookie.set('numberTx', data.data.totalCount)
					}
				})
			},
			// 自营订单  待处理
			dataSelectZydd() {
				// 待发货
				this.$http({
					url: this.$http.adornUrl('shopOrders/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 0,
						'size': 10,
						'status': 2,
						'orderNum': '',
						'startTime': '',
						'endTime': '',
					})
				}).then(({
					data
				}) => {
					if (data.status == 0) {
						this.$cookie.set('numberZyDfh', data.data.totalElements)
					}
				})
				// 待待退款
				this.$http({
					url: this.$http.adornUrl('shopOrders/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 0,
						'size': 10,
						'status': 6,
						'orderNum': '',
						'startTime': '',
						'endTime': '',
					})
				}).then(({
					data
				}) => {
					if (data.status == 0) {
						this.$cookie.set('numberZyDtk', data.data.totalElements)
					}
				})
			},
			// 动态 待审核
			dataSelectDt() {
				this.$http({
					url: this.$http.adornUrl('gambit/selectTalkPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 0,
						'size': 10,
						'status': 1,
						'isDelete': 1,
						'address': '',
						'city': '',
						'userName': '',
						'content': '',
						'sort': '',
						'isRecommend': '',
					})
				}).then(({
					data
				}) => {
					if (data.status == 0) {
						this.$cookie.set('numberDt', data.data.page.total)
					}
				})
			},
			//  活动 待审核
			dataSelectHd() {
				this.$http({
					url: this.$http.adornUrl('activity/selectActivityList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 10,
						'status': 7,
						'userName': '',
						'phone': '',
						'city': '',
						'activityName': '',
						'activityType': '',
						'gameId': '',
						'time': '',
						'shopName': '',
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$cookie.set('numberDt', data.data.totalCount)
					}
				})
			},
			// 


		},
		mounted() {
			this.entryName = entryName
			this.userSelect()
			// this.chatSelect()
			// this.chatSelect2()
			this.notification();

		},
		created() {
			// this.chatNum = setInterval(() => {
			// 	var token = this.$cookie.get('token')
			// 	if (token !== '') {
			// 		this.chatSelect()
			// 	} else {
			// 		clearInterval(this.chatNum)
			// 	}
			// }, 6000)

			// this.chatNumZx = setInterval(() => {
			// 	this.dataSelectZx()
			// }, 6000)
			// this.chatNumTs = setInterval(() => {
			// 	this.dataSelectTs()
			// }, 6000)

			// this.chatNumRz = setInterval(() => {
			// 	this.dataSelectRz()
			// }, 6000)

			// this.chatNumTx = setInterval(() => {
			// 	this.dataSelectTx()
			// }, 6000)

			// this.chatNumZydd = setInterval(() => {
			// 	this.dataSelectZydd()
			// }, 6000)

			// this.chatNumDt = setInterval(() => {
			// 	this.dataSelectDt()
			// }, 6000)
			// this.chatNumHd = setInterval(() => {
			// 	this.dataSelectHd()
			// }, 6000)
		},
		beforeDestroy() {
			clearInterval(this.chatNum)
		},
		watch: {
			'chatNum': function() {
				if (this.chatNum > 0) {
					this.aplayAudio()
				}
			},
		}
	}
</script>
<style scoped="scoped">
	.site-navbar__avatar .el-dropdown-link>img {
		height: 36px;
	}

	.left-number {
		position: absolute;
		top: 0;
		right: 20px;
		width: 18px;
		height: 18px;
		line-height: 18px;
		border-radius: 50%;
		background: #ff4949;
		color: #ffffff;
		text-align: center;
		font-size: 10px;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		margin-top: 5px;
	}
</style>