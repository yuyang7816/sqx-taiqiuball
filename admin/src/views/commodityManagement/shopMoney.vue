<template>
	<div>
		<div style="font-size:18px;margin-bottom: 15px;">
			<a href="#" @click="prev" style="text-decoration:none;font-size: 14px;">
				<icon-svg name="jiantou" style="width: 1.2em;height: 1.2em;position: relative;top: 0.3em;"></icon-svg>
				返回
			</a>
			<span style="display: inline-block;margin: 0 15px;color: #D9D9D9;">|</span>
			<span>收银台统计</span>
		</div>
		<el-row>
			<el-col :span="6" class="cards">
				<div class="box">
					<div class="box_num">
						<div class="box_color">年收益</div>
						<div class="text_color">
							<span>{{taskStat.cashierYearMoney ? taskStat.cashierYearMoney : 0}}</span>元</div>
					</div>
				</div>
			</el-col>
			<el-col :span="6" class="cards">
				<div class="box">
					<div class="box_num">
						<div class="box_color">月收益</div>
						<div class="text_color">
							<span>{{taskStat.cashierMonthMoney ? taskStat.cashierMonthMoney : 0}}</span>元</div>
					</div>
				</div>
			</el-col>
			<el-col :span="6" class="cards">
				<div class="box">
					<div class="box_num">
						<div class="box_color">日收益</div>
						<div class="text_color">
							<span>{{taskStat.cashierDayMoney ? taskStat.cashierDayMoney : 0}}</span>元</div>
					</div>
				</div>
			</el-col>
		</el-row>
		<div style="margin-top: 10px;border-top: 4px solid #efefef;padding-top: 20px;">
			<div slot="header" class="clearfix">
				<span style="line-height: 40px;">收益：<span class="text_color"
						style="font-size: 20px;">¥{{ zongMoney }}</span></span>
				<el-button type="primary" style="float: right;margin-left: 10px;" size="medium"
					@click="result()">重置</el-button>
				<el-date-picker v-model="times" value-format="yyyy-MM-dd" style="float: right;width: 400px;"
					type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期"
					@change="selectTime">
				</el-date-picker>

			</div>
			<el-table v-loading="tableDataLoading" :data="list.records" height="400px">
				<el-table-column fixed prop="id" label="编号">
					<template slot-scope="scope">
						{{ scope.$index + 1}}
					</template>
				</el-table-column>
				<el-table-column fixed prop="title" label="标题">
				</el-table-column>
				<el-table-column fixed prop="money" label="金额">
				</el-table-column>
				<el-table-column fixed prop="content" label="内容">
				</el-table-column>
				<el-table-column fixed prop="createTime" label="时间">
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 40, 50, 100]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="list.total">
				</el-pagination>
			</div>
		</div>
		<!-- <el-row>
      <el-col :span="24" class="cards">
        <el-card class="box-card">
			
         <div slot="header" class="clearfix">
            <span style="line-height: 40px;">收银台总收入：¥{{ zongMoney }}</span>
            <el-button type="primary" style="float: right;margin-left: 10px;" size="medium" @click="result()">重置</el-button>
            <el-date-picker v-model="times" value-format="yyyy-MM-dd" style="float: right;" type="daterange" range-separator="至"
              start-placeholder="开始日期" end-placeholder="结束日期" @change="selectTime">
            </el-date-picker>
            
          </div>

          <el-row>
            <el-col :span="8" class="cards" >
              <div style="height: 400px;display: flex; justify-content: center;align-items: center;flex-wrap: wrap;">
                <el-progress :width="200" :stroke-width="30" type="circle" :percentage="baifen"></el-progress>
                <div style="width: 100%;text-align: center;margin-top: -120px;">
                  当前收入{{ seMoney }}
                </div>
              </div>
            </el-col>
            <el-col :span="16" class="cards">
              <el-table v-loading="tableDataLoading" :data="list.records" height="400px">
                <el-table-column fixed prop="id" label="编号" >
                  <template slot-scope="scope">
                    {{ scope.$index + 1}}
                  </template>
                </el-table-column>
                <el-table-column fixed prop="title" label="标题" >
                </el-table-column>
                <el-table-column fixed prop="money" label="金额" >
                </el-table-column>
                <el-table-column fixed prop="content" label="内容" >
                </el-table-column>
                <el-table-column fixed prop="createTime" label="时间" >
                </el-table-column>
              </el-table>
              <div style="text-align: center;margin-top: 10px;">
                <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                  :page-sizes="[10, 20, 30, 40, 50, 100]" :page-size="limit" :current-page="page"
                  layout="total,sizes, prev, pager, next" :total="list.total">
                </el-pagination>
              </div>
            </el-col>
          </el-row>


        </el-card>
      </el-col>
    </el-row> -->

	</div>
</template>

<script>
	export default {
		data() {
			return {
				times: '', //选择的时间区间
				limit: 5,
				page: 1,
				shopId: '',
				list: {},
				tableDataLoading: false,
				startTime: '', //开始时间
				endTime: '', //结束时间
				zongMoney: 0, //总价格
				seMoney: 0, //当前价格
				baifen: 0, //百分比
				taskStat: {},
			}
		},
		methods: {
			//重置日期筛选
			result() {
				this.page = 1
				this.times = ''
				this.startTime = ''
				this.endTime = ''
				this.baifen = 0
				this.zongMoney = 0
				this.seMoney = 0
				this.getList()
			},
			//日期选择
			selectTime(e) {
				this.startTime = e[0]
				this.endTime = e[1]
				this.getList()
			},
			//获取收银台明细数据
			getList() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/dataCentre/selectShopMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'shopId': this.shopId,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'type': 1
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {
						this.taskStat = data.data
						// if (!this.startTime) {
						// 	this.zongMoney = data.data.money
						// 	this.seMoney = data.data.money
						// 	this.baifen = 100
						// } else {
						// 	this.seMoney = data.data.money
						// 	this.baifen = ((this.seMoney / this.zongMoney) * 100).toFixed(0)
						// }
						// this.list = data.data.pageUtils
					} else {
						// this.list = {}
					}
				})
				this.$http({
					url: this.$http.adornUrl('Details/queryUserMoneyDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'shopId': this.shopId,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'type': 1
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {
						// this.taskStat = data.data
						// if (!this.startTime) {
						this.zongMoney = data.data.money
						// 	this.seMoney = data.data.money
						// 	this.baifen = 100
						// } else {
						// 	this.seMoney = data.data.money
						// 	this.baifen = ((this.seMoney / this.zongMoney) * 100).toFixed(0)
						// }
						this.list = data.data.pageUtils
					} else {
						// this.list = {}
					}
				})
			},
			//分页
			handleSizeChange(e) {
				this.limit = e
				this.getList()
			},
			handleCurrentChange(e) {
				this.page = e
				this.getList()
			},
			// 返回上一级
			prev() {
				this.$router.back()
			},
		},
		mounted() {
			if (this.$cookie.get('shopId')) {
				this.shopId = this.$cookie.get('shopId')
			} else {
				this.shopId = this.$route.query.shopId
			}
			this.getList()
		},
		watch: {
			'$route': 'taskdataSelect'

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