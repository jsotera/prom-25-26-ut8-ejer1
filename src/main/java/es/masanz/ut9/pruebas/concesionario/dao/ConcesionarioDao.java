package es.masanz.ut9.pruebas.concesionario.dao;

import es.masanz.ut9.pruebas.concesionario.model.Coche;
import es.masanz.ut9.pruebas.concesionario.model.Color;
import es.masanz.ut9.pruebas.concesionario.model.Modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ConcesionarioDao {

    private static final String CARS_FILE = "doc/data/coches.txt";
    private static List<Coche> coches = new ArrayList<>();

    public static List<Coche> getCoches() {
        if(coches == null || coches.isEmpty()){
            inicializarConcesionario();
        }
        return coches;
    }

    private static void inicializarConcesionario() {
        coches = new ArrayList<>();
        coches.add(new Coche("/img/coche1.jpg", 20000, "Ford", "Rojo"));
        coches.add(new Coche("/img/coche2.jpg", 25500, "Honda", "Negro"));
        coches.add(new Coche("/img/coche3.jpg", 30000, "Ford", "Azul"));
        coches.add(new Coche("/img/coche4.jpg", 18000, "Renault", "Blanco"));
        coches.add(new Coche("/img/coche5.jpg", 22750, "Ford", "Gris"));
    }

    public static void generarCoches() {

        PrintWriter pw = null;
        try {
            pw = new PrintWriter(new FileWriter(CARS_FILE, false));
        } catch (IOException e) {
            System.out.println("Algo ha ido mal en la generacion de coches.");
            return;
        }

        //coches = new ArrayList<>();

        for (int i = 0; i < 500; i++) {
            Coche coche = generarCocheRandom();
            pw.println(coche.toString());
        }

        pw.close();

    }

    private static Coche generarCocheRandom() {

        int random = (int) (Math.random()*5) + 1;
        String imagen = "/img/coche"+random+".jpg";
        int precio = (int) (Math.random()*(50000-15000)) + 15000 + 1;
        String modelo = Modelo.getRandom().name();
        String color = Color.getRandom().name();

        return new Coche(imagen, precio, modelo, color);
    }

    public static void leerCoches(){

        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(CARS_FILE));
        } catch (FileNotFoundException e) {
            System.out.println("Algo ha ido mal");
            return;
        }
        coches = new ArrayList<>();

        try {
            String linea = br.readLine();
            while(linea != null){
                Coche coche = crearCoche(linea);
                coches.add(coche);
                linea = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static Coche crearCoche(String linea) {

        //BMW;Rojo;25000;coche3.jpg
        String imagen = linea.split(";")[3];
        int precio = Integer.parseInt(linea.split(";")[2]);
        String modelo = linea.split(";")[0];
        String color = linea.split(";")[1];

        return new Coche(imagen, precio, modelo, color);
    }
}
