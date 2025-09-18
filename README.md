# Banco OOP

Proyecto sencillo de Java (Spring Boot) para practicar clases, objetos, herencia y polimorfismo. Todo el comportamiento se prueba desde la clase `DemoRunner` que crea un banco, empleados, clientes y hace operaciones con las cuentas.

## ¿Qué hay dentro?
- `domain.persons`: `Person` es abstracta y las clases hijas `Client` y `Employee` heredan su comportamiento.
- `domain.accounts`: `Account` es abstracta y de ella nacen `SavingsAccount` y `InvestmentAccount`, cada una con reglas distintas para depósitos, retiros e intereses.
- `domain.bank.Bank`: ayuda a registrar clientes, empleados y cuentas, y centraliza las operaciones.
- `domain.investments`: pequeñas clases para manejar casas de inversión, opciones y niveles de riesgo.
- `domain.exceptions`: errores personalizados cuando falta identificación o se intenta retirar más de lo permitido.
- `demo.DemoRunner`: corre todo lo anterior y muestra los resultados en consola.

## Cómo compilar y ejecutar
1. Compila el proyecto (las pruebas están desactivadas):
   ```bash
   ./mvnw -DskipTests compile
   ```
2. Ejecuta la demo:
   ```bash
   java -cp target/classes com.example.bank_oop.demo.DemoRunner
   ```
   En un IDE basta con ejecutar la clase `DemoRunner`.

Al correr la demo verás, por ejemplo, los empleados registrados, las cuentas con sus saldos, los intereses calculados y el cierre de una cuenta. Esa salida en consola es la que puedes capturar en una imagen para la evidencia.

## ¿Qué entregar al instructor?
- Carpeta con los archivos `.java` (ya incluidos en `src/main/java`).
- Imagen o captura de pantalla mostrando la consola después de compilar y ejecutar `DemoRunner` (los pasos de arriba). Si tu profesor pide los ejercicios por separado, puedes comentar partes del demo y correrlas una a una, pero normalmente basta con la salida completa de la demo.

## Notas
- El `pom.xml` está configurado para Java 21. Si tienes otra versión, cambia `<java.version>` o usa un JDK compatible.
- Si quieres ampliar el trabajo, puedes agregar pruebas, endpoints REST o persistencia, pero no es obligatorio para la evidencia actual.
