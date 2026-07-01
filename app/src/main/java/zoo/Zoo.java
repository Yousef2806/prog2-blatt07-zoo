package zoo;

import zoo.animal.Animal;
import zoo.animal.Mammal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.logging.Logger;

public class Zoo {

    private static final Logger LOGGER = Logger.getLogger(Zoo.class.getName());

    private final List<Enclosure<? extends Animal>> enclosures = new ArrayList<>();

    public void addEnclosure(Enclosure<? extends Animal> enclosure) {

        LOGGER.info("addEnclosure called: " + enclosure.getName());

        enclosures.add(enclosure);

        LOGGER.fine("Enclosure added. Total enclosures: " + enclosures.size());
    }

    public List<Enclosure<? extends Animal>> getEnclosures() {

        LOGGER.info("getEnclosures called");

        LOGGER.fine("Returning " + enclosures.size() + " enclosures");

        return List.copyOf(enclosures);
    }

    public Enclosure<? extends Animal> findEnclosureByName(String name) {

        LOGGER.info("findEnclosureByName called: " + name);

        Enclosure<? extends Animal> enclosure = enclosures.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst()
                .orElse(null);

        if (enclosure == null) {
            LOGGER.warning("No enclosure found with name: " + name);
        } else {
            LOGGER.fine("Found enclosure: " + enclosure.getName());
        }

        return enclosure;
    }

    public List<Animal> getAllAnimals() {

        LOGGER.info("getAllAnimals called");

        List<Animal> animals = enclosures.stream()
                .flatMap(enclosure -> enclosure.getInhabitants().stream())
                .map(animal -> (Animal) animal)
                .toList();

        LOGGER.fine("Returning " + animals.size() + " animals");

        return animals;
    }

    public List<Mammal> getAllMammals() {

        LOGGER.info("getAllMammals called");

        List<Mammal> mammals = getAllAnimals().stream()
                .filter(Mammal.class::isInstance)
                .map(Mammal.class::cast)
                .toList();

        LOGGER.fine("Returning " + mammals.size() + " mammals");

        return mammals;
    }

    public List<Animal> getAnimalsByPredicate(Predicate<Animal> predicate) {

        LOGGER.info("getAnimalsByPredicate called");

        List<Animal> animals = getAllAnimals().stream()
                .filter(predicate)
                .toList();

        LOGGER.fine("Predicate matched " + animals.size() + " animals");

        return animals;
    }

    public Map<Class<?>, Long> countAnimalsByType() {

        LOGGER.info("countAnimalsByType called");

        Map<Class<?>, Long> result = getAllAnimals().stream()
                .collect(Collectors.groupingBy(
                        Object::getClass,
                        Collectors.counting()
                ));

        LOGGER.fine("Found " + result.size() + " different animal types");

        return result;
    }

    public List<Enclosure<? extends Animal>> getOvercrowdedEnclosures(int maxAnimals) {

        LOGGER.info("getOvercrowdedEnclosures called: maxAnimals = " + maxAnimals);

        if (maxAnimals < 0) {
            LOGGER.severe("Invalid value: maxAnimals must not be negative.");
            throw new IllegalArgumentException("maxAnimals must not be negative");
        }

        List<Enclosure<? extends Animal>> result = enclosures.stream()
                .filter(enclosure -> enclosure.getInhabitants().size() > maxAnimals)
                .toList();

        LOGGER.fine("Found " + result.size() + " overcrowded enclosures");

        return result;
    }

    public String summary() {

        LOGGER.info("summary called");

        long animalCount = getAllAnimals().size();

        String typeSummary = getAllAnimals().stream()
                .collect(Collectors.groupingBy(
                        animal -> animal.getClass().getSimpleName(),
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .map(entry -> entry.getValue() + " " + entry.getKey())
                .collect(Collectors.joining(", "));

        String result = "Zoo mit " + enclosures.size()
                + " Gehegen und " + animalCount
                + " Tieren: " + typeSummary;

        LOGGER.fine("Summary created: " + result);

        return result;
    }
}