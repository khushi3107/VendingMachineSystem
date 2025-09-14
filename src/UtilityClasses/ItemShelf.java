package UtilityClasses;

import java.util.ArrayList;
import java.util.List;

public class ItemShelf {
    int code;
    List<Item> itemList;
    boolean isOutofStock;

    public ItemShelf(int code){
        this.code = code;
        this.itemList = new ArrayList<>();
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public List<Item> getItemList() {
        return itemList;
    }

    public void setItemList(List<Item> itemList) {
        this.itemList = itemList;
    }

    public boolean isOutofStock() {
        return isOutofStock;
    }

    public void setOutofStock(boolean outofStock) {
        isOutofStock = outofStock;
    }

    public void addItem(Item item){
        this.itemList.add(item);
    }
}
