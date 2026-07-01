package zoo;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DemoMain {

    public static void main(String[] args) {
        Logger logger = Logger.getLogger(Zoo.class.getName());

        logger.setUseParentHandlers(false);
        logger.setLevel(Level.FINE);

        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.FINE);

        logger.addHandler(handler);

        Zoo zoo = new Zoo();

        zoo.summary();
        zoo.findEnclosureByName("Aquarium 1");
    }
}