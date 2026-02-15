package org.example;

import org.example.model.Personaxe;
import org.example.model.Saga;
import org.example.service.ConexionServiceMongo;
import org.example.service.ConexionServicePostgres;
import org.example.utils.JsonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Secuencia {

    @Autowired
    private ConexionServiceMongo conexionServiceMongo;
    @Autowired
    private ConexionServicePostgres sagaServicePostgres;


    public void executar() {
//        // Crear una nueva saga
//        Saga nuevaSaga = new Saga();
//        nuevaSaga.setAmbientacion("Italia");
//        nuevaSaga.setAnoinicio(2001);
//        nuevaSaga.setTitulo("Vento Aureo");
//        nuevaSaga.setParte(5);
//        List<Personaxe> personaxes = new ArrayList<>(List.of(new Personaxe("Giorno Giovanna",  "Gold Experience"), new Personaxe("Bruno Bucciarati",  "Sticky Fingers"),new Personaxe("Guido Mista",  "Sex Pistols")));
//        nuevaSaga.setPersonaxes(personaxes);
//
//
//        // Guardar la nueva saga en PostgreSQL
//        sagaServicePostgres.crearSaga(nuevaSaga);
//
//        // Recogemos la saga con ID 2 desde PostgreSQL
//        Saga sagaConId2Postgres = sagaServicePostgres.recogerSagaPorID(2L);
//
//        // Guardamos la saga con ID 2 en MongoDB
//        conexionServiceMongo.crearSaga(sagaConId2Postgres);
//
//        // Recogemos la saga por título desde PostgreSQL
//        Saga sagaPorTituloPostgres = sagaServicePostgres.recogerSagaPorTitulo("Stardust Crusaders");
//
//        // Guardamos la saga por título en MongoDB
//        conexionServiceMongo.crearSaga(sagaPorTituloPostgres);
//
//        // Recogemos todas las sagas desde PostgreSQL
//        List<Saga> sagasPostgres = sagaServicePostgres.recogerTodasLasSagas();
//        // Imprimimos todas las sagas recogidas desde PostgreSQL
//        sagasPostgres.stream().forEach(System.out::println);
//
//        // Guardamos en MongoDB la lista de sagas en un nuevo documento
//        conexionServiceMongo.guardarListaSagas(sagasPostgres);
//
//        List<Saga> listaDeSagas = conexionServiceMongo.obtenerListaSagas();
//
//
//        listaDeSagas.forEach(System.out::println);
//
//        // Guardamos la lista en un JSON
//
//        JsonUtils jsonUtils = new JsonUtils();
//        jsonUtils.guardarEnJson( "sagas.json", listaDeSagas);

        // Eliminamos todos los datos de PostgreSQL y mongo
        sagaServicePostgres.borrarTodos();
        conexionServiceMongo.borrarTodos();




















    }
}
