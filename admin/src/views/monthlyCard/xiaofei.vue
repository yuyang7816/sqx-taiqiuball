<template>
	<div>
		<!-- <div style="margin:6px 0;display: inline-block;">
			<span>城市：</span>
			<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入城市"
				v-model="city"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
		</div>
		 -->
		
		<div style="margin:6px 0;display: inline-block;">
			<span>用户昵称：</span>
			<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入用户昵称"
				v-model="title"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
		</div>
		<div style="margin:6px 0;display: inline-block;">
			<span>手机号：</span>
			<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入手机号"
				v-model="tearoomName"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
		</div>
		<div style="margin:5px;display: inline-block;">
				<span>开始时间：</span>
				<el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right"
					type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
				</el-date-picker>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin:5px;display: inline-block;">
				<span>截止时间：</span>
				<el-date-picker style="width: 160px;margin-left: 10px;" v-model="endTime" align="right" type="datetime"
					format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
				</el-date-picker>
			</div>
		<div style="display: inline-block;">
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="select">查询
			</el-button>
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleans">重置
			</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.records">
			<el-table-column prop="userId" label="编号" width="80">
				<template slot-scope="scope">
					{{scope.$index+1}}
				</template>
			</el-table-column>
			<el-table-column prop="userName" label="用户昵称">
				<template slot-scope="scope">
					<span style="color: #4f9dec;cursor: pointer;"
						@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="phone" label="手机号">
			</el-table-column>
			<el-table-column label="图像">
				<template slot-scope="scope">
					<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
						height="40">
					<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
				</template>
			</el-table-column>
			<el-table-column prop="money" label="订单金额">
			</el-table-column>
			
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
				layout="total,sizes, prev, pager, next" :total="tableData.total">
			</el-pagination>
		</div>
		<!-- 回复 -->
		<el-dialog title="回复" :visible.sync="dialogFormVisible" center>
			<el-form :model="form">
				<el-form-item label="回复内容：" :label-width="formLabelWidth">
					<el-input v-model="form.reply" type="textarea" :rows="4" style="width:65%;" placeholder="请输入回复内容">
					</el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="replyNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 10,
				page: 1,
				goodsId: '',
				form: {
					commentId: '',
					reply: ''
				},
				scoreType: 0,
				scoreTypes: [{
						value: 0,
						label: '全部'
					},
					{
						value: 1,
						label: '好评'
					},
					{
						value: 2,
						label: '中评'
					},
					{
						value: 3,
						label: '差评'
					}
				],
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
				content: '',
				title: '',
				userName: '',
				phone: '',
				startTime: '',
				endTime: '',
				tearoomName:'',
				city:'',

			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
			},
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			// 刷新
			refresh() {
				this.dataSelect()
			},
			//搜索
			select() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.title = ''
				this.userName = ''
				this.endTime = ''
				this.startTime = ''
				this.tearoomName = ''
				this.city = ''
				this.page = 1
				this.dataSelect()
			},
			// 回复
			replyClick(row) {
				this.dialogFormVisible = true
				this.form.commentId = row.commentId
				this.form.reply = row.reply
			},
			replyNoticeTo() {
				this.$http({
					url: this.$http.adornUrl('selfGoodsComment/reply'),
					method: 'get',
					params: this.$http.adornParams({
						'commentId': this.form.commentId,
						'reply': this.form.reply,
					})
				}).then(({
					data
				}) => {
					this.$message({
						message: '回复成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
					this.dialogFormVisible = false
				})
			},
			// 删除评论
			deletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`selfGoodsComment/delete?id=${row.commentId}`),
						method: 'get',
						params: this.$http.adornParams({})
					}).then(({
						data
					}) => {
						if (data.status == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}
					})
				}).catch(() => {})
			},
			// 获取地址数据
			dataSelect() {
				let goodsId = this.$route.query.goodsId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orders/selectOrdersUserMoneyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userName': this.title,
						// 'city':this.city,
						'startTime':this.startTime,
						'endTime':this.endTime,
						'phone':this.tearoomName,

					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					// if(data.data.records.length>0){
					// 	for(var i in data.data.records){
					// 		if(data.data.records[i].duration){
					// 			const seconds = Number(data.data.records[i].duration)
					// 			const hours = Math.floor(seconds / 3600); // 10 / 3600 约等于 0.0027，Math.floor 取整后为 0
					// 			    // 计算剩余的秒数
					// 			    seconds = seconds % 3600; // 10 % 3600 结果为 10
					// 			    // 计算分钟数
					// 			    const minutes = Math.floor(seconds / 60); // 10 / 60 约等于 0.167，Math.floor 取整后为 0
					// 			    // 计算最终剩余的秒数
					// 			    seconds = seconds % 60; // 10 % 60 结果为 10
					// 			    // 将结果格式化为字符串，确保每个部分都是两位数
					// 			    const formattedHours = String(hours).padStart(2, '0'); // 结果为 "00"
					// 			    const formattedMinutes = String(minutes).padStart(2, '0'); // 结果为 "00"
					// 			    const formattedSeconds = String(seconds).padStart(2, '0'); // 结果为 "10"
								
					// 			data.data.records[i].durationHms = formattedHours+'时'+formattedMinutes+'分'+formattedSeconds+'秒'
								
					// 		}
					// 	}
						
					// }
					
					
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 详情跳转
			updates(userId) {
				if(userId){
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}
				
			},
		},
		activated() {
			this.dataSelect()
		}
	};
</script>

<style>
</style>
