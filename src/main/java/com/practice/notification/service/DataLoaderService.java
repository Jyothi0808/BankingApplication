package com.practice.notification.service;



import com.practice.notification.entity.*;
import com.practice.notification.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@ConditionalOnProperty(name = "dataloader.enabled", havingValue = "true", matchIfMissing = false)
public class DataLoaderService implements CommandLineRunner {

    private final BankRepository bankRepo;
    private final BranchRepository branchRepo;
    private final CustomerRepository customerRepo;
    private final AccountRepository accountRepo;
    private final TransactionRepository transactionRepo;
    private final Random random = new Random();

    public DataLoaderService(BankRepository bankRepo, BranchRepository branchRepo,
                             CustomerRepository customerRepo, AccountRepository accountRepo,
                             TransactionRepository transactionRepo) {
        this.bankRepo = bankRepo;
        this.branchRepo = branchRepo;
        this.customerRepo = customerRepo;
        this.accountRepo = accountRepo;
        this.transactionRepo = transactionRepo;
    }

    @Override
    public void run(String... args) {
        // Create Bank
        Bank bank = new Bank();
        bank.setName("National Bank of India");
        bank.setCreatedAt(randomPastDate());
        bank.setUpdatedAt(bank.getCreatedAt().plusDays(random.nextInt(60)));
        bankRepo.save(bank);

        // Create Branches: HQ + cities
        List<Branch> branches = new ArrayList<>();
        branches.add(makeBranch("Headquarters", "BR-HQ", true, bank));
        branches.add(makeBranch("Mumbai Branch", "BR-MUM", false, bank));
        branches.add(makeBranch("Delhi Branch", "BR-DEL", false, bank));
        branches.add(makeBranch("Bangalore Branch", "BR-BLR", false, bank));
        branches.add(makeBranch("Chennai Branch", "BR-CHN", false, bank));
        branchRepo.saveAll(branches);

        // Name pools
        String[] firstNames = {"Amit","Ravi","Priya","Sneha","Rahul","Anita","Vikram","Sunita","Kiran","Deepak",
                "Pooja","Rajesh","Manoj","Geeta","Anjali","Suresh","Neha","Sanjay","Kavita","Arun",
                "Harsha","Ishita","Jatin","Lakshmi","Mohit","Nisha","Omkar","Parul","Ritika","Varun"};
        String[] lastNames = {"Sharma","Verma","Patel","Iyer","Nair","Mehta","Kapoor","Chopra","Reddy","Das",
                "Mishra","Rao","Joshi","Gupta","Singh","Bose","Saxena","Bhat","Kulkarni","Trivedi"};

        // Create 100 customers + accounts + transactions
        for (int i = 1; i <= 100; i++) {
            String name = firstNames[random.nextInt(firstNames.length)] + " " +
                    lastNames[random.nextInt(lastNames.length)];
            String email = name.toLowerCase().replace(" ", ".") + "@example.com";

            Customer customer = new Customer();
            customer.setName(name);
            customer.setEmail(email);
            customer.setCreatedAt(randomPastDate());
            customer.setUpdatedAt(customer.getCreatedAt().plusDays(random.nextInt(30)));
            customerRepo.save(customer);

            // assign branch round-robin to ensure distribution across branches
            Branch branch = branches.get(i % branches.size());

            Account account = new Account();
            account.setAccountNumber(String.format("ACCT-%06d", 100000 + i));
            account.setBalance(1000 + random.nextInt(90000));
            account.setCustomer(customer);
            account.setBranch(branch);
            account.setCreatedAt(randomPastDate());
            account.setUpdatedAt(account.getCreatedAt().plusDays(random.nextInt(20)));
            accountRepo.save(account);

            // create 2-4 transactions per account
            int txCount = 2 + random.nextInt(3);
            for (int t = 0; t < txCount; t++) {
                Transaction tx = new Transaction();
                tx.setType(random.nextBoolean() ? "Deposit" : "Withdraw");
                tx.setAmount(200 + random.nextInt(10000));
                tx.setAccount(account);
                tx.setCreatedAt(randomPastDateNear(account.getCreatedAt()));
                tx.setUpdatedAt(tx.getCreatedAt().plusDays(random.nextInt(7)));
                transactionRepo.save(tx);
            }
        }
    }

    private Branch makeBranch(String name, String code, boolean main, Bank bank) {
        Branch b = new Branch();
        b.setBranchName(name);
        b.setBranchCode(code);
        b.setMainBranch(main);
        b.setBank(bank);
        b.setCreatedAt(randomPastDate());
        b.setUpdatedAt(b.getCreatedAt().plusDays(random.nextInt(30)));
        return b;
    }

    // random date within last 365 days
    private LocalDateTime randomPastDate() {
        int daysAgo = random.nextInt(365);
        int hours = random.nextInt(24);
        int minutes = random.nextInt(60);
        return LocalDateTime.now().minusDays(daysAgo).minusHours(hours).minusMinutes(minutes);
    }

    // random transaction date not after the account creation date (but can be near it)
    private LocalDateTime randomPastDateNear(LocalDateTime near) {
        int daysBefore = random.nextInt(10); // up to 9 days before near
        int hours = random.nextInt(24);
        int minutes = random.nextInt(60);
        return near.minusDays(daysBefore).minusHours(hours).minusMinutes(minutes);
    }
}
