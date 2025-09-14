package VendingMachineStates.ConcreteStates;

import VendingMachineStates.VendingMachineContext;
import VendingMachineStates.VendingMachineState;

public class IdleState implements VendingMachineState {
    @Override
    public String getStateName() {
        return "Idle State";
    }

    @Override
    public VendingMachineState next(VendingMachineContext context) {
        if(!context.getInventory().hasItems())
            return new OutOfStockState();
        else if(!context.getCoinList().isEmpty())
            return new HasMoneyState();
        return this;
    }
}
