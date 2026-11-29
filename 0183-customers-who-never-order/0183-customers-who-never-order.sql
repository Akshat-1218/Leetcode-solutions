# Write your MySQL query statement below
select c.name as Customers
from Customers c
where not exists(
    select id 
    from Orders o
    where c.id = o.customerId
);