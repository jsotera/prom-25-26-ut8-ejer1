package es.masanz.ut9.pruebas.concesionario;

import es.masanz.ut9.pruebas.concesionario.controller.ConcesionarioController;
import io.javalin.Javalin;
import io.javalin.rendering.template.JavalinFreemarker;

public class ConcesionarioServer {

    public static void main(String[] args) {

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/static");
            config.fileRenderer(new JavalinFreemarker());
        }).start(7000);

        app.get("/generar", ConcesionarioController::generarCoches);

        app.get("/", ConcesionarioController::servirCoches);
        app.post("/", ConcesionarioController::buscarCoches);

    }


}
