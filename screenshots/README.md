# Screenshots checklist (Experiment 7)

Add at least **4 screenshots** here for submission.

Recommended filenames:

1. `01-login-request.png` — Login request with valid credentials (`POST /api/auth/login`)
2. `02-login-success.png` — Login success response containing JWT
3. `03-user-endpoint-success.png` — USER token accessing `GET /api/user/profile` (200 OK)
4. `04-user-denied-admin.png` — USER token denied on `GET /api/admin/dashboard` (403 Forbidden)

Nice-to-have extras:

- `05-no-token-401.png` — Request without token returns 401 Unauthorized
- `06-invalid-login.png` — Invalid login attempt returns 401
- `07-admin-endpoint-success.png` — ADMIN token accessing `GET /api/admin/dashboard` (200 OK)

Tip: If you use the provided Postman collection, the login request auto-saves the token for the other requests.
