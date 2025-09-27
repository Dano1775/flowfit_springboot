# FlowFit - Sistema de Gestión de Gimnasio

## 🏋️‍♂️ Descripción

FlowFit es un sistema completo de gestión para gimnasios desarrollado en **Java Spring Boot** con **Thymeleaf** y **Bootstrap**. Permite administrar clientes, entrenadores, ejercicios y rutinas de entrenamiento con una interfaz web moderna y responsive.

## ✨ Características

- 📊 **Dashboard interactivo** con estadísticas en tiempo real
- 👥 **Gestión de clientes** (CRUD completo)
- 💪 **Gestión de entrenadores** (CRUD completo)
- 🏃‍♂️ **Catálogo de ejercicios**
- 📅 **Sistema de rutinas personalizadas**
- 📱 **Interfaz responsive** (móvil y escritorio)
- 🎨 **Diseño moderno** con Bootstrap 5
- 📈 **Gráficos y estadísticas** con Chart.js

## 🛠️ Tecnologías Utilizadas

- **Backend:** Java 21, Spring Boot 3.5.6, Spring Data JPA
- **Frontend:** Thymeleaf, Bootstrap 5, Chart.js
- **Base de datos:** PostgreSQL (configurable)
- **Build:** Gradle
- **IDE:** Compatible con IntelliJ IDEA, Eclipse, VS Code

## 🚀 Cómo ejecutar

### 1. Requisitos previos

- Java 21 o superior
- PostgreSQL (opcional: puedes usar H2 para testing)
- Git

### 2. Clonar el repositorio

\`\`\`bash
git clone https://github.com/Dano1775/flowfit_java.git
cd flowfit_java/flowfit
\`\`\`

### 3. Configurar la base de datos

**Opción A: PostgreSQL (Recomendado)**

1. Crea la base de datos:
\`\`\`sql
CREATE DATABASE flowfit_db;
\`\`\`

2. Actualiza `src/main/resources/application.properties`:
\`\`\`properties
spring.datasource.url=jdbc:postgresql://localhost:5432/flowfit_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
\`\`\`

**Opción B: H2 (Para desarrollo rápido)**

Cambia en `application.properties`:
\`\`\`properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
\`\`\`

### 4. Ejecutar la aplicación

**Usando Gradle (Recomendado):**
\`\`\`bash
./gradlew bootRun
\`\`\`

**Desde IDE:**
- Ejecuta la clase \`FlowfitApplication.java\`

### 5. Acceder al sistema

Abre tu navegador en: **http://localhost:8080**

## 📱 Capturas del Dashboard

### Dashboard Principal
- Estadísticas de clientes y entrenadores
- Gráficos interactivos
- Acciones rápidas

### Gestión de Clientes
- Lista completa con filtros
- Formulario de registro/edición
- Asignación de entrenadores

### Diseño Responsive
- Sidebar colapsable en móvil
- Cards adaptables
- Tablas responsive

## 🗂️ Estructura del Proyecto

\`\`\`
flowfit/
├── src/
│   ├── main/
│   │   ├── java/com/exe/flowfit/
│   │   │   ├── Entity/           # Entidades JPA
│   │   │   ├── repository/       # Repositorios
│   │   │   ├── service/          # Servicios de negocio
│   │   │   ├── controller/       # Controladores REST y Web
│   │   │   └── FlowfitApplication.java
│   │   └── resources/
│   │       ├── templates/        # Vistas Thymeleaf
│   │       ├── static/           # CSS, JS, imágenes
│   │       └── application.properties
│   └── test/
├── build.gradle
└── README.md
\`\`\`

## 🔧 Configuración Adicional

### Variables de Entorno (Opcional)

Para production, puedes usar variables de entorno:

\`\`\`bash
export DB_URL=jdbc:postgresql://localhost:5432/flowfit_db
export DB_USERNAME=postgres
export DB_PASSWORD=tu_contraseña
\`\`\`

### Puerto personalizado

Cambia en \`application.properties\`:
\`\`\`properties
server.port=8090
\`\`\`

## 🐛 Solución de Problemas Comunes

**Error de conexión a la base de datos:**
- Verifica que PostgreSQL esté ejecutándose
- Confirma las credenciales en \`application.properties\`

**Puerto en uso:**
- Cambia el puerto en \`application.properties\`
- O mata el proceso: \`lsof -ti:8080 | xargs kill -9\`

**Errores de compilación:**
- Verifica que tienes Java 21+
- Ejecuta: \`./gradlew clean build\`

## 🚀 Próximas Funcionalidades

- [ ] Sistema de autenticación y roles
- [ ] Gestión de planes de membresía
- [ ] Sistema de pagos
- [ ] Reportes avanzados
- [ ] API REST completa
- [ ] App móvil

## 🤝 Contribuir

1. Fork el proyecto
2. Crea tu rama (\`git checkout -b feature/nueva-funcionalidad\`)
3. Commit tus cambios (\`git commit -m 'Agregar nueva funcionalidad'\`)
4. Push a la rama (\`git push origin feature/nueva-funcionalidad\`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver [LICENSE.md](LICENSE.md) para detalles.

## 👨‍💻 Autor

**Dano1775** - [GitHub](https://github.com/Dano1775)

---

⭐ **¡Si te gusta este proyecto, dale una estrella!**