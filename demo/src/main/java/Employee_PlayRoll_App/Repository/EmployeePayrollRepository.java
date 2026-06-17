package Employee_PlayRoll_App.Repository;


import Employee_PlayRoll_App.Model.EmployeePayrollData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeePayrollRepository
        extends JpaRepository<EmployeePayrollData, Integer> {
}