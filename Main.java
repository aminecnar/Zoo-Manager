
import java.util.List;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please specify the path to the file to read.");
            return;
        }
        List<String[]> animalList = InputReader.readText(args[0]);
        List<String[]> peopleList = InputReader.readText(args[1]);
        List<String[]> foodList = InputReader.readText(args[2]);
        List<String[]> commmandsList = InputReader.readText(args[3]);
        String fileName=args[4];
        ZooManagementSystem zoo =new ZooManagementSystem();
        zoo.animalMaker(animalList,fileName);
        zoo.personMaker(peopleList,fileName);
        FoodWarehouse foodStock=zoo.foodWarehouseMaker(foodList,fileName);
        zoo.executeCommands(commmandsList,fileName,foodStock);

    }
}