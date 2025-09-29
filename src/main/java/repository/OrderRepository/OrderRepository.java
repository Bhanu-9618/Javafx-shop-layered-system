package repository.OrderRepository;

import javafx.collections.ObservableList;
import model.Order;

public interface OrderRepository {
    void PlaceOrder(String orderid, String orderdate, String custid);
    void UpdateOrder(String orderid, String orderdate, String custid);
    void DeleteOrder(String orderid);
    void ViewOrders(ObservableList<Order> orderInfos);
}
