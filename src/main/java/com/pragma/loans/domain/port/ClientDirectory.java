package com.pragma.loans.domain.port;

import com.pragma.loans.domain.model.Client;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para administrar clientes. El dominio depende de este contrato
 * y no de la estructura con la que cada adaptador almacene o localice la información.
 */
public interface ClientDirectory {

    Client register(Client client);

    Optional<Client> findById(String clientId);

    Optional<Client> findByEmail(String email);

    boolean contains(String clientId);

    boolean containsEmail(String email);

    List<Client> findAll();

    int count();

    default Client add(Client client) {
        return register(client);
    }

    default Client save(Client client) {
        return register(client);
    }

    default Client registerClient(Client client) {
        return register(client);
    }

    default Optional<Client> findClientById(String clientId) {
        return findById(clientId);
    }

    default Optional<Client> findClientByEmail(String email) {
        return findByEmail(email);
    }

    default List<Client> clients() {
        return findAll();
    }

    default List<Client> allClients() {
        return findAll();
    }

    default int size() {
        return count();
    }

    default int clientCount() {
        return count();
    }

    default boolean isEmpty() {
        return count() == 0;
    }
}