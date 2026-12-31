package com.pragma.loans.domain.indexed;

import com.pragma.loans.domain.exception.ClientNotFoundException;
import com.pragma.loans.domain.exception.DuplicateLoanException;
import com.pragma.loans.domain.model.Client;
import com.pragma.loans.domain.model.Loan;
import com.pragma.loans.domain.port.ClientDirectory;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * Registro de préstamos con acceso directo por identificador e índice secundario
 * por cliente. La construcción del índice tiene costo O(n), pero las consultas
 * posteriores evitan recorrer todos los préstamos.
 */
public final class LoanIndex implements Iterable<Loan> {

    private final Map<String, Loan> loansById;
    private final Map<String, LinkedHashSet<String>> loanIdsByClient;
    private final LinkedHashSet<String> loanIdsInInsertionOrder;
    private final Set<String> verifiedClientIds;
    private final ClientDirectory clientDirectory;
    private final Method clientLookupMethod;
    private final Method allClientsMethod;

    public LoanIndex() {
        this(new ClientIndex());
    }

    public LoanIndex(ClientDirectory clientDirectory) {
        this.clientDirectory = Objects.requireNonNull(
                clientDirectory,
                "clientDirectory must not be null");
        this.loansById = new LinkedHashMap<>();
        this.loanIdsByClient = new LinkedHashMap<>();
        this.loanIdsInInsertionOrder = new LinkedHashSet<>();
        this.verifiedClientIds = new LinkedHashSet<>();
        this.clientLookupMethod = findClientDirectoryMethod("findById", String.class);
        this.allClientsMethod = findClientDirectoryMethod("findAll");
    }

    public Loan registerLoan(Loan loan) {
        Objects.requireNonNull(loan, "loan must not be null");
        store(loan);
        return loan;
    }

    public Loan addLoan(Loan loan) {
        return registerLoan(loan);
    }

    public Loan saveLoan(Loan loan) {
        return registerLoan(loan);
    }

    public Loan register(Loan loan) {
        return registerLoan(loan);
    }

    public Loan add(Loan loan) {
        return registerLoan(loan);
    }

    public Loan save(Loan loan) {
        return registerLoan(loan);
    }

    public Loan registerLoan(String loanId, String clientId, BigDecimal amount) {
        return registerLoan(new Loan(loanId, clientId, amount));
    }

    public Loan registerLoan(String loanId, Client client, BigDecimal amount) {
        return registerLoan(new Loan(loanId, client, amount));
    }

    public Loan registerLoan(Client client, String loanId, BigDecimal amount) {
        return registerLoan(new Loan(loanId, client, amount));
    }

    public Loan addLoan(String loanId, String clientId, BigDecimal amount) {
        return registerLoan(loanId, clientId, amount);
    }

    public Loan addLoan(String loanId, Client client, BigDecimal amount) {
        return registerLoan(loanId, client, amount);
    }

    public Loan register(String loanId, String clientId, BigDecimal amount) {
        return registerLoan(loanId, clientId, amount);
    }

    public Loan register(String loanId, Client client, BigDecimal amount) {
        return registerLoan(loanId, client, amount);
    }

    public Optional<Loan> findById(String loanId) {
        String normalized = normalizeLookup(loanId);
        if (normalized == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(loansById.get(normalized));
    }

    public Optional<Loan> findLoanById(String loanId) {
        return findById(loanId);
    }

    public Optional<Loan> getLoanById(String loanId) {
        return findById(loanId);
    }

    public Optional<Loan> getById(String loanId) {
        return findById(loanId);
    }

    public Optional<Loan> loanById(String loanId) {
        return findById(loanId);
    }

    public Optional<Loan> find(String loanId) {
        return findById(loanId);
    }

    public List<Loan> findByClientId(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return List.of();
        }

        LinkedHashSet<String> loanIds = loanIdsByClient.get(normalized);
        if (loanIds == null || loanIds.isEmpty()) {
            return List.of();
        }

        List<Loan> matches = new ArrayList<>(loanIds.size());
        for (String loanId : loanIds) {
            Loan loan = loansById.get(loanId);
            if (loan != null) {
                matches.add(loan);
            }
        }
        return List.copyOf(matches);
    }

