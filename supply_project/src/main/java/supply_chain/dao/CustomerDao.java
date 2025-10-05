package supply_chain.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import supply_chain.entity.Customer;
import supply_chain.entity.Orders;
import supply_chain.repository.CustomerRepository;

@Repository
public class CustomerDao {


    @Autowired
    private CustomerRepository customerRepository;

    // Save customer record
    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    // Get all customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get customer by ID
    public Optional<Customer> getCustomerById(int id) {
        return customerRepository.findById(id);
    }

    // Delete customer by ID
    public void deleteCustomer(int id) {
        customerRepository.deleteById(id);
    }
    
 // Pagination and Sorting
    public Page<Customer> getCustomerByPaginationAndSorting(int pageNumber, int pageSize, String field) {
        return customerRepository.findAll(
                PageRequest.of(pageNumber, pageSize, Sort.by(field).descending())
        );
    }
    
 // Get customer by phone number
    public Optional<Customer> getCustomerByPhone(Long phone) {
        return customerRepository.findByPhone(phone);
    }

    // Get customers by order
    public List<Customer> getCustomersByOrder(Orders order) {
        return customerRepository.findByOrders(order);
    }

}
