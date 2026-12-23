package employee_crud.data.Controller;

import employee_crud.data.Entity.EmployeeEntity;
import employee_crud.data.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
@SuppressWarnings("NullableProblems")
public class EmployeeController {

    @Autowired
    public EmployeeService service;

    // Logger log = (Logger) LoggerFactory.getLogger(EmployeeController.class);


    @PostMapping
    public ResponseEntity<EmployeeEntity> createEmployee(@Valid @RequestBody EmployeeEntity emp) {


        EmployeeEntity em = service.createEmployee(emp);


        return ResponseEntity.ok(em);
    }

}
