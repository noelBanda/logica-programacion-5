# Diccionario Español - Inglés (Java)

Este proyecto es un pequeño programa en **Java** que implementa un diccionario Español–Inglés utilizando la clase `HashMap`.  
El objetivo es practicar el uso de colecciones, entrada de datos con `Scanner` y validación de respuestas.

## 📌 Descripción
El programa contiene un diccionario con al menos 20 palabras en Español y su traducción al Inglés.  
Durante la ejecución:
1. Se seleccionan **5 palabras aleatorias** en Español.
2. El usuario debe escribir la traducción correcta en Inglés.
3. El programa valida cada respuesta y muestra si es correcta o incorrecta.
4. Al final, se imprime el total de respuestas correctas e incorrectas.

## 🛠️ Tecnologías utilizadas
- Lenguaje: **Java**
- IDE: **IntelliJ IDEA**
- Clases principales:
  - `HashMap` → para almacenar las palabras y sus traducciones.
  - `Scanner` → para leer la entrada del usuario.
  - `Collections.shuffle()` → para seleccionar palabras aleatorias.