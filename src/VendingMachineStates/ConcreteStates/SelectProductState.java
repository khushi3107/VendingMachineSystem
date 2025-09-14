package VendingMachineStates.ConcreteStates;

import VendingMachineStates.VendingMachineContext;
import VendingMachineStates.VendingMachineState;

public class SelectProductState implements VendingMachineState {
    @Override
    public String getStateName() {
        return "";
    }

    @Override
    public VendingMachineState next(VendingMachineContext context) {
        if(!context.getInventory().hasItems())
            return new OutOfStockState();
        else if(context.getCoinList().isEmpty())
            return new IdleState();
        else if(context.getSelectedItemCode()>0)
            return new DispenseState();
        return this;
    }
}
