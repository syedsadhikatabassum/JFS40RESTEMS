package com.rest.ems.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.rest.ems.entity.Employee;
import com.rest.ems.service.EmployeeService;
@RestController
@RequestMapping("/ems/api")
public class EmployeeController {
     private EmployeeService service;
	 public EmployeeController(EmployeeService service) {
		super();
		this.service = service;
	 }
	 @PostMapping
    	 public ResponseEntity<?> saveEmployee(@RequestBody Employee employee){
		 Employee emp =service.saveEmployee(employee);
		 if(emp != null) {
			return new ResponseEntity<>("Employee is saved successfully.........",HttpStatus.ACCEPTED) ;
		 }else {
				return new ResponseEntity<>("Error in saving employee.........",HttpStatus.BAD_REQUEST) ;
		 }
	 }
	 @GetMapping
	 public ResponseEntity<?> fetchAllData(){
		 List<Employee> empList = service.fetchAllData();
		 if(empList.isEmpty()) {
			 return new ResponseEntity<>("No data found",HttpStatus.NO_CONTENT);
		 }else {
			 return new ResponseEntity<>(empList,HttpStatus.FOUND);
		 }
	 }
	 @GetMapping("{id}")
	 public ResponseEntity<?> searchEmployee(@PathVariable Integer id){
		 Employee obj = service.searchEmployee(id);
		 if(obj.getId() != null) {
			 return new ResponseEntity<>(obj,HttpStatus.FOUND);
		 }else {
			 return new ResponseEntity<>("invalid id.........",HttpStatus.BAD_REQUEST);
		 }
	 }
	 @PutMapping
	 public ResponseEntity<?> updateEmployee(@RequestBody Employee employee){
		 Employee obj = service.searchEmployee(employee.getId());
		 if(obj.getId() != null) {
			 service.saveEmployee(employee);
			 return new ResponseEntity<>("Updated successfully.........",HttpStatus.FOUND);
		 }else {
			 return new ResponseEntity<>("invalid id.........",HttpStatus.BAD_REQUEST);
		 }
	 }
	 @DeleteMapping("{id}")
	 public ResponseEntity<?> deleteEmployee(@PathVariable Integer id){
		 Employee obj = service.searchEmployee(id);
		 if(obj.getId() != null) {
			 service.deleteEmployee(id);
			 return new ResponseEntity<>("Deleted successfully.........",HttpStatus.FOUND);
		 }else {
			 return new ResponseEntity<>("invalid id.........",HttpStatus.BAD_REQUEST);
		 }
	 }
	 
 }