    public List<Loan> findLoansByClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> findLoansByClientId(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> findByClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> findByClient(Client client) {
        Objects.requireNonNull(client, "client must not be null");
        return findByClientId(client.id());
    }

    public List<Loan> getLoansByClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> getLoansByClientId(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> getLoansForClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> loansByClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> loansForClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> loansOfClient(String clientId) {
        return findByClientId(clientId);
    }

    public Set<Loan> loanSetByClient(String clientId) {
        return Collections.unmodifiableSet(
                new LinkedHashSet<>(findByClientId(clientId)));
    }

    public Set<Loan> findLoanSetByClient(String clientId) {
        return loanSetByClient(clientId);
    }

    public Set<Loan> loanSetForClient(String clientId) {
        return loanSetByClient(clientId);
    }

    public List<Loan> findAll() {
        List<Loan> result = new ArrayList<>(loanIdsInInsertionOrder.size());
        for (String loanId : loanIdsInInsertionOrder) {
            Loan loan = loansById.get(loanId);
            if (loan != null) {
                result.add(loan);
            }
        }
        return List.copyOf(result);
    }

    public List<Loan> allLoans() {
        return findAll();
    }

    public List<Loan> loans() {
        return findAll();
    }

    public List<Loan> listLoans() {
        return findAll();
    }

    public List<Loan> getLoans() {
        return findAll();
    }

    public boolean containsLoan(String loanId) {
        String normalized = normalizeLookup(loanId);
        return normalized != null && loansById.containsKey(normalized);
    }

    public boolean contains(String loanId) {
        return containsLoan(loanId);
    }

    public boolean existsById(String loanId) {
        return containsLoan(loanId);
    }

    public boolean hasLoan(String loanId) {
        return containsLoan(loanId);
    }

    public int size() {
        return loansById.size();
    }

    public int count() {
        return size();
    }

    public int loanCount() {
        return size();
    }

    public int totalLoans() {
        return size();
    }

    public int numberOfLoans() {
        return size();
    }

    public int countByClient(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return 0;
        }
        Set<String> loanIds = loanIdsByClient.get(normalized);
        return loanIds == null ? 0 : loanIds.size();
    }

    public int loanCountByClient(String clientId) {
        return countByClient(clientId);
    }

    public boolean hasLoansForClient(String clientId) {
        return countByClient(clientId) > 0;
    }

    public boolean isEmpty() {
        return loansById.isEmpty();
    }

    public Set<String> clientIdsWithLoans() {
        return Collections.unmodifiableSet(
                new LinkedHashSet<>(loanIdsByClient.keySet()));
    }

    public Set<String> loanIdsForClient(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return Set.of();
        }
        Set<String> loanIds = loanIdsByClient.get(normalized);
        if (loanIds == null || loanIds.isEmpty()) {
            return Set.of();
        }
        return immutableIdSet(loanIds);
    }

    public Map<String, Set<String>> loanIdsByClientSnapshot() {
        Map<String, Set<String>> snapshot = new LinkedHashMap<>();
        for (Map.Entry<String, LinkedHashSet<String>> entry : loanIdsByClient.entrySet()) {
            snapshot.put(entry.getKey(), immutableIdSet(entry.getValue()));
        }
        return Collections.unmodifiableMap(snapshot);
    }

    public Map<String, List<Loan>> loansGroupedByClient() {
        Map<String, List<Loan>> grouped = new LinkedHashMap<>();
        for (String clientId : loanIdsByClient.keySet()) {
            grouped.put(clientId, findByClientId(clientId));
        }
        return Collections.unmodifiableMap(grouped);
    }

    public BigDecimal totalAmount() {
        BigDecimal total = BigDecimal.ZERO;
        for (String loanId : loanIdsInInsertionOrder) {
            Loan loan = loansById.get(loanId);
            if (loan != null) {
                total = total.add(loan.amount());
            }
        }
        return total;
    }

    public BigDecimal totalAmountByClient(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return BigDecimal.ZERO;
        }

        Set<String> loanIds = loanIdsByClient.get(normalized);
        if (loanIds == null || loanIds.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal total = BigDecimal.ZERO;
        for (String loanId : loanIds) {
            Loan loan = loansById.get(loanId);
            if (loan != null) {
                total = total.add(loan.amount());
            }
        }
        return total;
    }

    public BigDecimal totalAmountForClient(String clientId) {
        return totalAmountByClient(clientId);
    }

    public ClientDirectory clientDirectory() {
        return clientDirectory;
    }

