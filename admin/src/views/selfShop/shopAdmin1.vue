<template>
	<div>
		<div style="font-size:18px;margin-bottom: 15px;">
			<a href="#" @click="prev" style="text-decoration:none;font-size: 14px;">
				<icon-svg name="jiantou" style="width: 1.2em;height: 1.2em;position: relative;top: 0.3em;"></icon-svg>
				返回
			</a>
			<span style="display: inline-block;margin: 0 15px;color: #D9D9D9;">|</span>
			<span>商品列表</span>
		</div>
		<div style="margin:2% 0;display: inline-block;">
			<span>商品标题：</span>
			<el-input style="width: 150px;" @keydown.enter.native="select" clearable placeholder="请输入商品标题"
				v-model="title"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
			<span>商品类型：</span>
			<el-cascader style="width:150px;" v-model="value" :options="classDatas" :show-all-levels="false"
				:change-on-select="true" :props="{ expandTrigger: 'hover' }" @change="handleChange">
			</el-cascader>&nbsp;&nbsp;&nbsp;&nbsp;
			<span>商品状态：</span>
			<el-select v-model="status" placeholder="请选择商品状态" style="width:150px;" @change="select(status)">
				<el-option v-for="item in statusmain" :key="item.value" :label="item.label" :value="item.value">
				</el-option>
			</el-select>&nbsp;&nbsp;&nbsp;&nbsp;
		</div>
		<div style="display: inline-block;">
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="select">查询
			</el-button>
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleans">重置
			</el-button>
			<el-button style='margin-left:15px;' :disabled="!isAuth('shopAdmin:add')" size="mini" type="primary"
				icon="document" @click="addShop">发布商品</el-button>
			<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="refresh">刷新
			</el-button>
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.data">
			<el-table-column fixed prop="id" label="编号" width="80">
			</el-table-column>
			<el-table-column fixed prop="goods_image" label="商品图片">
				<template slot-scope="scope">
					<img :src="scope.row.goods_image" alt="" width="60" height="60">
				</template>
			</el-table-column>
			<el-table-column prop="type" label="商品类型">
				<template slot-scope="scope">
					<span v-if="scope.row.type == null ">无数据</span>
					<span v-else>{{scope.row.type.name}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="title" label="商品标题" width="200">
			</el-table-column>
			<el-table-column prop="goods_money" label="商品原价">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{scope.row.goods_money.old_price | numFilter}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="price" label="商品价格">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{scope.row.goods_money.new_price | numFilter}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="memberPrice" label="会员价格">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{scope.row.goods_money.vip_price | numFilter}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="commissionPrice" label="佣金">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{scope.row.goods_money.com_price | numFilter}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="commissionPrice" label="积分">
				<template slot-scope="scope">
					<span style="color: #f56c6c;">{{scope.row.goods_jifen | numFilter}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="goods_sales" label="商品销量">
			</el-table-column>
			<el-table-column prop="goods_money.buy_reason" label="必买理由" width="200">
			</el-table-column>
			<el-table-column label="精选好物" width="120">
				<template slot-scope="scope">
					<span v-if="scope.row.is_jingxuan == 0">否</span>
					<span v-if="scope.row.is_jingxuan == 1">是</span>
				</template>
			</el-table-column>
			<el-table-column label="首页商品" width="120">
				<template slot-scope="scope">
					<span v-if="scope.row.is_index== 0">否</span>
					<span v-if="scope.row.is_index == 1">是</span>
				</template>
			</el-table-column>
			<el-table-column label="每日推荐" width="120">
				<template slot-scope="scope">
					<span v-if="scope.row.is_tuijian== 0">否</span>
					<span v-if="scope.row.is_tuijian == 1">是</span>
				</template>
			</el-table-column>
			<el-table-column prop="is_fahuo" label="是否需要发货" width="150">

			</el-table-column>
			<el-table-column prop="createtime" label="创建时间" width="160">
			</el-table-column>
			<el-table-column fixed='right' label="上下架">
				<template slot-scope="scope">
					<el-switch v-model="scope.row.status" @change="change(scope.row.id)" :active-value="openValue"
						:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
					</el-switch>
				</template>
			</el-table-column>
			<el-table-column prop="status" label="商品状态" fixed="right">
				<template slot-scope="scope">
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status === 1 ">上架</span>
					<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status === 2 ">下架</span>
				</template>
			</el-table-column>

			<el-table-column fixed="right" label="操作" width="180">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" @click="discuss(scope.$index, scope.row)">商品评价
					</el-button>
					<el-button size="mini" type="primary" :disabled="!isAuth('shopAdmin:update')"
						@click="shopUpdates(scope.$index, scope.row)">修改
					</el-button>
					<!-- <el-button
	  		        size="mini"
	  		        type="danger"
                :disabled="!isAuth('shopAdmin:delete')"
	  		        @click="shopdeletes(scope.row)">删除
	  		      </el-button> -->
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
				layout="total,sizes, prev, pager, next" :total="tableData.total">
			</el-pagination>
		</div>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 10,
				// page:1,
				pagelist: [],
				openValue: 1,
				closeValue: 2,
				id: '',
				img: '',
				title: '',
				type: '',
				typeId: '',
				readonly: true,
				merchants: '',
				price: '',
				memberPrice: '',
				originalPrice: '',
				sales: '',
				status: 'all',
				status2: '',
				descrition: '',
				totalnum: 0,
				imgUrl: '',
				linkUrl: '',
				value: [],
				classDatas: [],
				form1: {
					id: '',
					title: '',
					img: '',
					typeId: '',
					merchants: '',
					price: '',
					memberPrice: '',
					status: '',
					sales: '',
					descrition: '',
					originalPrice: '',
					createAt: ''
				},
				statusmain: [{
						value: 'all',
						label: '全部'
					},
					{
						value: 1,
						label: '上架'
					},
					{
						value: 2,
						label: '下架'
					}
				],
				statusmain2: [{
						value: 1,
						label: '上架'
					},
					{
						value: 2,
						label: '下架'
					}
				],
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				typeDatas: [],
				advertData: [],
				tableData: [],
			}
		},
		filters: {
			numFilter(value) {
				let realVal = ''
				if (!isNaN(value) && value !== '') {
					// 截取当前数据到小数点后三位
					let tempVal = parseFloat(value).toFixed(3)
					realVal = tempVal.substring(0, tempVal.length - 1)
				} else {
					realVal = '--'
				}
				return realVal
			}
		},
		computed: {
			page() {
				this.pagelist = this.$store.state.common.pagelist;
				var page = 1;
				for (let val of this.pagelist) {
					if (val.router == "shopAdmin") {
						page = val.page;
					}
				}
				return page;
			}
		},
		methods: {
			// 上下架
			change(id) {
				this.$http({
					url: this.$http.adornUrl2('/goods/updateStatus'),
					method: 'get',
					params: this.$http.adornParams({
						'goodsId': id
					})
				}).then(({
					data
				}) => {
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
					})
				})
			},
			// 刷新
			refresh() {
				this.shopSelect()
			},
			handleChange(value) {
				this.value.forEach(element => {
					this.typeId = element;
				});
			},

			handleAvatarSuccess(file) {
				this.img = file.data;
			},
			handleAvatarSuccess2(file) {
				this.form1.img = file.data;
			},
			handleSizeChange(val) {
				this.size = val;
				this.shopSelect()
			},
			handleCurrentChange(val) {
				// this.page = val;
				for (let item of this.pagelist) {
					if (item.router == "shopAdmin") {
						item.page = val;
					}
				}
				this.$store.commit("common/updataPage", this.pagelist);
				this.shopSelect()
			},
			//搜索
			select() {
				// this.page = 1
				for (let item of this.pagelist) {
					if (item.router == "shopAdmin") {
						item.page = 1;
					}
				}
				this.$store.commit("common/updataPage", this.pagelist);
				this.size = 10
				this.shopSelect()
			},
			// 重置
			cleans() {
				this.title = ''
				this.status = 'all'
				this.typeId = ''
				this.value = []
				this.shopSelect()
			},
			//发布商品
			addShop() {
				this.$router.push({
					path: '/shopPublish'
				})
			},
			// 修改商品
			shopUpdates(index, rows) {
				this.$router.push({
					path: '/shopAmend',
					query: {
						id: rows.id
					}
				});
			},
			// 商品评价跳转
			discuss(index, rows) {
				this.$router.push({
					path: '/discuss',
					query: {
						goodsId: rows.id
					}
				});
			},
			// 删除商品
			shopdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
				 confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl2('/goods/delete'),
						method: 'get',
						params: this.$http.adornParams({
							'id': row.id
						})
					}).then(({
						data
					}) => {
					 this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.shopSelect()
							}
						})
					})
				}).catch(() => {})
			},
			// 获取商品数据
			shopSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl2('/admin/goods/goods_list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'num': this.size,
						'search_title': this.title,
						'search_goods_cate': this.typeId,
						'status': this.status
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 商品分类
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl2('/admin/goods/goods_cate'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.classDatas = returnData
				})
			},
			// 返回上一级
			prev() {
				this.$router.back()
			},
		},
		mounted() {
			this.title = this.$route.query.title
			console.log('标题：', this.title)
			this.shopSelect()
			this.dataSelect()
		},
		watch: {
			'$route': 'title',
			'$route': 'shopSelect'
		}
	};
</script>

<style>

</style>
