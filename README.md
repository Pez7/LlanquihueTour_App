
# Registro Llanquihue Tour

👤 Autor del proyecto

Nombre completo: María Paz Rojas
Sección: 2026_202_OL_PRY2202_24613392_PCT
Carrera: Analista programador computacional
Sede: Online

📘 Descripción general del sistema

Este proyecto corresponde a la Evaluación Sumativa 2 Organización modular y creación de una librería personalizada de la asignatura Desarrollo Orientado a Objetos I.

Se trata de un sistema orientado a objetos desarrollado en Java, cuyo objetivo es gestionar el registro
de clientes y empleados de la agencia de turismo Llanquihue Tour, aplicando los principios de 
encapsulamiento, composición, herencia, manejo de excepciones y uso de colecciones con carga desde 
archivo externo.

El sistema permite cargar personas desde un archivo de texto, listarlas, filtrarlas por tipo 
y realizar búsquedas por ciudad desde un menú en consola.

🧱 Estructura general del proyecto
📁 src/
├── app/         # Clase principal con el método main y menú interactivo
├── model/       # Clases de dominio (Persona, Cliente, Empleado, Direccion, Rut)
├── service/     # Lógica de negocio (GestorPersonas)
├── util/        # Utilidades, validaciones y lectura de archivos (LectorArchivo, Validador, RutInvalidoException)

📋 Clases implementadas

| Clase | Paquete | Rol |
|-------|---------|-----|
| Persona | model | Clase base con atributos comunes: nombre, rut, teléfono, edad y dirección |
| Cliente | model | Hereda de Persona, agrega el servicio contratado |
| Empleado | model | Hereda de Persona, agrega el cargo |
| Direccion | model | Representa la dirección de una persona (composición con Persona) |
| Rut | model | Representa y valida el RUT de una persona (composición con Persona) |
| GestorPersonas | service | Gestiona el listado, filtrado y búsqueda de personas |
| LectorArchivo | util | Lee el archivo data.txt y carga los objetos en un ArrayList |
| Validador | util | Métodos estáticos de validación de texto y teléfono |
| RutInvalidoException | util | Excepción personalizada para RUTs con formato inválido |

📁 Archivo de datos

El archivo `resource/data.txt` contiene los registros de clientes y empleados con el siguiente formato:
TIPO;nombre;rut;telefono;edad;calle;ciudad;region;numero;servicio_o_cargo
Ejemplo:
CLIENTE;Judith Nuñez;13254785-K;956625412;30;Calle Larga;Frutillar;Los Lagos;4475;Trekking por el volcán
EMPLEADO;Eladio Beltrán;12345679-0;935623569;20;Martin Henriquez;Osorno;Los Lagos;1800;Vendedor

⚙️ Instrucciones para clonar y ejecutar el proyecto

Clona el repositorio desde GitHub:

```bash
git clone https://github.com/Pez7/RegistroLlanquihueTour.git


Ejecuta el programa desde la raíz del proyecto:

Terminal
java -jar .\target\LlanquihueTour_App-1.0-SNAPSHOT.jar


> ⚠️ Importante: ejecutar siempre desde la raíz del proyecto para que el archivo `resource/data.txt` sea encontrado correctamente.

Repositorio GitHub: https://github.com/Pez7/RegistroLlanquihueTour