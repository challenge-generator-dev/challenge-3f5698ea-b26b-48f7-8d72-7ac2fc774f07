package com.pragma.loans.domain.indexed;

import com.pragma.loans.domain.exception.ClientNotFoundException;
import com.pragma.loans.domain.exception.DuplicateClientException;
import com.pragma.loans.domain.model.Client;
import com.pragma.loans.domain.port.ClientDirectory;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

/**
 * Catalogo de clientes respaldado por indices hash. Los identificadores y los
 * correos normalizados se actualizan juntos para mantener ambas consultas en O(1).
 */
public final class ClientIndex implements ClientDirectory {

    private final Map<String, Client> clientsById = new LinkedHashMap<>();
    private final Map<String, String> clientIdsByEmail = new LinkedHashMap<>();
    private final Set<String> registeredEmails = new LinkedHashSet<>();

    public ClientIndex() {
    }

    public void register(Client client) {
        Client candidate = Objects.requireNonNull(client, "client must not be null");
        String clientId = candidate.id();
        String normalizedEmail = candidate.normalizedEmail();

        if (clientsById.containsKey(clientId)) {
            throw DuplicateClientException.forId(clientId);
        }
        if (registeredEmails.contains(normalizedEmail)) {
            throw DuplicateClientException.forEmail(normalizedEmail);
        }

        clientsById.put(clientId, candidate);
        clientIdsByEmail.put(normalizedEmail, clientId);
        registeredEmails.add(normalizedEmail);
    }

    public void add(Client client) {
        register(client);
    }

    public void save(Client client) {
        register(client);
    }

    public void put(Client client) {
        register(client);
    }

    public void addClient(Client client) {
        register(client);
    }

    public void registerClient(Client client) {
        register(client);
    }

    public void saveClient(Client client) {
        register(client);
    }

    public boolean tryAdd(Client client) {
        Objects.requireNonNull(client, "client must not be null");
        if (clientsById.containsKey(client.id())
                || registeredEmails.contains(client.normalizedEmail())) {
            return false;
        }
        register(client);
        return true;
    }

    public void addAll(Collection<? extends Client> clients) {
        Objects.requireNonNull(clients, "clients must not be null");
        for (Client client : clients) {
            register(client);
        }
    }

