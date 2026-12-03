<template>
	<div>
		<div style="display: inline-block;font-size:18px;margin-bottom: 15px;">
			<a href="#" @click="prev" style="text-decoration:none;font-size: 14px;">
				<icon-svg name="jiantou" style="width: 1.2em;height: 1.2em;position: relative;top: 0.3em;"></icon-svg>
				返回
			</a>
			<span style="display: inline-block;margin: 0 15px;color: #D9D9D9;">|</span>
			<span>用户详情</span>
		</div>
		<el-tabs v-model="activeName" @tab-click="handleClick">
			<el-tab-pane label="用户详情" name="first">
				<div class="detailtabel">
					<div class="table_main">
						<table>
							<tbody>
								<tr>
									<th>已邀请人数</th>
									<td>{{userEntity.count?userEntity.count:0}}人</td>
									<th>本月支付金额</th>
									<td>{{userEntity.consume ? `${userEntity.consume}元` : '0元'}}</td>
									<th>用户状态</th>
									<td class="border-rt">
										<span v-if="tableData.status == '1'">正常</span>
										<span v-else style="color: #f56c6c;">禁用</span>
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="stateChange(tableData.userId,tableData.status)">更改状态</el-button>
									</td>
									<!-- <th>本月提现金额</th>
									<td class="border-rt">
										{{userEntity.income ? `${userEntity.income}元` : '0元'}}
									</td> -->
								</tr>
								<tr>
									</td>
									<th>用户余额</th>
									<td style="color: rgb(245, 108, 108)">
										{{userEntity.money ? `${userEntity.money}元` : '0元'}}
										<el-button size="mini" :disabled="!isAuth('userList:updatejf')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="rechargenone(1)">修改金额
										</el-button>
									</td>
									<th>商家收益</th>
									<td>{{userEntity.shopMoney? userEntity.shopMoney+'元' : '0元'}}</td>
									<th >app微信登录openid</th>
									<td  class="border-rt">{{tableData.openId ? tableData.openId : '未授权'}}</td>
									<!-- <th>保证金</th>
									<td class="border-rt">
										{{ userEntity.cashDeposit ? `${userEntity.cashDeposit}元` : '0元' }}
										<el-button size="mini" :disabled="!isAuth('userList:updatejf')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="rechargenoneB(userEntity.cashDeposit,2)">修改金额</el-button>
									</td> -->
									
								</tr>
								<!-- <tr>
									<th>有效会员值</th>
									<td>
										{{huiyuanzhiData.money ? huiyuanzhiData.money : '0'}}
									</td>
									<th>累计会员值</th>
									<td>{{huiyuanzhiData.sumMoney? huiyuanzhiData.money : '0'}}
									</td>
									<th>分销收益</th>
									<td class="border-rt">
										{{userEntity.inviteMoney}}
										<el-button size="mini" :disabled="!isAuth('userList:updatejf')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="rechargenone(2)">修改金额
										</el-button>
									</td>
								</tr> -->
								<tr>
									<!-- <th>积分</th>
									<td>
										{{jifenData.integralNum ? jifenData.integralNum : '0'}}
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="ChangeuserUpdate(jifenData,7)">修改</el-button>
									</td> -->
									<th>微信名称</th>
									<td>{{tableData.userName}}
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="ChangeuserUpdate(tableData,3)">修改</el-button>
									</td>
									<th>渠道</th>
									<td>
										{{tableData.platform}}
									</td>
									<th>用户编号</th>
									<td class="border-rt">{{tableData.userId}}</td>
								</tr>
								
								<tr>
									<th>创建时间</th>
									<td>{{tableData.createTime}}</td>
									<th>手机号</th>
									<td>{{tableData.phone ? tableData.phone : '未绑定'}}
										<el-button size="mini" :disabled="!isAuth('userList:update')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="ChangeuserUpdate(tableData,4)">修改</el-button>
									</td>
									<th>图像</th>
									<td class="border-rt"><img
											:src="tableData.avatar ? tableData.avatar : 'https://www.gomyorder.cn/logo.png'"
											width="80" height="80" />
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="ChangeuserUpdate(tableData,5)">修改</el-button>
									</td>
								</tr>
								<tr>
									<!-- <th>性别</th>
									<td>{{tableData.sex == 1 ? '男' : (tableData.sex == 2 ?'女' : '未知') }}</td> -->
									<th>邀请人邀请码</th>
									<td>
										<span style="color: #4f9dec;cursor:pointer;"
											@click="colonelClick(tableData.inviterCode)">{{tableData.inviterCode}}</span>
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="ChangeuserUpdate(tableData,6)">修改</el-button>
									</td>
									<th>邀请码</th>
									<td style="color: #4f9dec;">
										{{tableData.invitationCode ? tableData.invitationCode : '未绑定'}}
									</td>
									<th>openId</th>
									<td class="border-rt">
										{{tableData.open_id ? tableData.open_id : '未绑定'}}
									</td>
								</tr>
								<!-- <tr>
									<th></th>
									<td></td>
									<th></th>
									<td></td>
									<th></th>
									<td class="border-rt">
									</td>
								</tr> -->
								<!-- <tr>
									<th class="border-bt">会员编号</th>
									<td class="border-bt">
										{{tableData.vipNo}}
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"
											:disabled="!isAuth('userList:update')"
											@click="ChangeuserUpdate(tableData,8)">修改</el-button>
									</td>
									<th class="border-bt">信用分</th>
									<td class="border-bt">
										{{tableData.creditScore?tableData.creditScore:0}}
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"
											:disabled="!isAuth('userList:update')"
											@click="creditScoreChange(tableData.creditScore)">修改</el-button>
									</td>
									<th class="border-bt">相册</th>
									<td class="border-bt border-rt">
										<div style="margin: 2px;" v-if="tableData.photo">
											<div v-for="(item,index) in tableData.photo.split(',')"
												style="display: inline-block;margin: 5px;">
												<el-popover placement="top-start" title="" trigger="hover">
													<img style="width: 50px; height: 50px" :src="item" alt=""
														slot="reference">
													<img style="width: 300px; height: auto" :src="item" alt="">
												</el-popover>
											</div>
										</div>
										<span v-else> - </span>
									</td>
								</tr> -->
							</tbody>
						</table>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="用户消息" name="third">
				<el-table v-loading="tableDataLoading" :data="userData.list">
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="title" label="消息标题">
					</el-table-column>
					<el-table-column prop="content" label="消息内容">
					</el-table-column>
					<el-table-column prop="createAt" label="创建时间">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="userData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="提现记录" name="sixth">
				<el-table v-loading="tableDataLoading" :data="withdrawData.list">
					<el-table-column fixed prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="zhifubao" label="支付宝账号">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;"
								@click="updates(scope.row.userId)">{{scope.row.zhifubao ? scope.row.zhifubao : 'null'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhifubaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{scope.row.zhifubaoName ? scope.row.zhifubaoName : 'null'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="classify" label="提现方式" width="100">
						<template slot-scope="scope">
							<span v-if="scope.row.classify == 1">支付宝</span>
							<span v-if="scope.row.classify == 2">微信小程序</span>
							<span v-if="scope.row.classify == 3">微信公众号</span>
						</template>
					</el-table-column>
					<el-table-column prop="money" label="提现金额" width="100">
					</el-table-column>
					<el-table-column prop="state" label="状态" width="100" fixed="right">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 0">待转账</span>
							<span v-if="scope.row.state == 1">已转账</span>
							<span v-if="scope.row.state == -1">已退款</span>
						</template>
					</el-table-column>
					<el-table-column prop="refund" label="退款原因" width="220">
					</el-table-column>
					<el-table-column prop="createAt" label="申请时间" width="170">
					</el-table-column>
					<el-table-column prop="outAt" label="转账/退款时间" width="180">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChange11" @current-change="handleCurrentChange11"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="withdrawData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="钱包明细" name="eighth">
				<el-table v-loading="tableDataLoading" :data="walletData.list">
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="title" label="标题"></el-table-column>
					<el-table-column prop="content" label="内容"></el-table-column>
					<el-table-column prop="money" label="金额" width="100">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.money }}</span>
							<span style="color: #006600;" v-if="scope.row.type==1">+ {{ scope.row.money }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="walletData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane> -->
			<el-tab-pane label="支付明细" name="ninth">
				<div style="display: inline-block;">
					<span>开始时间：</span>
					<el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right"
						type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
					</el-date-picker>&nbsp;&nbsp;&nbsp;
					<span>截止时间：</span>
					<el-date-picker style="width: 160px;margin-left: 10px;" v-model="endTime" align="right"
						type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
					</el-date-picker>
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document"
						@click="timeDate2">查询
					</el-button>
				</div>
				<el-table v-loading="tableDataLoading" :data="rechargeData.list">
					<el-table-column prop="id" label="编号" width="50"></el-table-column>
					<el-table-column prop="orderId" label="支付订单号" width="200"></el-table-column>
					<el-table-column prop="money" label="支付金额"></el-table-column>
					<el-table-column prop="userId" label="会员编号"></el-table-column>
					<el-table-column label="分类">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.classify == 1">app微信</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.classify == 2">微信公众号</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.classify == 3">微信小程序</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.classify == 4">支付宝</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.classify == 5">支付宝H5</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.classify == 6">系统充值</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else>暂无</span>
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
					<el-pagination @size-change="handleSizeChange3" @current-change="handleCurrentChange3"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="rechargeData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="积分明细" name="eighthJf">
				<el-table v-loading="tableDataLoading" :data="walletData.records">
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="content" label="内容"></el-table-column>
					<el-table-column prop="num" label="金额" width="100">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.num }}</span>
							<span style="color: #006600;" v-if="scope.row.type==1">+ {{ scope.row.num }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeJf" @current-change="handleCurrentChangeJf"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="walletData.total">
					</el-pagination>
				</div>
			</el-tab-pane> -->
			
			<el-tab-pane label="我发布的赛事" name="huodong">
				<el-table v-loading="tableDataLoading" :data="liwuData.list">
					<el-table-column prop="activityId" label="编号" width="80" fixed="left">
					</el-table-column>
					<el-table-column prop="stageType" label="赛事阶段" fixed="left">
						<template slot-scope="scope">
							<div v-if="scope.row.stageType==0">报名中</div>
							<div v-if="scope.row.stageType==1">海选赛</div>
							<div v-if="scope.row.stageType==2">正赛（双败淘汰)</div>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="shopName" label="店铺名称" width="150">
					</el-table-column> -->
					<el-table-column prop="activityName" label="活动名称" width="150">
					</el-table-column>
					<el-table-column prop="coverImg" label="封面图" width="200">
						<template slot-scope="scope">
							<div v-if="scope.row.coverImg">
								<div v-for="(item,index) in scope.row.coverImg.split(',')" :key="index"
									style="display: inline-block; margin: 3px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: auto" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="explains" label="赛事说明" width="250">
						<template slot-scope="scope">
							<el-popover placement="top-start" title="" trigger="hover">
								<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
									slot="reference">{{scope.row.explains}}</div>
								<div style="width: 300px;">{{scope.row.explains}}</div>
							</el-popover>
						</template>
					</el-table-column>
					<el-table-column prop="details" label="赛事简介" width="250">
						<template slot-scope="scope">
							<div v-if="scope.row.details">
								<div v-for="(item,index) in scope.row.details.split(',')" :key="index"
									style="display: inline-block; margin: 3px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: auto" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="startTime" label="开始时间" width="100">
					</el-table-column>
					<el-table-column prop="applyEndTime" label="报名截止时间" width="100">
						<template slot-scope="scope">
							<span>{{scope.row.applyEndTime?scope.row.applyEndTime:'未设置'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="competitionItem" label="比赛项目">
					</el-table-column>
					<el-table-column prop="price" label="报名费">
					</el-table-column>
					<el-table-column prop="province" label="活动地址" width="250">
						<template slot-scope="scope">
							<div>{{scope.row.province}}{{scope.row.city}}{{scope.row.district}}{{scope.row.address}}</div>
							<div>经度：{{scope.row.longitude}}</div>
							<div>纬度：{{scope.row.latitude}}</div>
						</template>
					</el-table-column>
					<el-table-column prop="advanceNum" label="海选晋级正赛人数">
					</el-table-column>
					<el-table-column prop="status" label="状态" width="100" fixed='right'>
						<template slot-scope="scope">
							<span style="color: #4f9dec;" v-if="scope.row.status === 1 ">报名中</span>
							<span style="color: #13ce66;" v-if="scope.row.status === 2 ">比赛中</span>
							<span style="color: #ff4949;" v-if="scope.row.status === 3 ">已结束</span>
							<span style="color: #999;" v-if="scope.row.status === 4 ">已取消</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column>
					<el-table-column label="操作" prop="id" width="140" fixed='right' align="center">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" style="margin: 3px;" plain
								@click="shenhe( scope.row)">报名列表</el-button>
							<el-button size="mini" type="warning" style="margin: 3px;" plain
								@click="qiandao( scope.row)">PK列表</el-button>
							<el-button size="mini" type="warning" style="margin: 3px;"
								@click="xiangce( scope.row)">PK排名</el-button>
							<el-button size="mini" type="primary" @click="complainDetailsH(scope.row)"
								style="margin: 3px;">晋级图
							</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeLw" @current-change="handleCurrentChangeLw"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="liwuData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane>
			<!-- 我的报名 -->
			<el-tab-pane label="我的报名" name="yuewanjilu">
				<el-table v-loading="tableDataLoading" :data="yuewanData.list">
					<el-table-column label="编号" prop="activityApplyId" width="80" fixed="left">
					</el-table-column>
					<el-table-column prop="activityName" label="赛事名称" fixed="left">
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
					<el-pagination @size-change="handleSizeChangeYw" @current-change="handleCurrentChangeYw"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="yuewanData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane>
			
			<!-- 修改金额 -->
			<el-dialog title="修改金额" :visible.sync="dialogFormVisible1" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;" v-if="indexType==1&&type==1">
					<span style="width: 200px;display: inline-block;text-align: right;">是否设置会员：</span>
					<el-radio-group v-model="isVip">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="2">否</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">金额：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入金额"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible1 = false">取 消</el-button>
					<el-button type="primary" v-if="tableDataLoadingje" v-loading="tableDataLoadingje">确 定</el-button>
					<el-button type="primary" @click="StairNoticeToYe()" v-if="!tableDataLoadingje">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改用户身份 -->
			<el-dialog title="修改身份" :visible.sync="dialogFormVisibleuser" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="typeuser">
						<el-radio :label="1">用户人员</el-radio>
						<el-radio :label="3">保洁人员</el-radio>
					</el-radio-group>
				</div>
				<div v-if="typeuser==3">
					<div style="margin:2% 0;display: inline-block;">
						<span>台球馆名称：</span>
						<el-input style="width: 150px;" @keydown.enter.native="selectchaguan" clearable
							placeholder="请输入台球馆名称" v-model="titleqqq"></el-input>
					</div>
					<el-table :data="tableDataqqq.list">
						<el-table-column fixed="left" prop="tearoomId" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="tearoomName" fixed="left" label="台球馆名称" width="120">
						</el-table-column>
						<el-table-column prop="tearoomTitleImage" label="台球馆logo">
							<template slot-scope="scope">
								<span v-if="scope.row.tearoomTitleImage == null">暂无图片</span>
								<img v-else :src="scope.row.tearoomTitleImage" alt="" width="40" height="40">
							</template>
						</el-table-column>
						<el-table-column prop="tearoomCoverImage" label="台球馆轮播图" width="200">
							<template slot-scope="scope">
								<div v-if="scope.row.tearoomCoverImage">
									<span v-for="(item,index) in scope.row.tearoomCoverImage.split(',')">
										<el-popover placement="top-start" title="" trigger="hover">
											<img style="width: 50px; height: 50px;margin: 3px;" :src="item" alt=""
												slot="reference">
											<img style="width: 300px; height: 300px" :src="item" alt="">
										</el-popover>
									</span>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="startTime" label="营业时间" width="100">
							<template slot-scope="scope">
								<div>{{scope.row.startTime}}--{{scope.row.endTime}}</div>
							</template>
						</el-table-column>
						<el-table-column prop="score" label="台球馆评分">
						</el-table-column>
						<el-table-column prop="status" fixed="right" label="状态" width="80">
							<template slot-scope="scope">
								<span style="color: #13ce66;" v-if="scope.row.status == 1">正常</span>
								<span style="color: #F56C6C;" v-if="scope.row.status == 2">打烊</span>
								<span style="color: #3E8EF7;" v-if="scope.row.status == 3">今日已满</span>
							</template>
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="160">
						</el-table-column>
						<el-table-column fixed='right' label="操作" width="120">
							<template slot-scope="scope">
								<el-button size="mini" type="primary" :disabled="btnisShow"
									v-if="store_idT!=scope.row.store_id" @click="addbaojie(scope.row.tearoomId)">添加
								</el-button>
							</template>
						</el-table-column>
					</el-table>
				</div>
				<div slot="footer" class="dialog-footer" v-if="typeuser!=3">
					<el-button @click="dialogFormVisibleuser = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo1user()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改信息 -->
			<el-dialog title="修改信息" :visible.sync="dialogFormVisibleXx" center>
				<div style="margin-bottom: 10px;" v-if="typeT==1">
					<span style="width: 200px;display: inline-block;text-align: right;">一级佣金：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入一级佣金"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==2">
					<span style="width: 200px;display: inline-block;text-align: right;">二级佣金：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入二级佣金"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==3">
					<span style="width: 200px;display: inline-block;text-align: right;">用户昵称：</span>
					<el-input style="width:50%;" v-model="money" :controls="false" placeholder="请输入用户昵称"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==4">
					<span style="width: 200px;display: inline-block;text-align: right;">手机号：</span>
					<el-input style="width:50%;" v-model="money" :controls="false" placeholder="请输入手机号"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==5">
					<span style="width: 200px;display: inline-block;text-align: right;">头像：</span>
					<el-upload class="avatar-uploader" v-model="money" style="width:148px;height:148px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;display: inline-block;"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess1" >
						<img v-if="money" :src="money" class="avatar"
							style="border-radius: 6px;width:148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==6">
					<span style="width: 200px;display: inline-block;text-align: right;">邀请人邀请码：</span>
					<el-input style="width:50%;" v-model="money" :controls="false" placeholder="请输入邀请人邀请码"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==7">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==7">
					<span style="width: 200px;display: inline-block;text-align: right;">积分：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入积分"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==8">
					<span style="width: 200px;display: inline-block;text-align: right;">会员编号：</span>
					<el-input style="width:50%;" v-model="money" :controls="false" placeholder="请输入会员编号"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="typeT==9">
					<span style="width: 200px;display: inline-block;text-align: right;">生日：</span>
					<el-date-picker style="width: 50%;" v-model="money" align="right" type="date" format="MM-dd"
						value-format="MM-dd" placeholder="选择生日">
					</el-date-picker>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleXx = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeToXx()">确 定</el-button>
				</div>
			</el-dialog>
			<el-dialog :title="titles" :visible.sync="dialogFormVisible2" center>
				<div style="margin-bottom: 10px;" v-if="titles=='次数'||titles=='门票'">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;display:flex;flex-direction: row;flex-wrap: wrap;" v-if="titles=='次数'">
					<span style="width: 200px;display: inline-block;text-align: right;">次数：</span>
					<el-input style="width:50%;" v-model="age" :controls="false" :placeholder="titles"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible2 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo4()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 报名列表 -->
			<el-dialog title="报名列表" :visible.sync="dialogFormVisibleBm" center width="80%">
				<el-table width="780px" v-loading="tableDataLoading4" :data="baomingData.list">
					<el-table-column label="编号" prop="activityApplyId" width="80" fixed="left">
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
					<el-table-column prop="applyPhone" label="手机号">
					</el-table-column>
					<el-table-column prop="ordersNo" label="订单号">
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
					
					<el-table-column prop="createTime" label="创建时间">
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
					<el-pagination @size-change="handleSizeChangeBm" @current-change="handleCurrentChangeBm"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
						layout="total,sizes, prev, pager, next,jumper" :total="baomingData.totalCount">
					</el-pagination>
				</div>
			</el-dialog>
			<!-- 签到列表 -->
			<el-dialog title="PK列表" :visible.sync="dialogFormVisibleQd" center width="80%">
				<el-table v-loading="tableDataLoading" :data="baomingData.list">
					<el-table-column prop="activityPkId" label="编号" width="80" fixed="left">
					</el-table-column>
					<el-table-column prop="pkType" label="对战类型">
						<template slot-scope="scope">
							<span v-if="scope.row.pkType==0">海选赛(单败)</span>
							<span v-if="scope.row.pkType==1">正赛胜部</span>
							<span v-if="scope.row.pkType==2">正赛败部</span>
						</template>
					</el-table-column>
					<el-table-column prop="isBracket" label="正赛类型">
						<template slot-scope="scope">
							<span v-if="scope.row.isBracket==1">胜者组</span>
							<span v-if="scope.row.isBracket==2">败者组</span>
							<span v-if="scope.row.isBracket==3">最终组</span>
						</template>
					</el-table-column>
					<el-table-column prop="matchName" label="比赛名称">
					</el-table-column>
					<el-table-column prop="applyName" label="选手1(蓝方)" fixed="left" width="150">
						<template slot-scope="scope">
							<span style="color: #3E8EF7;">{{scope.row.applyName}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="applyName2" label="选手2(红方)" fixed="left" width="150">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{scope.row.applyName2}}</span>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="matchTime" label="比赛时间">
					</el-table-column> -->
					<el-table-column prop="roundNum" label="比赛序号">
					</el-table-column>
					<el-table-column prop="matchResult" label="比赛局数">
					</el-table-column>
					<el-table-column prop="pkNum" label="当前轮次">
					</el-table-column>
					<el-table-column prop="pkDetails" label="比赛信息(谁赢,时间)" width="300">
						<template slot-scope="scope">
							<div v-if="scope.row.pkDetails&&scope.row.pkDetails.length>0">
								<div v-for="(item,index) in scope.row.pkDetails" :key="index"
									style="box-shadow: 0px 0px 5px rgba(168, 167, 167, 0.5);margin: 5px;border: 1xp solid #efefef;padding: 5px;">
									<span v-for="(item1,index1) in item" :key="index1">
										<div v-if="item1==scope.row.activityApply1Id" style="color: #3E8EF7;">
											胜者：{{scope.row.applyName}} </div>
										<div v-if="item1==scope.row.activityApply2Id" style="color: #f56c6c;">
											胜者：{{scope.row.applyName2}} </div>
										<div v-if="index1==1">时间：{{item1}}</div>
									</span>
								</div>
							</div>
							<!-- <span>{{scope.row.pkDetails}}</span> -->
						</template>
					</el-table-column>
					<el-table-column prop="activityApply1IdCount" label="选手1赢的场数">
					</el-table-column>
					<el-table-column prop="activityApply2IdCount" label="选手2赢的场数">
					</el-table-column>
					<el-table-column prop="applyName" label="赢者选手" width="150">
						<template slot-scope="scope">
							<span v-if="scope.row.winnerId==scope.row.activityApply1Id">{{scope.row.applyName}}</span>
							<span v-if="scope.row.winnerId==scope.row.activityApply2Id">{{scope.row.applyName2}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="applyName2" label="败者选手" width="150">
						<template slot-scope="scope">
							<span v-if="scope.row.loserId==scope.row.activityApply1Id">{{scope.row.applyName}}</span>
							<span v-if="scope.row.loserId==scope.row.activityApply2Id">{{scope.row.applyName2}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="status" label="状态" fixed='right'>
						<template slot-scope="scope">
							<span v-if="scope.row.status==1">待开始</span>
							<span v-if="scope.row.status==2">进行中</span>
							<span v-if="scope.row.status==3">已结束</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeQd" @current-change="handleCurrentChangeQd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
						layout="total,sizes, prev, pager, next,jumper" :total="baomingData.totalCount">
					</el-pagination>
				</div>
			</el-dialog>
			<!-- 活动相册  -->
			<el-dialog title="PK排名" :visible.sync="dialogFormVisibleXc" center width="80%">
				<el-table v-loading="tableDataLoadingB" :data="baomingData.list">
					<el-table-column prop="userId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="applyName" label="选手">
						<template slot-scope="scope">
							　<span v-if="scope.row.applyName" style="color: #4f9dec;cursor: pointer;">
								{{scope.row.applyName? scope.row.applyName : '-'}}
							</span>
						</template>
					</el-table-column>
					<el-table-column prop="applyAvatar" label="选手头像">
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
					<el-table-column prop="apply_phone" label="手机号">
					</el-table-column>
					<el-table-column prop="counts" label="成绩">
					</el-table-column>
					
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeXc" @current-change="handleCurrentChangeXc"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
						layout="total,sizes, prev, pager, next,jumper" :total="baomingData.totalCount">
					</el-pagination>
				</div>
			</el-dialog>
			<el-dialog title="晋级图" :visible.sync="dialogFormVisibleVido" center width="1260px">
				<div style="text-align: right;">
					<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="VideoSelect">
						刷新
					</el-button>
				</div>
				<div v-if='finalBracket||winnersBracket||losersBracket' style="text-align: center;">
					<div>
						<div v-if="finalBracket.round1&&finalBracket.round1.length>0">
							<div v-for="(item,index) in finalBracket.round1" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="yiqiang" style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
										<img v-if="item.applyAvatar" :src="item.applyAvatar" style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName}}
									</div>
								</div>
							</div>
						</div>
				
						<div v-if="winnersBracket.round4&&winnersBracket.round4.length>0">
							<div v-for="(item,index) in winnersBracket.round4" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="liangqiang" style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
										<img v-if="item.applyAvatar" :src="item.applyAvatar" style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName}}
									</div>
									<span style="display: inline-block;line-height: 60px;color: #4f9dec;">VS</span>
									<div class="liangqiang" style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
										<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
											style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName2}}
									</div>
								</div>
							</div>
						</div>
				
						<div v-if="winnersBracket.round3&&winnersBracket.round3.length>0">
							<div v-for="(item,index) in winnersBracket.round3" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="siqiang" style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
										<img v-if="item.applyAvatar" :src="item.applyAvatar" style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName}}
									</div>
									<span style="display: inline-block;line-height: 60px;color: #4f9dec;">VS</span>
									<div class="siqiang" style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
										<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
											style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName2}}
									</div>
								</div>
							</div>
						</div>
				
						<div v-if="winnersBracket.round2&&winnersBracket.round2.length>0">
							<div v-for="(item,index) in winnersBracket.round2" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="baquang" style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
										<img v-if="item.applyAvatar" :src="item.applyAvatar" style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName}}
									</div>
									<span style="display: inline-block;line-height: 60px;color: #4f9dec;">VS</span>
									<div class="baquang" style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
										<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
											style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName2}}
									</div>
								</div>
							</div>
						</div>
				
						<div v-if="winnersBracket.round1&&winnersBracket.round1.length>0">
							<div v-for="(item,index) in winnersBracket.round1" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div
										style="display: inline-block;border: 1px solid #999;border-radius: 5px;height: 50px;width: 60px;margin: 3px;text-align: center;overflow-wrap: break-word;box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;max-height:50px;">
										<img v-if="item.applyAvatar" :src="item.applyAvatar" style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName}}
									</div>
									<span style="display: inline-block;line-height: 60px;color: #4f9dec;">VS</span>
									<div
										style="display: inline-block;border: 1px solid #999;border-radius: 5px;height: 50px;width: 60px;margin: 3px;text-align: center;overflow-wrap: break-word;box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;max-height:50px;">
										<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
											style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName2}}
									</div>
								</div>
				
							</div>
						</div>
				
						<div v-if="losersBracket.round1&&losersBracket.round1.length>0">
							<div v-for="(item,index) in losersBracket.round1" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="baquang" style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
										<img v-if="item.applyAvatar" :src="item.applyAvatar" style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName}}
									</div>
									<span style="display: inline-block;line-height: 60px;color: #f56c6c;">VS</span>
									<div class="baquang" style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
										<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
											style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName2}}
									</div>
								</div>
							</div>
						</div>
				
						<div v-if="losersBracket.round2&&losersBracket.round2.length>0">
							<div v-for="(item,index) in losersBracket.round2" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="baquang1" style="display: flex;flex-wrap: wrap;">
										<div class="baquang baquang2"
											style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
											<img v-if="item.applyAvatar" :src="item.applyAvatar"
												style="width: 20px;height: 20px;border-radius: 50%;" />
											{{item.applyName}}
										</div>
										<span style="display: inline-block;line-height: 60px;color: #f56c6c;">VS</span>
										<div class="baquang baquang2"
											style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
											<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
												style="width: 20px;height: 20px;border-radius: 50%;" />{{item.applyName2}}
										</div>
									</div>
								</div>
							</div>
						</div>
				
						<div v-if="losersBracket.round3&&losersBracket.round3.length>0">
							<div v-for="(item,index) in losersBracket.round3" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="siqiang" style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
										<img v-if="item.applyAvatar" :src="item.applyAvatar" style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName}}
									</div>
									<span style="display: inline-block;line-height: 60px;color: #f56c6c;">VS</span>
									<div class="siqiang" style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
										<img  v-if="item.applyAvatar2":src="item.applyAvatar2"
											style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName2}}
									</div>
								</div>
							</div>
						</div>
				
						<div v-if="losersBracket.round4&&losersBracket.round4.length>0">
							<div v-for="(item,index) in losersBracket.round4" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="siqiang1" style="display: flex;flex-wrap: wrap;">
										<div class="siqiang siqiang2"
											style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
											<img v-if="item.applyAvatar" :src="item.applyAvatar"
												style="width: 20px;height: 20px;border-radius: 50%;" />
											{{item.applyName}}
										</div>
										<span style="display: inline-block;line-height: 60px;color: #f56c6c;">VS</span>
										<div class="siqiang siqiang2"
											style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
											<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
												style="width: 20px;height: 20px;border-radius: 50%;" />
											{{item.applyName2}}
										</div>
									</div>
								</div>
							</div>
						</div>
				
						<div v-if="losersBracket.round5&&losersBracket.round5.length>0">
							<div v-for="(item,index) in losersBracket.round5" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="liangqiang" style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
										<img v-if="item.applyAvatar" :src="item.applyAvatar" style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName}}
									</div>
									<span style="display: inline-block;line-height: 60px;color: #f56c6c;">VS</span>
									<div class="liangqiang" style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
										<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
											style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName2}}
									</div>
								</div>
							</div>
						</div>
				
						<div v-if="losersBracket.round6&&losersBracket.round6.length>0">
							<div v-for="(item,index) in losersBracket.round6" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="liangqiang1" style="display: flex;flex-wrap: wrap;">
										<div class="liangqiang liangqiang2"
											style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
											<img v-if="item.applyAvatar" :src="item.applyAvatar"
												style="width: 20px;height: 20px;border-radius: 50%;" />
											{{item.applyName}}
										</div>
										<span style="display: inline-block;line-height: 60px;color: #f56c6c;">VS</span>
										<div class="liangqiang liangqiang2"
											style="box-shadow: 0px 0px 10px rgba(245, 108, 108, 0.9);">
											<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
												style="width: 20px;height: 20px;border-radius: 50%;" />
											{{item.applyName2}}
										</div>
									</div>
				
								</div>
							</div>
						</div>
				
						<div v-if="finalBracket.round1&&finalBracket.round1.length>0">
							<div v-for="(item,index) in finalBracket.round1" :key="index"
								style="display: inline-block;align-items: center;">
								<div style="display: flex;flex-wrap: wrap;">
									<div class="yiqiang" style="box-shadow: 0px 0px 10px rgba(79, 157, 236, 0.9);">
										<img v-if="item.applyAvatar2" :src="item.applyAvatar2"
											style="width: 20px;height: 20px;border-radius: 50%;" />
										{{item.applyName2}}
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</el-dialog>
			<!-- 修改会员 -->
			<el-dialog title="修改会员" :visible.sync="dialogFormVisible3" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">会员等级：</span>
					<el-select v-model="vipIndex" style="width:200px;margin-left: 10px;">
						<el-option v-for="(item,index) in tableDataVip" :key="index" :value="item.vipIndex"
							:label="item.vipName">
							<!-- 等级{{item.vipIndex}}:{{item.vipName}} -->
						</el-option>
					</el-select>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible3 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo3()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改信用分 -->
			<el-dialog title="修改信用分" :visible.sync="dialogFormVisibleXyf" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">信用分：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入信用分"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">理由：</span>
					<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" :controls="false"
						placeholder="请输入理由"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleXyf = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeToXyf()">确 定</el-button>
				</div>
			</el-dialog>
			<el-dialog title="约球成员" :visible.sync="dialogFormVisibleYq" center width="80%">
				<div style="margin:10px;display: inline-block;">
					<el-button size="mini" type="primary" @click="selectYy()">刷新</el-button>
					<!-- <el-button size="mini" type="primary" @click="clearYy()">重置</el-button> -->
				</div>
				<el-table v-loading="tableDataLoadingPt" :data="tableDataUder.list">
					<el-table-column prop="dateBallId" label="编号" width="80"></el-table-column>
					<el-table-column prop="userName" label="昵称">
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
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeYy" @current-change="handleCurrentChangeYy"
						:page-sizes="[5, 10, 15, 20]" :page-size="limitU" :current-page="pageU"
						layout="total,sizes, prev, pager, next,jumper" :total="tableDataUder.totalCount">
					</el-pagination>
				</div>
			</el-dialog>
			<!-- 添加 会员值 -->
			<el-dialog title="添加会员值" :visible.sync="dialogFormVisibleHyz" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">充值</el-radio>
						<el-radio :label="2">消费</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">会员值：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入会员值"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleHyz = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeToHyz()" v-if="!Loading">确 定</el-button>
					<el-button type="primary" v-else v-loading="Loading">确 定</el-button>
				</div>
			</el-dialog>

			<!-- 教练模块 弹框 -->
			<!-- 修改教练信息 -->
			<el-dialog title="修改教练信息" :visible.sync="dialogFormVisible10" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">教练名称：</span>
					<el-input style="width:50%;" v-model="artificerName" type="text" placeholder="请输入教练名称"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">简介：</span>
					<el-input style="width:50%;" v-model="content" type="text" placeholder="请输入简介"></el-input>
				</div>
				<!-- <div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">接单开始时间：</span>
					<el-date-picker style="width: 50%;margin-left: 10px;" v-model="beginTime" align="right"
						type="datetime"  format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择时间">
					</el-date-picker>&nbsp;&nbsp;&nbsp;
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">接单结束时间：</span>
					<el-date-picker style="width: 50%;margin-left: 10px;" v-model="finishTime" align="right"
						type="datetime"  format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择时间">
					</el-date-picker>&nbsp;&nbsp;&nbsp;
				</div> -->
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">城市：</span>
					<el-input style="width:50%;" v-model="city" type="text" placeholder="请输入城市"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">经度：</span>
					<el-input style="width:50%;" v-model="longitude" type="text" placeholder="请输入经度"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">纬度：</span>
					<el-input style="width:50%;" v-model="latitude" type="text" placeholder="请输入纬度"></el-input>
				</div>
				<div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">项目类型：</span>
					<el-select v-model="classifyId" style="width:50%;margin-left: 10px;">
						<el-option v-for="item in fwData" :key="item.id" :label="item.value" :value="item.id">
						</el-option>
					</el-select>&nbsp;&nbsp;
				</div>
				<div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">是否优选：</span>
					<el-radio-group v-model="isGoods">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="2">否</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">是否是高级教练：</span>
					<el-radio-group v-model="isHot">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="2">否</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">出行方式：</span>
					<el-radio-group v-model="tripWay">
						<el-radio :label="1">公交</el-radio>
						<el-radio :label="2">出租</el-radio>
						<el-radio :label="3">免费</el-radio>
					</el-radio-group>
				</div>
				<!-- <div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">是否到店：</span>
					<el-radio-group v-model="isShop">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="2">否</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">是否上门：</span>
					<el-radio-group v-model="isHome">
						<el-radio :label="1">是</el-radio>
						<el-radio :label="2">否</el-radio>
					</el-radio-group>
				</div> -->
				<!-- <div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">性别限制：</span>
					<el-radio-group v-model="isSex">
						<el-radio :label="0">不限制</el-radio>
						<el-radio :label="1">男</el-radio>
						<el-radio :label="2">女</el-radio>
					</el-radio-group>
				</div> -->
				<div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">教练头像：</span>
					<div
						style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
						<el-upload class="avatar-uploader" v-model="artificerImg"
							:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
							:on-success="handleAvatarSuccess1Jl" :on-progress="onprogress2">
							<!-- <el-progress type="circle" :percentage="100" status="success"></el-progress> -->
							<img v-if="artificerImg!=''" :src="artificerImg" class="avatar"
								style="border-radius: 6px;width: 148px;height: 148px;" />
							<i v-else class="el-icon-plus avatar-uploader-icon iconss"></i>
							<!-- <el-progress v-if="percentage2>0&&percentage2<100" type="circle" :percentage="percentage2">
							</el-progress> -->
						</el-upload>
					</div>
				</div>
				<div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">证书：</span>
					<div class="imgs" v-for="(item,index) in certificate" :key="index">
						<img width="100%" class="images" height="100%" :src="item" alt="">
						<span class="dels">
							<i class="el-icon-delete" @click="clear1(index)"></i>
						</span>
					</div>
					<div class="imgs" style="width: 50%;">
						<el-upload :action="$http.adornUrlUp('alioss/uploadWatermark')" list-type="picture-card"
							:show-file-list="false" :on-success="handleUploadSuccess3" :on-progress="onprogress1">
							<el-progress v-if="percentage1>0 && percentage1<100" type="circle"
								:percentage="percentage1">
							</el-progress>
							<i v-else class="el-icon-plus"></i>
						</el-upload>
					</div>
				</div>
				<div style="margin-bottom: 10px;display:flex;">
					<span style="width: 200px;display: inline-block;text-align: right;">教练生活照：</span>
					<div class="imgs" v-for="(item,index) in lifePhoto" :key="index">
						<img width="100%" class="images" height="100%" :src="item" alt="">
						<span class="dels">
							<i class="el-icon-delete" @click="clear2(index)"></i>
						</span>
					</div>
					<div class="imgs" style="width: 50%;">
						<el-upload :action="$http.adornUrlUp('alioss/upload')" list-type="picture-card"
							:show-file-list="false" :on-success="handleUploadSuccess4" :on-progress="onprogress1">
							<el-progress v-if="percentage1>0 && percentage1<100" type="circle"
								:percentage="percentage1">
							</el-progress>
							<i v-else class="el-icon-plus"></i>
						</el-upload>
					</div>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible10 = false">取 消</el-button>
					<el-button type="primary" @click="refusetoUp()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改忙时 -->
			<el-dialog title="修改忙时" :visible.sync="dialogFormVisibleMs" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">日期：</span>
					<el-date-picker style="width: 160px;margin-left: 10px;" v-model="artificerDates" align="right"
						type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择时间"
						@change="mangshi(artificerDates)">
					</el-date-picker>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">时间：</span>
					<el-checkbox-group v-model="times">
						<el-checkbox v-for="(item,index) in timeLis" :key="index" :label="item.times"
							:disabled="item.classify==1">{{item.times}}</el-checkbox>
					</el-checkbox-group>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleMs = false">取 消</el-button>
					<el-button type="primary" @click="timesUp()">确 定</el-button>
				</div>
			</el-dialog>
			<!--  -->
			<!-- 续费记录 -->
			<el-dialog title="续费记录" :visible.sync="dialogFormVisibleXf" center width="80%">
				<el-table width="780px" v-loading="dialogFormVisibleVip" :data="xufeiData.list">
					<el-table-column fixed prop="id" width="80" label="编号">
					</el-table-column>
					<el-table-column prop="cashPledge" label="续费类型">
						<template slot-scope="scope">
							<span v-if="scope.row.type==1">优惠券</span>
							<span v-if="scope.row.type==2">会员卡</span>
							<span v-if="scope.row.type==3">微信</span>
						</template>
					</el-table-column>
					<el-table-column prop="title" label="标题" width="200">
					</el-table-column>
					<el-table-column prop="selfCouponUser.couponName" label="优惠券名称" width="200">
						<template slot-scope="scope">
							<span
								v-if="scope.row.type==1">{{scope.row.selfCouponUser?scope.row.selfCouponUser.couponName:'-'}}</span>
							<span v-else>-</span>
						</template>
					</el-table-column>

					<el-table-column prop="url" label="金额">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{scope.row.url?scope.row.url:'-'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createAt" label="操作时间" width="160">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeXf" @current-change="handleCurrentChangeXf"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="sizeU" :current-page="pageU"
						layout="total,sizes, prev, pager, next,jumper" :total="xufeiData.totalPage">
					</el-pagination>
				</div>
			</el-dialog>
			<!-- 不可提现添加金额 -->
			<el-dialog title="修改金额" :visible.sync="dialogFormVisibleBzj" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">金额：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						placeholder="请输入金额"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleBzj = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo1()">确 定</el-button>
				</div>
			</el-dialog>
		</el-tabs>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				btnisShow: false,
				store_id: '',
				store_idT: '',
				tableDataqqq: [],
				openValue: 1,
				closeValue: 2,
				state: 1,
				size: 10,
				limit: 10,
				page: 1,
				userId: '',
				phone: '',
				totalnum: 0,
				startTime: '',
				endTime: '',
				flag: 1,
				content: '',
				title: '',
				status: 0,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				tablenum: {},
				tableData: {},
				userCertification: {},
				userData: [],
				tableDatamin: [],
				withdrawData: [],
				integralData: [],
				walletData: [],
				rechargeData: [],
				DiscussData: [],
				activeName: 'first',
				tableDataLoading: true,
				dialogFormVisible1: false,
				dialogFormVisibleuser: false,
				typeuser: '',
				relationId: '',
				type: '',
				money: '',
				useryonghuid: '',
				titleqqq: '',
				tableDataYhq: {},
				typeT: 1,
				dialogFormVisibleXx: false,
				userEntity: {},
				states: 4,
				classify: 1,
				statusmain: [{
						value: 1,
						label: '一级'
					},
					{
						value: 2,
						label: '二级'
					},
				],
				tableDataLoadingje: false,
				isVip: 2,
				kamiData: {},
				indexType: 1,
				jifenData: {},
				dialogFormVisible2: false,
				titles: '',
				age: '',
				liwuData: {},
				tableDataQz: {},
				yuewanData: {},
				baomingData: {},

				activityId: '',
				limitB: 10,
				pageB: 1,
				dialogFormVisibleQd: false,
				dialogFormVisibleXc: false,
				dialogFormVisibleBm: false,
				tableDataLoading4: false,
				tableDataLoadingB: false,
				dialogFormVisibleVido: false,
				choicenData: {},
				ordersId: '',
				pageF: 1,
				sizeF: 10,
				dialogFormVisible3: false,
				tableDataVip: [],
				vipIndex: '',
				takeData: {},
				autonymData: {},
				tableDataXyf: {},
				size1: 10,
				page1: 1,
				dialogFormVisibleXyf: false,
				dialogFormVisibleYq: false,
				tableDataLoadingPt: false,
				tableDataUder: {},
				limitU: 10,
				pageU: 1,
				userNameU: '',
				phoneU: '',
				dateBallId: '',
				liuyanData: {},
				dizhiData: [],
				huiyuanzhiData: {},
				walletDataHyz: {},
				dialogFormVisibleHyz: false,
				Loading: false,
				// 教练模块 参数
				dialogFormVisible10: false,
				percentage1: 0,
				percentage2: 0,
				artificerXg: {},
				// 教练信息
				artificerName: '',
				content: '',
				beginTime: '',
				finishTime: '',
				longitude: '',
				latitude: '',
				artificerImg: '',
				certificate: [],
				lifePhoto: [],
				artificerId: '',
				fwData: [],
				classifyId: '',
				classType: '',
				isGoods: '',
				isHot: '',
				tripWay: '',
				city: '',
				isShop: '',
				isHome: '',
				isSex: 0,
				artificerDate: '',
				artificer: {},
				pingluData: {},
				pinglunData: {},
				dingdanData: {},
				jiedanData: {},
				takeDataXm: [],
				guanzhuData: {},
				tableDataWz: {},
				tableDataDg:{},
				tableDataZx:{},
				timeList: [],
				timeLis: [{
						times: '00:00',
						classify: 2
					}, {
						times: '01:00',
						classify: 2
					}, {
						times: '02:00',
						classify: 2
					}, {
						times: '03:00',
						classify: 2
					}, {
						times: '04:00',
						classify: 2
					},
					{
						times: '05:00',
						classify: 2
					}, {
						times: '06:00',
						classify: 2
					}, {
						times: '07:00',
						classify: 2
					}, {
						times: '08:00',
						classify: 2
					},
					{
						times: '09:00',
						classify: 2
					}, {
						times: '10:00',
						classify: 2
					}, {
						times: '11:00',
						classify: 2
					}, {
						times: '12:00',
						classify: 2
					},
					{
						times: '13:00',
						classify: 2
					}, {
						times: '14:00',
						classify: 2
					}, {
						times: '15:00',
						classify: 2
					}, {
						times: '16:00',
						classify: 2
					},
					{
						times: '17:00',
						classify: 2
					}, {
						times: '18:00',
						classify: 2
					}, {
						times: '19:00',
						classify: 2
					}, {
						times: '20:00',
						classify: 2
					},
					{
						times: '21:00',
						classify: 2
					}, {
						times: '22:00',
						classify: 2
					}, {
						times: '23:00',
						classify: 2
					},
				],
				
				artificerDates: '',
				times: [],
				dialogFormVisibleMs: false,
				xufeiData: {},
				dialogFormVisibleXf: false,
				sizeU: 10,
				pageU: 1,
				ordersNo: '',
				dialogFormVisibleBzj: false,
				tablemoneyB: '',
				typeType: 1,
				dialogFormVisibleVip: false,
				winnersBracket: {},
				losersBracket: {},
				finalBracket: {},


			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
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
			// 状态
			change(val, id) {
				this.$http({
					url: this.$http.adornUrl(`user/updateState/${id}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.teamSelect()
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
			// 删除评论
			deletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('comment/deleteComment'),
						method: 'post',
						params: this.$http.adornParams({
							'id': row.commentId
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
									this.userDiscuss()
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
			// 团长跳转详情页
			colonelClick(relationId) {
				this.$http({
					url: this.$http.adornUrl('user/selectUserByInvitationCode'),
					method: 'get',
					params: this.$http.adornParams({
						'invitationCode': relationId,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					let id = returnData.userEntity.userId
					this.$router.push({
						path: '/userDetail1',
						query: {
							userId: id
						}
					})
					this.dataSelect()
				})
			},
			// 详情跳转
			updates(userId) {
				this.$router.push({
					path: '/userDetail1',
					query: {
						userId: userId
					}
				})
			},
			// tabs切换
			handleClick(tab, event) {
				if (tab._props.label == '用户详情') {
					this.dataSelect()
				}
				
				if (tab._props.label == '用户消息') {
					this.states = 5
					this.userSelect1()
				}
				
				if (tab._props.label == '提现记录') {
					this.withdrawSelect()
				}
				
				if (tab._props.label == '钱包明细') {
					this.walletSelect()
				}
				
				
				if (tab._props.label == '支付明细') {
					this.rechargeSelect()
				}
				if (tab._props.label == '积分明细') {
					this.walletSelectJf()
				}
				
				if (tab._props.label == '我发布的赛事') {
					this.limit = 10
					this.page = 1
					this.lySelect()
				}
				if (tab._props.label == '我的报名') {
					this.limit = 10
					this.page = 1
					this.yuewanSelect()
				}
				
			},
			handleSizeChangeYw(val) {
				this.limit = val
				this.yuewanSelect()
			},
			handleCurrentChangeYw(val) {
				this.page = val
				this.yuewanSelect()
			},
			handleSizeChangeLw(val) {
				this.limit = val
				this.lySelect()
			},
			handleCurrentChangeLw(val) {
				this.page = val
				this.lySelect()
			},
			
			handleSizeChange1(val) {
				this.size = val
				this.userSelect1()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.userSelect1()
			},
			handleSizeChange2(val) {
				this.size = val
				this.walletSelect()
			},
			handleCurrentChange2(val) {
				this.page = val
				this.walletSelect()
			},
			
			
			handleSizeChangeJf(val) {
				this.size = val
				this.walletSelectJf()
			},
			handleCurrentChangeJf(val) {
				this.page = val
				this.walletSelectJf()
			},
			handleSizeChange3(val) {
				this.size = val
				this.rechargeSelect()
			},
			handleCurrentChange3(val) {
				this.page = val
				this.rechargeSelect()
			},

			handleSizeChange11(val) {
				this.size = val
				this.withdrawSelect()
			},
			handleCurrentChange11(val) {
				this.page = val
				this.withdrawSelect()
			},

			handleSizeChangeBm(val) {
				this.limitB = val
				this.baomingSelect()
			},
			handleCurrentChangeBm(val) {
				this.pageB = val
				this.baomingSelect()
			},
			handleSizeChangeQd(val) {
				this.limitB = val
				this.qiandaoSelect()
			},
			handleCurrentChangeQd(val) {
				this.pageB = val
				this.qiandaoSelect()
			},
			handleSizeChangeXc(val) {
				this.limitB = val
				this.xiangceSelect()
			},
			handleCurrentChangeXc(val) {
				this.pageB = val
				this.xiangceSelect()
			},
			
			
			
			handleSizeChangeYy(val) {
				this.limitU = val;
				this.dataSelectYy()
			},
			handleCurrentChangeYy(val) {
				this.pageU = val;
				this.dataSelectYy()
			},
			
			timeDate2() {
				this.rechargeSelect()
			},
			selectchaguan() {
				this.shopSelectchaguan()
			},
			
			// 更改状态
			stateChange(userId, type) {
				this.$confirm(`确定要更改用户状态吗?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`user/updateUserStatusByUserId?userId=${userId}`),
						method: 'get',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '修改成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'success',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			//获取台球馆
			shopSelectchaguan() {
				this.$http({
					url: this.$http.adornUrl('tearoom/selectTearoomList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': 100,
						'tearoomName': this.titleqqq,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableDataqqq = returnData
				})
			},
			//修改用户身份
			Changeuser(userId, type) {
				console.log(userId, type)
				if (this.tableData.tearoomId) {
					this.store_idT = this.tableData.tearoomId
					this.typeuser = 3
				} else {
					this.store_idT = ''
					this.typeuser = 1
				}
				this.store_id = ''
				this.useryonghuid = userId
				if (type == 2) {
					this.$notify({
						title: '警告',
						message: '改用户为商家无须更改身份',
						type: 'warning',
						duration: 1500,
					});
					this.dialogFormVisibleuser = false
				} else {
					this.dialogFormVisibleuser = true
					this.shopSelectchaguan()
				}
			},
			addbaojie(store_id) {
				this.store_id = store_id
				// this.btnisShow = true
				//调用倒计时方法
				this.StairNoticeTo1user();
			},
			StairNoticeTo1user() {
				if (this.typeuser == 3) {
					if (this.store_id == '') {
						this.$notify({
							title: '提醒',
							message: '请选择绑定的商户',
							type: 'warning',
							duration: 1500,
						});
						return
					}
				} else {
					this.store_id = 0
				}
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData({
						'userId': this.useryonghuid,
						'tearoomId': this.store_id,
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
								this.dialogFormVisibleuser = false
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {}
						})
					}
				})
			},
			// 获取数据列表
			dataSelect() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('user/' + userId),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						let returnData = data.data;
						// if (data.data.userEntity.vipIndex) {
						// 	for (var j in this.tableDataVip) {
						// 		if (data.data.userEntity.vipIndex == this.tableDataVip[j].vipIndex) {
						// 			data.data.userEntity.vipName = this.tableDataVip[j].vipName
						// 		}
						// 	}
						// }
						this.userEntity = returnData;
						this.tableData = returnData.userEntity
						this.phone = returnData.mobile
						if (returnData.userCertification) {
							this.userCertification = returnData.userCertification
						}
					}
				})
				// // 获取积分
				// this.$http({
				// 	url: this.$http.adornUrl('integral/selectByUserId'),
				// 	method: 'get',
				// 	params: this.$http.adornParams({
				// 		'userId': userId,
				// 	})
				// }).then(({
				// 	data
				// }) => {
				// 	if (data.code === 0) {
				// 		let returnData = data.data;
				// 		this.userEntity = returnData;
				// 		this.jifenData = returnData
				// 	}
				// })
				// // 获取 会员值
				// this.$http({
				// 	url: this.$http.adornUrl('userVipDetails/selectUserVipDetailsByUserId'),
				// 	method: 'get',
				// 	params: this.$http.adornParams({
				// 		'userId': userId,
				// 	})
				// }).then(({
				// 	data
				// }) => {
				// 	if (data.code === 0) {
				// 		let returnData = data.data;
				// 		this.huiyuanzhiData = returnData
				// 	}
				// })
			},
			// 获取团队成员
			teamSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('orders/selectTeamUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'userId': userId,
						'page': this.page,
						'limit': this.size,
						'type': this.classify
					})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableDatamin = returnData.list;
						this.totalnum = returnData.totalCount
					}
				})
			},
			// 获取用户消息
			userSelect1() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'state': this.states,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.userData = returnData;
				})
			},
			
			// 获取用户提现记录
			withdrawSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('/cash/selectPayDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.withdrawData = returnData;
					}
				})
			},
			
			// 获取钱包明细
			walletSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('Details/balanceDetailed'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.walletData = returnData;
					}
				})
			},
			
			// 积分明细
			walletSelectJf() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('integral/details'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.walletData = returnData;
					}
				})
			},
			// 获取支付明细
			rechargeSelect() {
				if (this.endTime == '') {
					this.endTime = this.info.stockDate
				}
				if (this.startTime == '') {
					this.startTime = this.info2.stockDate2
				}
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('cash/selectUserRechargeByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'endTime': this.endTime,
						'startTime': this.startTime,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data
						this.rechargeData = returnData
					}
				})
				this.tableDataLoading = true
			},
			// 获取用户评价
			userDiscuss() {
				let userId = this.$route.query.userId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('comment/selectCommentList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.DiscussData = returnData
					}
				})
			},
			// 不可提现金额支付
			rechargenone(index) {
				this.indexType = index
				this.type = ''
				this.money = ''
				this.isVip = 2
				this.dialogFormVisible1 = true
				this.tableDataLoadingje = false
			},
			StairNoticeToYe() {
				let userId = this.$route.query.userId
				if (this.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择修改类型',
						type: 'warning'
					})
					return
				}
				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入金额',
						type: 'warning'
					})
					return
				}
				if (this.indexType == 1) {
					if (Number(this.userEntity.money) <= 0) {
						if (this.type == 2) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '当前会员卡余额已为0，不可在减少！',
								type: 'warning'
							})
							return
						}
					}
					if (this.type == 2) {
						if (Number(this.userEntity.money) < Number(this.money)) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '减少金额不能多于：' + this.userEntity.money,
								type: 'warning'
							})
							return
						}
					}
					var url = `user/addCannotMoney/${userId}/${this.money}/${this.type}`

					var datas = {
						'isVip': this.isVip
					}
				} else {

					if (Number(this.userEntity.inviteMoney) <= 0) {
						if (this.type == 2) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '当前收益金额已为0，不可在减少！',
								type: 'warning'
							})
							return
						}
					}
					if (this.type == 2) {
						if (Number(this.userEntity.inviteMoney) < Number(this.money)) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '减少金额不能多于：' + this.userEntity.inviteMoney,
								type: 'warning'
							})
							return
						}
					}
					var url = `user/updateInviteMoney/${userId}/${this.money}/${this.type}`
					var datas = {}
				}
				this.tableDataLoadingje = true
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData(datas)
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.type = ''
								this.money = ''
								this.tableDataLoadingje = false
								this.dataSelect()
							}
						})
						this.dialogFormVisible1 = false
					} else {
						this.$message.error(data.msg)
					}
				})
			},
			
			// 修改信息弹框
			ChangeuserUpdate(row, index) {
				this.typeT = index
				this.type = ''
				if (index == 3) {
					this.money = row.userName
				} else if (index == 4) {
					this.money = row.phone
				} else if (index == 5) {
					this.money = row.avatar
				} else if (index == 6) {
					this.money = row.inviterCode
				} else if (index == 7) {
					this.type = 1
					this.money = ''
				} else if (index == 8) {
					this.money = row.vipNo

				} else if (index == 9) {
					if (row.birthday) {
						this.money = row.birthday
					} else {
						this.money = ''
					}

				} else if (index == 1) {
					this.money = row.zhiRate
				} else if (index == 2) {
					this.money = row.feiRate

				} else {
					this.type = 1
					this.money = ''

				}
				this.dialogFormVisibleXx = true
			},
			handleAvatarSuccess1(file) {
				this.money = file.data;
			},
			// 修改信息
			StairNoticeToXx() {
				let userId = this.$route.query.userId
				var datas = {
					userId: userId
				}
				if (this.typeT == 1) {
					var texts = '请输入佣金比例'
					datas.zhiRate = this.money
				}
				if (this.typeT == 2) {
					var texts = '请输入佣金比例'
					datas.feiRate = this.money
				}
				if (this.typeT == 3) {
					var texts = '请输入用户昵称'
					datas.userName = this.money
				}
				if (this.typeT == 4) {
					var texts = '请输入手机号'
					datas.phone = this.money
				}
				if (this.typeT == 5) {
					var texts = '请上传头像'
					datas.avatar = this.money
				}
				if (this.typeT == 6) {
					var texts = '请输入邀请人邀请码'
					datas.inviterCode = this.money
				}
				if (this.typeT == 8) {
					var texts = '请输入会员编号'
					datas.vipNo = this.money
				}
				if (this.typeT == 9) {
					var texts = '请选择日期'
					datas.birthday = this.money
				}

				if (this.money === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: texts,
						type: 'warning'
					})
					return
				}
				if (this.typeT == 7) {
					var texts = '请输入积分'
					datas.integral = this.money
					datas.type = this.type
					this.$http({
						url: this.$http.adornUrl('integral/updateUserIntegral'),
						method: 'post',
						params: this.$http.adornParams(datas)
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '修改成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							this.dialogFormVisibleXx = false
						} else {
							this.$message.error(data.msg)
						}
					})
				} else {
					this.$http({
						url: this.$http.adornUrl('user/updateUserByUserId'),
						method: 'post',
						data: this.$http.adornData(datas)
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '修改成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							this.dialogFormVisibleXx = false
						} else {
							this.$message.error(data.msg)
						}
					})
				}
			},
			
			ageChange(userId, age, index) {
				if (index == 5) {
					this.age = ''
					this.type = 1
					this.titles = '次数'
				}
				this.dialogFormVisible2 = true
			},
			StairNoticeTo4() {
				let userId = this.$route.query.userId
				let datas = {}
				datas.userId = userId
				if (this.titles == '次数') {
					datas.num = this.age
					datas.type = this.type
					this.$http({
						url: this.$http.adornUrl('admin/createCountRecord/giveUserCreateCount'),
						method: 'post',
						params: this.$http.adornParams(datas)
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '修改成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dialogFormVisible2 = false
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
					return
				}
			},
			// 我的报名
			yuewanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('activity/selectActivityApplyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'status': '',
						'activityId': '',
						'activityName': '',
						'userName': '',
						'phone': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					// if (data.data.list.length > 0) {
					// 	for (var i in data.data.list) {
					// 		let payMoney = ''
					// 		let zhiMoney = ''
					// 		let feiMoney = ''
					// 		if (data.data.list[i].payMoney) {
					// 			payMoney = Number(data.data.list[i].payMoney)
					// 		} else {
					// 			payMoney = 0
					// 		}
					// 		if (data.data.list[i].zhiMoney) {
					// 			zhiMoney = Number(data.data.list[i].zhiMoney)
					// 		} else {
					// 			zhiMoney = 0
					// 		}
					// 		if (data.data.list[i].feiMoney) {
					// 			feiMoney = Number(data.data.list[i].feiMoney)
					// 		} else {
					// 			feiMoney = 0
					// 		}
					// 		data.data.list[i].pingMoney = (payMoney - zhiMoney - feiMoney).toFixed(2)
					// 	}
					// }
					let returnData = data.data;
					this.yuewanData = returnData;
				})
			},
			// 我发布的赛事
			lySelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('activity/selectActivityList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userName': '',
						'phone': '',
						'status': '',
						'activityName': '',
						'userId': userId
					})

				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.liwuData = returnData;
				})
			},
			
			// 报名列表弹框
			shenhe(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.dialogFormVisibleBm = true
				this.baomingSelect()
			},
			// 获取报名列表
			baomingSelect() {
				this.$http({
					url: this.$http.adornUrl('activity/selectActivityApplyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'activityId': this.activityId,
						'activityName': '',
						'userName': '',
						'phone': '',
						'status': '',
					})
				}).then(({
					data
				}) => {
					console.log('', data)
					if (data.code == 0) {
						this.tableDataLoading = false
						if (data.data.list.length > 0) {
							for (var i in data.data.list) {
								let payMoney = ''
								let zhiMoney = ''
								let feiMoney = ''
								if (data.data.list[i].payMoney) {
									payMoney = Number(data.data.list[i].payMoney)
								} else {
									payMoney = 0
								}
								if (data.data.list[i].zhiMoney) {
									zhiMoney = Number(data.data.list[i].zhiMoney)
								} else {
									zhiMoney = 0
								}
								if (data.data.list[i].feiMoney) {
									feiMoney = Number(data.data.list[i].feiMoney)
								} else {
									feiMoney = 0
								}
								data.data.list[i].pingMoney = (payMoney - zhiMoney - feiMoney).toFixed(2)
							}
						}
						let returnData = data.data
						this.baomingData = returnData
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
			// PK列表 弹框
			qiandao(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.dialogFormVisibleQd = true
				this.qiandaoSelect()
			},
			// 获取PK列表
			qiandaoSelect() {
				this.$http({
					url: this.$http.adornUrl('activityPk/selectActivityPkList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						// 'state': 110,
						// 'platform': '',
						'activityId': this.activityId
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
									for (var j in arr) {
										var arr1 = []
										if (arr[j] != '') {
											arr1.push(arr[j])
											var arr2 = []
											for (var l in arr1) {
												var arr3 = arr1[l].split(',')
												for (var b in arr3) {
													arr3[0] = Number(arr3[0])
													arr2.push(arr3)
												}
											}
											data.data.list[i].pkDetails = arr2
										}
									}
								}
							}
						}
						let returnData = data.data
						this.baomingData = returnData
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
			// PK排名 弹框
			xiangce(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.dialogFormVisibleXc = true
				this.xiangceSelect()
			},
			xiangceSelect() {
				this.tableDataLoadingB = true
				this.$http({
					url: this.$http.adornUrl('activity/selectActivityApplyRoundList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'activityId': this.activityId
					})
				}).then(({
					data
				}) => {
					console.log('', data)
					this.tableDataLoadingB = false
					if (data.code == 0) {
						let returnData = data.data
						this.baomingData = returnData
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
			
			// 视频列表弹框
			complainDetailsH(row) {
				this.activityId = row.activityId
				this.dialogFormVisibleVido = true
				this.VideoSelect()
			},
			VideoSelect() {
				this.tableDataLoadingF = true
				this.$http({
					url: this.$http.adornUrl('activityPk/selectActivityPkBracketList'),
					method: 'get',
					params: this.$http.adornParams({
						'activityId': this.activityId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingF = false
					let returnData = data.data
					this.winnersBracket = data.data.winnersBracket
					this.losersBracket = data.data.losersBracket
					this.finalBracket = data.data.finalBracket

				})
			},
			handleCurrentChangeV(val) {
				this.pageF = val;
				this.VideoSelect()
			},
			handleSizeChangeV(val) {
				this.sizeF = val
				this.VideoSelect()
			},
			updatesVip(row) {
				this.userIdss = row.userId
				if (row.vipIndex) {
					this.vipIndex = row.vipIndex
				} else {
					this.vipIndex = ''
				}
				this.dataSelectVip()
				this.dialogFormVisible3 = true
			},
			dataSelectVip() {
				this.$http({
					url: this.$http.adornUrl('vip/selectVipList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 20,
						'vipName': '',
						'isEnable': '',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.tableDataVip = returnData.records
					this.dataSelect()
				})
			},
			StairNoticeTo3() {
				var datas = {}
				datas.vipIndex = this.vipIndex
				datas.userId = this.userIdss
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData(datas)
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						console.log('data', data)
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible3 = false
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
			// 店铺订单
			takeSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/order/selectAllOrder'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						// 'status': this.state,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					console.log(returnData)
					this.takeData = returnData
				})
			},
			// 聊天记录
			autonymSelect() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/question/getChatList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'prompt': '',
						'answer': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.autonymData = returnData
				})
			},
			
			// 修改信用分弹框
			creditScoreChange(row) {
				this.type = ''
				this.money = ''
				this.content = ''
				this.dialogFormVisibleXyf = true
			},
			StairNoticeToXyf() {
				let userId = this.$route.query.userId
				if (this.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择修改类型',
						type: 'warning'
					})
					return
				}
				var jia = this.tableData.creditScore + Number(this.money)
				var jian = this.tableData.creditScore - Number(this.money)
				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入分数',
						type: 'warning'
					});
					return
				}
				console.log(jia)
				if (this.type == 1) {
					if (jia > 10) {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '信用分最高为10',
							type: 'warning'
						});
						return
					}
				}
				if (this.type == 2) {
					if (jian < 0) {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '信用分最低为0',
							type: 'warning'
						});
						return
					}
				}
				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入理由',
						type: 'warning'
					})
					return
				}
				if (this.content.length > 100) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '修改原因字数不能超过100字',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('admin/creditRecord/updateUserCredit'),
					method: 'post',
					params: this.$http.adornParams({
						'userId': userId,
						'type': this.type,
						'score': this.money,
						'remark': this.content
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
						this.dialogFormVisibleXyf = false
					} else {
						this.$message.error(data.msg)
					}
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
			
			
			// 会员值明细
			walletSelectHyz() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('userVipDetails/selectUserVipDetailsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						if (this.page > 1) {
							if (data.data.records.length == 0) {
								this.page = this.page - 1
								this.walletSelectHyz()
							}
						}
						this.walletDataHyz = returnData;
					}
				})
			},
			
			StairNoticeToHyz() {
				this.Loading = true
				let userId = this.$route.query.userId
				if (this.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择类型',
						type: 'warning'
					})
					return this.Loading = false
				}
				if (this.money === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入会员值',
						type: 'warning'
					})
					return this.Loading = false
				}

				this.$http({
					url: this.$http.adornUrl('userVipDetails/insertUserVipDetails'),
					method: 'post',
					data: this.$http.adornData({
						'userId': userId,
						'classify': this.type,
						'money': this.money,
						'ordersNo': '系统添加'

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
								this.walletSelectHyz()
							}
						})
						this.Loading = false
						this.dialogFormVisibleHyz = false
					} else {
						this.$message.error(data.msg)
					}
				})
			},
			
			
			// 获取教练详情
			autonymSelect() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('artificer/selectArtificerById'),
					method: 'get',
					params: this.$http.adornParams({
						'artificerId': this.tablemoney.artificer.artificerId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.artificer = returnData
					if (this.artificer.certificate && this.artificer.certificate != '') {
						this.artificer.certificate = this.artificer.certificate.split(",")
					} else {
						this.artificer.certificate = []
					}
					if (this.artificer.lifePhoto && this.artificer.lifePhoto != '') {
						this.artificer.lifePhoto = this.artificer.lifePhoto.split(",")

					} else {
						this.artificer.lifePhoto = []
					}
				})
			},
			
			handleAvatarSuccess1Jl(file, fileList) {
				this.artificerImg = file.data
			},
			
			//上传成功
			handleUploadSuccess3(file, fileList) {
				this.certificate.push(file.data)
				console.log('this.contentImg', this.certificate)
			},
			onprogress1(event, file, fileList) {
				console.log('详情图上传进度', parseInt(event.percent))
				this.percentage1 = parseInt(event.percent)
			},
			//上传成功
			handleUploadSuccess4(file, fileList) {
				this.lifePhoto.push(file.data)
				console.log('this.contentImg', this.lifePhoto)
			},
			// 删除
			clear1(index) {
				this.certificate.splice(index, 1);
			},
			clear2(index) {
				this.lifePhoto.splice(index, 1);
			},
			refusetoUp() {
				this.$http({
					url: this.$http.adornUrl('artificer/updateArtificers'),
					method: 'post',
					data: this.$http.adornData({
						'userId': this.userId,
						'artificerId': this.artificerId,
						'artificerName': this.artificerName,
						'content': this.content,
						// 'beginTime': this.beginTime,
						// 'finishTime': this.finishTime,
						'longitude': this.longitude,
						'latitude': this.latitude,
						'artificerImg': this.artificerImg,
						'certificate': this.certificate.toString(),
						'lifePhoto': this.lifePhoto.toString(),
						'classifyId': this.classifyId,
						'isGoods': this.isGoods,
						'isHot': this.isHot,
						'tripWay': this.tripWay,
						'city': this.city,
						'isShop': this.isShop,
						'isHome': this.isHome,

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
								this.dialogFormVisible10 = false
								this.autonymSelect()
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
			onprogress2(event, file, fileList) {
				console.log('event, file, fileList', parseInt(event.percent))
				this.percentage2 = parseInt(event.percent)
			},
			
			// 我的项目
			takeSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('artificer/selectArtificerMassageList'),
					method: 'get',
					params: this.$http.adornParams({
						'artificerId': this.tablenum.artificer.artificerId,
						'status': ''
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.takeDataXm = returnData
					if (this.takeDataXm.length > 0) {
						for (var i in this.takeDataXm) {
							if (this.takeDataXm[i].contentImg) {
								this.takeDataXm[i].contentImg = this.takeDataXm[i].contentImg
									.split(',')
							}
							if (this.takeDataXm[i].workImg) {
								this.takeDataXm[i].workImg = this.takeDataXm[i].workImg.split(',')
							}
							if (this.takeDataXm[i].detailsImg) {
								this.takeDataXm[i].detailsImg = this.takeDataXm[i].detailsImg.split(',')
							}
						}
					}
				})
			},
			
			
			// 获取忙时
			mangshi(artificerDate) {
				this.mangshiSelect(artificerDate)
			},
			// 获取忙时数据
			mangshiSelect(artificerDate) {
				this.$http({
					url: this.$http.adornUrl('artificerTime/selectArtificerTimeByArtificerId'),
					method: 'get',
					params: this.$http.adornParams({
						'artificerId': this.tablemoney.artificer.artificerId,
						'artificerDate': artificerDate,
					})
				}).then(({
					data
				}) => {
					this.times = []
					let returnData = data.data
					if (data.data.length > 0) {
						for (var i in data.data) {
							// 	var datas = {}
							// 	datas.times = data.data[i].artificerTime
							// 	datas.classify = data.data[i].classify
							// 	this.times.push(datas)
							this.times.push(data.data[i].artificerTime)
							if (data.data[i].classify == 1) {
								for (var j in this.timeLis) {
									if (this.timeLis[j].times == data.data[i].artificerTime) {
										this.timeLis[j].classify = 1
									}
								}
							} else {
								for (var j in this.timeLis) {
									if (this.timeLis[j].times == data.data[i].artificerTime) {
										this.timeLis[j].classify = 2
									}
								}
							}
						}
					}
					this.timeList = returnData
					console.log('`````````````', this.timeLis)
				})
			},
			
			// 修改忙时
			timesUp() {
				var arrs = []

				for (var i in this.times) {
					for (var j in this.timeLis) {
						if (this.timeLis[j].classify == 2) {
							console.log('this.timeLis[j].classify', this.timeLis[j].classify)
							if (this.timeLis[j].times == this.times[i]) {
								arrs.push(this.times[i])
							}
						}

					}

				}
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('artificerTime/updateArtificerTime'),
					method: 'post',
					params: this.$http.adornParams({
						'artificerId': this.tablemoney.artificer.artificerId,
						'artificerDate': this.artificerDates,
						'times': arrs.toString(),
						'userId': userId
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
								this.dialogFormVisibleMs = false
								this.autonymSelect()
								this.mangshiSelect(this.artificerDate)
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
			// 续费记录 弹框
			xufeiClick(row) {
				this.ordersNo = row.ordersNo
				this.xufeiSelect()
				this.dialogFormVisibleXf = true
			},
			xufeiSelect() {
				this.dialogFormVisibleVip = true
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByType'),
					method: 'get',
					params: this.$http.adornParams({
						// data: this.$http.adornData({
						'page': this.pageU,
						'limit': this.sizeU,
						'content': this.ordersNo,
						'state': 400,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.xufeiData = data.data
						this.dialogFormVisibleVip = false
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
			handleSizeChangeXf(val) {
				this.sizeU = val
				this.xufeiSelect()
			},
			handleCurrentChangeXf(val) {
				this.pageU = val
				this.xufeiSelect()
			},
			// 修改保证金
			rechargenoneB(safetyMoney, index) {
				// if (index == 2) {
				this.typeType = index
				this.type = ''
				this.money = ''
				this.tablemoneyB = safetyMoney
				this.dialogFormVisibleBzj = true
				// }


			},
			StairNoticeTo1() {
				let userId = this.$route.query.userId
				if (this.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择修改类型',
						type: 'warning'
					})
					return
				}

				if (this.money === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入金额',
						type: 'warning'
					})
					return
				}
				if (this.type == 2) {
					if (this.money > this.tablemoneyB) {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '最高金额为' + this.tablemoneyB,
							type: 'warning'
						})
						return
					}
				}

				this.$http({
					url: this.$http.adornUrl('user/updateSafetyMoney'),
					method: 'post',
					params: this.$http.adornParams({
						'userId': userId,
						'type': this.type,
						'money': this.money
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
						this.dialogFormVisibleBzj = false
					} else {
						this.$message.error(data.msg)
					}

				})

			},
			timeDate2() {
				this.rechargeSelect()
			},
			
			// 修改是否自动开台
			ageChangeKt(row) {
				if(row.isOpenGoods==1){
					var isOpenGoods = 2
				}else{
					var isOpenGoods = 1
				}
				let userId = this.$route.query.userId
				this.$confirm(`确定要更改自动开台状态?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('user/updateUserByUserId'),
						method: 'post',
						data: this.$http.adornData({
							'isOpenGoods':isOpenGoods,
							'userId':userId,
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '修改成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'success',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			
			
		},
		activated() {
			// this.dataSelectVip()
			this.dataSelect()
		}
	}
</script>

<style scoped="scoped">
	.detailtabel h2 {
		margin-top: 0;
	}

	.detailtabel .table_main table {
		width: 100%;
	}

	.detailtabel .table_main {
		border: 1px solid #e8e8e8;
	}

	.detailtabel table tr {
		border-bottom: 1px solid #e8e8e8;
	}

	.detailtabel table tr th {
		background-color: #fafafa;
		padding: 16px 24px;
		border-right: 1px solid #e8e8e8;
		border-bottom: 1px solid #e8e8e8;
	}

	.detailtabel table tr td {
		padding: 16px 24px;
		border-right: 1px solid #e8e8e8;
		border-bottom: 1px solid #e8e8e8;
	}

	.detailtabel table th {
		color: rgba(0, 0, 0, .85);
		font-weight: 400;
		font-size: 14px;
		line-height: 1.5;
	}

	.border-rt {
		border-right: none !important;
	}

	.border-bt {
		border-bottom: none !important;
	}

	.table_main tr td.border-rt {
		width: 20%;
	}
	
	
	.baquang {
		display: inline-block;
		border: 1px solid #999;
		border-radius: 5px;
		height: 50px;
		width: 60px;
		margin: 10px 38px;
		text-align: center;
		overflow-wrap: break-word;
		display: -webkit-box;
		-webkit-box-orient: vertical;
		-webkit-line-clamp: 2;
		overflow: hidden;
		max-height: 50px;
		/* box-shadow: 0px 0px 10px rgba(6, 6, 6, 0.9); */
	
	}
	
	.siqiang {
		display: inline-block;
		border: 1px solid #999;
		border-radius: 5px;
		height: 50px;
		width: 60px;
		margin: 10px 108px;
		text-align: center;
		overflow-wrap: break-word;
		display: -webkit-box;
		-webkit-box-orient: vertical;
		-webkit-line-clamp: 2;
		overflow: hidden;
		max-height: 50px;
		/* box-shadow: 0px 0px 10px rgba(6, 6, 6, 0.9); */
	}
	
	.liangqiang {
		display: inline-block;
		border: 1px solid #999;
		border-radius: 5px;
		height: 50px;
		width: 60px;
		margin: 10px 250px;
		text-align: center;
		overflow-wrap: break-word;
		display: -webkit-box;
		-webkit-box-orient: vertical;
		-webkit-line-clamp: 2;
		overflow: hidden;
		max-height: 50px;
		/* box-shadow: 0px 0px 10px rgba(6, 6, 6, 0.9); */
	}
	
	.yiqiang {
		display: inline-block;
		border: 1px solid #999;
		border-radius: 5px;
		height: 50px;
		width: 60px;
		margin: 10px 520px;
		text-align: center;
		overflow-wrap: break-word;
		display: -webkit-box;
		-webkit-box-orient: vertical;
		-webkit-line-clamp: 2;
		overflow: hidden;
		max-height: 50px;
		/* box-shadow: 0px 0px 10px rgba(6, 6, 6, 0.9); */
	}
	
	.baquang1 {
		display: inline-block;
		margin: 10px 35px;
	}
	
	.baquang2 {
		display: inline-block;
		margin: 10px 18px;
	}
	
	.siqiang1 {
		display: inline-block;
		margin: 10px 150px;
	}
	
	.siqiang2 {
	
		margin: 10px 30px;
	}
	
	.liangqiang1 {
		display: inline-block;
		margin: 10px 35px;
	}
	
	.liangqiang2 {
		margin: 10px 80px;
	}
</style>