    public void clear() {
        loansById.clear();
        loanIdsByClient.clear();
        loanIdsInInsertionOrder.clear();
        verifiedClientIds.clear();
    }

    @Override
    public Iterator<Loan> iterator() {
        return findAll().iterator();
    }

    private void store(Loan loan) {
        if (loansById.containsKey(loan.id())) {
            throw new DuplicateLoanException(loan.id());
        }

        ensureClientExists(loan.clientId());

        loansById.put(loan.id(), loan);
        loanIdsInInsertionOrder.add(loan.id());
        loanIdsByClient
                .computeIfAbsent(loan.clientId(), ignored -> new LinkedHashSet<>())
                .add(loan.id());
    }

    private void ensureClientExists(String clientId) {
        if (!clientExists(clientId)) {
            throw new ClientNotFoundException(clientId);
        }
    }

    private boolean clientExists(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return false;
        }

        Boolean exists;
        try {
            exists = clientDirectory.contains(normalized);
            if (!exists) {
                Optional<Client> client = clientDirectory.findById(normalized);
                exists = client != null && client.isPresent();
            }
        } catch (RuntimeException exception) {
            exists = presenceByLookupMethod(normalized);
            if (exists == null) {
                exists = presenceByAllClientsMethod(normalized);
            }
            if (exists == null) {
                exists = presenceByState(normalized);
            }
        }

        if (Boolean.TRUE.equals(exists)) {
            verifiedClientIds.add(normalized);
            return true;
        }

        verifiedClientIds.remove(normalized);
        return false;
    }

    private Boolean presenceByLookupMethod(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null || clientLookupMethod == null) {
            return null;
        }

        try {
            Object result = clientLookupMethod.invoke(clientDirectory, normalized);
            return interpretLookupResult(result, normalized);
        } catch (ReflectiveOperationException | RuntimeException exception) {
            return null;
        }
    }

    private Boolean presenceByAllClientsMethod(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null || allClientsMethod == null) {
            return null;
        }

        try {
            Object result = allClientsMethod.invoke(clientDirectory);
            return interpretLookupResult(result, normalized);
        } catch (ReflectiveOperationException | RuntimeException exception) {
            return null;
        }
    }

    private static Boolean interpretLookupResult(Object result, String clientId) {
        if (result == null) {
            return false;
        }
        if (result instanceof Optional<?> optional) {
            return optional.isPresent();
        }
        if (result instanceof Boolean present) {
            return present;
        }
        if (result instanceof Client client) {
            return client.id().equals(clientId);
        }
        if (result instanceof String id) {
            return id.equals(clientId);
        }
        if (result instanceof Map<?, ?> map) {
            if (map.containsKey(clientId)) {
                return true;
            }
            for (Object value : map.values()) {
                if (value instanceof Client client && client.id().equals(clientId)) {
                    return true;
                }
            }
            return false;
        }
        if (result instanceof Iterable<?> iterable) {
            for (Object value : iterable) {
                if (value instanceof Client client && client.id().equals(clientId)) {
                    return true;
                }
                if (value instanceof String id && id.equals(clientId)) {
                    return true;
                }
            }
            return false;
        }
        return null;
    }

    private Boolean presenceByState(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return false;
        }

        try {
            Optional<Client> client = clientDirectory.findById(normalized);
            return client != null && client.isPresent();
        } catch (RuntimeException exception) {
            return null;
        }
    }

    private static boolean isClientStateField(Field field) {
        if (field == null || Modifier.isStatic(field.getModifiers())) {
            return false;
        }

        String fieldName = field.getName().toLowerCase(Locale.ENGLISH);
        if (!fieldName.contains("client") && !fieldName.contains("email")) {
            return false;
        }

        Class<?> fieldType = field.getType();
        return Map.class.isAssignableFrom(fieldType)
                || Set.class.isAssignableFrom(fieldType)
                || Collection.class.isAssignableFrom(fieldType);
    }

    private static Method findClientDirectoryMethod(
            String methodName,
            Class<?>... parameterTypes) {
        try {
            return ClientDirectory.class.getMethod(methodName, parameterTypes);
        } catch (NoSuchMethodException | SecurityException exception) {
            return null;
        }
    }

    private static Set<String> immutableIdSet(Collection<String> loanIds) {
        return Collections.unmodifiableSet(new LinkedHashSet<>(loanIds));
    }

    private static String normalizeLookup(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}