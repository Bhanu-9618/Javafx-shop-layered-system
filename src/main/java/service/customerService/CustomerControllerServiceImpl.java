package service.customerService;

import javafx.collections.ObservableList;
import model.Customer;
import repository.customerRepository.CustomerRepository;
import repository.customerRepository.CustomerRepositoryImpl;

import java.time.LocalDate;

public class CustomerControllerServiceImpl implements CustomerControllerService {

    CustomerRepository customerRepository = new CustomerRepositoryImpl();

    @Override
    public void AddCustomer(String custid ,String title, String name,LocalDate dob,String salary,String address, String city,String province, String postalcode){
        customerRepository.AddCustomer(custid , title,  name, dob, salary, address, city, province, postalcode);

    }

    @Override
    public void UpdateCustomer(String custid ,String title, String name,LocalDate dob,String salary,String address, String city,String province, String postalcode){
        customerRepository.UpdateCustomer(custid , title,  name, dob, salary, address, city, province, postalcode);
    }

    @Override
    public void DeleteCustomer(String custid){
        customerRepository.DeleteCustomer(custid);
    }

    @Override
    public void ViewCustomers(ObservableList<Customer> customerInfos ){
        customerRepository.ViewCustomers(customerInfos);
    }
}
