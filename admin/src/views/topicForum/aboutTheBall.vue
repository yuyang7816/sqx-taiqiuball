<template>
	<div>
		<div style="display: inline-block;">
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>状态：</span>
				<el-select v-model="statusT" style="width:150px;margin: 3px;" @change="select()">
					<el-option v-for="item in homeData1" :key="item.id" :label="item.title" :value="item.id">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>用户昵称：</span>
				<el-input style="width: 150px;" @keydown.enter.native="select" placeholder="请输入用户昵称"
					v-model="userNameT">
				</el-input>
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>选手姓名:</span>
				<el-input style="width: 150px;" @keydown.enter.native="select" placeholder="请输入选手姓名"
					v-model="applyNameP">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>手机号：</span>
				<el-input style="width: 150px;" @keydown.enter.native="select" placeholder="请输入手机号" v-model="phoneT">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin: 3px;">
				<span>赛事名称：</span>
				<el-input style="width: 150px;" @keydown.enter.native="select" placeholder="请输入赛事名称"
					v-model="tearoomNameT">
				</el-input>&nbsp;&nbsp;
			</div>
			
			<el-button style='margin:3px;' size="mini" type="primary" icon="document" @click="select">刷新
			</el-button>
			<el-button style='margin:3px;' size="mini" type="primary" plain icon="document" @click="cleans">重置
			</el-button>
			<!-- <el-button size="mini" style="margin: 3px;" type="primary" :disabled="!isAuth('aboutTheBall:add')"
				@click="addsBtn()">添加</el-button> -->
		</div>
		<el-table v-loading="tableDataLoading" :data="tableData.list">
			<el-table-column label="编号" prop="activityApplyId" width="80" fixed="left">
			</el-table-column>
			<el-table-column prop="activity.activityName" label="赛事名称" fixed="left">
			</el-table-column>
			<el-table-column prop="userName" label="用户昵称" fixed="left">
				<template slot-scope="scope">
					<span
						@click="updatesvideo(scope.row.userId)">{{scope.row.userName? scope.row.userName : '未绑定'}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="applyAvatar" label="头像" width="100">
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
			<el-table-column prop="applyName" label="选手姓名" fixed="left">
			</el-table-column>
			<el-table-column prop="applyPhone" label="手机号" width="160">
			</el-table-column>
			<el-table-column prop="ordersNo" label="订单号" width="170">
			</el-table-column>
			<el-table-column prop="payMoney" label="支付金额">
				<template slot-scope="scope">
					　<span style="color: red;cursor: pointer;">{{scope.row.payMoney?scope.row.payMoney:'0'}}</span>
				</template>
			</el-table-column>
			<el-table-column label="支付方式" width="80">
				<template slot-scope="scope">
					<span v-if="scope.row.payWay==1">微信</span>
					<span v-if="scope.row.payWay==2">支付宝</span>
					<span v-if="scope.row.payWay==3">零钱</span>
					<span v-if="scope.row.payWay==4">线下</span>
				</template>
			</el-table-column>
			<el-table-column label="比赛详细状态" width="120">
				<template slot-scope="scope">
					<span v-if="scope.row.matchStatus==1" style="color: #f56c6c;">待付款</span>
					<span v-if="scope.row.matchStatus==2" style="color: #4f9dec;">已报名（待参赛）</span>
					<span v-if="scope.row.matchStatus==3" style="color: #f56c6c;">海选赛中</span>
					<span v-if="scope.row.matchStatus==4" style="color: chocolate;">正赛中</span>
					<span v-if="scope.row.matchStatus==5" style="color: #999;">已淘汰</span>
					<span v-if="scope.row.matchStatus==6" style="color: #999;">已结束</span>
					<span v-if="scope.row.matchStatus==7" style="color: #999;">已取消</span>
				</template>
			</el-table-column>
			<el-table-column label="报名批次" width="80" fixed="right">
				<template slot-scope="scope">
					<span v-if="scope.row.registerBatch==1" style="color: #f56c6c;">一报</span>
					<span v-if="scope.row.registerBatch==2" style="color: #4f9dec;">二报</span>
					<span v-if="scope.row.registerBatch==3" style="color: #f56c6c;">三报</span>
				</template>
			</el-table-column>
			<el-table-column label="是否为淘汰后重报" width="100" fixed="right">
				<template slot-scope="scope">
					<span v-if="scope.row.isReregister==1" style="color: #f56c6c;">海选赛淘汰后重报</span>
					<span v-else style="color: #4f9dec;">新报名</span>
				</template>
			</el-table-column>
			
			<el-table-column prop="createTime" label="创建时间" width="160">
			</el-table-column>
			<el-table-column label="状态" width="120" fixed="right">
				<template slot-scope="scope">
					<span v-if="scope.row.status==1" style="color: #f56c6c;">待付款</span>
					<span v-if="scope.row.status==2" style="color: #4f9dec;">待参赛</span>
					<span v-if="scope.row.status==3" style="color: #f56c6c;">参赛中</span>
					<span v-if="scope.row.status==4" style="color: chocolate;">已结束</span>
					<span v-if="scope.row.status==5" style="color: #999;">已取消</span>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
			</el-pagination>
		</div>
		<el-dialog title="约球成员" :visible.sync="dialogFormVisibleYq" center width="80%">
			<!-- <div style="margin:5px;display: inline-block;">
				<span>用户昵称：</span>
				<el-input style="width: 150px;" @keydown.enter.native="selectYy" clearable placeholder="请输入用户昵称"
					v-model="userNameU"></el-input>
				&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin:5px;display: inline-block;">
				<span>手机号：</span>
				<el-input style="width: 150px;" @keydown.enter.native="selectYy" clearable placeholder="请输入手机号"
					v-model="phoneU"></el-input>
				&nbsp;&nbsp;&nbsp;&nbsp;
			</div> -->
			<div style="margin:10px;display: inline-block;">
				<el-button size="mini" type="primary" @click="selectYy()">刷新</el-button>
				<!-- <el-button size="mini" type="primary" @click="clearYy()">重置</el-button> -->
			</div>
			<el-table v-loading="tableDataLoadingPt" :data="tableDataUder.list">
				<el-table-column  prop="dateBallId" label="编号" width="80"></el-table-column>
				<el-table-column  prop="userName" label="昵称">
					<template slot-scope="scope">
						<span style="color: #f56c6c;"
							@click="updates(scope.row.userId)">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column label="图像">
					<template slot-scope="scope">
						<img v-if="scope.row.avatar==null||scope.row.avatar==''" src="../../assets/img/avatar.png"
							alt="" width="40" height="40">
						<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
					</template>
				</el-table-column>
				<!-- <el-table-column prop="phone" label="手机号">
				</el-table-column>
				<el-table-column prop="age" label="年龄">
				</el-table-column> -->
				<el-table-column prop="createTime" label="创建时间"> 
				</el-table-column>
				<el-table-column label="状态" width="120">
					<template slot-scope="scope">
						<span v-if="scope.row.status==1" style="color: #f56c6c;">待签到</span>
						<span v-if="scope.row.status==2" style="color: #4f9dec;">已签到</span>
						<span v-if="scope.row.status==3" style="color: #f56c6c;">已结束</span>
						<span v-if="scope.row.status==4" style="color: #999;">已取消</span>
					</template>
				</el-table-column>
				<!-- <el-table-column label="操作" width="120">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="xuanze(scope.row)">选择</el-button>
					</template>
				</el-table-column> -->
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeYy" @current-change="handleCurrentChangeYy"
					:page-sizes="[5, 10, 15, 20]" :page-size="limitU" :current-page="pageU"
					layout="total,sizes, prev, pager, next,jumper" :total="tableDataUder.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 添加、修改 弹框 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">选择用户：</span>
				<el-input style="width:50%;" v-model="userNames" @focus="aiteBtn()" type="text"
					placeholder="请选择选择用户"></el-input>
			</div>
			
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">对局类型：</span>
				<el-radio-group v-model="dateBallClassify">
					<el-radio :label="1">公开</el-radio>
					<el-radio :label="2">单约</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">约球类型：</span>
				<el-radio-group v-model="ballType">
					<el-radio v-for="(item,index) in ballTypeList" :key="index" :label="item">{{item}}</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">约球局数：</span>
				<el-radio-group v-model="ballNum">
					<el-radio v-for="(item,index) in ballNumList" :key="index" :label="item">{{item}}</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">付费方式：</span>
				<el-radio-group v-model="payType">
					<el-radio v-for="(item,index) in payTypeList" :key="index" :label="item">{{item}}</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">约球时间：</span>
				<el-date-picker style="width: 50%;" v-model="ballTime" align="right" type="datetime"
					format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择自动发布时间">
				</el-date-picker>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">台球馆：</span>
				<el-select v-model="tearoomId" placeholder="请选择台球馆" style="width:50%;" @change="shopClick()">
					<el-option v-for="item in shopData" :key="item.tearoomId" :label="item.tearoomName"
						:value="item.tearoomId">
					</el-option>
				</el-select>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">联系电话：</span>
				<el-input v-model="phone" type="text" style="width:50%;" placeholder="请输入联系电话"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 100px;display: inline-block;text-align: right;">邀请人数：</span>
				<el-input v-model="peopleNum" type="text" style="width:50%;" placeholder="请输入邀请人数"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="refuseto()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="用户列表" :visible.sync="dialogFormVisibleUser" center width="75%">
			<div style="margin:5px;display: inline-block;">
				<span>用户昵称：</span>
				<el-input style="width: 150px;" @keydown.enter.native="selectUser" clearable placeholder="请输入用户昵称"
					v-model="userNameU"></el-input>
				&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin:5px;display: inline-block;">
				<span>手机号：</span>
				<el-input style="width: 150px;" @keydown.enter.native="selectUser" clearable placeholder="请输入手机号"
					v-model="phoneU"></el-input>
				&nbsp;&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin:10px;display: inline-block;">
				<el-button size="mini" type="primary" @click="selectUser()">查询</el-button>
				<el-button size="mini" type="primary" @click="clearUser()">重置</el-button>
			</div>
			<el-table v-loading="tableDataLoadingPt" :data="tableDataUder.list" height="600px">
				<el-table-column fixed prop="userId" label="编号"></el-table-column>
				<el-table-column fixed prop="userName" label="昵称" width="150">
					<template slot-scope="scope">
						<span style="color: #f56c6c;"
							@click="updates(scope.row.userId)">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column label="图像">
					<template slot-scope="scope">
						<img v-if="scope.row.avatar==null||scope.row.avatar==''" src="../../assets/img/avatar.png"
							alt="" width="40" height="40">
						<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
					</template>
				</el-table-column>
				<el-table-column prop="sex" label="性别">
					<template slot-scope="scope">
						<span v-if="scope.row.sex==1">男</span>
						<span v-else-if="scope.row.sex==2">女</span>
						<span v-else>未设置</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
					<template slot-scope="scope">
						<span style="color: #4f9dec;cursor: pointer;">
							{{ scope.row.phone ? scope.row.phone : '未绑定' }}
						</span>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="120">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="xuanze(scope.row)">选择</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeU" @current-change="handleCurrentChangeU"
					:page-sizes="[5, 10, 15, 20]" :page-size="limitU" :current-page="pageU"
					layout="total,sizes, prev, pager, next,jumper" :total="tableDataUder.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				content: '',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: {},
				tearoomNameT: '',
				userNameT: '',
				applyNameP:'',
				phoneT: '',
				statusT: '',
				ballTypeT: '',
				dateBallClassifyT: '',
				homeData1: [{ //1待付款 2待参赛 3参赛中 4已结束 5已取消
						id: '',
						title: '全部'
					},
					{
						id: 1,
						title: '待付款'
					},
					{
						id: 2,
						title: '待参赛'
					},
					{
						id: 3,
						title: '参赛中'
					},
					{
						id: 4,
						title: '已结束'
					},
					{
						id: 5,
						title: '已取消'
					},
				],
				homeData: [{
						id: '',
						name: '全部'
					},
					{
						id: 1,
						name: '公开'
					},
					{
						id: 2,
						name: '单约'
					},
				],
				dialogFormVisibleYq: false,
				tableDataLoadingPt: false,
				tableDataUder: {},
				limitU: 10,
				pageU: 1,
				userNameU: '',
				phoneU: '',
				dateBallId: '',
				dialogFormVisibleUser: false,
				titles: '添加',
				userNames: '',
				userId: '',
				tearoomName: '', //台球馆
				tearoomId: '',
				status: 1,
				phone: '', //联系电话
				peopleNum: '', //邀请人数
				dateBallId: '',
				dateBallClassify: '', //对局类型 1公开 2单约
				ballType: '', //约球类型
				ballTime: '', //约球时间
				ballNum: '', //约球局数
				payType:'',
				shopData: [], //台球馆列表
				ballTypeList: [],
				ballNumList: [],
				payTypeList: [],

			}
		},
		methods: {
			// 详情跳转
			updatesvideo(userId) {
				if (userId) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}

			},

			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},

			// 查询
			select() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.tearoomNameT = ''
				this.userNameT = ''
				this.applyNameP = ''
				this.phoneT = ''
				this.statusT = ''
				this.ballTypeT = ''
				this.dataSelect()
				this.xianshi()
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('activity/selectActivityApplyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'status': this.statusT,
						'activityName': this.tearoomNameT,
						'userName': this.userNameT,
						'applyPhone': this.phoneT,
						'applyName': this.applyNameP,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},

			// 筛选信息
			animeDat2(state) {
				this.dataSelect()
			},

			cancelOrder(row, status) {
				let content = '确定取消此订单'

				this.$confirm(content, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('dateBall/updateDateBall'),
						method: 'post',
						data: this.$http.adornData({
							'dateBallId': row.dateBallId,
							'status': 4,
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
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
				})
			},
			// 删除
			deleteOrder(row) {
				this.$confirm('确定删除此数据', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('dateBall/deleteDateBall'),
						method: 'post',
						params: this.$http.adornParams({
							'dateBallId': row.dateBallId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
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
				})
			},
			// 约球成员 弹框
			chengyuanBtn(row) {
				this.dateBallId = row.dateBallId
				this.pageU = 1
				this.userNameU = ''
				this.phoneU = ''
				this.dataSelectYy()
				this.dialogFormVisibleYq = true
			},
			// 获取约球成员
			dataSelectYy() {
				this.tableDataLoadingPt = true
				this.$http({
					url: this.$http.adornUrl('dateBall/selectDateBallPeopleList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageU,
						'limit': this.limitU,
						'dateBallId': this.dateBallId,
						'userName': this.userNameU,
						'phone': this.phoneU,
						'userId': '',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.tableDataUder = returnData
					this.tableDataLoadingPt = false
				})
			},
			selectYy() {
				this.pageU = 1
				this.dataSelectYy()
			},
			clearYy() {
				this.pageU = 1
				this.userNameU = ''
				this.phoneU = ''
				this.dataSelectYy()
			},
			handleSizeChangeYy(val) {
				this.limitU = val;
				this.dataSelectYy()
			},
			handleCurrentChangeYy(val) {
				this.pageU = val;
				this.dataSelectYy()
			},
			// 获取用户列表
			aiteBtn() {
				this.userNameU = ''
				this.phoneU = ''
				this.pageU = 1
				this.dataSelectUser()
				this.dialogFormVisibleUser = true
			},
			selectUser() {
				this.pageU = 1
				this.dataSelectUser()
			},
			clearUser() {
				this.pageU = 1
				this.userNameU = ''
				this.phoneU = ''
				this.dataSelectUser()
			},
			// 获取平台用户
			dataSelectUser() {
				
				
				this.tableDataLoadingPt = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageU,
						'limit': this.limitU,
						'isVip': '',
						'userName': this.userNameU,
						'inviterCode': '',
						'startTime': '',
						'endTime': '',
						'isAuthentication': '',
						'phone': this.phoneU,
						'status': '',
						'isRate': '',
						'moneyUser': '',
						'vipIndex': '',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.tableDataUder = returnData
					this.tableDataLoadingPt = false
				})
			},
			handleSizeChangeU(val) {
				this.limitU = val;
				this.dataSelectUser()
			},
			handleCurrentChangeU(val) {
				this.pageU = val;
				this.dataSelectUser()
			},
			// 选择用户
			xuanze(row) {
				this.userNames = row.userName
				this.userId = row.userId
				this.dialogFormVisibleUser = false
			},
			// 选择台球馆
			shopSelect() {
				this.$http({
					url: this.$http.adornUrl('tearoom/selectTearoomList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 1000,
						'tearoomName': '',
						'city': '',
						'status': '',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data.list;
					this.shopData = returnData
				})
			},
			xianshi() {
				// 约球类型
				this.$http({
					url: this.$http.adornUrl('common/type/922'),
					method: 'get',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {

						if (data.data.value) {
							this.ballTypeList = data.data.value.split(',')
						} else {
							this.ballTypeList = []
						}
					}
				})
				// 约球局数	933
				this.$http({
					url: this.$http.adornUrl('common/type/933'),
					method: 'get',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						if (data.data.value) {
							this.ballNumList = data.data.value.split(',')
						} else {
							this.ballNumList = []
						}
					}
				})
				// 付费方式 939
				this.$http({
					url: this.$http.adornUrl('common/type/939'),
					method: 'get',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						if (data.data.value) {
							this.payTypeList = data.data.value.split(',')
						} else {
							this.payTypeList = []
						}
					}
				})
			},
			// 添加、修改 弹框
			addsBtn(row) {
				if (row) {
					this.titles = '修改'
					this.userNames = row.userName
					this.userId = row.userId
					this.tearoomName = row.tearoomName
					this.tearoomId = row.tearoomId
					this.status = row.status
					this.phone = row.phone
					this.peopleNum = row.peopleNum
					this.dateBallId = row.dateBallId
					this.dateBallClassify = row.dateBallClassify
					this.ballType = row.ballType
					this.ballTime = row.ballTime
					this.ballNum = row.ballNum
					this.payType = row.payType
				} else {
					this.titles = '添加'
					this.userNames = ''
					this.userId = ''
					this.tearoomName = ''
					this.tearoomId = ''
					this.status = 1
					this.phone = ''
					this.peopleNum = ''
					this.dateBallId = ''
					this.dateBallClassify = 1
					this.ballType = ''
					this.ballTime = ''
					this.ballNum = ''
					this.payType = ''
				}
				this.shopSelect()
				this.dialogFormVisible = true
			},
			// 确认
			refuseto() {
				if (this.userId == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择用户',
						type: 'warning'
					});
					return
				}
				if (this.phone == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入联系电话',
						type: 'warning'
					});
					return
				}
				if (this.peopleNum === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选输入邀请人数',
						type: 'warning'
					});
					return
				}
				if (this.ballType == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择约球类型',
						type: 'warning'
					});
					return
				}
				if (this.ballNum == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择约球局数',
						type: 'warning'
					});
					return
				}
				if (this.ballTime == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择约球时间',
						type: 'warning'
					});
					return
				}
				if (this.tearoomId == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择台球馆',
						type: 'warning'
					});
					return
				}
				if (this.titles == '添加') {
					var url = 'dateBall/insertDateBall'
				} else {
					var url = 'dateBall/updateDateBall'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'userId': this.userId,
						'tearoomId': this.tearoomId,
						'status': this.status,
						'phone': this.phone,
						'peopleNum': this.peopleNum,
						'dateBallId': this.dateBallId,
						'dateBallClassify': this.dateBallClassify,
						'ballType': this.ballType,
						'ballTime': this.ballTime,
						'ballNum': this.ballNum,
						'payType':this.payType,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible = false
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
		},
		mounted() {
			this.dataSelect()
			this.xianshi()
		}
	};
</script>

<style>

</style>