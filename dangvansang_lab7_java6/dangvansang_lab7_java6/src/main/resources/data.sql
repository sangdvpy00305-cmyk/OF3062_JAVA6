insert into categories(id, name) values (1, 'Điện thoại');
insert into categories(id, name) values (2, 'Laptop');

insert into products(id, name, price, date, category_id) values (101, 'iPhone 15', 25000000, '2026-01-10', 1);
insert into products(id, name, price, date, category_id) values (102, 'Dell XPS', 32000000, '2026-02-20', 2);

insert into app_users(username, password, fullname, enabled, role) values ('admin', '123', 'Quản trị hệ thống', true, 'ADMIN');
insert into app_users(username, password, fullname, enabled, role) values ('user01', '123', 'Nguyễn Văn A', true, 'USER');
