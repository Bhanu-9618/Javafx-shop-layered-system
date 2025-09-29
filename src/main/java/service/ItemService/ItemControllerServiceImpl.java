package service.ItemService;

import javafx.collections.ObservableList;
import model.Item;
import repository.ItemRepository.ItemRepository;
import repository.ItemRepository.ItemRepositoryImpl;

public class ItemControllerServiceImpl implements ItemControllerService {

    ItemRepository itemRepository = new ItemRepositoryImpl();

    @Override
    public void AddItem(String itemcode , String description, String packsize, String unitprice, String qtyonhand){

        itemRepository.AddItem(itemcode,description,packsize,unitprice,qtyonhand);
    }

    @Override
    public void UpdateItem(String itemcode , String description, String packsize, String unitprice, String qtyonhand){

        itemRepository.UpdateItem(itemcode,description,packsize,unitprice,qtyonhand);
    }

    @Override
    public void DeleteItem(String itemcode){

        itemRepository.DeleteItem(itemcode);
    }

    @Override
    public void ViewItems(ObservableList<Item> itemInfos){

        itemRepository.ViewItems(itemInfos);
    }
}
