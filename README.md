<<<<<<< HEAD
# Aprava Global Tech

Full-stack corporate website starter with static HTML/CSS/JavaScript frontend and Java Spring Boot REST API.

## Architecture
- `frontend/`: public pages and admin interface
- `backend/`: Spring Boot 3 / Java 21 API, JWT admin authentication, MySQL persistence
- `database/`: SQL schema and sample catalogue/service data

## Requirements
- Java 21
- Maven 3.9+
- MySQL 8+
- Python 3 (or another static server) for frontend local development

## 1. Database setup (macOS)
Install MySQL 8 with Homebrew if needed:
```bash
brew install mysql
brew services start mysql
mysql -u root -p
```
In MySQL:
```sql
CREATE DATABASE aprava_global_tech CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'aprava_user'@'localhost' IDENTIFIED BY 'choose-a-strong-local-password';
GRANT ALL PRIVILEGES ON aprava_global_tech.* TO 'aprava_user'@'localhost';
FLUSH PRIVILEGES;
EXIT;
```
Then:
```bash
mysql -u aprava_user -p aprava_global_tech < database/schema.sql
mysql -u aprava_user -p aprava_global_tech < database/sample-data.sql
```

## 2. Configure environment
From the project root:
```bash
cp .env.example .env
openssl rand -base64 48
```
Edit `.env` and set DB_URL, DB_USERNAME, DB_PASSWORD, JWT_SECRET, ADMIN_EMAIL and a strong ADMIN_PASSWORD.
Never commit `.env`.

Load variables into the current terminal before starting the backend:
```bash
set -a
source .env
set +a
```

## 3. Run backend
```bash
cd backend
mvn spring-boot:run
```
Health check:
```bash
curl http://localhost:5001/actuator/health
```

## 4. Run frontend
In a second terminal:
```bash
cd ~/Downloads/aprava-global-tech/frontend
python3 -m http.server 5500
```
Open:
- Public site: http://localhost:5500
- Admin login: http://localhost:5500/admin/login.html

Set `frontend/js/config.js` API_BASE_URL to your deployed API URL for production. Do not put secrets there.

## 5. Test APIs
Contact:
```bash
curl -i -X POST http://localhost:5001/api/contact \
-H 'Content-Type: application/json' \
-d '{"name":"Test User","email":"test@example.com","service":"Export Services","message":"Rice sourcing enquiry"}'
```
Quote:
```bash
curl -i -X POST http://localhost:5001/api/quotes \
-H 'Content-Type: application/json' \
-d '{"name":"Test User","email":"test@example.com","product":"Indian rice","requirements":"Please share specifications"}'
```
Login:
```bash
curl -i -X POST http://localhost:5001/api/auth/login \
-H 'Content-Type: application/json' \
-d '{"email":"YOUR_ADMIN_EMAIL","password":"YOUR_ADMIN_PASSWORD"}'
```
Use the returned token for admin APIs:
```bash
curl http://localhost:5001/api/admin/dashboard -H 'Authorization: Bearer YOUR_TOKEN'
```

## 6. Admin
The first backend startup creates the admin account if it does not exist, using `ADMIN_NAME`, `ADMIN_EMAIL` and `ADMIN_PASSWORD`. The password is stored using BCrypt. Change the bootstrap password after first use by updating the account through a controlled admin workflow; do not leave deployment credentials in shared files.

## 7. Deployment overview
- Frontend: deploy the `frontend/` directory to Cloudflare Pages.
- Backend: deploy `backend/` using its Dockerfile to Render.
- Database: use a managed MySQL provider and configure `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` in Render.
- Set `JWT_SECRET`, `ADMIN_EMAIL`, `ADMIN_PASSWORD`, `CORS_ALLOWED_ORIGINS` in backend hosting environment.
- Update `frontend/js/config.js` to the production API URL, update canonical URLs and sitemap from `example.com` to your real domain, then redeploy.
- Add your domain to Cloudflare, configure DNS as instructed by Cloudflare, and enforce HTTPS.

## Important production checklist
This starter requires production hardening before accepting sensitive or high-volume traffic:
- Replace example.com canonical and sitemap URLs with your verified domain.
- Add CAPTCHA/anti-bot controls and rate limiting for public forms.
- Configure email notifications, backups, monitoring and alerting.
- Add admin CRUD forms for products/services and account password rotation.
- Review legal terms/privacy text with a qualified professional.
- Use HTTPS-only origins and a managed database with TLS.
- Add pagination and audit logging to admin data views.
- Run dependency/security scans and integration tests in your deployment environment.

## Known scope
The website pages, public contact/quote submissions, MySQL persistence, JWT login, protected admin enquiry/quote APIs, product/service APIs and admin dashboard summaries are implemented. Admin UI currently provides enquiry/quote status management and product deletion; full product/service create/edit UI is a follow-up enhancement. Do not describe this starter as fully security-audited or production-certified.

web link:
  https://aprava-global-tech.pages.dev/index.html
=======
# aprava-global-tech
>>>>>>> a8564b1e8125afc29ecf9878aab224b42690edc8
