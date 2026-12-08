package ma.osmghira.demomvc;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class DemoMvcApplication {

    public static void main(String[] args) {

        SpringApplication.run(DemoMvcApplication.class, args);
    }
    @Bean
    public CommandLineRunner commandeLineRunner(PatientRepository repo){
        return args->{
            //==========
            Patient p1= new Patient();
            p1.setName("omar");
            p1.setSick(true);
            p1.setBirthDate(LocalDate.of(1999,12,13));
            p1.setScore(87);
            repo.save(p1);
            //=========
            Patient p2= new Patient();
            p2.setName("omaima");
            p2.setSick(true);
            p2.setBirthDate(LocalDate.of(1998,1,19));
            p2.setScore(7);
            repo.save(p2);
            //=========
            Patient p3= new Patient();
            p3.setName("ali");
            p3.setSick(false);
            p3.setBirthDate(LocalDate.of(2005,12,13));
            p3.setScore(20);
            repo.save(p3);
            //=========
            Patient p4= new Patient();
            p4.setName("samira");
            p4.setSick(true);
            p4.setBirthDate(LocalDate.of(2008,12,13));
            p4.setScore(17);
            repo.save(p4);
            //=========

        };
    }

}
