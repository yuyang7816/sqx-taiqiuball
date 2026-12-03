x<template>
	<div>
		<div style="display: inline-block;">
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>状态：</span>
				<el-select v-model="statusT" style="width:150px;margin-left: 10px;" @change="phoneSelect(status)">
					<el-option v-for="item in statuss" :key="item.value" :label="item.title" :value="item.id">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>赛事名称:</span>
				<el-input style="width: 200px;" @keydown.enter.native="phoneSelect" placeholder="请输入活动名称"
					v-model="activityNameT">
				</el-input>&nbsp;&nbsp;
			</div>
			<!-- <div style="position: relative;display: inline-block;margin:5px;">
				<span>店铺名称:</span>
				<el-input style="width: 200px;" @keydown.enter.native="phoneSelect" placeholder="请输入活动名称"
					v-model="shopNameT">
				</el-input>&nbsp;&nbsp;
			</div> -->
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>联系电话:</span>
				<el-input style="width: 200px;" @keydown.enter.native="phoneSelect" placeholder="请输入联系电话"
					v-model="phoneT">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>时间类型：</span>
				<el-select v-model="flag" style="width:150px;margin-left: 10px;" @change="animeDat3">
					<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>日期：</span>
				<el-date-picker style="width: 200px;margin-left: 10px;" v-model="info1.stockDate1" align="right"
					type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择日期" @change="animeSelect3">
				</el-date-picker>&nbsp;&nbsp;
			</div>
			<el-button style="margin:5px;" size="mini" type="primary" icon="document" @click="phoneSelect">查询
			</el-button>
			<el-button style="margin:5px;" size="mini" type="primary" plain icon="document" @click="cleans2">重置
			</el-button>&nbsp;&nbsp;
			<el-button style="margin: 5px;" :disabled="!isAuth('locality:add')" size="mini" type="primary"
				icon="document" @click="choiCompile()">添加赛事</el-button>&nbsp;&nbsp;&nbsp;&nbsp;

		</div>
		<el-table v-loading="tableDataLoading" :data="choicenData.list" height="580px">
			<el-table-column prop="activityId" label="编号" width="80" fixed="left">
			</el-table-column>
			<el-table-column prop="stageType" label="赛事阶段" fixed="left">
				<template slot-scope="scope">
					<div v-if="scope.row.stageType==0">报名中</div>
					<div v-if="scope.row.stageType==1">海选赛</div>
					<div v-if="scope.row.stageType==2">正赛（双败淘汰)</div>
				</template>
			</el-table-column>
			<el-table-column prop="userName" label="商家用户" fixed="left">
				<template slot-scope="scope">
					　<span style="color: #4f9dec;cursor: pointer;"
						@click="updatesvideo(scope.row.userId)">{{scope.row.userName?scope.row.userName:'未绑定'}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="phone" label="联系电话" width="100">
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
			<el-table-column prop="refereesUserIdList" label="裁判" width="250">
				<template slot-scope="scope">
					<div v-if="scope.row.refereesUserIdList">
						<el-tag v-for="(item,index) of scope.row.refereesUserIdList" :key="index" type="info" 
							style="margin:5px;">{{item.userName}}</el-tag>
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
			<el-table-column label="操作" prop="id" width="200" fixed='right'>
				<template slot-scope="scope">
					<el-button size="mini" type="primary" style="margin: 3px;" plain
						@click="shenhe( scope.row)">报名列表</el-button>
					<el-button size="mini" type="primary" style="margin: 3px;" @click="choiCompile(scope.row)">修改
					</el-button>
					<el-button size="mini" type="primary" style="margin: 5px;" @click="jiazhongBtn(scope.row)">PK列表
					</el-button>
					<el-button style="margin:5px;" size="mini" type="warning" icon="document"
						@click="classJjt(scope.row)">晋级图
					</el-button>
					<el-button size="mini" type="warning" style="margin: 3px;" plain
						@click="qiandao( scope.row)">PK排名</el-button>
					<el-button size="mini" type="danger" :disabled="!isAuth('locality:delete')" style="margin: 3px;"
						@click="choidelete(scope.row)">删除
					</el-button>
					<el-button size="mini" type="warning" v-if="scope.row.status === 1&&scope.row.stageType!=1 "
						style="margin: 3px;" @click="jieshuBtn(scope.row)">开始赛事
					</el-button>
					<el-button size="mini" type="warning" plain v-if="scope.row.status === 1&&scope.row.stageType==2 "
						style="margin: 3px;" @click="quxiaoBtn(scope.row)">取消赛事
					</el-button>
					<el-button size="mini" type="danger" plain v-if="scope.row.status === 3&&scope.row.stageType==1 "
						style="margin: 3px;" @click="zhengsaiBtn(scope.row)">开始正赛
					</el-button>
					<el-button size="mini" type="warning" v-if="scope.row.status === 2 "
						:disabled="!isAuth('locality:update')" style="margin: 3px;" @click="jieshu(scope.row)">结束赛事
					</el-button>
					<!-- <el-button size="mini" type="primary" v-if="scope.row.status === 1 "
						:disabled="!isAuth('locality:update')" style="margin: 3px;" @click="tingzhi(scope.row)">停止赛事
					</el-button> -->

					<!-- <el-button size="mini" type="danger" v-if="scope.row.status === 7 "
						:disabled="!isAuth('locality:shenhe')" style="margin: 3px;" @click="shenhedelete(scope.row)">审核
					</el-button>
					<el-button size="mini" type="danger" plain
						:disabled="!isAuth('locality:tuisong')" style="margin: 3px;" @click="tuisongBtn(scope.row)">推送消息
					</el-button> -->
				</template>
			</el-table-column>
		</el-table>
		<!-- <div style="color: #B94A48;font-size: 20px;margin-top: 10px;display: inline-block;">
			本页累计比赛报名费统计：{{totalMoney.toFixed(2)}}元； </div> -->

		<div style="text-align: center;margin-top: 10px;float:right">
			<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
				:page-sizes="[5,10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="choicenData.totalCount">
			</el-pagination>
		</div>

		<!-- 添加、修改活动 弹框 -->
		<el-dialog :title="renwuTitles" customClass="customWidth" :visible.sync="dialogFormVisible5" center>


			
			
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">赛事阶段：</span>
				<el-radio-group v-model="stageType">
					<el-radio :label="0">报名中</el-radio>
					<el-radio :label="1">海选赛</el-radio>
					<el-radio :label="2">正赛（双败淘汰)</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">商家用户：</span>
				<el-input v-model="nickName1" @focus="userselect(2)" style="width:50%;" placeholder="请选择商家用户">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">电话：</span>
				<el-input v-model="phone" type="number" style="width:50%;" min="0" placeholder="请输入电话"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">活动名称：</span>
				<el-input v-model="activityName" style="width:50%;" placeholder="请输入活动名称"></el-input>
			</div>

			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">比赛项目：</span>
				<el-input v-model="competitionItem" style="width:50%;" placeholder="请输入比赛项目"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">裁判：</span>
				<div style="width: auto;display: inline-block;">
					<span v-if="userEntityList" style="display: inline-block;width: auto;">
						<el-tag v-for="(item,index) of userEntityList" :key="index" type="info" closable
							style="margin:5px;" @close="ygClose(index)">{{item.userName}}</el-tag>
					</span>
					<el-button icon="el-icon-plus" size="mini" plain circle type="primary" style="padding: 10px;"
						@click="userselect(1)"></el-button>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">报名费：</span>
				<el-input v-model="price" style="width:50%;" placeholder="请输入报名费"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">海选晋级正赛人数：</span>
				<el-input v-model="advanceNum" style="width:50%;" placeholder="请输入海选晋级正赛人数（如16强）"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">活动开始时间：</span>
				<el-date-picker style="width: 50%;" v-model="startTime" align="right" type="datetime"
					format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择活动开始时间">
				</el-date-picker>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">报名截止时间：</span>
				<span class="block">
					<el-date-picker style="width: 50%;" v-model="applyEndTime" align="right" type="datetime"
						format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择报名截止时间">
					</el-date-picker>
				</span>
			</div>
			<div style="margin-bottom: 10px;display: flex;align-items: center;">
				<span style="width: 200px;display: inline-block;text-align: right;">封面图：</span>
				<div style="display: flex;flex-wrap: wrap;">
					<div class="imgs" v-for="(item,index) in coverImg" :key="index">
						<img width="100%" class="images" height="100%" :src="item" alt="">
						<span class="dels">
							<i class="el-icon-delete" @click="dels(index)"></i>
						</span>
					</div>
					<div class="imgs">
						<el-upload :action="$http.adornUrlUp('alioss/upload')"
							style="border: 1px dashed #c0ccda;text-align: center;line-height: 148px; "
							:show-file-list="false" :on-success="handleRemove" v-if="coverImg.length<1">
							<i class="el-icon-plus"></i>
						</el-upload>
						<el-dialog :visible.sync="dialogVisible">
							<img width="100%" :src="dialogImageUrl" alt="">
						</el-dialog>
					</div>
				</div>
			</div>
			<div style="margin-bottom: 10px;display: flex;align-items: center;">
				<span style="width: 200px;display: inline-block;text-align: right;">赛事简介：</span>
				<div style="display: flex;flex-wrap: wrap;">
					<div class="imgs" v-for="(item,index) in details" :key="index">
						<img width="100%" class="images" height="100%" :src="item" alt="">
						<span class="dels">
							<i class="el-icon-delete" @click="dels2(index)"></i>
						</span>
					</div>
					<div class="imgs">
						<el-upload :action="$http.adornUrlUp('alioss/upload')"
							style="border: 1px dashed #c0ccda;text-align: center;line-height: 148px; "
							:show-file-list="false" :on-success="handleRemove2" v-if="details.length<5">
							<i class="el-icon-plus"></i>
						</el-upload>
						<el-dialog :visible.sync="dialogVisible">
							<img width="100%" :src="dialogImageUrl" alt="">
						</el-dialog>
					</div>
				</div>
			</div>
			<div style="margin-bottom: 10px;display: flex;align-items: center;">
				<span style="width: 200px;display: inline-block;text-align: right;">赛事说明：</span>
				<el-input v-model="explains" type="text" style="width:50%;" min="0" placeholder="请输入赛事说明"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">城市：</span>
				<el-cascader style="width:50%" size="large" :options="options" ref="cascaderAddr" v-model="storeAddress"
					:placeholder="storeAddre" @change="handleChange55" :value="storeAddre">
				</el-cascader>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">详细地址:</span>
				<el-input style="width:50%;" class="margin15" placeholder="请输入台球馆地址" v-model="address" autosize
					@keydown.enter.native="selectDz"></el-input>
				<el-button type="info" size="mini" plain @click="selectDz()">获取经纬度</el-button>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">经度:</span>
				<el-input style="width:50%;" class="margin15" disabled placeholder="请输入经度" v-model="longitude"
					autosize></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">纬度:</span>
				<el-input style="width:50%;" class="margin15" disabled placeholder="请输入纬度" v-model="latitude"
					autosize></el-input>

			</div>

			<div>
				<div id="container1" style="width:80%;height:500px;margin-left: 10%;"></div>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisible5=false">取 消</el-button>
				<el-button type="primary" @click="addmissionNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>

		<!-- 用户列表 -->
		<el-dialog title="用户列表" :visible.sync="dialogFormVisible3" center width="70%">
			<div style="margin:5px;display: inline-block;">
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入手机号"
					v-model="phone1"></el-input>&nbsp;&nbsp;&nbsp;&nbsp;
				<el-input style="width: 150px;" @keydown.enter.native="userclick" clearable placeholder="请输入昵称"
					v-model="nickName2"></el-input>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclick">
					查询
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="userclose">
					重置
				</el-button>
			</div>
			<el-table width="780px" v-loading="tableDataLoading4" :data="userIds.list">
				<el-table-column prop="userId" width="80" label="编号">
				</el-table-column>
				<el-table-column prop="nickName" label="昵称">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.userName ? scope.row.userName : '未设置'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
					<template slot-scope="scope">
						<span>{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" fixed='right' width="120">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="userClcik(scope.row)" v-if="indexType==1">确定
						</el-button>
						<el-button size="mini" type="primary" @click="confirm(scope.row)" v-if="indexType==2">确定
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="userIds.totalCount">
				</el-pagination>
			</div>
		</el-dialog>

		<!-- 报名列表 -->
		<el-dialog title="报名列表" :visible.sync="dialogFormVisible8" center width="80%">
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>状态：</span>
				<el-select v-model="statusP" style="width:150px;margin-left: 10px;" @change="chaxunBm()">
					<el-option v-for="item in statussB" :key="item.value" :label="item.title" :value="item.id">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>用户昵称:</span>
				<el-input style="width: 150px;" @keydown.enter.native="chaxunBm" placeholder="请输入用户昵称"
					v-model="userNameP">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>选手姓名:</span>
				<el-input style="width: 150px;" @keydown.enter.native="chaxunBm" placeholder="请输入选手姓名"
					v-model="applyNameP">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>手机号:</span>
				<el-input style="width: 150px;" @keydown.enter.native="chaxunBm" placeholder="请输入手机号"
					v-model="matchNameP">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="text-align: right;display: inline-block;">
				<el-button style="margin:5px;" size="mini" type="primary" icon="document" @click="chaxunBm()">查询
				</el-button>
				<el-button style="margin:5px;" size="mini" type="primary" plain icon="document" @click="chongzhiBm()">重置
				</el-button>
				<el-button style="margin:5px;" size="mini" type="primary" icon="document" @click="baomingAdd()">添加报名者
				</el-button>
			</div>
			<el-table v-loading="tableDataLoadingB" :data="baomingData.list">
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
				<el-table-column label="操作" fixed='right' width="120" v-if="indexType!=0">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="confirmYs(scope.row)" v-if="indexType==1">选择
						</el-button>
						<el-button size="mini" type="primary" @click="confirmYs(scope.row)" v-if="indexType==2">选择
						</el-button>
						<el-button size="mini" type="primary" @click="confirmYs(scope.row)" v-if="indexType==3">选择
						</el-button>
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

		<!-- 排名列表 -->
		<el-dialog title="PK排名列表" :visible.sync="dialogFormVisibleQd" center width="80%">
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
				<el-pagination @size-change="handleSizeChangeQd" @current-change="handleCurrentChangeQd"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
					layout="total,sizes, prev, pager, next,jumper" :total="baomingData.totalCount">
				</el-pagination>
			</div>
		</el-dialog>

		<!-- 商家列表  -->
		<el-dialog title="商家列表" :visible.sync="dialogFormVisibleBh" center width="80%">
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>店铺名称:</span>
				<el-input style="width: 200px;" @keydown.enter.native="buhuoBtns" placeholder="请输入店铺名称"
					v-model="shopNameB">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>手机号:</span>
				<el-input style="width: 200px;" @keydown.enter.native="buhuoBtns" placeholder="请输入手机号" v-model="phoneB">
				</el-input>&nbsp;&nbsp;
			</div>
			<el-button size="mini" type="primary" style="margin: 3px;" @click="buhuoBtns()">查询
			</el-button>
			<el-table v-loading="tableDataLoadingB" :data="baomingData.list">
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
				<el-table-column prop="nickname" label="用户昵称" width="120">
					<template slot-scope="scope">
						<span style="color: #4f9dec;cursor: pointer;"
							@click="updatesvideo(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="store_address" label="台球馆地址" width="200">
					<template slot-scope="scope">
						<div>
							{{scope.row.tearoomProvince}}{{scope.row.tearoomCity}}{{scope.row.tearoomDistrict}}{{scope.row.tearoomAddress}}
						</div>
						<div>经度：{{scope.row.tearoomLongitude ? scope.row.tearoomLongitude : '未绑定'}}</div>
						<div>纬度：{{scope.row.tearoomLatitude ? scope.row.tearoomLatitude : '未绑定'}}</div>
					</template>
				</el-table-column>
				<el-table-column prop="startTime" label="营业时间" width="100">
					<template slot-scope="scope">
						<div>{{scope.row.startTime}}--{{scope.row.endTime}}</div>
					</template>
				</el-table-column>
				<el-table-column prop="sales" label="销量">
					<template slot-scope="scope">
						<span>{{scope.row.sales ? scope.row.sales : '0'}}</span>
					</template>
				</el-table-column>

				<el-table-column fixed="right" label="操作" width="160">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="xzShop(scope.row)"
							style="margin: 3px;">选择</el-button>

					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeBh" @current-change="handleCurrentChangeBh"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="limitB" :current-page="pageB"
					layout="total,sizes, prev, pager, next,jumper" :total="baomingData.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 结束时间  -->
		<el-dialog title="结束时间" :visible.sync="dialogFormVisibleJssj" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">结束时间：</span>
				<span class="block">
					<el-date-picker style="width: 50%;" v-model="activityEndTime" align="right" type="datetime"
						format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择结束时间">
					</el-date-picker>
				</span>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisibleJssj=false">取 消</el-button>
				<el-button type="primary" @click="kaishi()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 审核  -->
		<el-dialog title="审核" :visible.sync="dialogFormVisibleSh" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
				<el-radio-group v-model="statusSh">
					<el-radio :label="1">通过</el-radio>
					<el-radio :label="2">拒绝</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">审核理由：</span>
				<el-input v-model="auditContent" style="width:50%;" placeholder="请输入审核理由" type="textarea"
					:rows="3"></el-input>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisibleSh=false">取 消</el-button>
				<el-button type="primary" @click="shenheBtn()">确 定</el-button>
			</div>
		</el-dialog>

		<el-dialog title="PK列表" :visible.sync="dialogFormVisibleJz" center width="80%">
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>状态：</span>
				<el-select v-model="statusP" style="width:150px;margin-left: 10px;" @change="chaxunPk()">
					<el-option v-for="item in statussP" :key="item.value" :label="item.title" :value="item.id">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>选手:</span>
				<el-input style="width: 150px;" @keydown.enter.native="chaxunPk" placeholder="请输入选手"
					v-model="applyNameP">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin:5px;">
				<span>比赛名称:</span>
				<el-input style="width: 150px;" @keydown.enter.native="chaxunPk" placeholder="请输入比赛名称"
					v-model="matchNameP">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="text-align: right;display: inline-block;">
				<el-button style="margin:5px;" size="mini" type="primary" icon="document" @click="chaxunPk()">查询
				</el-button>
				<el-button style="margin:5px;" size="mini" type="primary" plain icon="document" @click="chongzhiPk()">重置
				</el-button>
				<el-button style="margin:5px;" size="mini" type="warning" icon="document"
					:disabled="!isAuth('locality:add')" @click="classAddPk()">添加PK
				</el-button>
				<el-button style='margin:5px;' size="mini" type="warning" icon="document" plain
					@click="choiCompileAddPl()">
					批量添加PK赛事
				</el-button>
			</div>
			<el-table v-loading="tableDataLoadingJz" :data="tableDataJz.list">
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
				<el-table-column label="操作" prop="id" width="160" fixed='right'>
					<template slot-scope="scope">
						<el-button size="mini" type="primary" style="margin: 5px;"
							:disabled="!isAuth('locality:update')" @click="classAddPk(scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" style="margin: 5px;" :disabled="!isAuth('locality:delete')"
							@click="classdeleteJz(scope.row)">删除
						</el-button>
						<el-button size="mini" type="warning" style="margin: 5px;"
							:disabled="!isAuth('locality:update')" @click="classAddJz(scope.row)">修改胜败
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeJz" @current-change="handleCurrentChangeJz"
					:page-sizes="[10, 20, 30, 40]" :page-size="limitJ" :current-page="pageJ"
					layout="total,sizes, prev, pager, next,jumper" :total="tableDataJz.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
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
		<!-- 添加、修改Pk赛事 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisibleJzPk" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">比赛名称：</span>
				<el-input style="width:50%;" v-model="matchName" type="text" placeholder="请输入比赛名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选手1(蓝方)：</span>
				<el-input style="width:50%;" v-model="applyName" type="text" @focus="applySelect(1)"
					placeholder="请选择选手1"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选手2(红方)：</span>
				<el-input style="width:50%;" v-model="applyName2" type="text" @focus="applySelect(2)"
					placeholder="请选择选手2"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">比赛局数：</span>
				<el-input style="width:50%;" v-model="matchResult" type="number" placeholder="请输入比赛局数"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleJzPk = false">取 消</el-button>
				<el-button type="primary" @click="refusetoPk()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 批量添加 Pk赛事 -->
		<el-dialog title="批量添加PK赛事" :visible.sync="dialogFormVisibleJzPkPl" center width="70%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选手：</span>
				<span>
					<el-tag :key="index" v-for="(item,index) in applyList" closable :disable-transitions="false"
						@close="handleClose(index)" style="margin: 5px;">
						{{item.applyName}}
					</el-tag>
					<el-button class="button-new-tag" size="small" @click="applySelect(3)">+ 选手</el-button>
				</span>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">比赛名称：</span>
				<el-input style="width:50%;" v-model="matchName" type="text" placeholder="请输入比赛名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">比赛局数：</span>
				<el-input style="width:50%;" v-model="matchResult" type="number" placeholder="请输入比赛局数"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleJzPkPl = false">取 消</el-button>
				<el-button type="primary" @click="refusetoPkPl()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 晋级图 弹框 -->
		<el-dialog title="晋级图" :visible.sync="dialogFormVisibleJjt" center width="1260px">
			<div style="text-align: right;margin:10px;">
				<el-button size="mini" type="primary" @click="jinjisaiSelect()">刷新</el-button>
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
		<!-- 添加、添加报名者 弹框 -->
		<el-dialog title="添加报名者" customClass="customWidth" :visible.sync="dialogFormVisibleBmA" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">报名批次：</span>
				<el-radio-group v-model="registerBatch">
					<el-radio :label="1">一报</el-radio>
					<el-radio :label="2">二报</el-radio>
					<el-radio :label="3">三报</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">用户名称：</span>
				<el-input v-model="nickName1" style="width:50%;" placeholder="请数据用户名称">
				</el-input>
				<el-button @click="userselect(2)" size="mini" type="primary" plain>选择用户</el-button>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">联系方式：</span>
				<el-input v-model="phone" type="number" style="width:50%;" min="0" placeholder="请输入联系方式"></el-input>
			</div>
			<div style="margin-bottom: 10px;display: flex;align-items: center;">
				<span style="width: 200px;display: inline-block;text-align: right;">头像：</span>
				<div style="display: flex;flex-wrap: wrap;">
					<div class="imgs" v-for="(item,index) in coverImg" :key="index">
						<img width="100%" class="images" height="100%" :src="item" alt="">
						<span class="dels">
							<i class="el-icon-delete" @click="dels(index)"></i>
						</span>
					</div>
					<div class="imgs">
						<el-upload :action="$http.adornUrlUp('alioss/upload')"
							style="border: 1px dashed #c0ccda;text-align: center;line-height: 148px; "
							:show-file-list="false" :on-success="handleRemove" v-if="coverImg.length<1">
							<i class="el-icon-plus"></i>
						</el-upload>
						<el-dialog :visible.sync="dialogVisible">
							<img width="100%" :src="dialogImageUrl" alt="">
						</el-dialog>
					</div>
				</div>
			</div>
			<div slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogFormVisibleBmA=false">取 消</el-button>
				<el-button type="primary" @click="addmissionNoticeBm()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	import {
		quillEditor
	} from 'vue-quill-editor'
	import 'quill/dist/quill.core.css'
	import 'quill/dist/quill.snow.css'
	import 'quill/dist/quill.bubble.css'
	import quillConfig from '../selfShop/quill-config.js'
	import axios from 'axios';
	import {
		jsonp
	} from 'vue-jsonp'
	import {
		provinceAndCityData,
		regionData,
		provinceAndCityDataPlus,
		regionDataPlus,
		CodeToText,
		TextToCode
	} from 'element-china-area-data'
	var cityOptions = []
	var geocoder, map, markersArray = [];
	export default {
		components: {
			quillEditor
		},
		data() {
			return {
				activeName: 'third',
				size: 10,
				page: 1,
				size1: 10,
				page1: 1,
				limit: 10,
				titles: '',
				type: '',
				checkBoxData: [], //多选框选择的值
				tableDataLoading: true,
				tableDataLoading4: false,
				tableDataLoadingB: false,
				dialogFormVisible3: false,
				dialogFormVisible5: false,
				dialogFormVisible8: false,
				dialogImageUrl: [],
				choicenData: {},
				userNameT: '',
				activityNameT: '',
				shopNameT: '',
				cityT: '',
				phoneT: '',
				statusT: '',
				statuss: [{ //1报名中 2进行中 3已结束  5已取消  6待开始 7待审核 8已拒绝
						id: '',
						title: '全部'
					},
					{
						id: 1,
						title: '报名中'
					},
					{
						id: 2,
						title: '进行中'
					},
					{
						id: 3,
						title: '已结束'
					},
					{
						id: 5,
						title: '已取消'
					},
					{
						id: 6,
						title: '待开始'
					},
					{
						id: 7,
						title: '待审核'
					},
					{
						id: 8,
						title: '已拒绝'
					}
				],
				// 发布信息
				userIdss: '', //用户id
				percentage: 0, //进度条
				percentage2: 0, //进度条
				activityAddress: '', //详细地址
				latitude: '', //纬度
				longitude: '', //经度
				city: '', //市
				status: '', //状态0待审核  1上架  2下架 3驳回 (修改添加不传)
				phone: '', //电话
				phone1: '',
				activityDate: '',
				nickName: '',
				nickName1: '',
				nickName2: '',
				userIds: {}, //用户列表
				dialogVisible: false,
				renwuTitles: '添加活动',
				pageB: 1,
				limitB: 10,
				baomingData: {},
				dialogFormVisibleQd: false,
				
				dialogFormVisibleJssj: false,
				activityEndTime: '',
				dialogFormVisibleBh: false,
				dialogFormVisibleSh: false,
				auditContent: '',
				statusSh: '',
				
				isFabuGame: 1,
				isBaomingfei: 1,
				phoneB: '',
				shopNameB: '',
				shopId: '',
				shopName: '',
				province: '', //省
				city: '', //市
				district: '', //区
				address: '', //详细地址
				latitude: '', //纬度
				longitude: '', //经度
				options: regionData,
				storeAddress: [],
				storeAddre: '请选择城市',
				flag: '',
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
				info1: {
					stockDate1: this.getNowTime1(), //日期
				},
				times: '',
				totalMoney: 0,
				shopName: '',
				
				// ---- 活动
				activityId: 1, //活动id
				activityName: "", //活动名称
				coverImg: [], //封面图
				startTime: "", //开始时间
				applyEndTime: "", //报名截止时间
				competitionItem: "", //比赛项目
				price: 1, //报名费
				province: "", //省
				city: "", //市
				district: "", //区
				address: "", //详细地址
				longitude: "", //经度
				latitude: "", //纬度
				explains: "", //赛事说明
				details: "", //赛事简介
				status: 1, //状态 1报名中 2比赛中 3已结束 4已取消
				stageType: 1, //赛事阶段 0报名中 1海选赛 2正赛（双败淘汰)
				advanceNum: "", //海选晋级正赛人数（如16强）
				createTime: "", //创建时间
				tearoomId: 1, //门店id
				userId: 1, //用户id
				refereesUserIds: "", //裁判
				userEntityList: [],

				dialogFormVisibleJz: false,
				activityPkData: {},
				winnerId: '',
				activityPkId: '',
				tableDataJz: {},
				tableDataLoadingJz: false,
				dialogFormVisibleJzA: false,
				pageJ: 1,
				limitJ: 10,
				dialogFormVisibleJjt: false,
				
				winnersBracket: {},
				losersBracket: {},
				finalBracket: {},

				dialogFormVisibleJzPk: false,
				activityPkId: '',
				activityApply1Id: '',
				activityApply2Id: '',
				matchResult: '',
				matchName: '',
				applyName: '',
				applyName2: '',
				indexType: 0,
				dialogFormVisibleJzPkPl: false,
				applyList: [],
				userNameP: '',
				statusP: '',
				applyNameP: '',
				matchNameP: '',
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
				statussB: [{ //1待付款 2待参赛 3参赛中 4已结束 5已取消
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
				dialogFormVisibleBmA:false,
				registerBatch:'',


			}
		},
		methods: {
			//处理默认选中当前日期
			getNowTime1() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
				var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
				var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			// 日期选择3
			animeDat3(value) {
				let vanumber = value
				var datas = this.info1.stockDate1
				if (vanumber === 1) {
					this.flag = 1
					this.times = datas
					this.InformationSelect()
				}
				if (vanumber === 2) {

					this.flag = 2
					this.times = datas.slice(0, 7)
					this.InformationSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.times = datas.slice(0, 4)
					this.InformationSelect()

				}
			},
			animeSelect3() {
				var datas = this.info1.stockDate1
				console.log('时间：', this.info1.stockDate1)
				if (this.flag == 1) {
					console.log(datas)
					this.times = datas
					this.InformationSelect()
				}
				if (this.flag == 2) {
					console.log(datas.slice(0, 7))
					this.times = datas.slice(0, 7)
					this.InformationSelect()
				}
				if (this.flag == 3) {
					console.log(datas.slice(0, 4))
					this.times = datas.slice(0, 4)
					this.InformationSelect()

				}

			},
			handleSizeChange1(val) {
				this.size = val
				this.InformationSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.InformationSelect()
			},
			handleSizeChange2(val) {
				this.size1 = val
				this.tableDataLoading4 = true
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.page1 = val
				this.tableDataLoading4 = true
				this.userClass()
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
			handleSizeChangeBh(val) {
				this.limitB = val
				this.buhuoSelect()
			},
			handleCurrentChangeBh(val) {
				this.pageB = val
				this.buhuoSelect()
			},

			handleClick(tab, event) {
				
				this.page = 1
				if (tab._props.label == '赛事列表') {
					this.type = 2
					this.InformationSelect()
				}
			},
			// 查询
			phoneSelect() {
				this.page = 1
				this.InformationSelect()
			},
			phoneSelectT() {
				this.page = 1
				this.InformationSelect()
			},
			// 重置
			cleans2() {
				this.statusT = ''
				this.activityNameT = ''
				this.cityT = ''
				this.phoneT = ''
				this.userNameT = ''
				this.flag = ''
				this.times = ''
				this.shopNameT = ''
				this.info1.stockDate1 = this.getNowTime1()
				this.page = 1
				this.InformationSelect()
				this.xianshi()
			},

			// 赛事数据
			InformationSelect() {
				this.tableDataLoading = true
				this.totalMoney = 0

				this.$http({
					url: this.$http.adornUrl('activity/selectActivityList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'userName': this.userNameT,
						'phone': this.phoneT,
						'status': this.statusT,
						'activityName': this.activityNameT,
						'city': this.cityT,
						'time': this.times,
						'shopName': this.shopNameT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					for (var i in data.data.list) {
						if (data.data.list[i].price) {
							this.totalMoney = this.totalMoney + Number(data.data.list[i].price)
						}

					}
					let returnData = data.data
					this.choicenData = returnData
				})
			},
			// 封面图片上传
			handleAvatarSuccess5(file) {
				this.coverImg = file.data;
			},
			onprogress(event, file, fileList) {
				console.log('event, file, fileList', parseInt(event.percent))
				this.percentage = parseInt(event.percent)
			},

			onprogress2(event, file, fileList) {
				console.log('event, file, fileList', parseInt(event.percent))
				this.percentage2 = parseInt(event.percent)
			},
			// 详情图片上传
			handleRemove(file, ) {
				this.coverImg.push(file.data);
			},
			// 删除详情图
			dels(index) {
				console.log(this.coverImg)
				this.coverImg.splice(index, 1);

			},
			// 详情图片上传
			handleRemove2(file, ) {
				this.details.push(file.data);
			},
			// 删除详情图
			dels2(index) {
				console.log(this.details)
				this.details.splice(index, 1);

			},

			// 获取省市区
			handleChange55(value) {
				value = this.$refs['cascaderAddr'].currentLabels
				this.province = value[0]
				this.city = value[1]
				this.district = value[2]
				if (this.city == '市辖区') {
					this.city = this.province
				}

				console.log(this.$refs['cascaderAddr'].currentLabels)
			},
			//定位获得当前位置信息
			getMyLocation() {

				var geolocation = new qq.maps.Geolocation("QNGBZ-PUM65-A32IL-QPJIV-WWMYT-EOBNW", "地图定位");

				geolocation.getIpLocation(this.showPosition, this.showErr);
				// geolocation.getLocation(this.showPosition, this.showErr);//或者用getLocation精确度比较高
			},
			showPosition(position) {
				console.log(position);
				// this.latitude = position.lat;
				// this.longitude = position.lng;
				// this.city = position.city;
				this.setMap();
			},
			showErr(e) {
				console.log("定位失败", e);
				this.getMyLocation(); //定位失败再请求定位，测试使用
			},
			//位置信息在地图上展示
			setMap() {
				//步骤：定义map变量 调用 qq.maps.Map() 构造函数   获取地图显示容器
				//设置地图中心点
				var myLatlng = new qq.maps.LatLng(this.latitude, this.longitude);
				//定义工厂模式函数
				var myOptions = {
					zoom: 13, //设置地图缩放级别
					center: myLatlng, //设置中心点样式
					mapTypeId: qq.maps.MapTypeId.ROADMAP //设置地图样式详情参见MapType
				}
				// //获取dom元素添加地图信息
				var map = new qq.maps.Map(document.getElementById("container1"), myOptions);
				//给地图添加点击事件

				//给定位的位置添加图片标注
				var marker = new qq.maps.Marker({
					position: myLatlng,
					map: map
				});
				// `````````````
				var that = this;
				if (that.longitude == '') {
					var center = new qq.maps.LatLng(34.34281541842994, 108.93970884382725);
				} else {
					var center = new qq.maps.LatLng(that.latitude, that.longitude);
				}

				var map = new qq.maps.Map(document.getElementById("container1"), {
					center: center,
					zoom: 13
				});
				var marker = new qq.maps.Marker({
					position: center,
					map: map
				});
				var latlngBounds = new qq.maps.LatLngBounds();
				qq.maps.event.addListener(map, "click", function(event) {
					console.log(event, qq.maps);
					that.longitude = event.latLng.getLng(); // 经度
					that.latitude = event.latLng.getLat(); // 纬度

					jsonp('https://apis.map.qq.com/ws/geocoder/v1/?location=' + event.latLng.getLat() + ',' + event
						.latLng.getLng() + '&key=QNGBZ-PUM65-A32IL-QPJIV-WWMYT-EOBNW&get_poi=1&output=jsonp', {
							myCustomUrlParam: 'veryNice'
						}).then(response => {
						console.log('response', response, response.result.address_component.city)
						that.address = response.result.formatted_addresses.recommend
						that.city = response.result.address_component.city
					}).catch(error => {
						// handle error
					}).then(() => {
						// always executed
					});
					if (markersArray) {
						for (let i in markersArray) {
							markersArray[i].setMap(null);
						}
					}
					if (!marker) {
						marker = new qq.maps.Marker({
							map: map,
							position: event.latLng
						});
					} else {
						marker.setPosition(event.latLng)
					}

					// markersArray.push(marker);

				});
				geocoder = new qq.maps.Geocoder({
					complete: function(result) {
						console.log(result);
						that.longitude = result.detail.location.lng;
						that.latitude = result.detail.location.lat;
						map.setCenter(result.detail.location);
						var marker = new qq.maps.Marker({
							map: map,
							position: result.detail.location
						});
						markersArray.push(marker);
					}
				});
				console.log('-----------------', that.city, )
			},
			// 地图定位
			selectDz() {
				console.log(this.city, )
				if (this.province == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择省市区',
						type: 'warning'
					});
					return
				}
				if (this.address == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入详情地址',
						type: 'warning'
					});
					return
				}

				var add = this.province + this.city + this.district + this.address
				let that = this
				jsonp('https://apis.map.qq.com/ws/geocoder/v1/?address==' + add +
					'&key=QNGBZ-PUM65-A32IL-QPJIV-WWMYT-EOBNW&get_poi=1&output=jsonp', {
						myCustomUrlParam: 'veryNice'
					}).then(response => {
					// handle success
					if (response.message == '查询无结果') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '详细地址输入有误，请重新输入',
							type: 'warning'
						});
						return
					}
					console.log('response', response)
					that.longitude = response.result.location.lng; // 经度
					that.latitude = response.result.location.lat; // 纬度
					that.city = response.result.address_components.city;
					// that.address = response.result.address_components.province + response.result.address_components
					// 	.city + response.result.address_components.district + response.result.title
					that.setMap()
				}).catch(error => {
					// handle error
				}).then(() => {
					// always executed
				});
				// }

			},
			// 获取用户列表弹框
			userselect(index) {
				this.indexType=index
				this.dialogFormVisible3 = true

				this.userClass()
			},
			// 获取用户列表
			userClass() {
				this.tableDataLoading4 = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						'userName': this.nickName2,
						'inviterCode': '',
						'startTime': '',
						'endTime': '',
						'isShop':1,
						'phone': this.phone1,
						'status': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading4 = false
					let returnData = data.data
					this.userIds = returnData
				})
			},
			// 查询用户列表
			userclick() {
				this.page = 1
				this.tableDataLoading4 = true
				this.userClass()
			},
			// 重置用户列表数据
			userclose() {
				this.phone1 = ''
				this.nickName2 = ''
				this.tableDataLoading4 = true

				this.userClass()
			},
			// 确定用户
			confirm(row) {
				this.userIdss = row.userId
				this.nickName1 = row.userName
				this.phone = row.phone
				this.tearoomId = row.tearoomId
				// this.coverImg.push(row.avatar)
				// if (this.nickName == '' || this.nickName == null) {
				// 	this.nickName = row.phone
				// }
				this.indexType = 0
				this.dialogFormVisible3 = false
			},
			// 确定添加、修改 赛事
			addmissionNoticeTo() {
				
				if (this.userIdss == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '商家用户不能为空',
						type: 'warning'
					});
					return
				}
				if (this.activityName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '活动名称不能为空',
						type: 'warning'
					});
					return
				}
				if (this.competitionItem == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '比赛项目不能为空',
						type: 'warning'
					});
					return
				}
				if (this.refereesUserIds.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '裁判不能为空',
						type: 'warning'
					});
					return
				}
				if (this.price === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '报名费不能为空',
						type: 'warning'
					});
					return
				}
				if (this.advanceNum == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '海选晋级正赛人数不能为空',
						type: 'warning'
					});
					return
				}
				if (this.startTime == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '开始时间不能为空',
						type: 'warning'
					});
					return
				}
				if (this.applyEndTime == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '报名截止时间不能为空',
						type: 'warning'
					});
					return
				}
				if (this.coverImg.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '封面图不能为空',
						type: 'warning'
					});
					return
				}
				if (this.details == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '赛事简介不能为空',
						type: 'warning'
					});
					return
				}
				if (this.explains == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '赛事说明不能为空',
						type: 'warning'
					});
					return
				}
				
				if (this.province == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '省市区不能为空',
						type: 'warning'
					});
					return
				}
				if (this.address == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '详细地址不能为空',
						type: 'warning'
					});
					return
				}
				if (this.longitude == ''||this.latitude == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '经纬度不能为空',
						type: 'warning'
					});
					return
				}
				
				let urls = ''
				if (this.renwuTitles == '添加赛事') {
					urls = 'activity/insertActivity'
				} else {
					urls = 'activity/updateActivity'
				}

				let that = this
				setTimeout(function() {
					that.$http({
						url: that.$http.adornUrl(urls),
						method: 'post',
						data: that.$http.adornData({
							// params: that.$http.adornParams({
							'activityId': that.activityId,
							'activityName': that.activityName,
							'coverImg': that.coverImg.toString(),
							'startTime': that.startTime,
							'applyEndTime': that.applyEndTime,
							'competitionItem': that.competitionItem,
							'price': that.price,
							'province': that.province,
							'city': that.city,
							'district': that.district,
							'address': that.address,
							'longitude': that.longitude,
							'latitude': that.latitude,
							'explains': that.explains,
							'details': that.details.toString(),
							'status': that.status,
							'stageType': that.stageType,
							'advanceNum': that.advanceNum,
							'tearoomId': that.tearoomId,
							'userId': that.userIdss,
							'phone': that.phone,
							'refereesUserIds':that.refereesUserIds.toString(),

						})
					}).then(({
						data
					}) => {
						console.log('提交结果', data)
						if (data.code == 0) {
							that.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									that.dialogFormVisible5 = false
									that.InformationSelect()
								}
							})
						} else {
							that.$message({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'warning'
							});
						}


					})
				}, 1000)
			},

			// 报名列表弹框
			shenhe(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.indexType = 0
				this.statusP = ''
				this.applyNameP = ''
				this.matchNameP = ''
				this.userNameP = ''
				this.dialogFormVisible8 = true
				this.baomingSelect()
			},
			// 获取报名列表
			baomingSelect() {
				this.tableDataLoadingB = true
				this.$http({
					url: this.$http.adornUrl('activity/selectActivityApplyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'activityId': this.activityId,
						'applyName': this.applyNameP,
						'userName': this.userNameP,
						'phone': this.matchNameP,
						'status': this.statusP,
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
			// 查询
			chaxunBm() {
				this.pageB = 1
				this.baomingSelect()
			},
			// 重置
			chongzhiBm() {
				this.pageB = 1
				this.statusP = ''
				this.applyNameP = ''
				this.matchNameP = ''
				this.userNameP = ''
				this.baomingSelect()
			},
			// 添加报名者 弹框
			baomingAdd(){
				this.userIdss = '' //用户id
				this.nickName1 = ''
				this.phone = ''
				this.registerBatch = ''
				this.coverImg = []
				this.dialogFormVisibleBmA = true
			},
			// 确定添加  报名者
			addmissionNoticeBm() {
				if (this.registerBatch == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '报名批次不能为空',
						type: 'warning'
					});
					return
				}
				if (this.nickName1 == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '用户名称不能为空',
						type: 'warning'
					});
					return
				}
				if (this.phone == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '联系方式不能为空',
						type: 'warning'
					});
					return
				}
				if (this.coverImg.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '头像不能为空',
						type: 'warning'
					});
					return
				}
				
				
				let that = this
				setTimeout(function() {
					that.$http({
						url: that.$http.adornUrl('activity/shopInsertActivityApply'),
						method: 'post',
						data: that.$http.adornData({
							// params: that.$http.adornParams({
							'activityId': that.activityId,
							'applyName': that.nickName1,
							'applyAvatar': that.coverImg.toString(),
							'registerBatch': that.registerBatch,
							'userId': that.userIdss,
							'applyPhone': that.phone,
						})
					}).then(({
						data
					}) => {
						console.log('提交结果', data)
						if (data.code == 0) {
							that.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									that.dialogFormVisibleBmA = false
									that.indexType = 0
									that.baomingSelect()
								}
							})
						} else {
							that.$message({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'warning'
							});
						}
			
			
					})
				}, 1000)
			},
			// 添加/修改 赛事 弹框
			choiCompile(row) {
				console.log(row)

				if (row) {
					this.renwuTitles = '修改赛事'
					this.activityId = row.activityId
					this.activityName = row.activityName
					// this.coverImg = row.coverImg
					if (row.coverImg) {
						this.coverImg = row.coverImg.split(',')
					} else {
						this.coverImg = []
					}
					this.phone = row.phone
					this.startTime = row.startTime
					this.applyEndTime = row.applyEndTime
					// if(row.competitionItem){
					// 	this.competitionItem = row.competitionItem.split(',')
					// }else{
					// 	this.competitionItem = []
					// }
					this.competitionItem = row.competitionItem
					this.price = row.price
					this.province = row.province
					this.city = row.city
					this.district = row.district
					this.address = row.address
					this.longitude = row.longitude
					this.latitude = row.latitude
					this.explains = row.explains
					if (row.details) {
						this.details = row.details.split(',')
					} else {
						this.details = []
					}
					this.nickName1 = row.userName
					this.status = row.status
					this.stageType = row.stageType
					this.advanceNum = row.advanceNum
					this.tearoomId = row.tearoomId
					this.userIdss = row.userId
					// this.refereesUserIds = [] //裁判
					this.storeAddress = []
					this.storeAddre = this.province + '/' + this.city + '/' + this.district
					if (row.refereesUserIdList) {
						this.userEntityList = row.refereesUserIdList
					} else {
						this.userEntityList = []
					}
					if (row.refereesUserIds) {
						this.refereesUserIds = row.refereesUserIds.split(',')
						for(var i in this.refereesUserIds){
							this.refereesUserIds[i] = Number(this.refereesUserIds[i])
						}
						console.log('this.refereesUserIds',this.refereesUserIds)
					} else {
						this.refereesUserIds = []
					}

				} else {
					this.renwuTitles = '添加赛事'
					this.activityId = ''
					this.activityName = '' //活动名称
					this.coverImg = [] //封面图
					this.startTime = '' //开始时间
					this.applyEndTime = '' //报名截止时间
					this.competitionItem = '' //比赛项目
					this.price = '' //报名费
					this.province = '' //省
					this.city = '' //市
					this.district = '' //区
					this.address = '' //详细地址
					this.longitude = '' //经度
					this.latitude = '' //纬度
					this.explains = '' //赛事说明
					this.details = [] //赛事简介
					this.status = 1 //状态 1报名中 2比赛中 3已结束 4已取消
					this.stageType = 0 //赛事阶段 0报名中 1海选赛 2正赛（双败淘汰)
					this.advanceNum = '' //海选晋级正赛人数（如16强）
					this.tearoomId = '' //门店id
					this.userIdss = '' //用户id
					this.refereesUserIds = [] //裁判
					this.storeAddress = []
					this.storeAddre = '请选择城市'
					this.nickName1 = ''
					this.phone = ''
					this.userEntityList = []
				}
				this.dialogFormVisible5 = true
				this.getMyLocation()
			},

			// 删除 比赛
			choidelete(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/deleteActivity'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': row.activityId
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
									this.InformationSelect()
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

			// 签到列表弹框
			qiandao(row) {
				this.activityId = row.activityId
				this.pageB = 1
				this.dialogFormVisibleQd = true
				this.qiandaoSelect()
			},
			// 获取PK拍卖 列表
			qiandaoSelect() {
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

			buhuoBtns() {
				this.pageB = 1
				this.buhuoSelect()
			},


			// 开始赛事
			jieshuBtn(row) {
				this.$confirm(`确定开始赛事?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/startActivity'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': row.activityId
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
									this.InformationSelect()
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
			// 开始正赛
			zhengsaiBtn(row) {
				this.$confirm(`确定开始正赛?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/startActivity2'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': row.activityId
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
									this.InformationSelect()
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
			// 开始活动
			kaishi() {
				if (this.activityEndTime == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择活动结束时间',
						type: 'warning'
					});
					return
				}
				let date1 = new Date(this.activityDate);
				let date2 = new Date(this.activityEndTime);
				if (date1.getTime() > date2.getTime()) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '活动结束时间必须大于活动开始时间',
						type: 'warning'
					});
					return
				}
				this.$confirm(`确定开始活动?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/startActivity'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': this.activityId,
							'activityEndTime': this.activityEndTime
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
									this.InformationSelect()
									this.dialogFormVisibleJssj = false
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
			// 取消赛事
			quxiaoBtn(row) {
				this.$confirm(`确定取消赛事?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/cancelActivity'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': row.activityId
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
									this.InformationSelect()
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
			// 取消赛事
			tingzhi(row) {
				this.$confirm(`确定取消该赛事?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/cancelActivity'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': row.activityId,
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
									this.InformationSelect()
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
			// 结束活动
			jieshu(row) {
				this.$confirm(`确定结束该赛事?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/closeActivity'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': row.activityId,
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
									this.InformationSelect()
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
			
			// 审核弹框
			shenhedelete(row) {
				this.activityId = row.activityId
				this.auditContent = ''
				this.statusSh = ''
				this.dialogFormVisibleSh = true
			},
			// 确定审核
			shenheBtn() {
				if (this.statusSh == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择审核结果',
						type: 'warning'
					});
					return
				}
				if (this.statusSh == 2) {
					if (this.auditContent == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入审核理由',
							type: 'warning'
						});
						return
					}
					if (this.auditContent.length > 100) {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '审核理由最多可输入100字',
							type: 'warning'
						});
						return
					}
				}

				this.$http({
					url: this.$http.adornUrl('activity/auditActivity'),
					method: 'post',
					params: this.$http.adornParams({
						'activityId': this.activityId,
						'status': this.statusSh,
						'auditContent': this.auditContent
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
								this.InformationSelect()
								this.dialogFormVisibleSh = false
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

			// 是否开启发布游戏活动
			xianshi() {
				this.$http({
					url: this.$http.adornUrl('app/common/type/837'),
					method: 'get',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						if (data.data.value == '是') {
							this.isFabuGame = 1
						} else {
							this.isFabuGame = 2
						}
					}
				})
				this.$http({
					url: this.$http.adornUrl('app/common/type/838'),
					method: 'get',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						if (data.data.value == '是') {
							this.isBaomingfei = 1
						} else {
							this.isBaomingfei = 2
						}
					}
				})
			},
			// 围栏地图
			selectWl(row) {
				if (row) {
					this.$router.push({
						path: '/riderSchedulingFw',
						query: {
							contexts: JSON.stringify(row),
							from: 'loc'
						}
					})
				}
			},
			// 切换地址类型
			xjdzBtn() {
				this.storeAddre = '请选择省市区'
				this.province = ''
				this.city = ''
				this.district = ''
				this.activityAddress = ''
				this.latitude = ''
				this.longitude = ''
				
					
					let data = {
						key: "ZBABZ-ZWECU-UQTVV-4LYDR-COK3F-5SF75", //申请的密钥
						output: "jsonp",
					};
					let url = "https://apis.map.qq.com/ws/location/v1/ip"
					this.$jsonp(url, data).then(res => {
						console.log('获取Ip定位成功----', res.result.location)
						this.longitude = res.result.location.lng
						this.latitude = res.result.location.lat

					}).catch(err => {
						this.$toast('获取Ip定位失败--', err.message)
					})
					this.getMyLocation()
				
			},

			// 商家弹框
			shopselect() {
				this.pageB = 1
				this.phoneB = ''
				this.shopNameB = ''

				this.dialogFormVisibleBh = true
				this.buhuoSelect()
			},
			buhuoSelect() {
				this.tableDataLoadingB = true
				this.$http({ //tearoom/selectTearoomList?page=1&limit=10&tearoomName=&userName=&city=&status=
					url: this.$http.adornUrl('tearoom/selectTearoomList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageB,
						'limit': this.limitB,
						'userName': this.userNameT,
						// 'phone': this.phoneB,
						'tearoomName': this.shopNameB,
						'status': '',
						'city': '',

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
			xzShop(row) {

				this.shopName = row.tearoomName
				this.shopId = row.tearoomId
				this.province = row.tearoomProvince
				this.city = row.tearoomCity
				this.district = row.tearoomDistrict
				this.activityAddress = row.tearoomAddress
				this.latitude = row.tearoomLatitude
				this.longitude = row.tearoomLongitude
				this.userIdss = row.userId
				this.dialogFormVisibleBh = false
			},
			
			
			dataSelect1() {
				if (this.$route.query.status != undefined && this.$route.query.status) {
					this.statusT = Number(this.$route.query.status)
				} else {
					this.statusT = ''
				}
				this.InformationSelect()
			},
			// 推送消息
			tuisongBtn(row) {
				this.$confirm(`该活动确定要推送消息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activity/sendMsg'),
						method: 'post',
						params: this.$http.adornParams({
							'activityId': row.activityId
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
									this.InformationSelect()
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
			// PK列表 弹框
			jiazhongBtn(row) {
				this.activityId = row.activityId
				this.pageJ = 1
				this.statusP = ''
				this.applyNameP = ''
				this.matchNameP = ''
				this.classSelectJz()
				this.dialogFormVisibleJz = true
			},

			// 获取 PK列表 数据
			classSelectJz() {
				this.$http({
					url: this.$http.adornUrl('activityPk/selectActivityPkList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageJ,
						'limit': this.limitJ,
						'activityId': this.activityId,
						'status': this.statusP,
						'applyName': this.applyNameP,
						'applyPhone': '',
						'matchName': this.matchNameP,
						'search': '',


					})
				}).then(({
					data
				}) => {
					console.log('', data)
					if (data.code == 0) {
						this.tableDataLoadingJz = false
						if (data.data.list.length > 0) {
							for (var i in data.data.list) {
								if (data.data.list[i].pkDetails) {
									var arr = data.data.list[i].pkDetails.split(';')
									data.data.list[i].pkDetails = arr
								}
							}
						}
						let returnData = data.data
						this.tableDataJz = returnData
						// console.log('data.data.list[i].pkDetails',this.tableDataJz.list[i].pkDetails)

					}
					//  else {
					// 	this.$notify({
					// 		title: '提示',
					// 		duration: 1800,
					// 		message: data.msg,
					// 		type: 'warning'
					// 	});
					// }
				})
			},
			// 查询
			chaxunPk() {
				this.pageJ = 1
				this.classSelectJz()
			},
			// 重置
			chongzhiPk() {
				this.pageJ = 1
				this.statusP = ''
				this.applyNameP = ''
				this.matchNameP = ''
				this.classSelectJz()
			},
			handleSizeChangeJz(val) {
				this.limitJ = val
				this.classSelectJz()
			},
			handleCurrentChangeJz(val) {
				this.pageJ = val
				this.classSelectJz()
			},
			// 添加、修改 pk 胜负
			classAddJz(row) {
				console.log('row', row)
				this.activityPkId = row.activityPkId
				this.activityPkData = row
				this.winnerId = ''
				this.dialogFormVisibleJzA = true

			},
			// 提交修改 pk胜负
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
					if (data.code == 0) {
						this.dialogFormVisibleJzA = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.classSelectJz()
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
			// 添加、修改pk
			classAddPk(row) {
				if (row) {
					this.titles = '修改PK赛'
					this.activityPkId = row.activityPkId
					this.activityApply1Id = row.activityApply1Id
					this.activityApply2Id = row.activityApply2Id
					this.matchResult = row.matchResult
					this.matchName = row.matchName
					this.applyName = row.applyName
					this.applyName2 = row.applyName2
				} else {
					this.titles = '添加PK赛'
					this.activityPkId = ''
					this.activityApply1Id = ''
					this.activityApply2Id = ''
					this.matchResult = ''
					this.matchName = ''
					this.applyName = ''
					this.applyName2 = ''
				}

				this.dialogFormVisibleJzPk = true
			},
			// 确认添加、修改 pk赛
			refusetoPk() {

				if (this.matchName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入比赛名称',
						type: 'warning'
					})
					return
				}
				if (this.activityApply1Id == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择选手1',
						type: 'warning'
					})
					return
				}
				if (this.activityApply2Id == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择选手2',
						type: 'warning'
					})
					return
				}
				if (this.matchResult === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入比赛局数',
						type: 'warning'
					})
					return
				}
				if (Number(this.matchResult) % 2 === 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '比赛局数不能为偶数',
						type: 'warning'
					})
					return
				}
				if (this.title == '添加PK赛') {
					var url = 'activityPk/insertActivityPk'
				} else {
					var url = 'activityPk/updateActivityPk'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					// params: this.$http.adornParams({
					data: this.$http.adornData({
						'activityPkId': this.activityPkId,
						'activityApply1Id': this.activityApply1Id,
						'activityApply2Id': this.activityApply2Id,
						'matchResult': this.matchResult,
						'matchName': this.matchName,
						'activityId': this.activityId,

					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisibleJzPk = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.classSelectJz()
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
			// 确认批量 添加
			refusetoPkPl() {

				if (this.applyList.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择选手',
						type: 'warning'
					})
					return
				}
				if (this.matchName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入比赛名称',
						type: 'warning'
					})
					return
				}

				if (this.matchResult === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入比赛局数',
						type: 'warning'
					})
					return
				}
				var activityApplyIds = []
				for (var i in this.applyList) {
					activityApplyIds.push(this.applyList[i].activityApplyId)
				}
				this.$http({
					url: this.$http.adornUrl('activityPk/insertActivityPkList'),
					method: 'post',
					params: this.$http.adornParams({
						// data: this.$http.adornData({
						'activityApplyIds': activityApplyIds.toString(),
						'matchResult': this.matchResult,
						'matchName': this.matchName,
						'activityId': this.activityId,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisibleJzPkPl = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.classSelectJz()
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
			// 删除pk 赛事
			classdeleteJz(row) {
				let delid = row.massageTypeId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('activityPk/deleteActivityPk'),
						method: 'post',
						params: this.$http.adornParams({
							'activityPkId': row.activityPkId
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
									this.classSelectJz()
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

			// 多选
			changeFun(val) {
				this.checkBoxData = val
			},
			// 批量添加PK赛
			choiCompileAddPl() {
				this.applyList = []
				this.matchResult = ''
				this.matchName = ''
				this.dialogFormVisibleJzPkPl = true
			},
			// 晋级图 弹框
			classJjt(row) {
				this.activityId = row.activityId
				this.jinjisaiSelect()
				this.dialogFormVisibleJjt = true
			},
			// 晋级赛数据
			jinjisaiSelect() {
				this.tableDataLoadingXyf = true
				this.$http({
					url: this.$http.adornUrl('activityPk/selectActivityPkBracketList'),
					method: 'get',
					params: this.$http.adornParams({
						'activityId': this.activityId,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						console.log('data.data', data.data)
						this.winnersBracket = data.data.winnersBracket
						this.losersBracket = data.data.losersBracket
						this.finalBracket = data.data.finalBracket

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
			// 获取 报名选手 弹框
			applySelect(index) {
				this.indexType = index
				this.pageB = 1
				this.dialogFormVisible8 = true
				this.baomingSelect()

			},
			// 选择选手
			confirmYs(row) {
				if (this.indexType == 1) {
					this.activityApply1Id = row.activityApplyId
					this.applyName = row.applyName

				} else if (this.indexType == 2) {
					this.activityApply2Id = row.activityApplyId
					this.applyName2 = row.applyName
				} else {
					this.applyList.push(row)
				}
				this.dialogFormVisible8 = false
			},
			// 删除选手
			handleClose(index) {
				this.applyList.splice(index, 1);
			},
			// 删除员工
			ygClose(index) {
				this.refereesUserIds.splice(index, 1);
				this.userEntityList.splice(index, 1);
			},
			// 多选
			changeFun(val) {
				this.checkBoxData = val
			},
			// 选择用户
			userClcik(row) {
				this.refereesUserIds.push(row.userId)
				this.userEntityList.push(row)
				console.log(this.refereesUserIds)
				// for (var i in this.checkBoxData) {
				// 	this.refereesUserIds.push(this.checkBoxData[i].userId)
				// 	this.userEntityList.push(this.checkBoxData[i])
				// }
				this.dialogFormVisible3 = false
			},
		},
		mounted() {
			if (this.$route.query.status != undefined && this.$route.query.status) {
				this.statusT = Number(this.$route.query.status)
				this.InformationSelect()
			} else {
				this.statusT = ''
				this.InformationSelect()
			}

			this.xianshi()
		},
		watch: {
			'$route': 'dataSelect1'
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

	.biaoqianCla {
		position: relative;
		width: 90px;
		height: 75px;
		display: inline-block;
		padding: 10px;
		box-shadow: 0px 0px 7px #999;
		margin: 5px;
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