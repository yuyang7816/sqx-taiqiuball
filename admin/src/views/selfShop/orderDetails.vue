<template>
	<div style="width: 100%;">
		<el-row>
			<el-col :span="15">
				<el-row class="item_left">
					<el-col :span="24">
						<h3>订单信息:</h3>
						<el-row class="order_item">
							<el-col :span="16">
								<span>订单号:</span>
								<span style="color: red;">{{tableData.ordersNo}}</span>
							</el-col>
							<el-col :span="8">
								<span>订单备注:</span>
								<span style="color: red; word-break:break-all;">{{tableData.remark?tableData.remark:'未填写'}}</span>
							</el-col>
						</el-row>
						<el-row class="order_item">
							<el-col :span="16">
								<span>订单状态:</span>
								<span v-if="tableData.status == 1" style="color: #4f9dec;">待支付</span>
								<span v-if="tableData.status == 2" style="color: #4f9dec;">待使用</span>
								<span v-if="tableData.status == 3" style="color: #4f9dec;">使用中</span>
								<span v-if="tableData.status == 4" style="color: #4f9dec;">已完成</span>
								<span v-if="tableData.status == 5" style="color: #4f9dec;">已取消</span>
								<span v-if="tableData.status == 6" style="color: #4f9dec;">待评价 </span>
								<span v-if="tableData.status == 7" style="color: #4f9dec;">已退款</span>
								<span v-if="tableData.status == 8" style="color: #4f9dec;">已失效
									(<span
										style="color: red;">*失效时间：{{tableData.expired_time |formatDate}}</span>)</span>
							</el-col>
							<el-col :span="8">
								<span>支付方式:</span>
								<span style="color: #4f9dec;" v-if="tableData.payWay === 1">微信</span>
								<span style="color: #4f9dec;" v-if="tableData.payWay === 2">支付宝</span>
								<span style="color: #4f9dec;" v-if="tableData.payWay === 3 ">零钱</span>
							</el-col>
						</el-row>
						<el-row class="order_item">
							<el-col :span="16">
								<span>创建时间:</span>
								<span>{{tableData.createTime}}</span>
							</el-col>
							<el-col :span="8">
								<span>付款时间:</span>
								<span>{{tableData.payTime?tableData.payTime : '未付款'}}</span>
							</el-col>
						</el-row>
						<el-row class="order_item">
							<el-col :span="16">
								<span>预留姓名:</span>
								<span>{{tableData.userName}}</span>
							</el-col>
							<el-col :span="8">
								<span>预留电话:</span>
								<span>{{tableData.phone?tableData.phone:'未填写'}}</span>
							</el-col>
						</el-row>
						<el-row class="order_item">
							<el-col :span="16">
								<span>续单时长:</span>
								<span>{{tableData.addHour}}</span>
							</el-col>
							<el-col :span="8">
								<span>续单金额:</span>
								<span>{{tableData.addPayMoney}}</span>
							</el-col>
						</el-row>
						<el-row class="order_item">
							<el-col :span="16">
								<span>开始时间:</span>
								<span>{{tableData.startTime }}</span>
							</el-col>
							<el-col :span="8">
								<span>结束时间:</span>
								<span>{{tableData.endTime }}</span>
							</el-col>
						</el-row>
						<el-row class="order_item">
							<el-col :span="16">
								<span>过期时间:</span>
								<span>{{tableData.expired_time}}</span>
							</el-col>
						</el-row>
					</el-col>
				</el-row>
				<el-row class="item_left">
					<el-col :span="24">
						<h3>商品信息:</h3>
						<el-row class="order_item">
							<el-col :span="5">
								<div style="margin-bottom: 20px;">所属台球馆</div>
								<div v-if="tableData.tearoom">{{tableData.tearoom.tearoomName}}</div>
							</el-col>
							<el-col :span="6">
								<div style="margin-bottom: 20px;">台球馆图片</div>
								<div>
									<img :src="tableData.goodsCoverImage" width="60" height="60">
								</div>
							</el-col>
							<el-col :span="6">
								<div style="margin-bottom: 20px;">台球馆名称</div>
								<div>{{tableData.goodsName}}</div>
							</el-col>
							<el-col :span="6">
								<div style="margin-bottom: 20px;">订单价格</div>
								<div>{{tableData.payMoney!=null?tableData.payMoney : '未付款'}}</div>
							</el-col>
						</el-row>
						<!-- <el-row class="order_item border-top" v-if="tableData.goods_guige">
              <el-col :span="4" v-if="tableData">
                <img :src="tableData.goods_guige.goods_image" alt="" width="40px" height="40px">
              </el-col>
              <el-col :span="8">
                <span style="line-height: 21px;margin-right:15px;">{{tableData.goods_guige.title}}</span>
                <div>规格：{{tableData.detail_json?tableData.detail_json:'-'}}</div>
              </el-col>
              <el-col :span="6">
                <span>￥{{tableData.goods_price}} x {{tableData.goods_num}}</span>
              </el-col>
              <el-col :span="6">
                <span>￥{{tableData.payment}}</span>
              </el-col>
            </el-row> -->
					</el-col>
				</el-row>
			</el-col>
		</el-row>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				expressName: '',
				expressNumber: '',
				orderName: '',
				orderNumber: '',
				dialogFormVisible: false,
				dialogVisible: false,
				tableData: {},
				discussData: {},
				wuliuDate: {},
				kdName: '快递单号',
				reverse: true,
				order_id: '',
			}
		},
		filters: {
			formatDate: function(value) {
				let date = new Date(value / 1000000); //这个是纳秒的，想要毫秒的可以不用除以1000000
				let y = date.getFullYear();
				let MM = date.getMonth() + 1;
				MM = MM < 10 ? ('0' + MM) : MM;
				let d = date.getDate();
				d = d < 10 ? ('0' + d) : d;
				let h = date.getHours();
				h = h < 10 ? ('0' + h) : h;
				let m = date.getMinutes();
				m = m < 10 ? ('0' + m) : m;
				let s = date.getSeconds();
				s = s < 10 ? ('0' + s) : s;
				return y + '-' + MM + '-' + d + ' ' + h + ':' + m + ':' + s;
			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
			},
			// 获取订单详情数据
			dataSelect() {
				let id = this.$route.query.ordersNo
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orders/selectOrdersDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'ordersNo': id
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
					this.order_id = data.data.id
				})
			},
		},
		activated() {
			this.dataSelect()
			// this.discusselect()
		}
	};
</script>

<style scoped="scoped">
	.el-col-15 {
		width: 100%;
	}

	.order_item {
		font-size: 14px;
		color: #666;
		padding: 20px 5px;
		font-weight: 600;
	}

	.border-top {
		border-top: 1px solid #ddd;
	}

	.item_left {
		border: 1px solid #ddd;
		border-radius: 8px;
		padding: 10px 15px;
		margin-bottom: 20px;
	}

	.item_right {
		border: 1px solid #ddd;
		border-radius: 8px;
		padding: 10px 15px;
		margin-bottom: 20px;
	}
</style>