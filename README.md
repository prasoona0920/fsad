# ConnectApp Backend

This backend is built with Spring Boot and MySQL for the existing React frontend.

## MySQL configuration

- Database name: `connectapp_db`
- Username: `root`
- Password: `root`
- Port: `3306`

## Create database manually if needed

```sql
CREATE DATABASE connectapp_db;
```

Spring Boot is also configured with `createDatabaseIfNotExist=true`, so it can create the database automatically when MySQL is running and the `root/root` login works.

## Default demo logins

- Admin: `admin@connectapp.com` / `admin123`
- Donor: `donor@connectapp.com` / `donor123`
- Recipient: `recipient@connectapp.com` / `recipient123`
- Logistics: `logistics@connectapp.com` / `logistics123`

## Run in Eclipse

1. Import `backend` as a Maven project in Eclipse.
2. Make sure MySQL server is running.
3. Confirm MySQL root password is `root`.
4. Run `ConnectappBackendApplication.java`.
5. Backend starts at `http://localhost:8080`.

## Frontend

Run the React frontend separately. It already points to:

```text
http://localhost:8080
```

So no frontend API change is required.
