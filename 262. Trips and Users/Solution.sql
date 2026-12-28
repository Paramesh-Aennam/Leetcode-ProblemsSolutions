# Write your MySQL query statement below
select Day, Round(countOfCancelled/totalNoofReq, 2) as 'Cancellation Rate'
from ( 
    select request_at as Day,
    count( CASE when status != 'completed' Then 1 end ) as countOfCancelled,
    count(*) as totalNoofReq
    from Trips as t
    inner join users as u1 on t.client_id = u1.users_id
    inner join users as u2 on t.driver_id = u2.users_id
    where (request_at between "2013-10-01" and "2013-10-03") and (u1.banned = 'No' and u2.banned = 'No')
    group by t.request_at
) as cancellationRateTable;