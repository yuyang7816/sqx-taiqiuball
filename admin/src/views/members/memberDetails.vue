<template>
	<div>
		<div>
			<div style="margin:1% 0;display: inline-block;float: right;">
				<el-button size="mini" style="margin-right: 10px;" type="primary" plain icon="document"
					@click="notice()">刷新
				</el-button>
				<el-button size="mini" style="margin-right: 10px;" type="primary"
					:disabled="!isAuth('memberDetails:add')" icon="document" @click="addNotice()">添加
				</el-button>
			</div>
		</div>
		<el-table v-loading="tableDataLoading" :data="configData.records">
			<el-table-column prop="vipId" label="编号" width="80">
			</el-table-column>
			<el-table-column prop="vipName" label="会员名称">
			</el-table-column>
			<el-table-column prop="vipImage" label="会员图片">
				<template slot-scope="scope">
					　　<img :src="scope.row.vipImage" width="60" height="60" />
				</template>
			</el-table-column>
			<el-table-column prop="userImg" label="我的会员图片">
				<template slot-scope="scope">
					　　<img :src="scope.row.userImg" width="60" height="60" />
				</template>
			</el-table-column>
			<el-table-column prop="vipIcon" label="会员图标">
				<template slot-scope="scope">
					　　<img v-if="scope.row.vipIcon" :src="scope.row.vipIcon" width="60" height="60" />
				</template>
			</el-table-column>
			<el-table-column prop="fontColor" label="字体颜色">
				<template slot-scope="scope">
					<div style="border: 1px solid #efefef;width: 36px;height: 36px;padding: 3px;border-radius: 5px;" v-if="scope.row.fontColor">
						<div :style='"background:"+scope.row.fontColor+";width: 100%;height: 100%;"'></div>
					</div>
					<div v-else> - </div>
				</template>
			</el-table-column>
			<el-table-column prop="money" label="消费值">
			</el-table-column>
			<el-table-column prop="vipIndex" label="会员等级">
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="150">
			</el-table-column>
			<el-table-column label="操作" fixed='right' width="200">
				<template slot-scope="scope">
					<el-button size="mini" type="primary" style="margin: 5px;" @click="tequanNotice(scope.row)">特权
					</el-button>
					<el-button size="mini" type="primary" :disabled="!isAuth('memberDetails:update')"
						style="margin: 5px;" @click="addNotice(scope.row)">编辑
					</el-button>
					<el-button size="mini" type="danger" :disabled="!isAuth('memberDetails:delete')"
						style="margin: 5px;" @click="deletes(scope.row)">删除
					</el-button>
				</template>
			</el-table-column>
		</el-table>
		<div style="text-align: center;margin-top: 10px;">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[5, 10, 15, 20]" :page-size="size" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="configData.total">
			</el-pagination>
		</div>
		<el-dialog :title="titles" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">会员名称：</span>
				<el-input style="width:50%;" v-model="vipName" placeholder="请输入会员名称"></el-input>
			</div>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">消费值：</span>
				<el-input style="width:50%;" v-model="money" type="number" placeholder="请输入消费值" min="0"
					onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
			</div>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">会员等级：</span>
				<el-input style="width:50%;" v-model="vipIndex" type="number" placeholder="请输入会员等级" min="0"></el-input>
			</div>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">字体颜色：</span>
				<el-color-picker v-model="fontColor"></el-color-picker>
			</div>
			<div style="margin-bottom: 20px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">会员图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="vipImage" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="vipImage" :src="vipImage" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>

				</div>

			</div>
			<div style="margin-bottom: 20px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">我的会员图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="userImg" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccessM">
						<img v-if="userImg" :src="userImg" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 20px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">会员图标：</span>
				<div :class="'imgs '+ vipIcon!=''&&vipIcon?'imgs1':''"
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;position: relative;">
					<el-upload class="avatar-uploader" v-model="vipIcon" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccessTb">
						<img v-if="vipIcon" :src="vipIcon" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<span class="dels">
						<i class="el-icon-delete" @click="clear1()"></i>
					</span>
				</div>
			</div>

			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="releasNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="会员特权" :visible.sync="dialogFormVisibleTq" center width="80%">
			<div>
				<div style="margin:1% 0;display: inline-block;float: right;">
					<el-button size="mini" style="margin-right: 10px;" type="primary" plain icon="document"
						@click="noticeTq()">刷新
					</el-button>
					<el-button size="mini" style="margin-right: 10px;" type="primary"
						:disabled="!isAuth('memberDetails:add')" icon="document" @click="addNoticeTq()">添加
					</el-button>
				</div>
			</div>
			<el-table v-loading="tableDataLoadingTq" :data="configDataTq.records">
				<el-table-column prop="vipPrivilegeId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="privilegeName" label="特权名称">
				</el-table-column>
				<el-table-column prop="privilegeImage" label="特权图片">
					<template slot-scope="scope">
						　　<img :src="scope.row.privilegeImage" width="60" height="60" />
					</template>
				</el-table-column>
				<el-table-column prop="privilegeImage2" label="图标2">
					<template slot-scope="scope">
						　　<img v-if="scope.row.privilegeImage2" :src="scope.row.privilegeImage2" width="60"
							height="60" />
					</template>
				</el-table-column>
				<el-table-column prop="privilegeImage3" label="图标3">
					<template slot-scope="scope">
						　　<img v-if="scope.row.privilegeImage3" :src="scope.row.privilegeImage3" width="60"
							height="60" />
					</template>
				</el-table-column>
				<el-table-column prop="privilegeClassify" label="特权类型">
					<template slot-scope="scope">
						<span v-if="scope.row.privilegeClassify==1">赠送优惠券</span>
						<span v-else-if="scope.row.privilegeClassify==2">开台折扣</span>
						<span v-else-if="scope.row.privilegeClassify==3">开台问候</span>
						<span v-else-if="scope.row.privilegeClassify==4">专属图标</span>
						<span v-else-if="scope.row.privilegeClassify==5">专属赛事</span>
						<span v-else-if="scope.row.privilegeClassify==6">专属活动</span>
						<span v-else-if="scope.row.privilegeClassify==7">短信服务</span>
						<span v-else-if="scope.row.privilegeClassify==8">分销</span>
						<span v-else-if="scope.row.privilegeClassify==9">其他</span>
						<span v-else-if="scope.row.privilegeClassify==10">免押金</span>
						<span v-else-if="scope.row.privilegeClassify==11">预约</span>
						<span v-else-if="scope.row.privilegeClassify==12">点餐折扣</span>
						<span v-else-if="scope.row.privilegeClassify==13">自动开台</span>
						<span v-else>-</span>
					</template>
				</el-table-column>
				<el-table-column prop="privilegeType" label="触发频率">
					<template slot-scope="scope">
						<span v-if="scope.row.privilegeType==1">每天</span>
						<span v-else-if="scope.row.privilegeType==2">每周</span>
						<span v-else-if="scope.row.privilegeType==3">每月</span>
						<span v-else-if="scope.row.privilegeType==4">每季度</span>
						<span v-else-if="scope.row.privilegeType==5">每年</span>
						<span v-else-if="scope.row.privilegeType==6">生日</span>
						<span v-else>-</span>
					</template>
				</el-table-column>
				<el-table-column prop="parent" label="对应上级" width="200">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;" slot="reference">
								<div v-if="scope.row.privilegeClassify==1">
									优惠券名称:
									<span v-if="scope.row.selfCouponIssueList&&scope.row.selfCouponIssueList.length>0">
										<span v-for="(item,index) in scope.row.selfCouponIssueList" :key="index">
											<span v-if="item!=null">{{item.couponName}};</span>
											<span v-else> -</span>
										</span>
									</span>
								</div>
								<div v-else-if="scope.row.privilegeClassify==2">
									折扣比例:{{scope.row.parent}}
								</div>
								<div v-else-if="scope.row.privilegeClassify==3">
									问候语:<span v-if="scope.row.isEveryDay!=1">{{scope.row.parent}}</span>
									<div v-else>
										<div v-for="(item,index) in scope.row.parent.split(';')" :key="index">
											
											<div v-if="index==0">周一问候语：{{item}}</div>
											<div v-if="index==1">周二问候语：{{item}}</div>
											<div v-if="index==2">周三问候语：{{item}}</div>
											<div v-if="index==3">周四问候语：{{item}}</div>
											<div v-if="index==4">周五问候语：{{item}}</div>
											<div v-if="index==5">周六问候语：{{item}}</div>
											<div v-if="index==6">周日问候语：{{item}}</div>
											
										</div>
									</div>
								</div>
								<div v-else-if="scope.row.privilegeClassify==4">
									图片:{{scope.row.parent}}
								</div>
								<div v-else-if="scope.row.privilegeClassify==7">
									短信类型:
									<span v-if="scope.row.parent==1">营销短信</span>
									<span v-else-if="scope.row.parent==2">生日短信</span>
								</div>
								
								<div v-else-if="scope.row.privilegeClassify==8">
									每笔抽成比例:{{scope.row.parent}}
								</div>
								<span v-else>-</span>
							</div>
							<div style="width: 400px;max-height: 600px;">
								<div v-if="scope.row.privilegeClassify==1">
									优惠券名称:
									<span v-if="scope.row.selfCouponIssueList&&scope.row.selfCouponIssueList.length>0">
										<span v-for="(item,index) in scope.row.selfCouponIssueList" :key="index">
											<span v-if="item!=null">{{item.couponName}};</span>
											<span v-else> -</span>
										</span>
									</span>
								</div>
								<div v-else-if="scope.row.privilegeClassify==2">
									折扣比例:{{scope.row.parent}}
								</div>
								<div v-else-if="scope.row.privilegeClassify==3">
									问候语:<span v-if="scope.row.isEveryDay!=1">{{scope.row.parent}}</span>
									<div v-else>
										<div v-for="(item,index) in scope.row.parent.split(';')" :key="index">
											
											<div v-if="index==0">周一问候语：{{item}}</div>
											<div v-if="index==1">周二问候语：{{item}}</div>
											<div v-if="index==2">周三问候语：{{item}}</div>
											<div v-if="index==3">周四问候语：{{item}}</div>
											<div v-if="index==4">周五问候语：{{item}}</div>
											<div v-if="index==5">周六问候语：{{item}}</div>
											<div v-if="index==6">周日问候语：{{item}}</div>
											
										</div>
									</div>
								</div>
								<div v-else-if="scope.row.privilegeClassify==4">
									图片:{{scope.row.parent}}
								</div>
								<div v-else-if="scope.row.privilegeClassify==7">
									短信类型:
									<span v-if="scope.row.parent==1">营销短信</span>
									<span v-else-if="scope.row.parent==2">生日短信</span>
								</div>
								
								<div v-else-if="scope.row.privilegeClassify==8">
									每笔抽成比例:{{scope.row.parent}}
								</div>
								<span v-else>-</span>
							</div>
						</el-popover>
						
					</template>
				</el-table-column>
				<el-table-column prop="sort" label="排序">
				</el-table-column>
				<el-table-column prop="privilegeContent" label="特权描述" width="250">
				</el-table-column>
				<el-table-column prop="details" label="具体权益" width="250 ">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">{{scope.row.details}}</div>
							<div style="width: 300px;" v-html="scope.row.details"></div>
						</el-popover>
					</template>
				</el-table-column>

				<!-- <el-table-column prop="isOk" label="是否已执行">
					<template slot-scope="scope">
						<span v-if="scope.row.isOk==1">是</span>
						<span v-else>否</span>
					</template>
				</el-table-column> -->
				<el-table-column prop="createTime" label="创建时间" width="150">
				</el-table-column>
				<el-table-column label="操作" fixed='right' width="200">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('memberDetails:update')"
							@click="addNoticeTq(scope.row)">编辑
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('memberDetails:delete')"
							@click="deletesTq(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeTq" @current-change="handleCurrentChangeTq"
					:page-sizes="[5, 10, 15, 20]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="configDataTq.total">
				</el-pagination>
			</div>
		</el-dialog>
		<el-dialog :title="titles" :visible.sync="dialogFormVisible1" center width="75%">
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">特权名称：</span>
				<el-input style="width:50%;" v-model="privilegeName" placeholder="请输入特权名称"></el-input>
			</div>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">特权描述：</span>
				<el-input style="width:50%;" v-model="privilegeContent" placeholder="请输入特权描述"></el-input>
			</div>

			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">特权类型：</span>
				<!-- <el-input style="width:50%;" v-model="privilegeClassify" placeholder="请输入特权类型"
					min="0"></el-input> -->
				<el-radio-group v-model="privilegeClassify" style="display: inline-block;width:70%;">
					<el-radio :label="1" style="margin: 5px;">赠送优惠券</el-radio>
					<el-radio :label="2" style="margin: 5px;">开台折扣</el-radio>
					<el-radio :label="3" style="margin: 5px;">开台问候</el-radio>
					<el-radio :label="4" style="margin: 5px;">专属图标</el-radio>
					<el-radio :label="5" style="margin: 5px;">专属赛事</el-radio>
					<el-radio :label="6" style="margin: 5px;">专属活动</el-radio>
					<el-radio :label="7" style="margin: 5px;">短信服务</el-radio>
					<el-radio :label="8" style="margin: 5px;">分销</el-radio>
					<el-radio :label="9" style="margin: 5px;">其他</el-radio>
					<el-radio :label="10" style="margin: 5px;">免押金</el-radio>
					<el-radio :label="11" style="margin: 5px;">预约</el-radio>
					<el-radio :label="12" style="margin: 5px;">点餐折扣</el-radio>
					<el-radio :label="13" style="margin: 5px;">自动开台</el-radio>
					
				</el-radio-group>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==1||privilegeClassify==7">
				<span style="width: 200px;display: inline-block;text-align: right;">触发频率：</span>
				<el-radio-group v-model="privilegeType" style="display: inline-block;">

					<el-radio style="margin: 5px;" :label="1">每天</el-radio>
					<el-radio style="margin: 5px;" :label="2">每周</el-radio>
					<el-radio style="margin: 5px;" :label="3">每月</el-radio>
					<el-radio style="margin: 5px;" :label="4">每季度</el-radio>
					<el-radio style="margin: 5px;" :label="5">每年</el-radio>
					<el-radio style="margin: 5px;" :label="6">生日</el-radio>
					<!-- <el-radio style="margin: 5px;" :label="1">每次</el-radio> -->
				</el-radio-group>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==3">
				<span style="width: 200px;display: inline-block;text-align: right;">是否单独设置每一天：</span>
				<el-radio-group v-model="isEveryDay">
					<el-radio :label="1">是</el-radio>
					<el-radio :label="2">否</el-radio>
				</el-radio-group>
			</div>
			
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==1">
				<span style="width: 200px;display: inline-block;text-align: right;">优惠券：</span>
				<!-- <el-input style="width:50%;" v-model="couponName" @focus="yhqBtn()" placeholder="请输入优惠券"
					min="0"></el-input> -->
				<el-tag :key="j" v-for="(tag,j) in userNameList" closable :disable-transitions="false"
					@close="couponIdClose1(tag,j)">
					<span v-if="tag!=null">{{tag.couponName}};</span>


				</el-tag>
				<el-button class="button-new-tag" size="small" @click="yhqBtn()">添加</el-button>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==2||privilegeClassify==12">
				<span style="width: 200px;display: inline-block;text-align: right;">折扣比例：</span>
				<el-input style="width:50%;" v-model="parent" type="number" placeholder="请输入折扣比例" min="0"></el-input>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==3&&isEveryDay!=1">
				<span style="width: 200px;display: inline-block;text-align: right;">问候语：</span>
				<el-input style="width:50%;" v-model="parent" type="text" placeholder="请输入问候语"></el-input>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==3&&isEveryDay==1">
				<span style="width: 200px;display: inline-block;text-align: right;">周一问候语：</span>
				<el-input style="width:50%;" v-model="parent1" type="text" placeholder="请输入周一问候语"></el-input>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==3&&isEveryDay==1">
				<span style="width: 200px;display: inline-block;text-align: right;">周二问候语：</span>
				<el-input style="width:50%;" v-model="parent2" type="text" placeholder="请输入周二问候语"></el-input>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==3&&isEveryDay==1">
				<span style="width: 200px;display: inline-block;text-align: right;">周三问候语：</span>
				<el-input style="width:50%;" v-model="parent3" type="text" placeholder="请输入周三问候语"></el-input>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==3&&isEveryDay==1">
				<span style="width: 200px;display: inline-block;text-align: right;">周四问候语：</span>
				<el-input style="width:50%;" v-model="parent4" type="text" placeholder="请输入周四问候语"></el-input>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==3&&isEveryDay==1">
				<span style="width: 200px;display: inline-block;text-align: right;">周五问候语：</span>
				<el-input style="width:50%;" v-model="parent5" type="text" placeholder="请输入周五问候语"></el-input>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==3&&isEveryDay==1">
				<span style="width: 200px;display: inline-block;text-align: right;">周六问候语：</span>
				<el-input style="width:50%;" v-model="parent6" type="text" placeholder="请输入周六问候语"></el-input>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==3&&isEveryDay==1">
				<span style="width: 200px;display: inline-block;text-align: right;">周日问候语：</span>
				<el-input style="width:50%;" v-model="parent7" type="text" placeholder="请输入周日问候语"></el-input>
			</div>
			<div style="margin-bottom: 20px;display: flex;" v-if="privilegeClassify==4">
				<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
				<!-- <el-input style="width:50%;" v-model="parent" placeholder="请输入图片"
					min="0"></el-input> -->
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="parent" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess3">
						<img v-if="parent" :src="parent" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==7">
				<span style="width: 200px;display: inline-block;text-align: right;">短信类型：</span>
				<!-- <el-input style="width:50%;" v-model="parent" type="number" placeholder="请输入对应上级"
					min="0"></el-input> -->
				<el-radio-group v-model="parent">
					<el-radio :label="1">营销短信</el-radio>
					<el-radio :label="2">生日短信</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 20px;" v-if="privilegeClassify==8">
				<span style="width: 200px;display: inline-block;text-align: right;">每笔抽成比例：</span>
				<el-input style="width:50%;" v-model="parent" type="number" placeholder="请输入每笔抽成比例" min="0"></el-input>
			</div>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" type="number" placeholder="请输入排序" min="0"></el-input>
			</div>
			<!-- <div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">是否已执行：</span>
				<el-radio-group v-model="isOk">
					<el-radio :label="1">是</el-radio>
					<el-radio :label="2">否</el-radio>
				</el-radio-group>
			</div> -->
			<div style="margin-bottom: 20px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">特权图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="privilegeImage"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess2">
						<img v-if="privilegeImage" :src="privilegeImage" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 20px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">图标2：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="privilegeImage2"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess5">
						<img v-if="privilegeImage2" :src="privilegeImage2" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 20px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">图标3：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="privilegeImage3"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess4">
						<img v-if="privilegeImage3" :src="privilegeImage3" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">具体权益：</span>
				<quill-editor ref="myTextEditor" v-model="details" :options="quillOption"
					style="padding-bottom: 50px;height: 300px;width: 72%;display: inline-table;margin-bottom: 60px;">
				</quill-editor>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="releasNoticeToTq()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="优惠券列表" :visible.sync="dialogFormVisibleYhq" center width="80%">
			<!-- <div style="margin:5px;display: inline-block;">
				<span>优惠券类型：</span>
				<el-select v-model="typeClass" placeholder="请选择优惠券类型" style="width:150px;" @change="copeTypeBtn()">
					<el-option v-for="item in copeMain" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;
			</div> -->
			<el-button size="mini" type="primary" style="margin: 3px;" @click="copeTypeBtn()">刷新
			</el-button>
			<el-button size="mini" type="primary" style="margin: 3px;" @click="discuss()">确定
			</el-button>
			<el-table v-loading="tableDataLoadingYhq" :data="coupouData.content" @selection-change="changeFun1">
				<el-table-column type="selection" fixed> <!--  :selectable="selectable" -->
				</el-table-column>
				<el-table-column prop="couponIssueId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="type" label="类型">
					<template slot-scope="scope">
						<span v-if="scope.row.type == 1">团购券</span>
						<span v-if="scope.row.type == 2">积分兑换券</span>
						<span v-if="scope.row.type == 3">新人券</span>
						<span v-if="scope.row.type == 4">会员劵</span>
					</template>
				</el-table-column>
				<el-table-column prop="couponName" label="优惠券名称" width="150" fixed="left">
				</el-table-column>
				<el-table-column prop="issueNumber" label="发布数量">
				</el-table-column>
				<el-table-column prop="remainNumber" label="剩余数量">
				</el-table-column>
				<!-- <el-table-column prop="integral" label="兑换积分">
				</el-table-column> -->
				<el-table-column prop="hour" label="使用时长">
				</el-table-column>
				<el-table-column prop="validDay" label="有效期限(天)">
				</el-table-column>
				<el-table-column prop="teamRule" label="使用规则" width="250">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">
								{{scope.row.teamRule}}
							</div>
							<div style="width: 500px;height: auto;">{{scope.row.teamRule}}</div>
						</el-popover>
					</template>
				</el-table-column>
				<el-table-column prop="buyRule" label="购买须知" width="250">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">
								{{scope.row.buyRule}}
							</div>
							<div style="width: 500px;height: auto;">{{scope.row.buyRule}}</div>
						</el-popover>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeYhq" @current-change="handleCurrentChangeYhq"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size2" :current-page="page2"
					layout="total,sizes, prev, pager, next" :total="coupouData.totalElements">
				</el-pagination>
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
	import {
		number
	} from 'echarts'
	export default {
		name: 'news',
		components: {
			quillEditor
		},
		data() {
			return {
				size: 10,
				page: 1,
				size1: 10,
				page1: 1,
				tableDataLoading: false,
				dialogFormVisible: false,
				dialogFormVisible1: false,
				dialogFormVisibleTq: false,
				tableDataLoadingTq: false,
				dialogFormVisibleYhq: false,
				vipId: 1,
				vipName: "", //会员名称
				vipImage: "", //会员图片
				vipIndex: 1, //会员等级
				money: 1, //消费值
				userImg: '', //我的会员图片
				vipIcon: '', //会员图标
				fontColor:'',//字体颜色
				configData: {},
				configDataTq: {},
				titles: '添加',
				// 特权
				vipPrivilegeId: 1,
				privilegeName: "", //特权名称
				privilegeContent: "", //特权描述
				privilegeImage: "", //特权图片
				privilegeImage3: '',
				privilegeImage2: '',
				privilegeClassify: 1, //特权类型 1赠送优惠券 2开台折扣 3开台问候 4专属图标 5专属赛事 6专属活动 7短信服务 8分销 9其他 10免押金 11预约 12点餐折扣 13自动开台
				privilegeType: 1, //触发频率 1每天 2每周 3每月 4每季度 5每年 6生日 7无
				parent: "", //对应上级 1优惠券id 2折扣比例 3问候语 4图片 7短信内容 8每笔抽成金额
				sort: 1, //排序
				isOk: 1, //是否已执行 1是
				details: '', //具体权益
				size2: 10,
				page2: 1,
				couponName: '',
				privilegeClassifyT: '',
				coupouData: {},
				tableDataLoadingYhq: false,
				typeClass: 1,
				copeMain: [{
						value: 1,
						label: '团购券'
					},
					{
						value: 2,
						label: '积分兑换券'
					},
					{
						value: 3,
						label: '新人券'
					},
				],
				quillOption: quillConfig,
				userIdList: [],
				userNameList: [],
				checkBoxData: [],
				xzList: [],
				isEveryDay:2,
				parent1:'',
				parent2:'',
				parent3:'',
				parent4:'',
				parent5:'',
				parent6:'',
				parent7:'',

			}
		},
		methods: {
			deletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('vip/deleteVip'),
						method: 'post',
						params: this.$http.adornParams({
							'vipId': row.vipId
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
							this.$message.error(data.msg)
						}

					})
				}).catch(() => {})
			},
			handleSizeChange(val) {
				this.size = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChangeTq(val) {
				this.size1 = val
				this.dataSelectTq()
			},
			handleCurrentChangeTq(val) {
				this.page1 = val
				this.dataSelectTq()
			},
			handleSizeChangeYhq(val) {
				this.size2 = val
				this.dataSelectCoupon()
			},
			handleCurrentChangeYhq(val) {
				this.page2 = val
				this.dataSelectCoupon()
			},

			//上传成功
			handleAvatarSuccess(file) {
				this.vipImage = file.data
			},
			handleAvatarSuccess2(file) {
				this.privilegeImage = file.data
			},
			handleAvatarSuccess4(file) {
				this.privilegeImage3 = file.data
			},
			handleAvatarSuccess5(file) {
				this.privilegeImage2 = file.data
			},

			handleAvatarSuccess3(file) {
				this.parent = file.data
			},
			handleAvatarSuccessM(file) {
				this.userImg = file.data
			},
			handleAvatarSuccessTb(file) {
				this.vipIcon = file.data
			},
			addNotice(row) {
				if (row) {
					this.titles = '修改'
					this.vipId = row.vipId
					this.vipName = row.vipName
					this.vipImage = row.vipImage
					this.vipIndex = row.vipIndex
					this.money = row.money
					this.userImg = row.userImg
					this.vipIcon = row.vipIcon
					if(row.fontColor){
						this.fontColor = row.fontColor
					}else{
						this.fontColor = '#666666'
					}
				} else {
					this.titles = '添加'
					this.vipId = ''
					this.vipName = ''
					this.vipImage = ''
					this.vipIndex = 1
					this.money = ''
					this.fontColor = '#666666'
					this.userImg = ''
					this.vipIcon = ''
				}



				this.dialogFormVisible = true
			},
			//添加会员配置
			releasNoticeTo() {

				if (this.vipName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入会员名称',
						type: 'warning'
					});
					return
				}

				if (this.money === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入消费值',
						type: 'warning'
					});
					return
				}
				if (this.vipIndex === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入会员等级',
						type: 'warning'
					});
					return
				}
				if (this.vipImage == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传图片',
						type: 'warning'
					});
					return
				}
				// if (this.vipIcon == ''||this.vipIcon==null) {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请上传图标',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				if (this.titles == '添加') {
					var url = 'vip/insertVip'
				} else {
					var url = 'vip/updateVip'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						// params: this.$http.adornParams({
						'vipName': this.vipName,
						'vipImage': this.vipImage,
						'vipIndex': this.vipIndex,
						'money': this.money,
						'vipId': this.vipId,
						'userImg': this.userImg,
						'vipIcon': this.vipIcon,
						'fontColor':this.fontColor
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
						this.$message.error(data.msg)
					}

				})
			},
			notice() {
				this.page = 1
				this.dataSelect()
			},
			// 获取会员配置 数据
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('vip/selectVipList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'vipName': '',
						'isEnable': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.configData = returnData
				})
			},
			// 会员特权 弹框
			tequanNotice(row) {
				this.vipId = row.vipId
				this.page1 = 1
				this.dataSelectTq()
				this.dialogFormVisibleTq = true
			},
			noticeTq() {
				this.page1 = 1
				this.privilegeClassifyT = ''
				this.dataSelectTq()
			},
			dataSelectTq() {
				this.tableDataLoadingTq = true
				this.$http({
					url: this.$http.adornUrl('vipPrivilege/selectVipPrivilegeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						'vipId': this.vipId,
						'privilegeClassify': this.privilegeClassifyT,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingTq = false
					let returnData = data.data
					this.configDataTq = returnData
				})
			},
			addNoticeTq(row) {
				if (row) {
					this.titles = '修改'
					var rowsValue = JSON.parse(JSON.stringify(row));
					this.vipPrivilegeId = rowsValue.vipPrivilegeId
					this.privilegeName = rowsValue.privilegeName
					this.privilegeContent = rowsValue.privilegeContent
					this.privilegeImage = rowsValue.privilegeImage
					this.privilegeClassify = rowsValue.privilegeClassify
					this.privilegeType = rowsValue.privilegeType
					this.parent = rowsValue.parent
					this.sort = rowsValue.sort
					// this.isOk = rowsValue.isOk
					this.details = rowsValue.details
					this.privilegeImage3 = rowsValue.privilegeImage3
					this.privilegeImage2 = rowsValue.privilegeImage2
					if (this.privilegeClassify == 1) {
						// this.couponName = rowsValue.selfCouponIssueList[0].couponName
						this.userIdList = rowsValue.parent.split(',')
						this.userNameList = rowsValue.selfCouponIssueList
					} else {
						// this.couponName = ''
						this.userIdList = []
						this.userNameList = []
					}
					if(rowsValue.isEveryDay&&rowsValue.isEveryDay==1){
						this.isEveryDay = rowsValue.isEveryDay
						var parents = rowsValue.parent.split(';')
						if(parents.length>0){
							this.parent1 = parents[0]
							this.parent2 = parents[1]
							this.parent3 = parents[2]
							this.parent4 = parents[3]
							this.parent5 = parents[4]
							this.parent6 = parents[5]
							this.parent7 = parents[6]
						}
						
					}else{
						this.isEveryDay = 2
						this.parent1 = ''
						this.parent2 = ''
						this.parent3 = ''
						this.parent4 = ''
						this.parent5 = ''
						this.parent6 = ''
						this.parent7 = ''
						
					}
					
					

				} else {
					this.titles = '添加'
					this.vipPrivilegeId = ''
					this.privilegeName = ''
					this.privilegeContent = ''
					this.privilegeImage = ''
					this.privilegeClassify = 1
					this.privilegeType = 1
					this.parent = ''
					this.sort = ''
					// this.isOk =  1
					this.couponName = ''
					this.details = ''
					this.privilegeImage3 = ''
					this.privilegeImage2 = ''
					this.userIdList = []
					this.userNameList = []
					
					

				}

				this.dialogFormVisible1 = true
			},
			releasNoticeToTq() {
				// if (this.vipName == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入会员名称',
				// 		type: 'warning'
				// 	});
				// 	return
				// }

				// if (this.money === '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入消费值',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.vipIndex === '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入会员等级',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.vipImage == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请上传图片',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				
				if(this.isEveryDay==1){
					if (this.parent1 == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '周一问候语不能为空',
							type: 'warning'
						});
						return
					}
					if (this.parent2 == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '周二问候语不能为空',
							type: 'warning'
						});
						return
					}
					if (this.parent3 == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '周三问候语不能为空',
							type: 'warning'
						});
						return
					}
					if (this.parent4 == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '周四问候语不能为空',
							type: 'warning'
						});
						return
					}
					if (this.parent5 == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '周五问候语不能为空',
							type: 'warning'
						});
						return
					}
					if (this.parent6 == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '周六问候语不能为空',
							type: 'warning'
						});
						return
					}
					if (this.parent7 == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '周日问候语不能为空',
							type: 'warning'
						});
						return
					}
					this.parent = this.parent1+';'+this.parent2+';'+this.parent3+';'+this.parent4+';'+this.parent5+';'+this.parent6+';'+this.parent7+';'
				}
				
				if (this.privilegeClassify == 1) {
					this.parent = this.userIdList.toString()
				}
				if (this.titles == '添加') {
					var url = 'vipPrivilege/insertVipPrivilege'
				} else {
					var url = 'vipPrivilege/updateVipPrivilege'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						// params: this.$http.adornParams({
						'vipPrivilegeId': this.vipPrivilegeId,
						'privilegeName': this.privilegeName,
						'privilegeContent': this.privilegeContent,
						'privilegeImage': this.privilegeImage,
						'privilegeClassify': this.privilegeClassify,
						'privilegeType': this.privilegeType,
						'parent': this.parent,
						'sort': this.sort,
						// 'isOk': this.isOk,
						'vipId': this.vipId,
						'details': this.details,
						'privilegeImage3': this.privilegeImage3,
						'privilegeImage2': this.privilegeImage2,
						'isEveryDay':this.isEveryDay,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible1 = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {

								this.dataSelectTq()
							}
						})
					} else {
						this.$message.error(data.msg)
					}

				})
			},
			deletesTq(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('vipPrivilege/deleteVipPrivilege'),
						method: 'post',
						params: this.$http.adornParams({
							'vipPrivilegeId': row.vipPrivilegeId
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
									this.dataSelectTq()
								}
							})
						} else {
							this.$message.error(data.msg)
						}

					})
				}).catch(() => {})
			},
			// 优惠券 弹框
			yhqBtn() {
				this.typeClass = 1
				this.page2 = 1
				this.dataSelectCoupon()
				this.dialogFormVisibleYhq = true
			},
			// 获取优惠券
			dataSelectCoupon() {
				this.tableDataLoadingYhq = true
				this.$http({
					url: this.$http.adornUrl('selfCouponIssue/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page2 - 1,
						'size': this.size2,
						'type': 4,
						'tearoomName': '',
						'couponName': '',
					})

				}).then(({
					data
				}) => {
					this.tableDataLoadingYhq = false
					let returnData = data.data;
					this.coupouData = returnData
				})
			},
			copeTypeBtn() {
				this.page2 = 1
				this.dataSelectCoupon()
			},
			// 确认选择 优惠券
			// discuss(row){
			// 	this.couponName = row.couponName
			// 	this.parent = row.couponIssueId
			// 	this.dialogFormVisibleYhq = false
			// },
			// 删除优惠券
			couponIdClose1(ietm, index) {
				console.log('index', index, 'ietm', ietm, this.userIdList.length)
				// if (this.userIdList.length < 2) {
				// 	this.$message({
				// 		title: '提示',
				// 		type: 'error',
				// 		duration: 1800,
				// 		message: '最少需要选中一个优惠券',
				// 		type: 'warning'
				// 	});
				// 	return
				// } else {
				this.userIdList.splice(index, 1)
				this.userNameList.splice(index, 1)
				// }
			},
			// 多选优惠券
			changeFun1(val) {
				console.log('多选', val)
				this.xzList = val
			},
			discuss(id) {
				this.isCoupon = 1
				// var userIdList = []
				// var userNameList = []
				for (var i in this.xzList) {
					this.userIdList.push(this.xzList[i].couponIssueId)
					this.userNameList.push(this.xzList[i])
				}
				// this.userIdList = userIdList
				// this.userNameList = userNameList
				this.dialogFormVisibleYhq = false
			},
			clear1() {
				this.vipIcon = ''
			},
			//判断勾选
			// selectable(row, index) {
			// 	// console.log('-------------',this.userIdList,row.couponIssueId)
			// 	if (this.userIdList.length > 0) {
			// 		for (var i in this.userIdList) {
			// 			console.log(i, '-------------3')
			// 			if (Number(this.userIdList[i]) != Number(row.couponIssueId)) {
			// 				console.log(Number(this.userIdList[i]), '-------------1', Number(row.couponIssueId))
			// 				return false;
			// 			} else {
			// 				console.log('-------------2')
			// 				return true;
			// 			}
			// 		}
			// 	}
			// 	// if (row.status != 0) {
			// 	// 	return false;
			// 	// } else {
			// 	// 	return true;
			// 	// }
			// },
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style>
	div p img {
		width: 100%;
	}

	.dels {
		position: absolute;
		top: 0;
		left: 0;
		display: none;
	}

	.dels .el-icon-delete {
		line-height: 148px;
		/* padding-left: 58px; */
		font-size: 25px;
		color: #fff;
	}

	.imgs1:hover .dels {
		width: 148px;
		height: 148px;
		background: #000;
		display: block;
		opacity: 0.5;
	}
</style>