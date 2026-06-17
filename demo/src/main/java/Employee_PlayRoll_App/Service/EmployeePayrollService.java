package Employee_PlayRoll_App.Service;

import Employee_PlayRoll_App.Dto.Dto_Class;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeePayrollService {

	private final List<Dto_Class> employeeList = new ArrayList<>();

	public List<Dto_Class> getEmployeeData() {
		return employeeList;
	}

	public Dto_Class createEmployee(Dto_Class employeeDTO) {
		employeeList.add(employeeDTO);
		return employeeDTO;
	}

	public Dto_Class updateEmployee(Dto_Class employeeDTO) {
		for (Dto_Class employee : employeeList) {
			if (employee.getName().equals(employeeDTO.getName())) {
				employee.setSalary(employeeDTO.getSalary());
				return employee;
			}
		}
		return null;
	}

	public String deleteEmployee(String name) {
		employeeList.removeIf(emp -> emp.getName().equals(name));
		return "Deleted Employee : " + name;
	}
}