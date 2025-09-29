package service.OrderService;

import javafx.collections.ObservableList;
import model.Order;
import repository.OrderRepository.OrderRepository;
import repository.OrderRepository.OrderRepositoryImpl;

public class OrderControllerServiceImpl implements OrderControllerService {

    OrderRepository orderRepository = new OrderRepositoryImpl();

    @Override
    public void PlaceOrder(String orderid, String orderdate, String custid) {

        orderRepository.PlaceOrder(orderid,orderdate,custid);
    }

    @Override
    public void UpdateOrder(String orderid, String orderdate, String custid) {

        orderRepository.UpdateOrder(orderid,orderdate,custid);
    }

    @Override
    public void DeleteOrder(String orderid) {

       orderRepository.DeleteOrder(orderid);
    }

    @Override
    public void ViewOrders(ObservableList<Order> orderInfos) {

      orderRepository.ViewOrders(orderInfos);
    }
}
