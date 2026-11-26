drop table log;
drop table followers;
drop table achievements;
drop table records;
drop table user_accounts;

create table user_accounts
(
    id bigint primary key,
    username varchar(255) not null,
    password_hash varchar(255) not null,
    password_salt varchar(255) not null,
    sex varchar(255),
    birthday date,
    users_tokens bigint
);
create table records
(
    id bigint primary key,
    user_accounts_id bigint,
    achievement_id bigint,
    record_date date
);
create table achievements
(
    id bigint primary key,
    achievement varchar(255) not null
);
create table followers
(
    id bigint primary key,
    follower_id bigint,
    following_id bigint
);
create table log
(
    id bigint primary key,
    date_time timestamp,
    level varchar(5),
    message text
);
