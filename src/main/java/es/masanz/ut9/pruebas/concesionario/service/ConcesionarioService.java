package es.masanz.ut9.pruebas.concesionario.service;

import es.masanz.ut9.pruebas.concesionario.dao.ConcesionarioDao;
import es.masanz.ut9.pruebas.concesionario.model.Coche;

import java.util.List;

public class ConcesionarioService {

    public static List<Coche> getCoches() {
        return ConcesionarioDao.getCoches();
    }

    public static void generarCoches() {
        ConcesionarioDao.generarCoches();
        ConcesionarioDao.leerCoches();
    }
}
