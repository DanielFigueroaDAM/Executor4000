package org.example.service;

import org.example.model.Saga;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
public class ConexionServiceMongo {
    @Autowired
    private RestTemplate restTemplate;
    private static final String POSTGRES_BASE_URL_XOGADORES = "http://localhost:8089/mongo/sagas";
    public List<Saga> recogerTodasLasSagas() {
        try {
            String url = POSTGRES_BASE_URL_XOGADORES+"/getAllSagas";
            ResponseEntity<List<Saga>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Saga>>() {}
            );
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Saga recogerSagaPorID(Long id) {
        try {
            String url = POSTGRES_BASE_URL_XOGADORES+"/getSaga/"+id;
            ResponseEntity<Saga> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, Saga.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("NonNonNon non dixeche-la palabra maxica jajaja jajaja " + e.getMessage());
            return null;
        }
    }
    public Saga recogerSagaPorTitulo(String titulo) {
        try {
            String url = POSTGRES_BASE_URL_XOGADORES+"/sagaPorTitulo/"+titulo;
            ResponseEntity<Saga> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, Saga.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("NonNonNon non dixeche-la palabra maxica jajaja jajaja " + e.getMessage());
            return null;
        }
    }

    public Saga crearSaga(Saga saga) {
        try {
            String url = POSTGRES_BASE_URL_XOGADORES+"/createSaga";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Saga> request = new HttpEntity<>(saga, headers);

            ResponseEntity<Saga> response = restTemplate.exchange(
                    url, HttpMethod.POST, request, Saga.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro xenerico: " + e.getMessage());
            return null;
        }
    }


    public boolean borrarPorID(Long id) {
        try {
            String url = POSTGRES_BASE_URL_XOGADORES+"/deleteById/"+id;
            restTemplate.exchange(url, HttpMethod.DELETE, null, Void.class);
            return true;
        } catch (HttpClientErrorException e) {
            System.out.println("Mensaxe xenerica " + e.getMessage());
            return false;
        }
    }
    public boolean borrarTodos() {
        try {
            String url = POSTGRES_BASE_URL_XOGADORES+"/deleteAll";
            restTemplate.exchange(url, HttpMethod.DELETE, null, Void.class);
            return true;
        } catch (HttpClientErrorException e) {
            System.out.println("Mensaxe xenerica " + e.getMessage());
            return false;
        }
    }

    public void guardarListaSagas(List<Saga> sagas) {
        try {
            String url = POSTGRES_BASE_URL_XOGADORES+"/guardarListaSagas";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<List<Saga>> request = new HttpEntity<>(sagas, headers);

            restTemplate.exchange(
                    url, HttpMethod.POST, request, Void.class
            );
        } catch (HttpClientErrorException e) {
            System.out.println("Erro xenerico ao gardar lista de sagas: " + e.getMessage());
        }
    }


    public List<Saga> obtenerListaSagas() {
        try {
            String url = POSTGRES_BASE_URL_XOGADORES+"/obtenerListaSagas";
            ResponseEntity<List<Saga>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Saga>>() {}
            );
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro xenerico ao obter lista de sagas: " + e.getMessage());
            return Collections.emptyList();
        }

    }
}

