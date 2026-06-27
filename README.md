# Login y Registro 

Este proyecto consiste en un sistema de autenticación web robusto e independiente desarrollado en **Java** 
utilizando el framework **Spring Boot** y arquitectura **MVC (Modelo-Vista-Controlador)**.
La aplicación centraliza tanto el registro de nuevos usuarios como el inicio de sesión en un único portal unificado, 
implementando encriptación criptográfica irreversible, validaciones avanzadas en el servidor 
y control estricto de duplicados en base de datos.

---

## Características y Funcionalidades del Módulo

* **Autenticación Dual Centralizada** 
* **Seguridad Criptográfica Avanzada** 
* **Validaciones del Lado del Servidor (`jakarta.validation`)**
  * **Nombre de Usuario** 
  * **Contraseña Robusta** 
  * **Confirmación Limpia**
  * **Nombre y Apellido Sanitizados** 
  * **Fecha de Nacimiento Segura** 
* **Manejo de Errores Contextual**  
---

## Stack Tecnológico

* **Lenguaje de Programación:** Java 17
* **Framework Backend:** Spring Boot (Spring MVC, Spring Data JPA)
* **Librería de Seguridad:** jBCrypt (`org.mindrot:jbcrypt`)
* **Motor de Plantillas y Vistas:** JSP (JavaServer Pages) + JSTL (Jakarta Standard Tag Library)
* **Base de Datos:** MySQL 8.0+
* **Manejador de Ciclo de Vida y Dependencias:** Maven
* **IDE Utilizado:** Spring Tool Suite (STS)

---

## 📂 Arquitectura de Directorios del Sistema

```text
LoginYRegistro/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/cl/
│   │   │       ├── LoginYRegistroApplication.java  
│   │   │       ├── controladores/                
│   │   │       │   └── ControladorUsuarios.java
│   │   │       ├── modelos/                       
│   │   │       │   └── Usuario.java
│   │   │       ├── repositorios/                  
│   │   │       │   └── RepositorioUsuarios.java
│   │   │       └── servicios/                     
│   │   │           └── ServicioUsuarios.java
│   │   ├── resources/
│   │   │   ├── static/
│   │   │   │   └── auth-estilos.css               
│   │   │   └── application.properties            
│   │   └── webapp/
│   │       └── WEB-INF/                           
│   │           ├── index.jsp                      
│   │           └── inicio.jsp                    
└── pom.xml                                        
