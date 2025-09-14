package VendingMachineStates.ConcreteStates;

import VendingMachineStates.VendingMachineContext;
import VendingMachineStates.VendingMachineState;

public class HasMoneyState implements VendingMachineState {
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
        else
            return new SelectProductState();
    }
}
