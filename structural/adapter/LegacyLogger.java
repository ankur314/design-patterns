package structural.adapter;

public class LegacyLogger implements ILegacyLogger {

    @Override
    public void log(String message, int level) {
        System.out.println("Legacy logger | " + level + " -> " + message);
    }
}
