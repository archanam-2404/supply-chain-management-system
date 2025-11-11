package supply_chain.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import supply_chain.entity.Customer;

import supply_chain.dao.OrdersDao;
import supply_chain.dto.ResponseStructure;
import supply_chain.entity.Customer;
import supply_chain.entity.Orders;
import supply_chain.entity.Product;
import supply_chain.exception.NoRecordAvailableException;
import supply_chain.repository.CustomerRepository;
import supply_chain.repository.ProductRepository;

@Service
public class OrdersService {

	@Autowired
    private OrdersDao ordersDao;

	@Autowired
    private CustomerRepository customerRepository;
	
	@Autowired
    private ProductRepository productRepository;
	
    // Save order
    public ResponseEntity<ResponseStructure<Orders>> saveOrders(Orders orders) {
    	Optional<Customer> optCustomer = customerRepository.findById(orders.getCustomer().getId());
        if (optCustomer.isPresent()) {
            orders.setCustomer(optCustomer.get());
        } else {
            throw new RuntimeException("Customer not found with id: " + orders.getCustomer().getId());
        }


		 if (orders.getProducts() != null && !orders.getProducts().isEmpty()) 
		 {
			 List<Product> managedProducts = new ArrayList<>();
		     for (Product p : orders.getProducts()) 
		     {
		    	 Optional<Product> optProduct = productRepository.findById(p.getId());
		         if (optProduct.isPresent()) 
		         {
		        	 managedProducts.add(optProduct.get());
		         } 
		         else 
		         {
		        	 throw new RuntimeException("Product not found with id: " + p.getId());
		         }
		     }
		     orders.setProducts(managedProducts);
		 }
        ResponseStructure<Orders> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Order record saved");
        response.setData(ordersDao.saveOrders(orders));
        return new ResponseEntity<ResponseStructure<Orders>>(response, HttpStatus.CREATED);
    }

    // Fetch all orders
    public ResponseEntity<ResponseStructure<List<Orders>>> getAllOrders() {
        ResponseStructure<List<Orders>> response = new ResponseStructure<>();
        List<Orders> orders = ordersDao.getAllOrders();

        if (orders.isEmpty()) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("No records found");
            response.setData(null);
            return new ResponseEntity<ResponseStructure<List<Orders>>>(response, HttpStatus.NOT_FOUND);
        } else {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("All records found");
            response.setData(orders);
            return new ResponseEntity<ResponseStructure<List<Orders>>>(response, HttpStatus.OK);
        }
    }

    // Fetch order by ID
    public ResponseEntity<ResponseStructure<Orders>> getOrdersById(int id) {
        ResponseStructure<Orders> response = new ResponseStructure<>();
        Optional<Orders> opt = ordersDao.getOrdersById(id);

        if (opt.isPresent()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Record Found");
            response.setData(opt.get());
            return new ResponseEntity<ResponseStructure<Orders>>(response, HttpStatus.OK);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Record Not Found");
            response.setData(null);
            return new ResponseEntity<ResponseStructure<Orders>>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Update order
    public ResponseEntity<ResponseStructure<Orders>> updateOrders(Orders orders) {
        ResponseStructure<Orders> response = new ResponseStructure<>();
        Optional<Orders> opt = ordersDao.getOrdersById(orders.getId());

        if (opt.isPresent()) {
            Orders updatedOrder = ordersDao.saveOrders(orders);
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Record Updated Successfully");
            response.setData(updatedOrder);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Order ID Not Found");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // Delete order
    public ResponseEntity<ResponseStructure<String>> deleteOrders(Integer id) {
        ResponseStructure<String> response = new ResponseStructure<>();
        Optional<Orders> opt = ordersDao.getOrdersById(id);

        if (opt.isPresent()) {
            ordersDao.deleteOrders(id);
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
    
    
    // Get order by tracking number
    public ResponseEntity<ResponseStructure<Orders>> getOrderByTrackingNumber(String trackingNumber) {
        Optional<Orders> opt = ordersDao.getOrderByTrackingNumber(trackingNumber);
        ResponseStructure<Orders> response = new ResponseStructure<>();

        if (opt.isPresent()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Order found by tracking number");
            response.setData(opt.get());
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            throw new NoRecordAvailableException("No order found with tracking number: " + trackingNumber);
        }
    }

    // Get orders with amount greater than
    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersWithAmount(Double totalAmount) {
        List<Orders> orders = ordersDao.getOrdersWithAmount(totalAmount);
        ResponseStructure<List<Orders>> response = new ResponseStructure<>();

        if (!orders.isEmpty()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Orders fetched with total amount greater than " + totalAmount);
            response.setData(orders);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            throw new NoRecordAvailableException("No orders found with amount greater than " + totalAmount);
        }
    }

    // Get orders by status
    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersByStatus(String status) {
        List<Orders> orders = ordersDao.getOrdersByStatus(status);
        ResponseStructure<List<Orders>> response = new ResponseStructure<>();

        if (!orders.isEmpty()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Orders fetched with status: " + status);
            response.setData(orders);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            throw new NoRecordAvailableException("No orders found with status: " + status);
        }
    }

    // Get orders by customer
    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersByCustomer(Customer customer) {
        List<Orders> orders = ordersDao.getOrdersByCustomer(customer);
        ResponseStructure<List<Orders>> response = new ResponseStructure<>();

        if (!orders.isEmpty()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Orders fetched for customer: " + customer.getName());
            response.setData(orders);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            throw new NoRecordAvailableException("No orders found for this customer");
        }
    }
}
