Práctica 1 - Sistema de Gestión de Personajes 
Estudiante: Josué Alejandro Villeda  
Carné: 202300844 

Este programa implementa un **Sistema de Gestión de Personajes** en **Java**, el cual permite crear, modificar, eliminar y visualizar personajes, así como registrar peleas entre ellos y consultar el historial de las mismas.  

Se trabaja únicamente en **consola** y utilizando **vectores** como estructura de datos, cumpliendo con los requerimientos de la práctica.

El menú principal cuenta con las siguientes opciones:

1. **Agregar Personaje** → Registra un nuevo personaje con nombre, arma, habilidades y nivel de poder (1-100).  
2. **Modificar Personaje** → Permite editar los datos de un personaje existente.  
3. **Eliminar Personaje** → Elimina un personaje del sistema y reajusta la lista.  
4. **Ver Datos de un Personaje** → Muestra la información completa de un personaje específico.  
5. **Ver Listado de Personajes** → Lista todos los personajes registrados con su ID, nombre y nivel de poder.  
6. **Realizar Pelea entre Personajes** → Registra una pelea entre dos personajes, guardando fecha y hora.  
7. **Ver Historial de Peleas** → Muestra todas las peleas registradas.  
8. **Ver Datos de Estudiante** → Muestra los datos del estudiante que desarrolló la práctica.  
9. **Salir** → Finaliza el programa.  

Instrucciones de Ejecución
1. **Compilar el programa** en la carpeta del proyecto:  
   ```bash
   javac practica.java
   java practiva

Problemas Encontrados

Manejo del Scanner al usar nextInt() y nextLine(), ya que se saltaba entradas 
(solución: limpiar buffer con scanner.nextLine()).

Reajuste manual del vector al eliminar personajes, ya que no se permite ArrayList

Ejemplo de Uso:

---------MENÚ DE GESTIÓN DE PERSONAJES---------
1. Agregar Personaje
2. Modificar Personaje
3. Eliminar Personaje
4. Ver Datos de un Personaje
5. Ver Listado de Personajes
6. Realizar Pelea entre Personajes
7. Ver Historial de Peleas
8. Ver Datos de Estudiante
9. Salir
Seleccione una opción: 1

---------Agregar Personaje---------
Ingrese nombre del personaje: Kratos
Ingrese arma del personaje: Leviatán
Cuantas habilidades tendra: 3
Ingrese habilidad 1: Fuerza Bruta
Ingrese habilidad 2: Rabia Espartana
Ingrese habilidad 3: Resistencia
Ingrese nivel de poder: 95
>> Personaje agregado!
