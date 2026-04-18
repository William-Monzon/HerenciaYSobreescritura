# Herencia y Sobreescritura
Práctica del uso de herecia y sobreescritura en java utilizando una superclase padre y algunas subclases hijas para cada ejercicio y en algunos utilizando abstracción para distintos métodos de la clase padre.
### Ejercicio 1
La clase padre es `Persona` y las clases hijas `Estudiante` y `Docente` en donde heredan los atributos nombre y edad de Persona, además se sobrescribe el método `mostrar()` para mostrar la información.
### Ejercicio 2
La clase padre es `Cuenta` y la clase hija es `CuentaCorriente` en donde se sobreescribe el método `retirar()` y la clase hija hereda lo atributo saldo.
### Ejercicio 3
La clase padre es `Producto` y su clase hija es `ProductoPerecedero` en donde la clase hija hereda el código, nombre, precio y stock y con la clase del sistema `LocalDate` se ingresa la fecha local en el atributo `fechaVencimiento`.
### Ejercicio 4
La clase padre es `Transporte` y su clase hija es `Bus` en la clase hija se utiliza el método descripción para mostrar la ruta y capacidad del bus.
### Ejercicio 5
La clase padre es `Empleado` y su clase hija es `Gerente` en donde se hereda el nombre y salario del empleado y se sobreescribe el método `calcularSalario()`.
### Ejercicio 6
La clase padre es `Animal` y su clase hija es `Perro` en donde esta hereda el atributo nombre y sobreescibe el método `hacerSonido()`.
### Ejercicio 7 
La clase padre es `Vehiculo`y su clase hija es `Moto`en donde esta hereda la marca y la velocidad y sobreescribe el método `mostrarInfo` ingresando también el cilindraje de la moto.
### Ejercicio 8
La clase padre es `Figura` y sus clases hijas son `Rectangulo` y `Circulo`, en la clase padre le agregue el modificador abstract para abstraer el método, esto lo utilice porque notas las figuras tienen área, pero no todas utilizan la misma operación, por eso lo utilice, ya en las clase hijas sobrescribi el método con la operación correspondiente.
### Ejercicio 9
La clase padre es `Libro` y su clase hija es `LibroDigital` la cual hereda el atributo titulo y autor, además sobreescribe el método `mostrarInfo()` para ingresar nueva información.
### Ejercicio 10
El ejercicio 10 contiene la clase padre `Factura` y sus clase hijas `FacturaContado` y  `FacturaCredito`, además de una clase `Cliente` la cual se utiliza para la información del atributo cliente en la clase padre haciendo qeu dicho atributo sea de tipo cliente. En la clase padre al igual que en el ejercicio 8 utilice el modificador abstract, porque todas las facturas hacen un calculo para el total pero no todas tienen la misma fórmula, además también en el método para mostrar la factura utilice el abstract porque las clases muestran la información de forma diferente. Cada método abstraido se sobreescribió.