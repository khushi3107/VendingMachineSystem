package VendingMachineStates.ConcreteStates;

import VendingMachineStates.VendingMachineContext;
import VendingMachineStates.VendingMachineState;

public class DispenseState implements VendingMachineState {
    @Override
    public String getStateName() {
        return "";
    }

    @Override
    public VendingMachineState next(VendingMachineContext context) {
        if(!context.getInventory().hasItems())
            return new OutOfStockState();
        else if(context.getCurrentState() instanceof DispenseState)
            return new IdleState();
        return this;
    }
}
