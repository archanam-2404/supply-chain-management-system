	package supply_chain.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import supply_chain.dto.ResponseStructure;
import supply_chain.entity.Customer;
import supply_chain.entity.Orders;
import supply_chain.service.CustomerService;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

	@Autowired
    private CustomerService customerService;

    // Save customer
    @PostMapping
    public ResponseEntity<ResponseStructure<Customer>> saveCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }

    // Fetch all customers
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // Fetch customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Customer>> getCustomerById(@PathVariable Integer id) {
        return customerService.getCustomerById(id);
    }

    // Update customer
    @PutMapping
    public ResponseEntity<ResponseStructure<Customer>> updateCustomer(@RequestBody Customer customer) {
        return customerService.updateCustomer(customer);
    }

    // Delete customer
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteCustomer(@PathVariable Integer id) {
        return customerService.deleteCustomer(id);
    }
    
 // Pagination and Sorting
    @GetMapping("/page/{pageNumber}/{pageSize}/{field}")
    public ResponseEntity<ResponseStructure<Page<Customer>>> getCustomerByPaginationAndSorting(
            @PathVariable int pageNumber,
            @PathVariable int pageSize,
            @PathVariable String field) {
        return customerService.getCustomerByPaginationAndSorting(pageNumber, pageSize, field);
    }
    
 // Get customer by phone number
    @GetMapping("/phone/{phone}")
    public ResponseEntity<ResponseStructure<Customer>> getCustomerByPhone(@PathVariable Long phone) {
        return customerService.getCustomerByPhone(phone);
    }

    // Get customers by order
    @PostMapping("/byOrder")
    public ResponseEntity<ResponseStructure<List<Customer>>> getCustomersByOrder(@RequestBody Orders order) {
        return customerService.getCustomersByOrder(order);
    }
}
