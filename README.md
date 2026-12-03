<div align="center">

# **省钱兄JAVA台球赛事三端开源系统（JAVA + Uni-app + Vue2）**

**服务端 · 管理端 · 用户端**

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)
[![JDK](https://img.shields.io/badge/JDK-1.8-orange.svg)](docs/服务端-功能说明.md)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.1.8-6DB33F.svg)](docs/服务端-功能说明.md)
[![Vue](https://img.shields.io/badge/Vue-2.5-42b883.svg)](docs/管理端-功能说明.md)
[![uni-app](https://img.shields.io/badge/uni--app-用户端-2b9939.svg)](user/manifest.json)

八年沉淀，分批次开源由 AI 辅助开发的系统源码。  
开源为生态，服务才是根基。欢迎各位开发者一同交流。

</div>

---
⭐ 如果觉得项目不错，请点击右上角 Star 收藏支持！您的 Star 是我们持续开源迭代的最大动力！

## **1. 项目简介**

**省钱兄JAVA台球赛事三端开源系统**是一套赛事发布、选手报名、对阵编排与后台运营系统，采用前后端分离架构，服务端、管理端、用户端全套代码开源。用户端应用名是「台球比赛」，管理端窗口标题是「省钱兄赛事报名系统」。

服务端基于 **Spring Boot 2.1.8**（**Java 8**）构建，工程名 `taiqiubisai`，负责接口、数据库，以及支付、短信、文件上传等外部能力。启动类是 `com.sqx.SqxApplication`。控制台出现「台球比赛启动成功」即表示起来了。
管理端基于 **Vue 2.5** 与 **Element UI** 开发。工作人员在电脑浏览器里管理赛事、报名和 PK 对阵，处理用户和财务，并填写微信、支付宝、短信参数。
用户端基于 **uni-app**（Vue 3）开发，覆盖 H5 与微信小程序。底部三个栏目是 **首页**、**我的报名**、**我的**。选手在首页按全部、进行中、已结束查看赛事并报名；商家账号可以发布赛事、维护报名名单和对阵；裁判账号可以进入自己负责的赛事。

本仓库为服务端、管理端、用户端全套源码。线上 H5 是 [https://tqbs.xianmxkj.com](https://tqbs.xianmxkj.com)，页面标题随当前页面变化。用户端接口写在 [`user/common/config.js`](user/common/config.js)，当前指向 `https://tqbs.xianmxkj.com/sqx_fast`。管理端开发代理写在 [`admin/config/index.js`](admin/config/index.js)，当前指向 `https://tqbsadmin.xianmxkj.com/sqx_fast/`。

- **官方网站开源计划**：[https://www.xiansqx.com](https://www.xiansqx.com)
- **产品官网**：[https://www.xiansqx.cn](https://www.xiansqx.cn)
- **官方文档**：[功能说明与运行教程](docs/服务端-运行教程.md)
- **Gitee 仓库**：[https://gitee.com/maxiaodong1996/sqx-taiqiuball.git](https://gitee.com/maxiaodong1996/sqx-taiqiuball.git)
- **GitHub 仓库**：[https://github.com/yuyang7816/sqx-taiqiuball.git](https://github.com/yuyang7816/sqx-taiqiuball.git)

## **2. 移动端界面预览**

截图来自本项目线上 H5（`https://tqbs.xianmxkj.com`），按 390×640 手机视口截取。底部栏目是 **首页**、**我的报名**、**我的**。首页是当时接口返回的赛事列表，卡片上能看到比赛时间、报名截止和报名人数。赛事详情打开的是当时列表中的「比赛测试 双败」。我的报名、我的、登录是未登录时打开的页面。

<div align="center">

| 首页 | 赛事详情 | 我的报名 | 我的 | 登录 |
| :---: | :---: | :---: | :---: | :---: |
| <img src="https://tu.mianyazuju.com/20261127/229c274abbe64ae6bb4c546ff56be19c.png" width="160" alt="首页" /> | <img src="https://tu.mianyazuju.com/20261127/23675662aa0b4f3595d0c4bc23d42830.png" width="160" alt="赛事详情" /> | <img src="https://tu.mianyazuju.com/20261127/875e15d17c3b4b54ba4afc2d01221cf9.png" width="160" alt="我的报名" /> | <img src="https://tu.mianyazuju.com/20261127/855017f9477049969627528cbc27b25d.png" width="160" alt="我的" /> | <img src="https://tu.mianyazuju.com/20261127/ed64c55a838442aca82b427a61ee80fb.png" width="160" alt="登录" /> |

</div>

## **3. 开源说明**

> **【省钱兄科技｜开源计划启动】**
>
> 八年沉淀，我们将分批次开源全套由 AI 辅助开发的系统源码。  
> 本项目采用 **Apache 2.0** 许可协议，源码供学习、技术研究、商业使用、二次开发与参考使用。  
> **开源为生态，服务才是根基；** 欢迎各位开发者一同交流。

## **4. 快速开始**

建议顺序：**先服务端，再管理端，最后用户端。** 要登录本机数据、发布和审核赛事，需要服务端已经启动。只想先看用户端界面时，线上 H5 [https://tqbs.xianmxkj.com](https://tqbs.xianmxkj.com) 已经可以直接打开。

**说明：** 仓库里的管理端**不包含**可直接运行的 `node_modules`。克隆或下载后，在 **`admin`** 目录下**必须先执行一次** `npm install`，再启动开发命令。用户端用 HBuilderX 打开 `user` 目录运行。`user` 目录没有 `package.json` 启动脚本。更细的点击步骤见 [docs](docs/服务端-运行教程.md)。

### **4.1 服务端**

安装 **JDK 8**、**Maven**、**MySQL**（5.7 或 8.0，字符集 `utf8mb4`）。新建数据库 `taiqiubisai`，导入 [`server/db/tqbs.sql`](server/db/tqbs.sql)。这一份脚本里已经包含赛事、报名、对阵、用户、菜单等表和初始数据，但不会自动建库。

[`server/src/main/resources/application.yml`](server/src/main/resources/application.yml) 里 `spring.profiles.active` 当前是 **`prod`**，实际连库读的是 [`application-prod.yml`](server/src/main/resources/application-prod.yml)。把其中的地址、`username`、`password` 改成你自己的 MySQL。库名如果不用 `taiqiubisai`，这里的库名要一起改。

Redis **默认关闭**。`application.yml` 里 `spring.redis.open` 和 `sqx.redis.open` 都是 `false`，不启 Redis 也能启动。只有你把这两处改成 `true`，才需要本机 Redis。

在 `server` 目录用 Maven 启动，或用 IDEA 运行启动类 `com.sqx.SqxApplication`。默认 **端口 8176**，上下文路径 **`/sqx_fast`**。控制台出现「台球比赛启动成功」即表示起来了。接口文档为 `http://127.0.0.1:8176/sqx_fast/swagger-ui.html`。

导入脚本后的管理端账号是 `admin`，密码是 `123456`。这是后台登录账号。MySQL 的账号密码写在 `application-prod.yml` 里。

更完整的模块说明见 [服务端功能说明](docs/服务端-功能说明.md)。

### **4.2 管理端**

`admin/package.json` 要求 **Node.js 8.11.1** 及以上、**npm 5.6** 及以上。进入 `admin` 目录，**首次运行前**安装依赖并启动：

```bash
cd admin
npm install
npm run dev
```

开发服务端口是 **8001**。浏览器打开 `http://127.0.0.1:8001`，窗口标题为「省钱兄赛事报名系统」。

本机联调时，把 [`admin/config/index.js`](admin/config/index.js) 里 `proxyTable` 的 `/sqx_fast` `target` 改成 `http://127.0.0.1:8176/sqx_fast/`。仓库里现在写的是线上地址 `https://tqbsadmin.xianmxkj.com/sqx_fast/`，不改的话，本地页面连的仍是线上接口。`pathRewrite` 会去掉路径里的 `/sqx_fast`，`target` 末尾要保留 `/sqx_fast/`。只有你把服务端端口改掉，才需要改这个地址。页面技术是 **Vue 2.5.16**、**Element UI 2.8.2**、**Webpack 3.6.0**。

菜单和按钮说明见 [管理端功能说明](docs/管理端-功能说明.md)，安装与登录排查见 [管理端运行教程](docs/管理端-运行教程.md)。

### **4.3 用户端**

安装 **HBuilderX**。用「文件 → 打开目录」选中 **`user`** 这一层（里面能看到 `pages.json`、`manifest.json`），不要选整个三端根目录。然后「运行 → 运行到浏览器」。

浏览器打开后，底部应能看到 **首页、我的报名、我的**。

接口地址在 [`user/common/config.js`](user/common/config.js)。当前指向线上：

- 接口：`https://tqbs.xianmxkj.com/sqx_fast`
- 聊天：`wss://tqbs.xianmxkj.com/wss/`

要连本机服务端时，把接口改成 `http://127.0.0.1:8176/sqx_fast`，聊天改成 `ws://127.0.0.1:8176/sqx_fast/`。文件里留有注释掉的局域网地址，改的时候两处一起改，避免一个走线上、一个走本机。

界面组件是 **uView Plus 3.3.55**。三个底部栏目的用法见 [用户端功能说明](docs/用户端-功能说明.md)，运行步骤见 [用户端运行教程](docs/用户端-运行教程.md)。

微信小程序需安装微信开发者工具，并在 `manifest.json` 里换成你自己的小程序 AppId。

## **5. 文档**

| 文档 | 内容 |
|---|---|
| [服务端运行教程](docs/服务端-运行教程.md) | 安装 JDK、建库、导入脚本、改配置、怎样算启动成功 |
| [管理端运行教程](docs/管理端-运行教程.md) | 安装 Node、把代理改到本机、`npm run dev`、登录后台 |
| [用户端运行教程](docs/用户端-运行教程.md) | 用 HBuilderX 打开 `user`，切换线上或本机接口 |
| [服务端功能说明](docs/服务端-功能说明.md) | 端口、登录方式、赛事、报名、对阵、支付各自做什么 |
| [管理端功能说明](docs/管理端-功能说明.md) | 左侧菜单、赛事、报名、用户、财务每个页面能做什么 |
| [用户端功能说明](docs/用户端-功能说明.md) | 三个底部栏目、赛事详情、报名、商家办赛和我的 |

## **6. 目录结构**

```text
.
├── server/                  服务端。Spring Boot，启动类 com.sqx.SqxApplication
│   ├── db/
│   │   └── tqbs.sql
│   └── src/main/
│       ├── java/com/sqx/   启动类与业务模块（赛事、报名、用户、支付、消息等）
│       └── resources/      application.yml、application-prod.yml
├── admin/                   管理端。Vue 2 + Element UI + Webpack，开发端口 8001
├── user/                    用户端。uni-app，应用名「台球比赛」
├── docs/                    三端运行教程和功能说明，移动端预览图在 docs/images
├── LICENSE
└── README.md
```

## **7. 核心特性与技术栈**

### **7.1 产品能力**

**用户端**

- **首页**：顶部轮播，下面是「赛事活动」。可按全部、进行中、已结束筛选。卡片展示封面、报名状态、赛事名称、比赛时间、报名截止时间、报名人数。报名进行中的赛事显示「马上报名」。
- **赛事详情**：查看比赛时间、比赛项目、报名费或「免费」、比赛地址、赛事说明和赛事简介，并可分享、联系客服。报名中的赛事可以点「立即报名」，进入确认报名。
- **我的报名**：按全部、待付款、待参赛、参赛中、已结束、已取消筛选。订单上能看到赛事名称、比赛时间和费用。待付款可以取消或支付，待参赛可以取消。参赛中可以看到参赛码、等待人数和预计时间。
- **我的**：未登录时显示登录入口。登录后可以看到头像、昵称和邀请码，并按待付款、待参赛、参赛中、已结束进入报名列表。菜单有邀请好友、联系客服、隐私协议、用户协议、关于我们、设置中心。商家账号额外出现「赛事管理」，裁判账号额外出现「赛事裁判」。
- **赛事管理**：商家查看总活动、总参赛人、总收益，以及报名中和已结束的数量，可以添加赛事、查看报名列表、添加参赛者，并做 PK 组队、手动添加或批量添加对阵。
- **登录**：浏览器里页面文字是「欢迎使用比赛报名」，按钮是「手机号登录」，底部要勾选《隐私政策》和《用户服务协议》。微信小程序里可以走授权登录或手机号快捷登录。

**管理端**

- **赛事与报名**：赛事管理、报名记录、赛事 PK 管理、赛事 PK 配置。用来发布和维护比赛、查看报名、编排对阵。
- **用户与认证**：用户中心、认证管理。这里的人是在「台球比赛」里注册的选手、商家和裁判。
- **交易**：财务中心可以转账和退款。订单中心查看报名相关订单。优惠券制作、发布和领取记录在优惠券菜单里。
- **内容与场馆**：首页装修、台球馆列表、帮助中心。首页轮播改完后，用户端刷新就能看到。
- **消息**：消息中心、注销信息。微信、支付宝、短信参数在系统配置里填写。
- **系统**：数据中心、管理员、角色、菜单。数字来自自己的数据库。

### **7.2 服务端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 语言 | **Java** | **1.8** | 整个服务端。按 `pom.xml` 使用 JDK 8 |
| 框架 | **Spring Boot** | **2.1.8** | 提供接口，端口 `8176`，路径 `/sqx_fast` |
| 构建 | **Maven** | 3.6 及以上 | 下载依赖、编译、启动 |
| 数据库 | **MySQL** | 5.7 或 8.0 | 业务数据。库名 `taiqiubisai`，脚本是 `db/tqbs.sql` |
| 数据库访问 | **MyBatis-Plus** | 3.2.0 | 读写表 |
| 连接池 | **Druid** | 1.1.13 | 管理数据库连接 |
| 缓存 | **Redis** | 可选 | 配置里默认关闭。改成开启后才连接本机 Redis |
| 管理端登录 | **Apache Shiro** | 1.4.0 | 后台账号、角色、菜单权限，登录页带图片验证码 |
| 用户端登录 | **JWT** | 请求头 `token` | 用户登录后的凭证，配置在 `application.yml` |
| 接口文档 | **Swagger** | 2.7.0 | 浏览器打开 `swagger-ui.html` 查看接口 |
| 对象存储 | **阿里云 OSS**、**七牛** | OSS SDK 3.4.0 | 可选。密钥在系统配置或云存储配置里填写 |

### **7.3 管理端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 运行环境 | **Node.js** | 8.11.1 及以上 | 安装依赖、启动开发网站 |
| 页面框架 | **Vue** | 2.5.16 | 后台每一个页面 |
| 构建 | **Webpack** | 3.6.0 | 开发时热更新，默认端口 `8001` |
| 界面组件 | **Element UI** | 2.8.2 | 表格、表单、弹窗、菜单 |
| 页面跳转 | **Vue Router** | 3.0.1 | 登录页和各业务页的地址 |
| 状态 | **Vuex** | 3.0.1 | 记住登录状态 |
| 请求 | **Axios** | 0.17.1 | 把操作发给服务端 |

### **7.4 用户端**

| 类别 | 技术 | 版本 | 用来做什么 |
|---|---|---|---|
| 框架 | **uni-app**（Vue 3） | Vue 3 | 同一套页面可运行到浏览器、微信小程序 |
| 开发工具 | **HBuilderX** | 正式版 | 打开 `user` 目录，运行到 Chrome 或微信开发者工具 |
| 界面组件 | **uView Plus** | 3.3.55 | 按钮、输入框、导航栏、弹窗。不负责付款 |
| 应用名 | 台球比赛 | 见 `manifest.json` | 底部栏目：首页、我的报名、我的 |
| 微信小程序 | 微信开发者工具 | 可选 | 要自己的小程序 AppId 才能真机预览 |

## **8. 开源协议**

<div align="center">

本仓库使用 **Apache License 2.0**

全文见 [LICENSE](LICENSE)

</div>

## **9. 社区与支持**

运行、二次开发或商务合作，可以联系 **省钱兄科技**。

使用过程中如果接口起不来、页面打不开，先按本文 **4. 快速开始** 和 `docs` 里的运行教程排查。短信、微信、支付宝等密钥需要自行申请，并在管理端系统配置中填写。仍解决不了时，可通过官方渠道说明你的环境和报错。

当前项目正在测试中，如遇到 BUG，可自行修复或者留言反馈，我们将第一时间进行版本迭代。  
欢迎一起交流学习。开源是把源码开放出来，具体落地、定制和长期维护仍由服务来承接。

<div align="center">

<img src="docs/images/community-qr.jpg" alt="省钱兄科技二维码" width="220" />

**省钱兄科技**

</div>
