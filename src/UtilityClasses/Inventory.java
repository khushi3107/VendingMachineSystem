package UtilityClasses;

public class Inventory {
    ItemShelf[] vendingMachine;

    public Inventory(int shelfCount){
        vendingMachine = new ItemShelf[shelfCount];
        initialiseVendingMachine();
    }

    public ItemShelf[] getVendingMachine() {
        return vendingMachine;
    }

    public void setVendingMachine(ItemShelf[] vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    private void initialiseVendingMachine() {
        int startCode = 101;
        for (int i = 0; i < vendingMachine.length; i++) {
            vendingMachine[i] = new ItemShelf(startCode);
            startCode++;
        }
    }

    public Item getItem(int itemCode){
        for(int i=0;i<vendingMachine.length;i++){
            ItemShelf shelf = vendingMachine[i];
            if(shelf.getCode()==itemCode)
                return shelf.getItemList().getFirst();
        }
        return null;
    }

    private ItemShelf getItemShelfById(int itemCode){
        for(ItemShelf shelf : vendingMachine){
            if(shelf.getCode() == itemCode)
                return shelf;
        }
        return null;
    }
    private void updateSoldOut(int itemCode){
        ItemShelf shelf = getItemShelfById(itemCode);
        assert shelf != null;
        if(shelf.getItemList().isEmpty())
            shelf.setOutofStock(true);
    }

    public void removeItem(int itemCode){
        ItemShelf shelf = getItemShelfById(itemCode);
        assert shelf != null;
        shelf.getItemList().removeLast();
        updateSoldOut(itemCode);
    }

    public boolean hasItems(){
        for(ItemShelf shelf : vendingMachine){
            if(!shelf.getItemList().isEmpty())
                return true;
        }
        return false;
    }

    public void addItem(Item newItem , int code){
        ItemShelf shelf = getItemShelfById(code);
        if(shelf!=null)
            shelf.addItem(newItem);
        else
            System.out.println("Error in adding item to shelf");
    }
}
