create table optimization_request(
  id UUID primary key default gen_random_uuid(),
  max_volume integer not null,
  total_volume integer not null,
  total_revenue integer not null,
  created_at timestamp not null default now()
);

create table optimization_results(
 id uuid primary key default gen_random_uuid(),
 request_id uuid references optimization_request(id),
 volume integer not null,
 revenue integer not null,
 name varchar(30) not null
);