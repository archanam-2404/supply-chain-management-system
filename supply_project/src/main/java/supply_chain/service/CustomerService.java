package supply_chain.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import supply_chain.dao.CustomerDao;
import supply_chain.dto.ResponseStructure;
import supply_chain.entity.Customer;
import supply_chain.entity.Orders;
import supply_chain.exception.NoRecordAvailableException;

@Service
public class CustomerService {

    @Autowired
    private CustomerDao customerDao;

    // Save customer
    public ResponseEntity<ResponseStructure<Customer>> saveCustomer(Customer customer) {
        ResponseStructure<Customer> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Customer record saved");
        response.setData(customerDao.saveCustomer(customer));
        return new ResponseEntity<ResponseStructure<Customer>>(response, HttpStatus.CREATED);
    }

    // Fetch all customers
    public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomers() {
        ResponseStructure<List<Customer>> response = new ResponseStructure<>();
        List<Customer> customers = customerDao.getAllCustomers();

        if (customers.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("No records found");
            response.setData(null);
            return new ResponseEntity<ResponseStructure<List<Customer>>>(response, HttpStatus.NOT_FOUND);
        } else {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("All records found");
            response.setData(customers);
            return new ResponseEntity<ResponseStructure<List<Customer>>>(response, HttpStatus.OK);
        }
    }

    // Fetch customer by ID
    public ResponseEntity<ResponseStructure<Customer>> getCustomerById(int id) {
        ResponseStructure<Customer> response = new ResponseStructure<>();
        Optional<Customer> opt = customerDao.getCustomerById(id);

        if (opt.isPresent()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Record Found");
            response.setData(opt.get());
            return new ResponseEntity<ResponseStructure<Customer>>(response, HttpStatus.OK);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Record Not Found");
            response.setData(null);
            return new ResponseEntity<ResponseStructure<Customer>>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Update customer
    public ResponseEntity<ResponseStructure<Customer>> updateCustomer(Customer customer) {
        ResponseStructure<Customer> response = new ResponseStructure<>();
        Optional<Customer> opt = customerDao.getCustomerById(customer.getId());

        if (opt.isPresent()) {
            Customer updatedCustomer = customerDao.saveCustomer(customer);
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Record Updated Successfully");
            response.setData(updatedCustomer);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Customer ID Not Found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Delete customer
    public ResponseEntity<ResponseStructure<String>> deleteCustomer(Integer id) {
        ResponseStructure<String> response = new ResponseStructure<>();
        Optional<Customer> opt = customerDao.getCustomerById(id);

        if (opt.isPresent()) {
            customerDao.deleteCustomer(id);
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Successful Deletion");
            response.setData("Record with id: " + id + " has been deleted");
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("ID is Invalid");
            response.setData("Record with id: " + id + " is not available in database");
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
    
 // Pagination and Sorting
    public ResponseEntity<ResponseStructure<Page<Customer>>> getCustomerByPaginationAndSorting(int pageNumber, int pageSize, String field) {
        Page<Customer> pages = customerDao.getCustomerByPaginationAndSorting(pageNumber, pageSize, field);
        ResponseStructure<Page<Customer>> response = new ResponseStructure<>();

        if (!pages.isEmpty()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Customer records retrieved successfully");
            response.setData(pages);

            return new ResponseEntity<ResponseStructure<Page<Customer>>>(response, HttpStatus.OK);
        } else {
            throw new NoRecordAvailableException("No customer records available");
        }
    }
    
    
 // Get customer by phone number
    public ResponseEntity<ResponseStructure<Customer>> getCustomerByPhone(Long phone) {
        Optional<Customer> opt = customerDao.getCustomerByPhone(phone);
        ResponseStructure<Customer> response = new ResponseStructure<>();

        if (opt.isPresent()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Customer found by phone");
            response.setData(opt.get());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            throw new NoRecordAvailableException("No customer found with phone: " + phone);
        }
    }

    // Get customers by order
    public ResponseEntity<ResponseStructure<List<Customer>>> getCustomersByOrder(Orders order) {
        List<Customer> customers = customerDao.getCustomersByOrder(order);
        ResponseStructure<List<Customer>> response = new ResponseStructure<>();

        if (!customers.isEmpty()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Customers found by order");
            response.setData(customers);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            throw new NoRecordAvailableException("No customers found for this order");
        }
    }

    
    
}
