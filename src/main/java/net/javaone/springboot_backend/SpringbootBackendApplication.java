package net.javaone.springboot_backend;

import net.javaone.springboot_backend.model.Employee;
import net.javaone.springboot_backend.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class SpringbootBackendApplication implements CommandLineRunner {

    @Autowired
    private EmployeeRepository employeeRepository;

    public static void main(String[] args) {
        SpringApplication.run(SpringbootBackendApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Employee employee = new Employee();
        employee.setFirstName("prajwal");
        employee.setLastName("kandke");
        employee.setEmailId("kandkeprajwal2@gmail.com");

        Employee e1 = new Employee();
        e1.setFirstName("Aarav");
        e1.setLastName("Sharma");
        e1.setEmailId("aarav.sharma@example.com");

        Employee e2 = new Employee();
        e2.setFirstName("Sneha");
        e2.setLastName("Patil");
        e2.setEmailId("sneha.patil@example.com");

        Employee e3 = new Employee();
        e3.setFirstName("Rohan");
        e3.setLastName("Deshmukh");
        e3.setEmailId("rohan.deshmukh@example.com");

        Employee e4 = new Employee();
        e4.setFirstName("Isha");
        e4.setLastName("Kulkarni");
        e4.setEmailId("isha.kulkarni@example.com");

        Employee e5 = new Employee();
        e5.setFirstName("Aditya");
        e5.setLastName("Joshi");
        e5.setEmailId("aditya.joshi@example.com");

        // save all employees
        employeeRepository.save(employee);
        employeeRepository.save(e1);
        employeeRepository.save(e2);
        employeeRepository.save(e3);
        employeeRepository.save(e4);
        employeeRepository.save(e5);
    }
}
