create database product_management_db;

create user product_manager_user with password '123456';

grant connect on database product_management_db to product_manager_user;

grant create on database product_management_db to product_manager_user;

grant all privileges on all tables in schema public to product_mamnager_user;

grant all privileges on all sequences in schema public to product_mamnager_user;
