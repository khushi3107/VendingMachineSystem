package VendingMachineStates.ConcreteStates;

import VendingMachineStates.VendingMachineContext;
import VendingMachineStates.VendingMachineState;

public class OutOfStockState implements VendingMachineState {
    @Override
    public String getStateName() {
        return "Out of Stock";
    }

    @Override
    public VendingMachineState next(VendingMachineContext context) {
        if(context.getInventory().hasItems())
            return new IdleState();
        return this;
    }
}
