package net.minecraftforge.eventbus.api;

public class Event {
    public enum Result {
        DENY
    }

    public void setResult(Result result) {
    }

    public void setCanceled(boolean canceled) {
    }
}
