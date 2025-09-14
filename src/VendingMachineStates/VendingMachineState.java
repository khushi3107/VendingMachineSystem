package VendingMachineStates;

public interface VendingMachineState {

    public String getStateName();
    VendingMachineState next(VendingMachineContext context);
}
