# Write your MySQL query statement below
select A.id 
from Weather A 
Join Weather B
ON DATEDIFF(A.recordDate, B.recordDate) = 1
where A.temperature > B.temperature;
