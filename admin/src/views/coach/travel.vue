<template>
	<div>
		
		<div style="margin-right:2%;">
			<div style="position: relative;display: inline-block;">
				<span>配置名称：</span>
				<el-select v-model="cityT" style="width:200px;" @change="Notice()">
					<el-option v-for="(item,index) in tableDataT" :key="index" :label="item" 
						:value="item">
					</el-option>
				</el-select>
				<!-- <el-input style="width: 200px;" @keydown.enter.native="Notice" placeholder="请输入配置名称" v-model="cityT">
				</el-input> -->&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;">
				<span>选手数量：</span>
				<el-input style="width: 200px;" @keydown.enter.native="Notice" placeholder="请输入选手数量" v-model="advanceNumT">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;">
				<span>第几轮比赛：</span>
				<el-input style="width: 200px;" @keydown.enter.native="Notice" placeholder="请输入第几轮比赛" v-model="pkNumT">
				</el-input>&nbsp;&nbsp;
			</div>
			<el-button style='margin: 10px 0;' size="mini" type="primary" icon="document" @click="Notice">查询</el-button>
			<el-button style='margin: 10px 0;' size="mini" type="primary" plain @click="clearBtn">重置</el-button>
			<el-button style='margin: 10px 0;' :disabled="!isAuth('travel:add')" size="mini" type="primary"
				icon="document" @click="addNotice">添加</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.list">
			<el-table-column fixed prop="activityPkConfigId" label="编号" width="50">
			</el-table-column>
			<el-table-column prop="activityPkConfigName" label="配置名称">
			</el-table-column>
			<el-table-column prop="advanceNum" label="选手数量">
			</el-table-column>
			<el-table-column prop="roundNum" label="比赛场次">
			</el-table-column>
			<el-table-column prop="activityRound1Num" label="选手1(蓝方)来源场次">
			</el-table-column>
			<el-table-column prop="round1Type" label="选手1(蓝方)来源胜败">
				<template slot-scope="scope">
					<div v-if="scope.row.round1Type==1">胜者</div>
					<div v-if="scope.row.round1Type==2">败者</div>
				</template>
			</el-table-column>
			<el-table-column prop="activityRound2Num" label="选手2(红方)来源场次">
			</el-table-column>
			<el-table-column prop="round2Type" label="选手2(红方)来源胜败">
				<template slot-scope="scope">
					<div v-if="scope.row.round2Type==1">胜者</div>
					<div v-if="scope.row.round2Type==2">败者</div>
				</template>
			</el-table-column>
			<el-table-column prop="isBracket" label="当前分组">
				<template slot-scope="scope">
					<div v-if="scope.row.isBracket==1">胜者组</div>
					<div v-if="scope.row.isBracket==2">败者组</div>
					<div v-if="scope.row.isBracket==3">决赛组</div>
				</template>
			</el-table-column>
			<el-table-column prop="pkNum" label="第几轮比赛">
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间">
			</el-table-column>
			<el-table-column label="操作" width="180">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" :disabled="!isAuth('travel:update')"
						@click="amendBanner(scope.row)">修改
					</el-button>
					<el-button size="mini" type="danger" :disabled="!isAuth('travel:delete')"
						@click="deletes(scope.row)">删除
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
			</el-pagination>
		</div>
		<el-dialog :title="title" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">配置名称：</span>
				<el-input style="width:50%;" v-model="activityPkConfigName" placeholder="请输入配置名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选手数量：</span>
				<el-input style="width:50%;" v-model="advanceNum" type="number" min="0" placeholder="请输入选手数量"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">比赛场次：</span>
				<el-input style="width:50%;" v-model="roundNum" type="number" min="0" placeholder="请输入比赛场次"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选手1(蓝方)来源场次：</span>
				<el-input style="width:50%;" v-model="activityRound1Num" type="number" min="0" placeholder="请输入选手1(蓝方)来源场次"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选手1(蓝方)来源胜败：</span>
				<el-radio-group v-model="round1Type">
					<el-radio :label="1">胜者</el-radio>
					<el-radio :label="2">败者</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选手2(红方)来源场次：</span>
				<el-input style="width:50%;" v-model="activityRound2Num" type="number" min="0" placeholder="请输入选手2(红方)来源场次"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选手2(红方)来源胜败：</span>
				<el-radio-group v-model="round2Type">
					<el-radio :label="1">胜者</el-radio>
					<el-radio :label="2">败者</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">当前分组：</span>
				<el-radio-group v-model="isBracket">
					<el-radio :label="1">胜者组</el-radio>
					<el-radio :label="2">败者组</el-radio>
					<el-radio :label="3">决赛组</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">第几轮比赛：</span>
				<el-input style="width:50%;" v-model="pkNum" type="number" min="0" placeholder="请输入第几轮比赛"></el-input>
			</div>
			
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				page1: 1,
				size1: 10,
				tableDataLoading: true,
				dialogFormVisible: false,
				tableData: [],
				tableDataY: {},
				city: '',
				busKmMoney: '',
				busStartingFare:'',
				busStartingKm:'',
				taxiStartingFare:'',
				taxiStartingKm:'',
				taxiKmMoney:'',
				
				activityPkConfigId: 1,
				activityPkConfigName: "", //配置名称
				advanceNum: 1, //选手数量 比如 8、16
				roundNum: 1, //比赛场次 列如 9 10
				activityRound1Num: 1, //选手1(蓝方)来源场次
				round1Type: 1, //选手1(蓝方)胜败 1胜者 2败者
				activityRound2Num: 1, //选手2(红方)来源场次
				round2Type: 1, //选手2(红方)胜败 1胜者 2败者
				isBracket: 1, //当前分组 1胜者组 2败者组 3决赛组
				pkNum: 1, //第几轮比赛
				
				
				
				tripId: '',
				giveNum: '',
				couponId: '',
				couponName: '',
				sort: '',
				payClassifyId: '',
				title: '添加',
				dialogFormVisible4: false,
				cityT:'',
				advanceNumT:'',
				pkNumT:'',
				tableDataT:[],
			}
		},
		methods: {
			dataSelectT() {
				// this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('activityPkConfig/selectActivityPkConfigName'),
					method: 'get',
					params: this.$http.adornParams({
						// 'page': this.page,
						// 'limit': this.limit,
						// 'activityPkConfigName':this.cityT,
						// 'advanceNum':this.advanceNumT,
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						// this.tableDataLoading = false
						let returnData = data.data;
						this.tableDataT = returnData;
						if(this.tableDataT.length>0){
							this.cityT = this.tableDataT[0]
						}
						this.dataSelect()
					}
			
				})
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('activityPkConfig/selectActivityPkConfigList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'activityPkConfigName':this.cityT,
						'advanceNum':this.advanceNumT,
						'pkNum':this.pkNumT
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
			
			Notice() {
				this.page = 1
				this.dataSelect()
			},
			clearBtn(){
				this.page = 1
				if(this.tableDataT.length>0){
					this.cityT = this.tableDataT[0]
				}
				this.advanceNumT = ''
				this.pkNumT = ''
				this.dataSelectT()
			},
			addNotice() {
				this.title = '添加'
				this.activityPkConfigId = ''
				this.activityPkConfigName = ''
				this.advanceNum = ''
				this.roundNum = ''
				this.activityRound1Num = ''
				this.round1Type = 1
				this.activityRound2Num = ''
				this.round2Type = 1
				this.isBracket = 1
				this.pkNum = ''
				this.dialogFormVisible = true
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			// 添加/修改
			addNoticeTo() {
				
				if (this.activityPkConfigName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入配置名称',
						type: 'warning'
					});
					return
				}
				if (this.advanceNum === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入选手数量',
						type: 'warning'
					});
					return
				}
				if (this.roundNum === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入比赛场次',
						type: 'warning'
					});
					return
				}
				if (this.activityRound1Num === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入选手1(蓝方)来源场次',
						type: 'warning'
					});
					return
				}
				if (this.activityRound2Num === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入选手2(红方)来源场次',
						type: 'warning'
					});
					return
				}
				if (this.pkNum === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入第几轮比赛',
						type: 'warning'
					});
					return
				}
				
				
				
				if (this.title == '添加') {
					var url = 'activityPkConfig/insertActivityPkConfig'
				} else {
					var url = 'activityPkConfig/updateActivityPkConfig'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'activityPkConfigId':this.activityPkConfigId,
						'activityPkConfigName': this.activityPkConfigName,
						'advanceNum': this.advanceNum,
						'roundNum': this.roundNum,
						'activityRound1Num': this.activityRound1Num,
						'round1Type': this.round1Type,
						'activityRound2Num': this.activityRound2Num,
						'round2Type': this.round2Type,
						'isBracket': this.isBracket,
						'pkNum': this.pkNum,
					})
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
						
								this.dataSelect()
							}
						})
					}else{
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
							}
						})
					}
					
				})
			},
			// 修改
			amendBanner(rows) {
				this.title = '修改'
				this.activityPkConfigId = rows.activityPkConfigId
				this.activityPkConfigName = rows.activityPkConfigName
				this.advanceNum = rows.advanceNum
				this.roundNum = rows.roundNum
				this.activityRound1Num = rows.activityRound1Num
				this.round1Type = rows.round1Type
				this.activityRound2Num = rows.activityRound2Num
				this.round2Type = rows.round2Type
				this.isBracket = rows.isBracket
				this.pkNum = rows.pkNum
				this.dialogFormVisible = true
			},
			//删除一级
			deletes(row) {
				let delid = row.activityPkConfigId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`activityPkConfig/deleteActivityPkConfig?activityPkConfigId=${delid}`),
						method: 'post',
						params: this.$http.adornParams({})
					}).then(({
						data
					}) => {
						if(data.code==0){
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}else{
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {
								}
							})
						}
						
					})
				}).catch(() => {})
			},
		},
		mounted() {
			this.dataSelectT()
		}
	}
</script>

<style>
</style>
