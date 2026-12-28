# 员工考勤管理系统（SSM）

[99源码网 · 员工考勤管理系统](https://ym.maptoface.com/archives/56874)

员工通过首页签到、签退，在个人信息菜单中查询考勤、加班和请假记录。管理人员按岗位权限处理请假审批、人员调动和公告。系统按工号、日期和班次区分打卡记录，判断迟到时使用服务器时间。

## 原系统运行界面

![原系统打卡首页](home.jpg)

**员工打卡**　首页显示时钟和上下班按钮。登录时 EmployeeController 按岗位级别加载人事部主任、人事部员工、部门主任或其他员工的菜单。

![原系统请假申请表](leave.jpg)

**请假申请**　员工填写起止日期、天数、类型和原因后提交申请。审批人员可从未批准列表查看申请，员工可在请假记录中查看处理结果。两张截图来自原项目历史运行资料，公开版使用虚构账号。

## 架构与目录

项目使用 Spring MVC 4.3.8.RELEASE、MyBatis 3.4.4、MyBatis-Plus 2.0.8 和 MySQL Connector/J 5.1.38。Maven 负责依赖管理和 WAR 打包。

| 路径 | 职责 |
| --- | --- |
| web | Web 页面与静态资源 |
| src/edu/hjs/controller/AttendanceController.java | 接收上下班打卡请求 |
| src/edu/hjs/service/impl/AttendanceServiceImpl.java | 识别班次并判断是否新增记录 |
| src/mapper/AttendanceMapper.xml | 按员工和班次查询、写入考勤记录 |
| src/edu/hjs/util/MConstant.java | 班次时间常量 |
| src/jdbc.properties | 本地数据库连接配置 |
| schema.sql、demo.sql | 建表脚本与测试账号 |
| demo/ShiftCheck.java | 不连接数据库的签到逻辑测试 |

上班打卡经过 attendance/addStart.do。AttendanceServiceImpl 先判断班次，再由 AttendanceMapper.xml 按工号、日期和班次查找记录。查不到已有记录才进入新增逻辑。下班使用 addEnd.do，运行演示时请先签到。

## 签到时间边界测试

以下九个用例分别模拟当前班次尚未签到的情况。每次只传入一个固定时间，检查服务是否调用新增操作及写入的考勤状态。

| 班次 | 测试时间 | 预期结果 |
| --- | --- | --- |
| 上午 | 08:00:00、11:59:59 | 均不新增记录 |
| 上午 | 08:00:01、08:59:59 | 正常 |
| 上午 | 09:00:00 | 迟到 |
| 下午 | 14:59:59、15:00:00 | 前者正常，后者迟到 |
| 加班 | 19:59:59、20:00:00 | 前者正常，后者迟到 |

上午签到窗口使用严格大于和严格小于判断，两个端点均被排除。09:00:00 仍在窗口内，但已达到迟到阈值。

## 在本机复现

使用 Maven 3、JDK 8 或兼容环境。在仓库根目录打开 PowerShell，执行以下命令。

~~~powershell
mvn package dependency:build-classpath "-Dmdep.outputFile=target/deps.txt"
java -cp "target/classes;target/test-classes;$(Get-Content target/deps.txt -Raw)" edu.hjs.service.impl.ShiftCheck
~~~

测试入口位于 demo/ShiftCheck.java。为便于传入固定时间，把原 addStart 的判断提取到同包方法 addStartAt，正常请求仍使用服务器时钟。代理 Mapper 捕获 insert，结果不符会抛出 AssertionError。九次调用相互独立，不能当作同一个员工一天内的连续操作。

## 启动网站

1. 建议在隔离环境使用 MySQL 5.7 和 Tomcat 9。新建空库，在 MySQL 客户端按顺序执行以下命令，路径按本机位置替换。

~~~sql
CREATE DATABASE ygkq_demo CHARACTER SET utf8;
USE ygkq_demo;
SOURCE D:/demo/attendance-shifts-ssm/schema.sql;
SOURCE D:/demo/attendance-shifts-ssm/demo.sql;
SHOW TABLES;
~~~

2. 核对十张表。为该库配置独立本地账号，在 src/jdbc.properties 填入连接参数。不要提交真实凭证。
3. 重新执行 mvn clean package，把 target/hr.war 放进 Tomcat 的 webapps。启动后访问 http://localhost:8080/hr/employee/login.do 。
4. 虚构账号 7001 对应人事部主任，7002 对应部门员工，演示密码分别为 demoOnly71 和 demoOnly82。若登录后取不到岗位，请检查 demo.sql 是否完整导入，以及 employee.position_number 是否匹配 position 表。
5. 如果签到后没有新增数据，先核对服务器时间，再按工号、日期、班次检查 attendance。页面时间与服务端时钟可能不同。

## 验证范围与许可

已完成 Maven 打包和九组 Java 断言，未连接实际 MySQL、部署 Tomcat 或验证签退。旧项目使用明文密码比较，保留旧版依赖及监控页面，仅供本地学习，勿接入真实员工数据或开放公网。

自有代码按 [MIT](LICENSE) 授权。保留原作者注释，Bootstrap、jQuery、Font Awesome、Layer 等第三方组件与素材沿用各自许可。
