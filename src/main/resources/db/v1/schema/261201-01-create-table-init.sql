create table users
(
    `id`            bigint primary key auto_increment,
    `email`         varchar(100)                                      not null,
    `password`      varchar(255)                                      not null,
    `nickname`      varchar(20) char set utf8mb4 collate utf8mb4_bin  not null,
    `provider`      varchar(10)                                       not null default 'none',
    `role`          varchar(10)                                       not null default 'normal',
    `profile`       varchar(255)                                      not null,
    `refresh_token` varchar(500) char set utf8mb4 collate utf8mb4_bin null,
    `is_withdraw`   boolean                                           not null default false,
    `withdrawn_at`  datetime,
    `created_at`    datetime                                          not null default current_timestamp,
    `updated_at`    datetime                                          not null default current_timestamp,
    `deleted_at`    datetime,

    constraint `uk_users_email` unique (`email`),
    constraint `uk_users_nickname` unique (`nickname`)
);