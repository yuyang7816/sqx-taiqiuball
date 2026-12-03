<template>
  <div>
    <div style="margin:2% 0;display: inline-block;">
      <span>评价状态：</span>
      <el-select v-model="scoreType" placeholder="请选择评价状态" style="width:150px;" @change="select(scoreType)">
        <el-option v-for="item in scoreTypes" :key="item.value" :label="item.label" :value="item.value">
        </el-option>
      </el-select>&nbsp;&nbsp;&nbsp;&nbsp;
    </div>
    <div style="display: inline-block;">
      <el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="prev">返回上一页
      </el-button>
      <el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="refresh">刷新
      </el-button>
    </div>
    <el-table v-loading="tableDataLoading" :data="tableData">
      <el-table-column prop="id" label="编号" width="80">
      </el-table-column>
      <el-table-column prop="userName" label="昵称">
        <template slot-scope="scope">
          <div v-if="scope.row.user_info">
            <span style="color: #4f9dec;cursor: pointer;"
              @click="updates(scope.row)">{{scope.row.user_info.nickname ? scope.row.user_info.nickname : '未绑定'}}</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="userHeader" label="头像">
        <template slot-scope="scope">
          <div v-if="scope.row.user_info">
            <img :src="scope.row.user_info.avatar" alt="" width="60" height="60">
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="user_massages" label="评论内容" width="180">
      </el-table-column>
      <el-table-column label="评论图片" width="150">
        <template slot-scope="scope">
          <div v-if="scope.row.user_images == null || scope.row.user_images == ''">
            暂无图片
          </div>
          <div v-else-if="scope.row.user_images.includes(',')" style="display:flex;flex-wrap: wrap;">
            <div v-for="(item,index) in scope.row.user_images.split(',')" :key="index" style="margin: 2px;">
              <el-popover placement="top-start" title="" trigger="hover">
                <img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
                <img style="width: 200px; height: 200px" :src="item" alt="">
              </el-popover>
            </div>
          </div>
          <div v-else>
            <el-popover placement="top-start" title="" trigger="hover">
              <img style="width: 50px; height: 50px" :src="scope.row.user_images" alt="" slot="reference">
              <img style="width: 200px; height: 200px" :src="scope.row.user_images" alt="">
            </el-popover>
          </div>
        </template>
      </el-table-column>
      <el-table-column prop="score" label="评分">
        <template slot-scope="scope">
          <span>{{scope.row.star?scope.row.star:'暂无评分'}}</span>
        </template>
      </el-table-column>
      <el-table-column prop="ping_status" label="评价状态">
        <template slot-scope="scope">
          <span>{{scope.row.ping_status}}</span>
        </template>
      </el-table-column>
      <el-table-column prop="reply" label="回复内容" width="180">
        <template slot-scope="scope">
          <span>{{scope.row.huifu?scope.row.huifu:'未回复'}}</span>
        </template>
      </el-table-column>
      <el-table-column prop="createtime" label="创建时间" width="180">
      </el-table-column>
      <el-table-column fixed="right" label="操作" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="danger" :disabled="!isAuth('brandShop:delete')" @click="deletes(scope.row)">删除
          </el-button>
          <el-button size="mini" type="primary" :disabled="!isAuth('brandShop:delete')"
            @click="replyClick(scope.row)">回复
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <!-- <div style="text-align: center;margin-top: 10px;">
      <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
        :page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
        layout="total,sizes, prev, pager, next" :total="tableData.totalElements">
      </el-pagination>
    </div> -->
    <!-- 回复 -->
    <el-dialog title="回复" :visible.sync="dialogFormVisible" center>
      <el-form :model="form">
        <el-form-item label="回复内容：" :label-width="formLabelWidth">
          <el-input v-model="form.reply" type="textarea" :rows="4" style="width:65%;" placeholder="请输入回复内容">
          </el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="replyNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        size: 10,
        page: 1,
        goodsId: '',
        form: {
          commentId: '',
          reply: ''
        },
        scoreType: 0,
        scoreTypes: [{
            value: 0,
            label: '全部'
          },
          {
            value: 1,
            label: '好评'
          },
          {
            value: 2,
            label: '中评'
          },
          {
            value: 3,
            label: '差评'
          }
        ],
        formLabelWidth: '200px',
        tableDataLoading: false,
        dialogFormVisible: false,
        tableData: [],
      }
    },
    methods: {
      // 返回上一级
      prev() {
        this.$router.back()
      },
      handleSizeChange(val) {
        this.size = val;
        this.dataSelect()
      },
      handleCurrentChange(val) {
        this.page = val;
        this.dataSelect()
      },
      // 刷新
      refresh() {
        this.dataSelect()
      },
      //搜索
      select() {
        this.dataSelect()
      },
      // 回复
      replyClick(row) {
        this.dialogFormVisible = true
        this.form.reply = row.reply
        this.form.commentId = row.id
      },
      replyNoticeTo() {
        this.$http({
          url: this.$http.adornUrl2('/admin/storegoods/store_chick_huifu'),
          method: 'get',
          params: this.$http.adornParams({
            'huifu_id': this.form.commentId,
            'huifu_content': this.form.reply,
          })
        }).then(({
          data
        }) => {
          this.$message({
            message: '回复成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              this.dataSelect()
            }
          })
          this.dialogFormVisible = false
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
            url: this.$http.adornUrl2('/admin/storegoods/store_del_evaluate'),
            method: 'get',
            params: this.$http.adornParams({
              'huifu_id': row.id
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
            }
          })
        }).catch(() => {})
      },
      // 获取地址数据
      dataSelect() {
        let goodsId = this.$route.query.goodsId
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl2('/admin/goods/goods_evaluate'),
          method: 'post',
          params: this.$http.adornParams({
            'goods_id': goodsId,
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.tableData = returnData
        })
      },
      // 详情跳转
      updates(row) {
        this.$router.push({
          path: '/userDetail',
          query: {
            userId: row.userId
          }
        })
      },
    },
    activated() {
      this.dataSelect()
    }
  };
</script>

<style>
</style>