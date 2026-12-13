# LavaPuenteAlto

## Descripción del proyecto

Sistema de gestión de pedidos de una lavandería.
Permite registrar clientes y administrar pedidos
de ropa y cobertores.

## Integrantes

- René Olivas.
- Thomas Donoso.

## Tecnologías utilizadas

- Java 21
- JavaFX
- Maven
- MySQL
- IntelliJ IDEA
- Git y GitHub

## Arquitectura

- MVC (Modelo, Vista y Controlador).
- DAO (Data Access Object).
- Repository.
- JDBC para la conexión a la base de datos.

## Instalación y ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Cargar las dependencias de Maven.
3. Iniciar MySQL en XAMPP.
4. Ejecutar el script lavapuentealto.sql en una
   instalación nueva de la base de datos.
5. Ejecutar compile desde Maven.
6. Ejecutar la clase Launcher.java.

## Funcionalidades

- Registro de clientes.
- Registro de pedidos de ropa y cobertores.
- Modificación y eliminación de pedidos.
- Búsqueda de pedidos en tiempo real.
- Cálculo de costos y horas de secado.
- Descuento del 10 % al alcanzar tres pedidos
  del mismo cliente.
- Validación de datos.
- Cambio de estado de los pedidos.
- Persistencia de datos mediante MySQL.

## Documentación

- Script de base de datos: lavapuentealto.sql.
- Modelo entidad relación: MER_LavaPuenteAlto.pdf.