Security2 — Spring Security Demo (HTTP Basic Auth + Role-Based Access)

A learning project demonstrating Spring Security fundamentals: user registration, password hashing, HTTP Basic authentication, and role-based endpoint authorization, backed by an in-memory H2 database.

Tech Stack
Java / Spring Boot
Spring Security — authentication & authorization
Spring Data JPA / Hibernate — ORM
H2 Database — in-memory, resets on every restart
BCrypt — password hashing
Jakarta Bean Validation — request DTO validation
Project Structure
com.cfs.Security2
├── config/
│   └── SecurityConfig.java          # Security filter chain, auth provider, password encoder
├── controller/
│   ├── AuthController.java          # /api/auth/** — registration (public)
│   ├── PublicController.java        # /api/public/** — no auth required
│   ├── UserController.java          # /api/user/** — any authenticated user
│   └── AdminController.java         # /api/admin/** — ADMIN role only
├── dto/
│   └── RegisterRequest.java         # Registration request payload + validation
├── entity/
│   ├── User.java                    # User entity (many-to-many with Role)
│   └── Role.java                    # Role entity (e.g. USER, ADMIN)
├── repository/
│   ├── UserRepository.java
│   └── RoleRepository.java
└── service/
    ├── UserService.java             # Registration logic, password hashing, role assignment
    └── CustomUserDetailService.java # Loads User → Spring Security UserDetails
How Authentication Works

This project uses HTTP Basic Auth (not JWT). On every request to a protected endpoint, the client sends:

Authorization: Basic base64(username:password)

Flow:

SecurityConfig's filter chain intercepts the request.
DaoAuthenticationProvider calls CustomUserDetailService.loadUserByUsername().
The service fetches the User from the DB and maps their Roles to Spring's GrantedAuthority objects (ROLE_xxx).
The submitted password is compared against the stored BCrypt hash via PasswordEncoder.matches().
If valid, the request proceeds to the controller; otherwise 401 Unauthorized.
Endpoints
Method	Endpoint	Access	Description
POST	/api/auth/register	Public	Register a new user (role: USER)
POST	/api/auth/register-admin	Public	Intended to register an admin user*
GET	/api/public/hello	Public	Sample public endpoint
GET	/api/public/info	Public	Sample public endpoint
GET	/api/user/profile	Authenticated (any role)	Sample user endpoint
GET	/api/user/course	Authenticated (any role)	Sample user endpoint
GET	/api/admin/dashboard	ROLE_ADMIN	Sample admin endpoint
GET	/api/admin/users	ROLE_ADMIN	Sample admin endpoint (method-level @PreAuthorize)
—	/h2-console/**	Public	H2 in-memory DB console

* Known issue: register-admin currently calls the same service method as register, so it only ever assigns ROLE_USER. The dedicated registerAdmin() method in UserService (which assigns both USER and ADMIN roles) exists but isn't wired to this endpoint yet.

Sample Register Request
POST /api/auth/register
Content-Type: application/json

{
  "username": "raj123",
  "email": "raj@example.com",
  "password": "secret123",
  "fullName": "Raj Kumar"
}
Testing Protected Endpoints (Postman)
Register a user via /api/auth/register.
For any /api/user/** or /api/admin/** request, go to the Authorization tab → select Basic Auth → enter the registered username/plain-text password.
Send the request.

Note: the H2 database is in-memory (create-drop), so all registered users are wiped on every app restart — re-register before testing after a restart.
