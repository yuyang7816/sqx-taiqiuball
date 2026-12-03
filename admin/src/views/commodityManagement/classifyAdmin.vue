<template>
	<div>
		<div style="font-size:18px;margin-bottom: 15px;">
			<a href="#" @click="prev" style="text-decoration:none;font-size: 14px;">
				<icon-svg name="jiantou" style="width: 1.2em;height: 1.2em;position: relative;top: 0.3em;"></icon-svg>
				返回
			</a>
			<span style="display: inline-block;margin: 0 15px;color: #D9D9D9;">|</span>
			<span>商品分类</span>
		</div>
		<div style="float: right;margin-right:2%;">
			<el-button icon="document" size="mini" style="margin: 10px 0;" plain
				type="primary" @click="Notice">刷新</el-button>
			<el-button :disabled="!isAuth('shopsListSm:add')" icon="document" size="mini" style="margin: 10px 0;"
				type="primary" @click="addNotice">添加分类</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="typeDatas" row-key="id">
			<el-table-column label="编号" prop="classifyId">
			</el-table-column>
			<el-table-column label="名称" prop="classifyName">
			</el-table-column>
			<el-table-column label="操作" width="180">
				<template slot-scope="scope">
					<el-button :disabled="!isAuth('shopsListSm:update')" size="mini" type="primary"
						@click="updates(scope.$index, scope.row)">修改
					</el-button>
					<el-button :disabled="!isAuth('shopsListSm:delete')" size="mini" type="danger"
						@click="deletes(scope.row)">
						删除
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<!-- 添加分类 -->
		<el-dialog :visible.sync="dialogFormVisible" center :title="titles">

			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">分类名称：</span>
				<el-input v-model="classifyName" placeholder="请输入分类名称" style="width:50%;"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="releasNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>

	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 5,
				page: 1,
				classifyId: '',
				classifyName: '',
				tableDataLoading: false,
				dialogFormVisible: false,
				typeDatas: [],
				titles: '添加',
				shopId: '',
			}
		},
		methods: {

			// 添加分类弹框
			addNotice() {
				this.dialogFormVisible = true
				this.titles = '添加'
				this.classifyId = ''
				this.classifyName = ''
				this.classSelect()
			},
			// 添加分类
			releasNoticeTo() {
				if (this.classifyName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入分类名称',
						type: 'warning'
					})
					return
				}
				if (this.titles == '添加') {
					var url = 'admin/takeoutGoods/insertClassify'
				}
				if (this.titles == '修改') {
					var url = 'admin/takeoutGoods/updateClassify'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'classifyId': this.classifyId,
						'classifyName': this.classifyName,
						'shopId': this.shopId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {

								this.dataSelect()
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
			},
			// 修改弹框
			updates(index, rows) {
				this.classifyId = rows.classifyId
				this.classifyName = rows.classifyName
				this.titles = '修改'
				this.dialogFormVisible = true

			},

			// 删除分类
			deletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/takeoutGoods/deleteClassify'),
						method: 'get',
						params: this.$http.adornParams({
							'classifyId': row.classifyId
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
									this.dataSelect()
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
			// 获取分类数据
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/takeoutGoods/selectAllClassify'),
					method: 'get',
					params: this.$http.adornParams({
						'shopId': this.shopId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.typeDatas = returnData
				})
			},
			Notice(){
				this.dataSelect()
			},
			// 返回上一级
			prev() {
				this.$router.back()
			},
		},
		mounted() {
			this.shopId = this.$route.query.shopId
			this.dataSelect()
		}
	}
</script>

<style>

</style>