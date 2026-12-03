<template>
	<div>
		<el-tabs v-model="activeName" @tab-click="handleClick">
			<el-tab-pane label="会员卡充值记录" name="first">
		<div style="display: inline-block;">
			<!-- <div style="margin:5px;display: inline-block;">
				<span>支付类型：</span>
				<el-select v-model="typeT" placeholder="请选择状态" style="width:150px;" @change="timeDate2()">
					<el-option v-for="item in typeTs" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div> -->
			<div style="margin:5px;display: inline-block;">
				<span>状态：</span>
				<el-select v-model="state" placeholder="请选择状态" style="width:150px;" @change="timeDate2()">
					<el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin:5px;position: relative;display: inline-block;">
				<span>用户名称：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入用户名称"
					v-model="userName"></el-input>&nbsp;&nbsp;
			</div>
			<div style="margin:5px;position: relative;display: inline-block;">
				<span>手机号：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入手机号"
					v-model="phone"></el-input>&nbsp;&nbsp;
			</div>
			<div style="margin:5px;position: relative;display: inline-block;">
				<span>支付订单号：</span>
				<el-input style="width: 200px;" @keydown.enter.native="timeDate2" placeholder="请输入支付订单号"
					v-model="orderId"></el-input>&nbsp;&nbsp;
			</div>
			<div style="margin:5px;display: inline-block;">
				<span>支付方式：</span>
				<el-select v-model="classify" placeholder="请选择支付方式" style="width:150px;" @change="timeDate2()">
					<el-option v-for="item in classifyList2" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<span>开始时间：</span>
			<el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right" type="date"
				format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
			</el-date-picker>&nbsp;&nbsp;&nbsp;
			<span>截止时间：</span>
			<el-date-picker style="width: 160px;margin-left: 10px;" v-model="endTime" align="right" type="date"
				format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
			</el-date-picker>
			<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="timeDate2">
				查询</el-button>
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="clares">重置
			</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.list">
			<el-table-column prop="id" label="编号" width="50"></el-table-column>
			<el-table-column label="支付类型">
				<template slot-scope="scope">
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.type == 1">会员充值</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.type == 2">订单</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.type == 3">预约</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.type == 4">优惠券</span>
				</template>
			</el-table-column>
			<el-table-column prop="userName" label="用户名">
				<template slot-scope="scope">
					<span style="color: #f56c6c;cursor:pointer"
						@click="updates(scope.row)">{{ scope.row.userName }}</span>
				</template>
			</el-table-column>
			<el-table-column prop="phone" label="手机号" width="250">
			</el-table-column>
			<el-table-column prop="orderId" label="充值订单号" width="200"></el-table-column>
			<el-table-column prop="money" label="充值金额"></el-table-column>
			<el-table-column prop="userId" label="会员编号"></el-table-column>
			<el-table-column label="分类">
				<template slot-scope="scope">
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.classify == 1">app微信</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.classify == 2">微信公众号</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.classify == 3">微信小程序</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.classify == 4">支付宝</span>
				</template>
			</el-table-column>
			<el-table-column label="状态">
				<template slot-scope="scope">
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 0">待支付</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 1">支付成功</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 2">支付失败</span>
				</template>
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="170">
			</el-table-column>
			<el-table-column prop="payTime" label="支付时间" width="170">
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
			</el-pagination>
		</div>
		</el-tab-pane>
		<el-tab-pane label="会员卡充值统计" name="sixth">
			<div>
				<el-select v-model="flag" style="width:150px;margin-left: 10px;" @change="animeDat3">
					<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
				<el-date-picker style="width: 200px;margin-left: 10px;" v-model="info.stockDate" align="right"
					type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间"
					@change="animeSelect3">
				</el-date-picker>
			</div>
			<el-row>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">支付总金额</div>
							<div class="text_color"><span>{{rechgeData.sumMoney ? rechgeData.sumMoney : 0}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">微信小程序支付金额</div>
							<div class="text_color">
								<span>{{rechgeData.weiXinXCXMoney ? rechgeData.weiXinXCXMoney : 0}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">微信APP支付金额</div>
							<div class="text_color">
								<span>{{rechgeData.weiXinAppMoney ? rechgeData.weiXinAppMoney : 0}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">微信公众号支付金额</div>
							<div class="text_color">
								<span>{{rechgeData.weiXinGZHMoney ? rechgeData.weiXinGZHMoney : 0}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">支付宝APP支付金额</div>
							<div class="text_color">
								<span>{{rechgeData.zhiFuBaoAppMoney ? rechgeData.zhiFuBaoAppMoney : 0}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">支付宝H5支付金额</div>
							<div class="text_color">
								<span>{{rechgeData.zhiFuBaoH5Money ? rechgeData.zhiFuBaoH5Money : 0}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<!-- <el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">系统充值</div>
							<div class="text_color">
								<span>{{rechgeData.xiTongMoney ? rechgeData.xiTongMoney : 0}}</span>元
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">退款金额</div>
							<div class="text_color">
								<span>{{rechgeData.refundMoney ? rechgeData.refundMoney : 0}}</span>元
							</div>
						</div>
					</div>
				</el-col> -->
			</el-row>
		</el-tab-pane>
		</el-tabs>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				activeName: 'first',
				page: 1,
				limit: 10,
				tableDataLoading: true,
				dialogFormVisible: false,
				tableData: [],
				memberName: '',
				memberImg: '',
				memberId: '',
				sort: '',
				title: '添加',
				startTime: '',
				endTime: '',
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				state: -1,
				states: [{
						label: '全部',
						value: -1
					},
					{
						label: '待支付',
						value: 0
					},
					{
						label: '支付成功',
						value: 1
					},
					{
						label: '支付失败',
						value: 2
					}
				],
				userName: '',
				phone: '',
				orderId: '',
				classify: '',
				classifyList2: [{
						label: '全部',
						value: ''
					},
					{
						label: 'app微信',
						value: 1
					},
					{
						label: '微信公众号',
						value: 2
					},
					{
						label: '微信小程序',
						value: 3
					},
					{
						label: '支付宝',
						value: 4
					},
					{
						label: '支付宝H5',
						value: 5
					},
				],
				typeT:1,
				typeTs: [{
						label: '全部',
						value: ''
					},
					{
						label: '会员充值',
						value: 1
					},
					{
						label: '订单',
						value: 2
					},
					{
						label: '预约',
						value: 3
					},
					{
						label: '优惠券',
						value: 4
					}
				],
				rechgeData: {},
				flag: 1,
				flags: [{
					value: 1,
					label: '按天查询'
				}, {
					value: 2,
					label: '按月查询'
				}, {
					value: 3,
					label: '按年查询'
				}],
			}
		},
		methods: {
			handleClick(tab, event) {
				if (tab._props.label == '会员卡充值记录') {
					this.page = 1
					this.limit = 10
					this.dataSelect()
				}
				
				if (tab._props.label == '会员卡充值统计') {
					this.flag = 1
					this.rechSelect()
				}
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() //得到月份
				var date = now.getDate() //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			//处理默认选中当前日期
			getNowTime2() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() - now.getMonth() //得到月份
				var date = now.getDate() - now.getDate() + 1 //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			clares() {
				this.page = 1
				this.userName = ''
				this.phone = ''
				this.orderId = ''
				this.endTime = ''
				this.startTime = ''
				this.typeT =1
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {

				this.tableDataLoading = true
				if (this.endTime == '') {
					this.endTime = this.info.stockDate
				}
				if (this.startTime == '') {
					this.startTime = this.info2.stockDate2
				}
				this.$http({
					url: this.$http.adornUrl('cash/selectUserRechargeByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'endTime': this.endTime,
						'startTime': this.startTime,
						'state': this.state,
						'userName': this.userName,
						'phone': this.phone,
						'orderId': this.orderId,
						'type': this.typeT,
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableData = returnData;
					}

				})
			},
			timeDate2() {
				this.dataSelect()
			},
			
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			// 充值统计
			rechSelect() {
				this.$http({
					url: this.$http.adornUrl('cash/payUserMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info.stockDate,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						this.rechgeData = returnData
					}
				})
			},
			// 日期选择3
			animeDat3(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.rechSelect()
				}
				if (vanumber === 2) {
			
					this.flag = 2
					this.rechSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.rechSelect()
				}
			},
			animeSelect3() {
				this.rechSelect()
			},
			
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style>
	.box {
		padding: 44px;
		border: 1px solid #eee;
		margin: 15px 10px;
	}
	
	.box_num {
		font-size: 14px;
		color: #66b1ff;
	}
	
	.box_num .box_color {
		color: #333;
		font-size: 14px;
		margin-bottom: 15px;
	}
	
	.box_num div span {
		font-size: 20px;
		margin-left: 5px;
	}
	
	.text_color {
		color: #4f9dec;
	}
	
	.text_color span {
		margin-right: 5px;
	}
</style>