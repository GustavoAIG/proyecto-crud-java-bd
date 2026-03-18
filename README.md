# 📌 Sistema de Gestión de Usuarios con Java + MySQL

---

## 📖 Descripción

Aplicación desarrollada en Java que implementa un sistema CRUD (Create, Read, Update, Delete) conectado a una base de datos MySQL.

Permite gestionar usuarios mediante consola, aplicando buenas prácticas como el uso de DAO, POO y JDBC.

---

## 🚀 Funcionalidades

- Crear usuarios en base de datos
- Listar usuarios
- Buscar usuario por ID
- Actualizar información
- Eliminar usuarios
- Menú interactivo en consola

---

## 🛠️ Tecnologías usadas

- Java
- JDBC
- MySQL
- POO (Programación Orientada a Objetos)

---

## 🧩 Estructura del proyecto

- `Usuario.java` → Modelo
- `UsuarioDAO.java` → Acceso a datos
- `Conexion.java` → Conexión a BD
- `Main.java` → Interfaz de usuario

---

## ⚙️ Configuración

1. Crear la base de datos usando el archivo `usuarios.sql`
2. Configurar credenciales en `Conexion.java`:
   ```java
   private static final String USER = "root";
   private static final String PASSWORD = "";

---

## ▶️ Ejecución

1. Clonar el repositorio

2. Abrir en IntelliJ

3. Ejecutar Main.java

---

## 🧠 Conceptos aplicados

- CRUD con base de datos

- JDBC

- DAO (Data Access Object)

- Manejo de excepciones

- Separación de responsabilidades
