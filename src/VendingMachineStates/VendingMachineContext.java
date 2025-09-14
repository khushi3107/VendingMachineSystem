package VendingMachineStates;

import CommonEnum.Coin;
import UtilityClasses.Inventory;
import UtilityClasses.Item;
import VendingMachineStates.ConcreteStates.DispenseState;
import VendingMachineStates.ConcreteStates.HasMoneyState;
import VendingMachineStates.ConcreteStates.IdleState;
import VendingMachineStates.ConcreteStates.SelectProductState;

import java.util.ArrayList;
import java.util.List;

public class VendingMachineContext {
    VendingMachineState currentState;
    Inventory inventory;
    List<Coin> coinList;
    int selectedItemCode;

    public VendingMachineContext(){
        this.coinList = new ArrayList<>();
        this.currentState = new IdleState();
        this.inventory = new Inventory(10);
    }

    public int getSelectedItemCode() {
        return selectedItemCode;
    }

    public void setSelectedItemCode(int selectedItemCode) {
        this.selectedItemCode = selectedItemCode;
    }

    public VendingMachineState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(VendingMachineState currentState) {
        this.currentState = currentState;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public List<Coin> getCoinList() {
        return coinList;
    }

    public void setCoinList(List<Coin> coinList) {
        this.coinList = coinList;
    }

    public void advance(){
        VendingMachineState nextState = currentState.next(this);
        currentState = nextState;
        System.out.println("Transitioned to state = " + currentState.getStateName());
    }

    public void insertCoin(Coin coin){
        if(currentState instanceof IdleState || currentState instanceof HasMoneyState){
            coinList.add(coin);
            advance();
        }
    }

    public void clickOnSelectProduct(int itemCode){
        if(currentState instanceof HasMoneyState || currentState instanceof SelectProductState){
            selectProduct(itemCode);
            advance();
        }
    }

    public void updateInventory(int itemCode){

    }

    public void selectProduct(int itemCode){
        Item item = inventory.getItem(itemCode);
        int amount = getTotalBalance();

        if(item.getPrice() <= amount){
            this.selectedItemCode = itemCode;
            advance();
            dispenseItem();
        }
        else
            System.out.println("Insufficient balance");
    }

    public void dispenseItem(){
        if(currentState instanceof DispenseState) {
            System.out.println("Dispensing selected item");
            inventory.removeItem(selectedItemCode);
            advance();
            setSelectedItemCode(0);
            setCoinList(new ArrayList<>());
        }
    }

    private int getTotalBalance(){
        int sum=0;
        for(Coin coin : coinList){
            sum+=coin.getValue();
        }
        return sum;
    }

    public void updateInventory(Item item , int code){
        if(currentState instanceof IdleState){
            inventory.addItem(item, code);
        }
        else
            System.out.println("error in updating inventory");
    }
}
