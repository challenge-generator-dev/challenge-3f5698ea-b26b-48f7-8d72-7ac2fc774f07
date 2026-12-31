package com.pragma.loans.domain.baseline;

import com.pragma.loans.domain.exception.ClientNotFoundException;
import com.pragma.loans.domain.exception.DuplicateLoanException;
import com.pragma.loans.domain.model.Client;
import com.pragma.loans.domain.model.Loan;
import com.pragma.loans.domain.port.ClientDirectory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Registro baseline de préstamos. Valida cada referencia contra el directorio de
 * clientes y usa recorridos lineales tanto para escritura como para consulta.
 */
public final class LoanLedger {

    private final ClientDirectory clientDirectory;
    private final List<Loan> loans;

    public LoanLedger(ClientDirectory clientDirectory) {
        this.clientDirectory = Objects.requireNonNull(
                clientDirectory,
                "clientDirectory must not be null");
        this.loans = new ArrayList<>();
    }

    public LoanLedger() {
        this(new ClientCatalog());
    }

    public Loan register(Loan loan) {
        Loan candidate = Objects.requireNonNull(loan, "loan must not be null");
        requireExistingClient(candidate.clientId());
        ensureUniqueId(candidate.id());
        loans.add(candidate);
        return candidate;
    }

    public Loan add(Loan loan) {
        return register(loan);
    }

    public Loan save(Loan loan) {
        return register(loan);
    }

    public Loan registerLoan(Loan loan) {
        return register(loan);
    }

    public Loan addLoan(Loan loan) {
        return register(loan);
    }

    public Client registerClient(Client client) {
        return clientDirectory.register(client);
    }

    public Optional<Loan> findById(String loanId) {
        String normalizedId = normalizedLookup(loanId);
        if (normalizedId == null) {
            return Optional.empty();
        }
        for (Loan loan : loans) {
            if (loan.id().equals(normalizedId)) {
                return Optional.of(loan);
            }
        }
        return Optional.empty();
    }

    public Optional<Loan> findLoanById(String loanId) {
        return findById(loanId);
    }

    public List<Loan> findByClientId(String clientId) {
        String normalizedClientId = normalizedLookup(clientId);
        if (normalizedClientId == null) {
            return List.of();
        }
        List<Loan> matches = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.belongsTo(normalizedClientId)) {
                matches.add(loan);
            }
        }
        return List.copyOf(matches);
    }

    public List<Loan> findLoansByClientId(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> findByClient(Client client) {
        Client requiredClient = Objects.requireNonNull(client, "client must not be null");
        return findByClientId(requiredClient.id());
    }

    public List<Loan> loansOf(Client client) {
        return findByClient(client);
    }

    public List<Loan> findAll() {
        return List.copyOf(loans);
    }

    public List<Loan> allLoans() {
        return findAll();
    }

    public List<Loan> loans() {
        return findAll();
    }

    public boolean contains(String loanId) {
        return findById(loanId).isPresent();
    }

    public int count() {
        return loans.size();
    }

    public int size() {
        return count();
    }

    public int loanCount() {
        return count();
    }

    public int countByClientId(String clientId) {
        return findByClientId(clientId).size();
    }

    public boolean isEmpty() {
        return loans.isEmpty();
    }

    public BigDecimal totalByClientId(String clientId) {
        BigDecimal total = BigDecimal.ZERO;
        for (Loan loan : findByClientId(clientId)) {
            total = total.add(loan.amount());
        }
        return total;
    }

    public ClientDirectory clientDirectory() {
        return clientDirectory;
    }

    private void requireExistingClient(String clientId) {
        clientDirectory.findById(clientId).orElseThrow(() ->
                new ClientNotFoundException("Client not found: " + clientId));
    }

    private void ensureUniqueId(String loanId) {
        for (Loan existing : loans) {
            if (existing.id().equals(loanId)) {
                throw new DuplicateLoanException(
                        "Loan id already registered: " + loanId);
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