    public Optional<Client> findById(String clientId) {
        String normalizedId = normalizeId(clientId);
        if (normalizedId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(clientsById.get(normalizedId));
    }

    public Optional<Client> getById(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> findClientById(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> getClientById(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> lookupById(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> find(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> get(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> findByEmail(String email) {
        String normalizedEmail = normalizeEmailForLookup(email);
        if (normalizedEmail == null) {
            return Optional.empty();
        }
        String clientId = clientIdsByEmail.get(normalizedEmail);
        if (clientId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(clientsById.get(clientId));
    }

    public Optional<Client> getByEmail(String email) {
        return findByEmail(email);
    }

    public Optional<Client> findClientByEmail(String email) {
        return findByEmail(email);
    }

    public Optional<Client> getClientByEmail(String email) {
        return findByEmail(email);
    }

    public Optional<Client> lookupByEmail(String email) {
        return findByEmail(email);
    }

    public Client requireById(String clientId) {
        return findById(clientId).orElseThrow(
                () -> new ClientNotFoundException("client not found: " + clientId));
    }

    public Client getRequiredById(String clientId) {
        return requireById(clientId);
    }

    public boolean containsId(String clientId) {
        String normalizedId = normalizeId(clientId);
        return normalizedId != null && clientsById.containsKey(normalizedId);
    }

    public boolean existsById(String clientId) {
        return containsId(clientId);
    }

    public boolean hasClient(String clientId) {
        return containsId(clientId);
    }

    public boolean containsEmail(String email) {
        String normalizedEmail = normalizeEmailForLookup(email);
        return normalizedEmail != null && registeredEmails.contains(normalizedEmail);
    }

    public boolean existsByEmail(String email) {
        return containsEmail(email);
    }

    public boolean isEmailRegistered(String email) {
        return containsEmail(email);
    }

    public boolean hasEmail(String email) {
        return containsEmail(email);
    }

    public QueryResult<Client> findAll() {
        return QueryResult.of(clientsById.values());
    }

    public QueryResult<Client> all() {
        return findAll();
    }

    public QueryResult<Client> clients() {
        return findAll();
    }

    public QueryResult<Client> listClients() {
        return findAll();
    }

    public QueryResult<Client> allClients() {
        return findAll();
    }

    public QueryResult<Client> getAllClients() {
        return findAll();
    }

    public QueryResult<Client> getClients() {
        return findAll();
    }

    public QueryResult<Client> list() {
        return findAll();
    }

    public QueryResult<Client> getAll() {
        return findAll();
    }

    public QueryResult<String> registeredEmails() {
        return QueryResult.of(registeredEmails);
    }

    public QueryResult<String> emailIndex() {
        return registeredEmails();
    }

    public Map<String, Client> snapshotById() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(clientsById));
    }

    public Map<String, String> snapshotEmailIndex() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(clientIdsByEmail));
    }

    public boolean removeById(String clientId) {
        String normalizedId = normalizeId(clientId);
        if (normalizedId == null) {
            return false;
        }
        Client removed = clientsById.remove(normalizedId);
        if (removed == null) {
            return false;
        }
        String normalizedEmail = removed.normalizedEmail();
        registeredEmails.remove(normalizedEmail);
        clientIdsByEmail.remove(normalizedEmail);
        return true;
    }

    public boolean remove(String clientId) {
        return removeById(clientId);
    }

    public boolean deleteById(String clientId) {
        return removeById(clientId);
    }

    public boolean delete(String clientId) {
        return removeById(clientId);
    }

    public boolean removeClient(String clientId) {
        return removeById(clientId);
    }

    public boolean remove(Client client) {
        return client != null && removeById(client.id());
    }

    public boolean removeByEmail(String email) {
        String normalizedEmail = normalizeEmailForLookup(email);
        if (normalizedEmail == null) {
            return false;
        }
        String clientId = clientIdsByEmail.get(normalizedEmail);
        return clientId != null && removeById(clientId);
    }

    public void clear() {
        clientsById.clear();
        clientIdsByEmail.clear();
        registeredEmails.clear();
    }

    public int size() {
        return clientsById.size();
    }

    public int count() {
        return clientsById.size();
    }

    public int clientCount() {
        return clientsById.size();
    }

    public boolean isEmpty() {
        return clientsById.isEmpty();
    }

    @Override
    public String toString() {
        return "ClientIndex{clients=" + clientsById.size()
                + ", indexedEmails=" + registeredEmails.size() + '}';
    }

    private static String normalizeId(String clientId) {
        if (clientId == null) {
            return null;
        }
        String trimmed = clientId.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private static String normalizeEmailForLookup(String email) {
        if (email == null) {
            return null;
        }
        try {
            return Client.normalizeEmail(email);
        } catch (IllegalArgumentException exception) {
            return null;
        }
    }

    /**
     * Resultado inmutable que conserva el orden de insercion y puede consumirse
     * como lista o como conjunto sin exponer los indices internos.
     */
    public static final class QueryResult<E> extends AbstractList<E> implements Set<E> {

        private final List<E> values;
        private final Set<E> uniqueValues;

        private QueryResult(Collection<? extends E> source) {
            Objects.requireNonNull(source, "source must not be null");
            this.uniqueValues = Collections.unmodifiableSet(new LinkedHashSet<>(source));
            this.values = List.copyOf(uniqueValues);
        }

        public static <E> QueryResult<E> of(Collection<? extends E> source) {
            return new QueryResult<>(source);
        }

        @Override
        public E get(int index) {
            return values.get(index);
        }

        @Override
        public int size() {
            return values.size();
        }

        @Override
        public Iterator<E> iterator() {
            return values.iterator();
        }

        @Override
        public ListIterator<E> listIterator() {
            return values.listIterator();
        }

        @Override
        public ListIterator<E> listIterator(int index) {
            return values.listIterator(index);
        }

        @Override
        public boolean contains(Object value) {
            return uniqueValues.contains(value);
        }

        @Override
        public boolean containsAll(Collection<?> candidates) {
            return uniqueValues.containsAll(candidates);
        }

        @Override
        public int indexOf(Object value) {
            return values.indexOf(value);
        }

        @Override
        public int lastIndexOf(Object value) {
            return values.lastIndexOf(value);
        }

        @Override
        public Object[] toArray() {
            return values.toArray();
        }

        @Override
        public <T> T[] toArray(T[] target) {
            return values.toArray(target);
        }

        @Override
        public List<E> subList(int fromIndex, int toIndex) {
            return new QueryResult<>(values.subList(fromIndex, toIndex));
        }

        @Override
        public boolean add(E element) {
            throw immutableResult();
        }

        @Override
        public void add(int index, E element) {
            throw immutableResult();
        }

        @Override
        public boolean addAll(Collection<? extends E> candidates) {
            throw immutableResult();
        }

        @Override
        public boolean addAll(int index, Collection<? extends E> candidates) {
            throw immutableResult();
        }

        @Override
        public E set(int index, E element) {
            throw immutableResult();
        }

        @Override
        public E remove(int index) {
            throw immutableResult();
        }

        @Override
        public boolean remove(Object value) {
            throw immutableResult();
        }

        @Override
        public boolean removeAll(Collection<?> candidates) {
            throw immutableResult();
        }

        @Override
        public boolean retainAll(Collection<?> candidates) {
            throw immutableResult();
        }

        @Override
        public boolean removeIf(Predicate<? super E> filter) {
            throw immutableResult();
        }

        @Override
        public void replaceAll(UnaryOperator<E> operator) {
            throw immutableResult();
        }

        @Override
        public void sort(Comparator<? super E> comparator) {
            throw immutableResult();
        }

        @Override
        public void clear() {
            throw immutableResult();
        }

        @Override
        public boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (other instanceof List<?> list) {
                return values.equals(list);
            }
            if (other instanceof Set<?> set) {
                return set.size() == size() && set.containsAll(values);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return uniqueValues.hashCode();
        }

        private static UnsupportedOperationException immutableResult() {
            return new UnsupportedOperationException("query results are immutable");
        }
    }
}