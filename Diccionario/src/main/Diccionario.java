package main;

import java.util.*;

public class Diccionario {
    public static void main(String[] args) {

        //Creacion de diccionario
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("coche", "car");
        diccionario.put("árbol", "tree");
        diccionario.put("libro", "book");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("agua", "water");
        diccionario.put("fuego", "fire");
        diccionario.put("computadora", "computer");
        diccionario.put("teléfono", "phone");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("ventana", "window");
        diccionario.put("puerta", "door");
        diccionario.put("pan", "bread");
        diccionario.put("leche", "milk");
        diccionario.put("escuela", "school");
        diccionario.put("ciudad", "city");


        Scanner lector = new Scanner(System.in);

        int correctas = 0;
        int incorrectas =0;

        // Mezcla de palabras
        List<String> palabrasEsp = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(palabrasEsp);

        // Se toman las 5 primeras
        List<String> seleccionadas = palabrasEsp.subList(0,5);

        // Recorrido y pregunta al usuario la traduccion
        for (String palabraEsp : seleccionadas){

            String traduccionCorrecta = diccionario.get(palabraEsp);

            System.out.println("Indica la traducción de esta palabra en ingles: " + palabraEsp);
            String respuestaUsuario = lector.nextLine().trim().toLowerCase();

            if(respuestaUsuario.equals(traduccionCorrecta)) {
                System.out.println("Correcto!");
                correctas++;
            }else {
                System.out.println("Incorrecto :(");
                incorrectas++;
            }
        }
        // Mostrar resultados
        System.out.println("Resultados:");
        System.out.println("Respuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);

        lector.close();


    }
}
