# 🏦 Homebanking Full Stack — Java, Spring Boot & PostgreSQL

Aplicación web de banca electrónica desarrollada de extremo a extremo (*Full Stack*), con arquitectura RESTful, autenticación segura mediante **Spring Security**, persistencia en **PostgreSQL (Neon)** y despliegue continuo en la nube (**Render**).

🌐 **[Ver Demo en Vivo (Render)](https://homebanking-tvr5.onrender.com/)**  
*(Nota: Al estar alojado en el plan gratuito de Render, la primera carga puede demorar unos 30-50 segundos mientras el servidor se reactiva).*

### 🔑 Credenciales de Prueba (Demo)
* **Usuario precargado:** `melba@mindhub.com` | **Contraseña:** `123`
* También podés **registrar un usuario nuevo** desde la pantalla de inicio; el sistema creará automáticamente tu cuenta inicial con número VIN único.

---

### ✨ Funcionalidades Principales

* **Autenticación y Seguridad (`Spring Security`):** Registro de nuevos clientes, inicio/cierre de sesión basado en sesiones HTTP y control de permisos por rol (`CLIENT` / `ADMIN`).
* **Gestión de Cuentas y Movimientos:** Visualización de saldos en tiempo real, apertura de nuevas cuentas corrientes/caja de ahorro y detalle histórico de transacciones (`DEBIT` / `CREDIT`).
* **Transferencias entre Cuentas:** Validación de fondos disponibles, verificación de cuenta destino y actualización atómica de saldos mediante `@Transactional`.
* **Tarjetas Débito y Crédito Interactivas:** Solicitud y visualización dinámica con animación 3D giratoria, validación de límite máximo por tipo/color (`SILVER`, `GOLD`, `TITANIUM`) y vencimientos.
* **Solicitud de Préstamos:** Simulación y otorgamiento de préstamos (`Hipotecario`, `Personal`, `Automotriz`) con cálculo automático de cuotas e intereses y acreditación inmediata.

---

### 🛠️ Stack Tecnológico

* **Backend:** Java, Spring Boot, Spring Data JPA, Spring Security
* **Base de Datos:** PostgreSQL (Neon Serverless) / H2 (entorno de pruebas)
* **Frontend:** HTML5, CSS3, JavaScript (ES6+), Vue.js, Axios, Bootstrap
* **Infraestructura & DevOps:** Docker, Gradle, Git / GitHub, Render

---

### 🚀 Ejecución Local con Docker

```bash
# Clonar el repositorio
git clone https://github.com

# Construir la imagen Docker
docker build -t homebanking-app .

# Ejecutar el contenedor
docker run -p 8080:8080 homebanking-app
```

---
### 🔄 Guía Rápida de Uso (Flujo de Negocio)
Si creás un usuario nuevo desde cero (que inicia con saldo `$0`), seguí este orden para probar todas las operaciones:
1. **Solicitar Tarjeta de Débito:** Requisito previo para habilitar la solicitud de tarjeta de crédito.
2. **Solicitar Tarjeta de Crédito:** Requisito previo para acceder a la línea de préstamos.
3. **Solicitar un Préstamo (*Loan*):** Acredita saldo inmediato en tu cuenta para poder realizar **transferencias** y pagos entre cuentas.


### 👩‍💻 Autora
**Jimena Carracedo** — [LinkedIn](https://www.linkedin.com/in/jimena-carracedo-28372189) | [GitHub](https://github.com/JimenaCarracedo/HomeBankingMindHub/tree/Extra)
