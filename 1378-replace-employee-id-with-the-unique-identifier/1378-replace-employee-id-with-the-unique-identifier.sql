# Write your MySQL query statement below

select unique_id, name from Employees A Left join EmployeeUNI B on A.id=B.id;
