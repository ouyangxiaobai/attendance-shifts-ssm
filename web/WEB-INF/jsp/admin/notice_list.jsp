<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="edu.hjs.entity.*" %>
<%@ page import="edu.hjs.util.MTimeUtil"%>
<%@ page import="com.baomidou.mybatisplus.plugins.Page" %>
<% String path = request.getContextPath(); %>
<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<title>考勤管理 - 公告列表</title>
	<meta name="keywords" content="">
	<meta name="description" content="">

	<link rel="shortcut icon" href="favicon.ico">
	<link href="<%=path %>/css/bootstrap.min.css?v=3.3.6" rel="stylesheet">
	<link href="<%=path %>/css/font-awesome.css?v=4.4.0" rel="stylesheet">

	<!-- Data Tables -->
	<link href="<%=path %>/css/plugins/dataTables/dataTables.bootstrap.css"
		rel="stylesheet">
	<link href="<%=path %>/css/animate.css" rel="stylesheet">
	<link href="<%=path %>/css/style.css?v=4.1.0" rel="stylesheet">

</head>
<body class="gray-bg">
	<div class="wrapper wrapper-content animated fadeInRight">
		<div class="row">
			<div class="col-sm-12">
				<div class="ibox float-e-margins">
					<div class="ibox-title">
						<h5>公告列表</h5>
					</div>
					<div class="ibox-content">
						<div style="margin-bottom: 8px">
							<a href="<%=path %>/notice/toAdd.do" class="btn btn-success">添加公告</a>
						</div>
						<table class="table table-striped table-bordered table-hover dataTables-example">
							<thead>
								<tr>
									<th>序号</th>
									<th>公告ID</th>
									<th>标题</th>
									<th>内容</th>
									<th>发布者</th>
									<th>时间</th>
									<th>操作</th>
								</tr>
							</thead>
							<tbody>
							<%
								Page<Notice> pe=(Page<Notice>)request.getAttribute("page");
	                            if(null != pe && null != pe.getRecords() && pe.getRecords().size()>0){
	                            	List<Notice> list = pe.getRecords();
	                            	int index=1;
	                            	for(Notice notice : list){
                            %>
								<tr class="gradeA">
									<td><%=index++ %></td>
									<td><%=notice.getId() %></td>
									<td><%=notice.getTitle() %></td>
									<td><%=notice.getContent().length()>20?notice.getContent().substring(0, 20)+"...":notice.getContent() %></td>
									<td><%=notice.getManager() %></td>
									<td><%=MTimeUtil.format(notice.getTime()) %></td>
									<td><a href="<%=path %>/notice/<%=notice.getId() %>/detial.do" class="btn btn-info">查看</a>&nbsp;&nbsp;
										<a href="<%=path %>/notice/<%=notice.getId() %>/toUpdate.do" class="btn btn-primary">修改</a>&nbsp;&nbsp;
										<a onclick="del(<%=notice.getId() %>)" class="btn btn-danger delete">删除</a></td>
								</tr>
							<%
                            	}
	                          }
                            %>
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</div>
	</div>
	<!-- 全局js -->
	<script src="<%=path %>/js/jquery.min.js?v=2.1.4"></script>
	<script src="<%=path %>/js/bootstrap.min.js?v=3.3.6"></script>
	<script src="<%=path %>/js/plugins/jeditable/jquery.jeditable.js"></script>

	<!-- Data Tables -->
	<script src="<%=path %>/js/plugins/dataTables/jquery.dataTables.js"></script>
	<script src="<%=path %>/js/plugins/dataTables/dataTables.bootstrap.js"></script>

	<!-- 自定义js -->
	<script src="<%=path %>/js/content.js?v=1.0.0"></script>
	<script>
		function del(id){
			parent.layer.confirm('确认删除？', {
			    btn: ['确认','取消'], //按钮
			    shade: false //不显示遮罩
			}, function(){
			    parent.layer.msg('删除成功！', {icon: 1});
			    location.href="<%=path %>/notice/"+ id +"/delete.do";
			});
		}
        $(document).ready(function () {
            $('.dataTables-example').dataTable();
            
            var oTable = $('#editable').dataTable();
            
            oTable.$('td').editable('../example_ajax.php', {
                "callback": function (sValue, y) {
                    var aPos = oTable.fnGetPosition(this);
                    oTable.fnUpdate(sValue, aPos[0], aPos[1]);
                },
                "submitdata": function (value, settings) {
                    return {
                        "row_id": this.parentNode.getAttribute('id'),
                        "column": oTable.fnGetPosition(this)[2]
                    };
                },
                "width": "90%",
                "height": "100%"
            });
        });
    </script>
</body>
</html>
