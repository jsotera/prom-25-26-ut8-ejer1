package es.masanz.ut9.pruebas.concesionario.model;

public enum Color {

    // Basicos
    BLANCO, NEGRO, GRIS, PLATEADO,

    // Cromaticos
    ROJO, AZUL, VERDE, AMARILLO, NARANJA,

    // Especiales / Metalizados
    AZUL_MARINO, ROJO_METALIZADO, GRIS_ESPACIAL, CHAMPÁN,

    // Otros
    MARRON, BEIGE;

    public static Color getRandom(){
        return Color.values()[(int) (Math.random()*Color.values().length)];
    }

}
