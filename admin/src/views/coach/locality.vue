<template>
	<div>
		<el-tabs v-model="activeName" @tab-click="handleClick">
			<!-- 项目列表 -->
			<el-tab-pane label="PK赛列表" name="third">
				
				<div style="position: relative;display: inline-block;margin:5px;">
					<span>状态：</span>
					<el-select v-model="statusP" style="width:150px;margin-left: 10px;" @change="phoneSelect1()">
						<el-option v-for="item in statussP" :key="item.value" :label="item.title" :value="item.id">
						</el-option>
					</el-select>&nbsp;&nbsp;&nbsp;
				</div>
				<div style="position: relative;display: inline-block;margin:5px;">
					<span>选手:</span>
					<el-input style="width: 150px;" @keydown.enter.native="phoneSelect1" placeholder="请输入选手"
						v-model="applyNameP">
					</el-input>&nbsp;&nbsp;
				</div>
				<div style="position: relative;display: inline-block;margin:5px;">
					<span>选手电话:</span>
					<el-input style="width: 200px;" @keydown.enter.native="phoneSelect" placeholder="请输入选手电话"
						v-model="applyPhoneT">
					</el-input>&nbsp;&nbsp;
				</div>
				<div style="position: relative;display: inline-block;margin:5px;">
					<span>比赛名称:</span>
					<el-input style="width: 150px;" @keydown.enter.native="phoneSelect1" placeholder="请输入比赛名称" v-model="matchNameP">
					</el-input>&nbsp;&nbsp;
				</div>
				<el-button style="margin:10px;" size="mini" type="primary" icon="document" @click="phoneSelect1">查询
				</el-button>
				<el-button style="margin:10px;" size="mini" type="primary" icon="document" @click="cleans3" plain>重置
				</el-button>
				<el-table v-loading="tableDataLoading" :data="tableData.list" height="600px">
					<el-table-column prop="activityPkId" label="编号" width="80" fixed="left">
					</el-table-column>
					<el-table-column prop="matchName" label="比赛名称" fixed="left" width="150">
					</el-table-column>
					<el-table-column prop="pkType" label="对战类型" width="100">
						<template slot-scope="scope">
							<span v-if="scope.row.pkType==1">正赛（双败淘汰)</span>
							<span v-else>海选赛（单败）</span>
						</template>
					</el-table-column>
					<el-table-column prop="isBracket" label="正赛类型" width="100">
						<template slot-scope="scope">
							<span v-if="scope.row.isBracket==1">胜者组</span>
							<span v-if="scope.row.isBracket==2">败者组</span>
							<span v-if="scope.row.isBracket==3">最终组</span>
						</template>
					</el-table-column>
					<el-table-column prop="applyName" label="选手1(蓝方)" fixed="left">
						<template slot-scope="scope">
							　<span style="color: #3E8EF7;">{{scope.row.applyName}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="applyAvatar" label="选手1头像">
						<template slot-scope="scope">
							<div v-if="scope.row.applyAvatar">
								<div v-for="(item,index) in scope.row.applyAvatar.split(',')" :key="index"
									style="display: inline-block; margin: 3px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: auto" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="applyPhone" label="选手1电话">
					</el-table-column>
					<el-table-column prop="applyName2" label="选手2(红方)" fixed="left">
						<template slot-scope="scope">
							　<span style="color: #f56c6c;">{{scope.row.applyName2}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="applyAvatar2" label="选手2头像">
						<template slot-scope="scope">
							<div v-if="scope.row.applyAvatar2">
								<div v-for="(item,index) in scope.row.applyAvatar2.split(',')" :key="index"
									style="display: inline-block; margin: 3px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: auto" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="applyPhone2" label="选手2电话">
					</el-table-column>
					<el-table-column prop="matchResult" label="比赛局数">
					</el-table-column>
					<el-table-column prop="pkNum" label="当前轮次">
					</el-table-column>
					<el-table-column prop="roundNum" label="比赛序号">
					</el-table-column>
					<el-table-column prop="matchTime" label="比赛时间">
					</el-table-column>
					<el-table-column prop="pkDetails" label="比赛信息" width="300">
						<template slot-scope="scope">
							<el-popover placement="top-start" title="" trigger="hover">
								<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
									slot="reference">
									<div v-if="scope.row.pkDetails&&scope.row.pkDetails.length>0">
										<div v-for="(item,index) in scope.row.pkDetails" :key="index" v-if="index==0"
											style="box-shadow: 0px 0px 5px rgba(168, 167, 167, 0.5);margin: 5px;border: 1xp solid #efefef;padding: 5px;">
											<span v-for="(item1,index1) in item.split(',')" :key="index1">
												
												<div v-if="item1 ==scope.row.activityApply1Id.toString()" style="color: #3E8EF7;">
													胜者：{{scope.row.applyName}} </div>
												<div v-if="item1==scope.row.activityApply2Id.toString()" style="color: #f56c6c;">
													胜者：{{scope.row.applyName2}} </div>
												<div v-if="index1==1">时间：{{item1}}</div>
											</span>
										</div>
										<div v-if="scope.row.pkDetails.length>1">···</div>
									</div>
								</div>
								<div style="width: 400px;">
									<div v-if="scope.row.pkDetails&&scope.row.pkDetails.length>0">
										<div v-for="(item,index) in scope.row.pkDetails" :key="index"
											style="box-shadow: 0px 0px 5px rgba(168, 167, 167, 0.5);margin: 10px;border: 1xp solid #efefef;padding: 5px;">
											<span v-for="(item1,index1) in item.split(',')" :key="index1">
												
												<div v-if="item1 ==scope.row.activityApply1Id.toString()" style="color: #3E8EF7;">
													胜者：{{scope.row.applyName}} </div>
												<div v-if="item1==scope.row.activityApply2Id.toString()" style="color: #f56c6c;">
													胜者：{{scope.row.applyName2}} </div>
												<div v-if="index1==1">时间：{{item1}}</div>
											</span>
										</div>
									</div>
								</div>
							</el-popover>
						</template>
					</el-table-column>
					<el-table-column prop="activityApply1IdCount" label="选手1 赢的场次">
					</el-table-column>
					<el-table-column prop="activityApply2IdCount" label="选手2 赢的场次">
					</el-table-column>
					<el-table-column prop="status" label="状态" fixed="right">
						<template slot-scope="scope">
							<span v-if="scope.row.status==1">待开始</span>
							<span v-if="scope.row.status==2">进行中</span>
							<span v-if="scope.row.status==3">已结束</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column>
					<!-- <el-table-column label="操作" prop="id" width="180" fixed='right'>
						<template slot-scope="scope">
							<el-button size="mini" type="primary" style="margin: 5px;" @click="jiazhongBtn(scope.row)">PK列表
							</el-button>
							<el-button size="mini" type="danger" style="margin: 5px;" :disabled="!isAuth('locality:delete')"
								@click="classdelete(scope.row)">删除
							</el-button>
						</template>
					</el-table-column> -->
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane>
			
			<!-- 添加、修改胜败 -->
			<el-dialog title="修改胜败结果" :visible.sync="dialogFormVisibleJzA" center>
				
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">胜者：</span>
					<el-radio-group v-model="winnerId">
						<el-radio :label="activityPkData.activityApply1Id">{{activityPkData.applyName}}</el-radio>
						<el-radio :label="activityPkData.activityApply2Id">{{activityPkData.applyName2}}</el-radio>
					</el-radio-group>
				</div>

				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleJzA = false">取 消</el-button>
					<el-button type="primary" @click="refusetoJz()">确 定</el-button>
				</div>
			</el-dialog>
			
		</el-tabs>
	</div>
</template>

<script>
	
	export default {
		
		data() {
			return {
				
				page: 1,
				limit: 10,
				title: '',
				activeName: 'third',
				tableDataLoading: true,
				tableData: {},
				citys: '',
				dialogFormVisibleJz:false,
				classifyId:'',
				tableDataJz:{},
				tableDataLoadingJz:false,
				dialogFormVisibleJzA:false,
				pageJ: 1,
				limitJ: 10,
				ordersTypeT:'',
				activityId:'',
				activityPkData:{},
				winnerId:'',
				activityPkId:'',
				userNameP:'',
				statusP:'',
				applyNameP:'',
				matchNameP:'',
				applyPhoneT:'',
				statussP: [{ //1待开始 2进行中 3已结束 
						id: '',
						title: '全部'
					},
					{
						id: 1,
						title: '待开始'
					},
					{
						id: 2,
						title: '进行中'
					},
					{
						id: 3,
						title: '已结束'
					},
				],
				
			}
		},
		methods: {
			
			
			handleSizeChange(val) {
				this.limit = val
				this.classSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.classSelect()
			},
			
			handleClick(tab, event) {
				
				this.page = 1
				
				if (tab._props.label == 'PK赛列表') {

					this.classSelect()
				}
			},

			
			// 查询
			phoneSelect1() {
				this.page = 1
				this.classSelect()
			},
			// 重置
			cleans3() {
				this.statusP = ''
				this.applyNameP = ''
				this.applyPhoneT = ''
				this.matchNameP = ''
				this.page = 1
				this.classSelect()
			},
			
			
			// 详情跳转
			updatesvideo(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			
			// 获取PK赛事 列表 
			classSelect() {
				this.$http({
					url: this.$http.adornUrl('activityPk/selectActivityPkList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'status':this.statusP,
						'applyName': this.applyNameP,
						'applyPhone': this.applyPhoneT,
						'search': '',
						'matchName': this.matchNameP,
						'activityId':'',
						
						
					})
				}).then(({
					data
				}) => {
					console.log('', data)
					if (data.code == 0) {
						this.tableDataLoading = false
						if (data.data.list.length > 0) {
							for (var i in data.data.list) {
								if (data.data.list[i].pkDetails) {
									var arr = data.data.list[i].pkDetails.split(';')
									data.data.list[i].pkDetails = arr
								}
							}
						}
						let returnData = data.data
						this.tableData = returnData

					} else {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: data.msg,
							type: 'warning'
						});
					}
				})
			},
			
			// 删除
			classdelete(row) {
				let delid = row.massageTypeId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('artificer/deleteMassageType'),
						method: 'post',
						params: this.$http.adornParams({
							'massageTypeId': row.massageTypeId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.classSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}

					})
				}).catch(() => {})
			},
			
			
			// 修改 弹框
			jiazhongBtn(row){
				this.activityId = row.activityId
				this.classSelectJz()
				this.dialogFormVisibleJz = true
			},
			
			// 获取加钟项目数据
			classSelectJz() {
				this.$http({
					url: this.$http.adornUrl('activityPk/selectActivityPkList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageJ,
						'limit': this.limitJ,
						'activityId':this.activityId,
						'status': '',
						'applyName': '',
						'applyPhone': '',
						'matchName': '',
						'search': ''
					})
				}).then(({
					data
				}) => {
					console.log('', data)
					if (data.code == 0) {
						this.tableDataLoadingJz = false
						let returnData = data.data
						this.tableDataJz = returnData

					} else {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: data.msg,
							type: 'warning'
						});
					}
				})
			},
			
			// 提交修改、添加赛事结果
			refusetoJz() {
				
				if (this.winnerId == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择胜者',
						type: 'warning'
					})
					return
				}
				
				this.$http({
					url: this.$http.adornUrl('activityPk/updateActivityPkDetails'),
					method: 'post',
					params: this.$http.adornParams({
					// data: this.$http.adornData({
						'activityPkId': this.activityPkId,
						'winnerId': this.winnerId,
						
					})
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.dialogFormVisibleJzA = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.classSelectJz()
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
			
			
		},
		mounted() {
			this.classSelect()
		}
	}
