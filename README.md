# SSM 员工考勤管理系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/56874) ｜ 本仓库源码免费开放。官网其他服务另列。

08:59:59 签到算正常，09:00:00 却被记为迟到。这个工程保留了原有时间判断，附带九个可重复的模拟测试。用例只调用签到服务，不用调整电脑时间或连接数据库。

## 从首页到考勤表

![原版后台首页与上下班按钮](docs/home.jpg)

原版演示首页中间显示时钟和两个打卡按钮。登录时 EmployeeController 按岗位级别选择不同的菜单，分别对应人事部主任、人事部员工、部门主任及其他员工。还可以沿菜单阅读请假、加班、调动和公告模块。

上班打卡经过 attendance/addStart.do。AttendanceServiceImpl 先判断班次，再由 AttendanceMapper.xml 按工号、日期和班次查找记录。查不到已有记录才进入新增逻辑。下班使用 addEnd.do，运行演示时请先签到。

## 九个独立的时间点

每次查询都模拟该班次还没有签到。下列图卡根据测试结果制作。

![上班时间前后](docs/1.png)

上午窗口要求严格晚于 08:00:00、严格早于 11:59:59。测试中两个端点都没有触发插入。窗口内只有早于 09:00:00 才归为正常。

![窗口起点](docs/2.png)

下午与加班使用相同的比较方式。具体常量见 src/edu/hjs/util/MConstant.java。

![下午班](docs/3.png)
![加班](docs/4.png)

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

已完成 Maven 打包和九组 Java 断言，未连接实际 MySQL、部署 Tomcat 或验证签退。旧项目使用明文密码比较，保留旧版依赖及监控页面，仅供本地学习，勿接入真实员工数据或开放公网。

自有代码按 [MIT](LICENSE) 授权。保留原作者注释，Bootstrap、jQuery、Font Awesome、Layer 等第三方组件与素材沿用各自许可。
