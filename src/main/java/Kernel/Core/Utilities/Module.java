package Kernel.Core.Utilities;

public interface Module {
    String getName();
    void enable();
    void disable();
    boolean isEnabled();
}