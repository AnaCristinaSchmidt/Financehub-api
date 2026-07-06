create table roles (
    id bigserial primary key,
    name varchar(40) not null unique
);

create table users (
    id bigserial primary key,
    name varchar(120) not null,
    email varchar(160) not null unique,
    password varchar(255) not null,
    active boolean not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create table user_roles (
    user_id bigint not null references users(id),
    role_id bigint not null references roles(id),
    primary key (user_id, role_id)
);

create table accounts (
    id bigserial primary key,
    user_id bigint not null references users(id),
    name varchar(100) not null,
    institution varchar(80),
    type varchar(30) not null,
    initial_balance numeric(15,2) not null,
    active boolean not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create table cards (
    id bigserial primary key,
    user_id bigint not null references users(id),
    account_id bigint not null references accounts(id),
    name varchar(100) not null,
    brand varchar(30) not null,
    limit_amount numeric(15,2) not null,
    closing_day integer not null,
    due_day integer not null,
    active boolean not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create table categories (
    id bigserial primary key,
    user_id bigint not null references users(id),
    name varchar(100) not null,
    type varchar(30) not null,
    color varchar(30),
    active boolean not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create table transactions (
    id bigserial primary key,
    user_id bigint not null references users(id),
    account_id bigint not null references accounts(id),
    destination_account_id bigint references accounts(id),
    category_id bigint references categories(id),
    card_id bigint references cards(id),
    description varchar(140) not null,
    amount numeric(15,2) not null,
    occurred_on date not null,
    type varchar(30) not null,
    status varchar(30) not null,
    notes varchar(500),
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create table installments (
    id bigserial primary key,
    transaction_id bigint not null references transactions(id) on delete cascade,
    number integer not null,
    total integer not null,
    amount numeric(15,2) not null,
    due_date date not null,
    paid boolean not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create table goals (
    id bigserial primary key,
    user_id bigint not null references users(id),
    name varchar(120) not null,
    target_amount numeric(15,2) not null,
    current_amount numeric(15,2) not null,
    deadline date,
    achieved boolean not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create table budgets (
    id bigserial primary key,
    user_id bigint not null references users(id),
    category_id bigint not null references categories(id),
    limit_amount numeric(15,2) not null,
    month varchar(7) not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create table refresh_tokens (
    id bigserial primary key,
    user_id bigint not null references users(id),
    token varchar(120) not null unique,
    expires_at timestamptz not null,
    revoked boolean not null
);

create table audit_logs (
    id bigserial primary key,
    user_id bigint references users(id),
    action varchar(80) not null,
    resource varchar(80) not null,
    details varchar(800),
    created_at timestamptz not null
);

create table notifications (
    id bigserial primary key,
    user_id bigint not null references users(id),
    type varchar(40) not null,
    title varchar(140) not null,
    message varchar(500) not null,
    read_flag boolean not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create index idx_accounts_user on accounts(user_id);
create index idx_cards_user on cards(user_id);
create index idx_categories_user_type on categories(user_id, type);
create index idx_transactions_user_date on transactions(user_id, occurred_on);
create index idx_transactions_user_type on transactions(user_id, type);
create index idx_budgets_user_month on budgets(user_id, month);

insert into roles (name) values ('ROLE_USER'), ('ROLE_ADMIN')
on conflict (name) do nothing;
