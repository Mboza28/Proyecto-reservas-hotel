# 🏨 Turrotel — Sistema de Gestión y Reservas Hoteleras

Aplicación web integral para la gestión hotelera y reserva de habitaciones en tiempo real, desarrollada con arquitectura orientada a objetos y persistencia relacional.

---

## 📋 Descripción

**Turrotel** resuelve la gestión completa del ciclo de vida de una reserva hotelera, controlando el inventario de habitaciones, la disponibilidad por rangos de fechas y el cálculo dinámico de tarifas según temporada, régimen y políticas de cancelación.

---

## 🛠️ Stack Tecnológico

* **Backend:** Java, Spring Boot
* **Persistencia y ORM:** Spring Data JPA / Hibernate
* **Base de Datos:** MySQL
* **Motor de Plantillas / Vista:** Thymeleaf / HTML5, CSS3
* **Gestión de Dependencias:** Maven
* **Control de Versiones:** Git & GitHub

---

## ✨ Funcionalidades Principales

* **Motor de Disponibilidad:** Verificación en tiempo real de habitaciones libres evitando solapamientos de fechas.
* **Cálculo Dinámico de Tarifas:** Aplicación automática de precios según tipo de habitación, temporada y régimen seleccionado.
* **Gestión de Reservas:** Creación, consulta, modificación y aplicación de reglas de cancelación con cálculo de penalizaciones o reembolsos.
* **Panel de Administración:** Gestión CRUD de habitaciones, clientes, estados de ocupación y tarifas.

---

## 🗄️ Modelo de Datos

El sistema se apoya en un modelo relacional normalizado compuesto por las siguientes entidades principales:
* `Usuario / Cliente`: Datos de identificación e historial de reservas.
* `Habitacion`: Categoría, capacidad, precio base y estado operativo.
* `Reserva`: Fechas de entrada/salida, estado de la reserva, importe total y relación con cliente y habitación.
* `Tarifa / Temporada`: Reglas de negocio para el ajuste de precios.

---

## 🚀 Instalación y Ejecución Local

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/tu-usuario/turrotel.git
   cd turrotel
   ```

2. **Configurar la base de datos:**
   Crea una base de datos en MySQL llamada `turrotel_db` y actualiza las credenciales en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/turrotel_db
   spring.datasource.username=tu_usuario
   spring.datasource.password=tu_contraseña
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Ejecutar la aplicación:**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Acceder en el navegador:**
   `http://localhost:8080`

---

## 👨‍💻 Autor

**Miguel Bolonio** — Desarrollador Backend & Full-Stack en formación (2.º DAW)
