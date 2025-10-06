package com.cct.project1.config;

import com.cct.project1.entity.Employee;
import com.cct.project1.repository.EmployeeRepository;
import jakarta.persistence.EntityManager;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Loads employee data from CSV into the database on application start.
 */
@Component
@Profile("!test")
public class CsvDataLoader implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(CsvDataLoader.class);

    private final EmployeeRepository employeeRepository;
    private final EntityManager entityManager;
    private final Validator validator;

    private static final DateTimeFormatter DATE_FORMATTER = new DateTimeFormatterBuilder()
            .parseCaseInsensitive()
            .appendPattern("dd-MMM-yy")
            .toFormatter(Locale.ENGLISH);

    public CsvDataLoader(EmployeeRepository employeeRepository,
                         EntityManager entityManager,
                         Validator validator) {
        this.employeeRepository = employeeRepository;
        this.entityManager = entityManager;
        this.validator = validator;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws Exception {
        log.info("Starting CSV data load...");

        
        employeeRepository.deleteAllInBatch();
        entityManager.clear();

        var resource = new ClassPathResource("employees.csv");
        try (var is = resource.getInputStream();
             var reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

            List<Employee> employees = reader.lines()
                    .skip(1)
                    .map(this::toEntity)
                    .collect(Collectors.toList());

            int skipped = 0;
            for (Employee e : employees) {
                
                Set<ConstraintViolation<Employee>> violations = validator.validateProperty(e, "email");
                if (!violations.isEmpty()) {
                    skipped++;
                    log.warn("Skipping employee with invalid email [{}]: {} {}",
                            e.getEmail(), e.getFirstName(), e.getLastName());
                    continue;
                }

                
                e.setEmployeeId(null);
                entityManager.persist(e);
            }
            entityManager.flush();

            log.info("Loaded {} employees into database{}",
                    employees.size() - skipped,
                    skipped > 0 ? ", skipped " + skipped + " invalid entries" : "");
        } catch (Exception ex) {
            log.error("Failed to load employees from CSV", ex);
            throw ex;
        }
    }

    private Employee toEntity(String line) {
        String[] cols = line.split(",");
        Employee e = new Employee();
        
        e.setFirstName(cols[1].trim());
        e.setLastName(cols[2].trim());
        e.setEmail(cols[3].trim());
        e.setPhoneNumber(cols[4].trim());
        e.setHireDate(LocalDate.parse(cols[5].trim(), DATE_FORMATTER));
        e.setJobId(cols[6].trim());
        e.setSalary(new BigDecimal(cols[7].trim()));

        String pct = cols[8].trim();
        if ("-".equals(pct) || pct.isEmpty()) {
            e.setCommissionPct(BigDecimal.ZERO);
        } else {
            e.setCommissionPct(new BigDecimal(pct));
        }

        String mgr = cols[9].trim();
        if (mgr.isEmpty() || mgr.charAt(0) == '-') {
            e.setManagerId(null);
        } else {
            e.setManagerId(Long.valueOf(mgr));
        }

        String dept = cols.length > 10 ? cols[10].trim() : "";
        if (dept.isEmpty() || dept.charAt(0) == '-') {
            e.setDepartmentId(null);
        } else {
            e.setDepartmentId(Long.valueOf(dept));
        }

        return e;
    }
}