</script>

<style>
	.customWidth {
		width: 80% !important;
	}

	.adver_main.box {
		display: block;
		max-width: 100%;
		text-align: center;
		border: 1px dotted rgba(67, 79, 103, .4);
	}

	.cards {
		padding: 0 8px;
		margin-bottom: 15px;
	}

	.adver_main.box a {
		display: flex;
		justify-content: center;
		height: 150px;
		line-height: 150px;
		text-decoration: none
	}

	.bannerManin {
		border: 1px solid #e8e8e8;
		font-size: 14px;
		padding: 0 24px;
		display: flex;
		justify-content: center;
		align-items: center;
		height: 113px;
		color: rgba(0, 0, 0, .65);
	}

	.bannerManin span {
		display: inline-block;
		margin-left: 5px;
	}

	.bannerManin img {
		width: 48px;
		height: 48px;
		border-radius: 50%;
	}

	.bannerbtn {
		display: flex;
		border-top: none !important;
		border: 1px solid #e8e8e8;
		padding: 11px;
		font-size: 14px;
		color: #3E8EF7;
	}

	.bannerbtn a {
		flex: 1;
		text-align: center;
		color: #3E8EF7 !important;
		text-decoration: none;
	}

	.imgs {
		position: relative;
		border-radius: 6px;
		width: 148px;
		height: 148px;
		margin-right: 10px;
		display: inline-block;
	}

	.dels {
		position: absolute;
		top: 0;
		left: 0;
		display: none;
	}

	.dels .el-icon-delete {
		line-height: 148px;
		padding-left: 58px;
		font-size: 25px;
		color: #fff;
	}

	.imgs:hover .dels {
		width: 100%;
		height: 100%;
		background: #000;
		display: block;
		opacity: 0.5;
	}

	.bqList {
		padding: 4px 14px;
		margin: 4px;
		border: 1px solid #efefef;
		font-size: 12px;
		color: #999;
		border-radius: 4px;
		margin-right: 15px;
	}

	.delss {
		display: none;
		position: relative;
	}

	.delss .el-icon-delete {
		position: absolute;
		top: 0;
	}

	.bqList:hover .delss {
		display: initial;
		opacity: 0.5;

	}

	.tj {
		padding: 6px !important;
		margin: 4px;
		font-size: 12px;
		border: 1px solid #ccc;
		border-radius: 4px;
	}
	
	
	.baquang{
		display: inline-block;
		border: 1px solid #999;
		border-radius: 5px;
		height: 50px;
		width: 60px;
		margin: 10px 38px;
		text-align: center;
		overflow-wrap: break-word;
		box-shadow: 0px 0px 10px rgba(6, 6, 6, 0.5);
		
	}
	.siqiang{
		display: inline-block;
		border: 1px solid #999;
		border-radius: 5px;
		height: 50px;
		width: 60px;
		margin: 10px 108px;
		text-align: center;
		overflow-wrap: break-word;
		box-shadow: 0px 0px 10px rgba(6, 6, 6, 0.5);
	}
	.liangqiang{
		display: inline-block;
		border: 1px solid #999;
		border-radius: 5px;
		height: 50px;
		width: 60px;
		margin: 10px 250px;
		text-align: center;
		overflow-wrap: break-word;
		box-shadow: 0px 0px 10px rgba(6, 6, 6, 0.5);
	}
	.yiqiang{
		display: inline-block;
		border: 1px solid #999;
		border-radius: 5px;
		height: 50px;
		width: 60px;
		margin: 10px 520px;
		text-align: center;
		overflow-wrap: break-word;
		box-shadow: 0px 0px 10px rgba(6, 6, 6, 0.5);
	}
	.baquang1{
		display: inline-block;
		margin:   10px 35px;
	}
	.baquang2{
		display: inline-block;
		margin:  10px 18px;
	}
	.siqiang1{
		display: inline-block;
		margin:   10px 150px;
	}
	.siqiang2{
		
		margin:   10px 30px;
	}
	.liangqiang1{
		display: inline-block;
		margin:   10px 35px;
	}
	.liangqiang2{
		margin:   10px 80px;
	}
	
</style>
