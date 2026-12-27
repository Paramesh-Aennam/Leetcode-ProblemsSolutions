# Write your MySQL query statement below
select d.name as Department, emp.name as Employee, emp.Salary
from ( 
    select departmentId, name, Salary, 
    dense_rank() over (partition by departmentId order by salary desc) as rnk
    from employee
) as emp
inner join department as d on emp.departmentId = d.id
where emp.rnk < 4;