package ma.osmghira.demomvc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
@Controller
public class PatientController {
    @Autowired
    private PatientRepository repo;
    @GetMapping(path="/index")
    public String showListPatientInTable(Model model){
        List<Patient> p=repo.findAll();
        model.addAttribute("patients",p);
        return "patientsList";
    }
}
