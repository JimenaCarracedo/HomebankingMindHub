# 🏦 Homebanking Full Stack — Java, Spring Boot & PostgreSQL

Aplicación web de banca electrónica desarrollada de extremo a extremo (*Full Stack*), refactorizada con seguridad basada en roles reales (**RBAC**), encriptación **BCrypt**, persistencia en **PostgreSQL (Neon)** y despliegue continuo mediante **Docker** en **Render**.

🌐 **[Ver Demo en Vivo (Render)](http://homebanking-tvr5.onrender.com)**  
*(Nota: Al estar alojado en el plan gratuito de Render, la primera carga puede demorar unos 30–50 segundos mientras el servidor se reactiva).*

---

### 🔑 Credenciales de Prueba (Demo)
* **Usuario Cliente Precargado:** `demo@homebanking.com` | **Contraseña:** `Demo1234`
* También podés **registrar un usuario nuevo** desde la pantalla de inicio (*Sign Up*); el sistema encriptará tu contraseña con BCrypt y creará automáticamente tu caja de ahorro inicial con número `VIN` único.

### 🔄 Guía Rápida de Uso (Flujo de Negocio)
Si creás un usuario nuevo desde cero (que inicia con saldo `$0`), seguí este orden para probar todas las operaciones:
1. **Solicitar Tarjeta de Débito:** Requisito previo para habilitar la solicitud de tarjeta de crédito.
2. **Solicitar Tarjeta de Crédito:** Requisito previo para acceder a la línea de préstamos.
3. **Solicitar un Préstamo (*Loan*):** Acredita saldo inmediato en tu cuenta para poder realizar **transferencias** y pagos a terceros.

---

### ✨ Funcionalidades Principales

* **Autenticación y Seguridad Real (`Spring Security` + RBAC):**
  * Control de acceso basado en roles persistidos en base de datos (`CLIENT` / `ADMIN`).
  * Encriptación unidireccional con **BCrypt** en todos los flujos de alta de usuarios.
  * Protección estricta de vistas y endpoints administrativos (`/manager.html`, `/api/admin/**`, `/rest/**`) con bloqueo `403 Forbidden` ante accesos no autorizados.
  * Redirección dinámica post-login según el rol del usuario autenticado.
* **Panel de Administración (*Admin Dashboard*):**
  * Gestión y alta segura de nuevos clientes con cifrado automático de contraseñas.
  * Auditoría integral en tiempo real de clientes, roles, tarjetas asignadas, préstamos activos (montos y cuotas), cuentas y movimientos.
* **Gestión de Cuentas y Transferencias:**
  * Visualización de saldos en tiempo real, apertura de nuevas cuentas corrientes/caja de ahorro y detalle histórico de transacciones (`DEBIT` / `CREDIT`).
  * Transferencias atómicas a terceros mediante `@Transactional` con validación de fondos y cuenta destino.
* **Tarjetas Débito y Crédito Interactivas:**
  * Visualización dinámica con animación 3D giratoria (frente y dorso), validación de límites por tipo y color (`SILVER`, `GOLD`, `TITANIUM`) y control de vencimientos.
* **Solicitud de Préstamos:**
  * Simulación y otorgamiento de préstamos (`Hipotecario`, `Personal`, `Automotriz`) con cálculo automático de cuotas e intereses y acreditación inmediata.

---

### 🛠️ Stack Tecnológico

* **Backend:** Java, Spring Boot, Spring Data JPA, Spring Security (BCrypt & RBAC)
* **Base de Datos:** PostgreSQL (Neon Serverless) / H2 (entorno de pruebas)
* **Frontend:** HTML5, CSS3, JavaScript (ES6+), Vue.js 3, Axios, Bootstrap 5 (Diseño 100% Responsive)
* **Infraestructura & DevOps:** Docker, Gradle, Git / GitHub, Render
### 👩‍💻 Autora
**Jimena Carracedo** — [LinkedIn](https://www.linkedin.com/in/jimena-carracedo-28372189) | [GitHub](https://github.com/JimenaCarracedo/HomeBankingMindHub/tree/Extra)
