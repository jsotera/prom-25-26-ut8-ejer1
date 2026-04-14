package es.masanz.ut9.pruebas.concesionario.model;

public enum Modelo {

    // Americanos
    FORD, CHEVROLET, TESLA, JEEP, DODGE,

    // Japoneses
    HONDA, TOYOTA, NISSAN, MAZDA, SUBARU,

    // Europeos (Alemanes)
    BMW, MERCEDES_BENZ, AUDI, VOLKSWAGEN, PORSCHE,

    // Europeos (Otros)
    FERRARI, LAMBORGHINI, FIAT, RENAULT, PEUGEOT, VOLVO,

    // Coreanos
    HYUNDAI, KIA;

    public static Modelo getRandom(){
        return Modelo.values()[(int) (Math.random()*Modelo.values().length)];
    }

}
