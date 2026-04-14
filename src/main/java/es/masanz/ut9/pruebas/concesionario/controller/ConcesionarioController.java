package es.masanz.ut9.pruebas.concesionario.controller;

import es.masanz.ut9.pruebas.concesionario.model.Coche;
import es.masanz.ut9.pruebas.concesionario.service.ConcesionarioService;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class ConcesionarioController {

    public static void servirCoches(@NotNull Context context) {

        List<Coche> coches = ConcesionarioService.getCoches();

        Set<String> modelosUnicos = new HashSet<>();
        for (Coche coche : coches) {
            modelosUnicos.add(coche.getModelo());
        }
        List<String> modelos = new ArrayList<>(modelosUnicos);

        Set<String> coloresUnicos = new HashSet<>();
        for (Coche coche : coches) {
            coloresUnicos.add(coche.getColor());
        }
        List<String> colores = new ArrayList<>(coloresUnicos);


        Map<String, Object> model = new HashMap<>();
        model.put("modelitos", modelos);
        model.put("colorcitos", colores);
        model.put("coches", coches);
        context.render("coches/coches.ftl", model);
    }

    public static void buscarCoches(@NotNull Context context) {

        List<Coche> coches = ConcesionarioService.getCoches();

        Set<String> modelosUnicos = new HashSet<>();
        for (Coche coche : coches) {
            modelosUnicos.add(coche.getModelo());
        }
        List<String> modelos = new ArrayList<>(modelosUnicos);

        Set<String> coloresUnicos = new HashSet<>();
        for (Coche coche : coches) {
            coloresUnicos.add(coche.getColor());
        }
        List<String> colores = new ArrayList<>(coloresUnicos);


        Map<String, Object> model = new HashMap<>();

        String modeloInput = context.formParam("modeloInput");
        String colorInput = context.formParam("colorInput");
        int precioInput = 0;
        try {
            precioInput = Integer.parseInt(context.formParam("precioInput"));
        } catch (NumberFormatException nfe) {

        }

        List<Coche> cochesFiltrados = new ArrayList<>(coches);

        filtrarModeloCoches(modeloInput, cochesFiltrados);
        filtrarColorCoches(colorInput, cochesFiltrados);
        filtrarPrecioCoches(precioInput, cochesFiltrados);

        model.put("modelitos", modelos);
        model.put("colorcitos", colores);
        model.put("modeloSeleccionado", modeloInput);
        model.put("colorSeleccionado", colorInput);
        model.put("coches", cochesFiltrados);
        context.render("coches/coches.ftl", model);

    }


    private static void filtrarPrecioCoches(int precioInput, List<Coche> coches) {
        if(precioInput<=0){
            return;
        }



        Iterator<Coche> iterador = coches.iterator();
        while(iterador.hasNext()){
            Coche coche = iterador.next();
            if(coche.getPrecio() > precioInput){
                iterador.remove();
            }
        }

    }

    private static void filtrarColorCoches(String colorInput, List<Coche> coches) {

        if(colorInput==null || colorInput.isEmpty()){
            return;
        }

        Iterator<Coche> iterador = coches.iterator();
        while(iterador.hasNext()){
            Coche coche = iterador.next();
            if(!coche.getColor().equals(colorInput)){
                iterador.remove();
            }
        }

    }

    private static void filtrarModeloCoches(String modeloInput, List<Coche> coches) {

        if(modeloInput==null || modeloInput.isEmpty()){
            return;
        }

        Iterator<Coche> iterador = coches.iterator();
        while(iterador.hasNext()){
            Coche coche = iterador.next();
            if(!coche.getModelo().equals(modeloInput)){
                iterador.remove();
            }
        }


    }

    public static void generarCoches(@NotNull Context context) {

        ConcesionarioService.generarCoches();

        context.redirect("/");

    }
}
