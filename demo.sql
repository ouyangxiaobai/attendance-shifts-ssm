INSERT INTO department(department_number,name) VALUES (71,'模拟人事部');
INSERT INTO position(position_number,name,level) VALUES (81,'演示主任','人事部主任'),(82,'演示岗位','部门员工');
INSERT INTO employee(employee_number,name,department_number,position_number,password)
VALUES (7001,'示例甲',71,81,'demoOnly71'),(7002,'示例乙',71,82,'demoOnly82');
