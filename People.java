import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public abstract class People {
    private String name;
    private String id;
    public People(String name,String id){
        setName(name);
        setId(id);
    }
    public abstract void feedAnimal(Animal animal,FoodWarehouse foodWarehouse,int numberOfMeal,String fileName);
    public abstract void visitAnimal(Animal animal,String fileName);
    public static void writeText(String fileName, String text) {
        //method that prints the operations performed to a text file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(text);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
}

class Personnel extends People{
    public Personnel(String name,String id){
        super(name,id);
    }
    public void feedAnimal(Animal animal,FoodWarehouse foodWarehouse,int numberOfMeal,String fileName){
        //When personnel is going to feed an animal, it calls the eatFood method for that animal
        animal.eatFood(foodWarehouse,numberOfMeal,fileName);
    }
    public void visitAnimal(Animal animal,String fileName){
        //method that prints when staff starts cleaning an animal's habitat and calls the animal's cleaning method
        writeText(fileName,getName()+" started cleaning "+animal.getName()+"'s habitat.");
        animal.cleaningHabitat(fileName);
    }
}
class Visitor extends People{
    public Visitor (String name,String id){
        super(name,id);
    }
    public void feedAnimal(Animal animal,FoodWarehouse foodWarehouse,int numberOfMeal,String fileName){
        //method that throws an exception when a visitor tries to feed an animal
        try{
            throw new FeedingBanException("Error: Visitors do not have the authority to feed animals.");
        } catch (FeedingBanException e){
            writeText(fileName,e.getMessage());
        }
    }
    public void visitAnimal(Animal animal,String fileName){
        //method that prints that the visitor has visited an animal
        writeText(fileName,getName()+" successfully visited "+animal.getName()+".");
    }
}

class FeedingBanException extends Exception{
    //Exception thrown when a visitor tries to feed an animal.
    public FeedingBanException(){}
    public FeedingBanException(String message){
        super((message));
    }
}
