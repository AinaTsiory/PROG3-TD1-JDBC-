create table product(
    id serial primary key ,
    name varchar(250) not null ,
    price numeric(10,2) not null ,
    creation_date_time timestamp not null
);
create table product_category (
    id serial primary key ,
    name varchar(250) not null ,
    product_id int references product(id) on delete cascade
);