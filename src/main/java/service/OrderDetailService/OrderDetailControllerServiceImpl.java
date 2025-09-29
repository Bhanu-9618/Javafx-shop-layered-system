package service.OrderDetailService;

import javafx.collections.ObservableList;
import model.OrderDetail;
import repository.OrderDetailRepository.OrderDetailRepository;
import repository.OrderDetailRepository.OrderDetailRepositoryImpl;

public class OrderDetailControllerServiceImpl implements OrderDetailControllerService {

    OrderDetailRepository orderDetailRepository = new OrderDetailRepositoryImpl();

    @Override
    public void AddOrderdetail(String orderid, String itemcode, String orderqty, String discount) {

        orderDetailRepository.AddOrderdetail(orderid,itemcode,orderqty,discount);
    }

    @Override
    public void UpdateOrderdetail(String orderid, String itemcode, String orderqty, String discount) {

        orderDetailRepository.UpdateOrderdetail(orderid,itemcode,orderqty,discount);
    }

    @Override
    public void DeleteOrderdetail(String orderid, String itemcode) {

        orderDetailRepository.DeleteOrderdetail(orderid,itemcode);
    }

    @Override
    public void ViewOrderdetail(ObservableList<OrderDetail> orderdetailInfos) {

        orderDetailRepository.ViewOrderdetail(orderdetailInfos);
    }
}
