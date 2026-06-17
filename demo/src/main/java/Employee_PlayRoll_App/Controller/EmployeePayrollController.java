package Employee_PlayRoll_App.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeePayrollController {

    @GetMapping
    public String getEmployee() {
        return "Get Employee Payroll Data";
    }

}