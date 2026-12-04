# Online Banking System — Review 2

Java Web academic project for B.Tech 2nd year.

## Stack
Java 17 • Jakarta Servlet 6 • JSP/JSTL • JDBC • MySQL • Maven • Tomcat 10.1+

## Architecture
Browser → Servlet → Service → DAO → JDBC → MySQL

## Features
- Customer registration/login
- Session authentication
- Account dashboard and balance
- Fund transfer with validation
- Transaction history
- Admin user/transaction monitoring
- JDBC prepared statements
- SQL transaction commit/rollback
- Synchronized transfer critical section
- Responsive UI

## Setup
1. Install JDK 17, Maven, MySQL 8+, Tomcat 10.1+.
2. Run `sql/schema.sql` in MySQL.
3. Change DB username/password in `ConnectionFactory.java`.
4. Run `mvn clean package`.
5. Deploy `target/online-banking-system.war` to Tomcat `webapps`.
6. Open `http://localhost:8080/online-banking-system/`.

## Demo accounts
Customer: `student / student123` (account `1000000001`, balance ₹25,000)
Admin: `admin / admin123`

## Review 2 mapping
Project structure → Maven packages
Database design → users/accounts/transactions/settings
Connectivity → JDBC + DAO
UI/UX → JSP + responsive CSS
Servlet implementation → Login/Register/Dashboard/Transfer/History/Admin servlets
Code quality → layered architecture + exceptions + prepared statements
Innovation → synchronization + future fraud analytics

## Academic note
This is a demonstration project, not production banking software. Production systems require stronger password hashing, HTTPS, CSRF protection, secret management, connection pooling, audit logging and stronger authorization controls.
