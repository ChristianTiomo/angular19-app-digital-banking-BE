package com.lino.ebankingbe;

import com.lino.ebankingbe.entities.*;
import com.lino.ebankingbe.enums.AccountStatus;
import com.lino.ebankingbe.enums.OperationType;
import com.lino.ebankingbe.repositories.AccountOperationRepository;
import com.lino.ebankingbe.repositories.BankAccountRepository;
import com.lino.ebankingbe.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;

import java.time.LocalDate;
import java.util.Date;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.time.ZoneId;


import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class EbankingBeApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(EbankingBeApplication.class, args);
    }


    private AccountOperationRepository accountOperationRepository;
    private CustomerRepository customerRepository;
    private BankAccountRepository bankAccountRepository;

    public EbankingBeApplication(AccountOperationRepository accountOperationRepository, CustomerRepository customerRepository, BankAccountRepository bankAccountRepository) {
        this.accountOperationRepository = accountOperationRepository;
        this.customerRepository = customerRepository;
        this.bankAccountRepository = bankAccountRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        customerRepository.save(Customer.builder().name("Luke").email("luke@gmail.com").build());
        customerRepository.save(Customer.builder().name("Andrew").email("andrew65@gmail.com").build());
        customerRepository.save(Customer.builder().name("John").email("john56@gmail.com").build());
        customerRepository.save(Customer.builder().name("Peter").email("peter101@gmail.com").build());


        AccountStatus[] statuses = AccountStatus.values();
        Random random = new Random();
        customerRepository.findAll().forEach(c->{
                int index = random.nextInt(statuses.length);

                CurrentAccount currentAccount= new CurrentAccount();
                currentAccount.setBalance((int)(Math.random()*5)*80050);
                currentAccount.setId(UUID.randomUUID().toString());
                currentAccount.setAccountStatus(statuses[index]);
                currentAccount.setOverdraft((Math.random()*15)*(Math.random()*1000));
                currentAccount.setCustomer(c);
                currentAccount.setCreationDate(generateRandomDate(startDate,endDate));
                bankAccountRepository.save(currentAccount);

                SavingAccount savingAccount= new SavingAccount();
                savingAccount.setInterestRate((int)(Math.random()*5));
                savingAccount.setId(UUID.randomUUID().toString());
                savingAccount.setAccountStatus(statuses[index]);
                savingAccount.setInterestRate((int)(Math.random()*5));
                savingAccount.setCustomer(c);
                bankAccountRepository.save(savingAccount);
        });

        OperationType[] types = OperationType.values();
        Random rand = new Random();

        bankAccountRepository.findAll().forEach(b->{
            for(int i=0; i<15; i++){
                int index = random.nextInt(types.length);
                accountOperationRepository.save(AccountOperation.builder().
                        operationType(types[index]).operationDate(new Date()).amount(rand.nextInt(9001) + 1000).
                        bankAccount(b).build());
            }
        });
    }
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    LocalDate startDate = LocalDate.of(2000, 1, 1); // start range
    LocalDate endDate = LocalDate.of(2025, 12, 31); // end range

    /*public static String generateRandomString(int maxLength) {
        int length = ThreadLocalRandom.current().nextInt(1, maxLength + 1); // random length 1..maxLength
        StringBuilder sb = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int randomIndex = ThreadLocalRandom.current().nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(randomIndex));
        }

        return sb.toString();
    }*/

    public static Date generateRandomDate(LocalDate start, LocalDate end) {
        long startEpochDay = start.toEpochDay();
        long endEpochDay = end.toEpochDay();

        long randomDay = ThreadLocalRandom.current().nextLong(startEpochDay, endEpochDay + 1);

        // Convert LocalDate → java.util.Date
        return Date.from(LocalDate.ofEpochDay(randomDay)
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant());
    }
}
