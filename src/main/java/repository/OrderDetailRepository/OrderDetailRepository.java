package repository.OrderDetailRepository;

import javafx.collections.ObservableList;
import model.OrderDetail;

public interface OrderDetailRepository {
    void AddOrderdetail(String orderid, String itemcode, String orderqty, String discount);
    void UpdateOrderdetail(String orderid, String itemcode, String orderqty, String discount);
    void DeleteOrderdetail(String orderid, String itemcode);
    void ViewOrderdetail(ObservableList<OrderDetail> orderdetailInfos);
}
