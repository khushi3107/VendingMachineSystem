import CommonEnum.Coin;
import CommonEnum.ItemType;
import UtilityClasses.Inventory;
import UtilityClasses.Item;
import UtilityClasses.ItemShelf;
import VendingMachineStates.VendingMachineContext;

public class Main {
    public static void main(String[] args) {
        VendingMachineContext context = new VendingMachineContext();

        System.out.println("Filling up the vending machine");
        fillUpVendingMachine(context);
        System.out.println("Display items available in vending machine");
        displayVendingMachine(context);
        System.out.println("Adding coins");
        context.insertCoin(Coin.FIVE_RUPEES);
        context.insertCoin(Coin.FIVE_RUPEES);
        System.out.println("Selecting a product");
        context.clickOnSelectProduct(102);
        System.out.println("Product dispensed");
        displayVendingMachine(context);
    }

    public static void fillUpVendingMachine(VendingMachineContext context){

        for(int i=0;i<10;i++){
            Item newItem = null;
            int code = 101+i;
            if(i>=0 && i<5){
                newItem = new Item(ItemType.CAKE,5);
            }
            else if(i>=5){
                newItem = new Item(ItemType.COKE,10);
            }

            for(int j=0;j<3;j++){
                context.updateInventory(newItem, code);
            }
        }
        System.out.println("Vending machine stocked successfully");
    }

    public static void displayVendingMachine(VendingMachineContext context){
        Inventory inventory = context.getInventory();
        for(ItemShelf shelf : inventory.getVendingMachine()){
            if(!shelf.isOutofStock()){
                System.out.println("Item = " + shelf.getItemList().getFirst().getType() + "," + shelf.getItemList().size());
            }
        }
    }

}