package com.pragma.loans.domain.baseline;

import com.pragma.loans.domain.exception.ClientNotFoundException;
import com.pragma.loans.domain.exception.DuplicateClientException;
import com.pragma.loans.domain.model.Client;
import com.pragma.loans.domain.port.ClientDirectory;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Implementación lineal de referencia. Cada inserción y cada consulta recorre el
 * ArrayList completo, por lo que su costo de búsqueda es O(n) y su memoria O(n).
 */
public final class ClientCatalog implements ClientDirectory {

    private final List<Client> clients;

    public ClientCatalog() {
        this.clients = new ArrayList<>();
    }

    public ClientCatalog(List<Client> initialClients) {
        this();
        Objects.requireNonNull(initialClients, "initialClients must not be null");
        for (Client client : initialClients) {
            register(client);
        }
    }

    @Override
    public Client register(Client client) {
        Client candidate = Objects.requireNonNull(client, "client must not be null");
        ensureUnique(candidate);
        clients.add(candidate);
        return candidate;
    }

    @Override
    public Optional<Client> findById(String clientId) {
        String normalizedId = normalizedLookup(clientId);
        if (normalizedId == null) {
            return Optional.empty();
        }
        for (Client client : clients) {
            if (client.id().equals(normalizedId)) {
                return Optional.of(client);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Client> findByEmail(String email) {
        if (email == null || email.isBlank()) {
            return Optional.empty();
        }
        final String normalizedEmail;
        try {
            normalizedEmail = Client.normalizeEmail(email);
        } catch (IllegalArgumentException exception) {
            return Optional.empty();
        }
        for (Client client : clients) {
            if (client.hasEmail(normalizedEmail)) {
                return Optional.of(client);
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean contains(String clientId) {
        return findById(clientId).isPresent();
    }

    @Override
    public boolean containsEmail(String email) {
        return findByEmail(email).isPresent();
    }

    @Override
    public List<Client> findAll() {
        return List.copyOf(clients);
    }

    @Override
    public int count() {
        return clients.size();
    }

    public Client requireById(String clientId) {
        return findById(clientId).orElseThrow(() ->
                new ClientNotFoundException("Client not found: " + clientId));
    }

    public Client requireByEmail(String email) {
        return findByEmail(email).orElseThrow(() ->
                new ClientNotFoundException("Client not found for email: " + email));
    }

    public boolean removeById(String clientId) {
        String normalizedId = normalizedLookup(clientId);
        if (normalizedId == null) {
            return false;
        }
        for (int index = 0; index < clients.size(); index++) {
            if (clients.get(index).id().equals(normalizedId)) {
                clients.remove(index);
                return true;
            }
        }
        return false;
    }

    private void ensureUnique(Client candidate) {
        for (Client existing : clients) {
            if (existing.id().equals(candidate.id())) {
                throw new DuplicateClientException(
                        "Client id already registered: " + candidate.id());
            }
            if (existing.hasEmail(candidate.email())) {
                throw new DuplicateClientException(
                        "Client email already registered: " + candidate.email());
            }
        }
    }

    private static String normalizedLookup(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}