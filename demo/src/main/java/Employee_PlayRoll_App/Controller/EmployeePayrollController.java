package Employee_PlayRoll_App.Controller;

import Employee_PlayRoll_App.Dto.Dto_Class;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeePayrollController {

    @GetMapping
    public String getEmployee() {
        return "Get Employee Payroll Data";
    }

    @PostMapping
    public String addEmployee(@RequestBody Dto_Class.EmployeePayrollDTO dto) {
        return "Added Employee : " + dto.getName() +
                " Salary : " + dto.getSalary();
    }

    @PutMapping
    public String updateEmployee(@RequestBody Dto_Class.EmployeePayrollDTO dto) {
        return "Updated Employee : " + dto.getName() +
                " Salary : " + dto.getSalary();
    }

    @DeleteMapping("/{name}")
    public String deleteEmployee(@PathVariable String name) {
        return "Deleted Employee : " + name;
    }
}