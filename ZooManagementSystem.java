import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ZooManagementSystem {
    List<Animal> animalsList=new ArrayList<>();
    List<People> personsList = new ArrayList<>();

    private final String lionName = "Lion";
    private final String elephantName = "Elephant";
    private final String penguinName = "Penguin";
    private final String chimpanzeeName = "Chimpanzee";

    public void animalMaker(List<String []> list,String fileName){
        /*method that generates animal objects according to the type of animal and assigns the necessary properties*/
        writeText(fileName,"***********************************");
        writeText(fileName,"***Initializing Animal information***");
        for (String[] row:list){
            String type = row[0];
            String name = row[1];
            int age = Integer.parseInt(row[2]);

            if(type.equals(lionName)){
                Lion lion =new Lion(name,age);
                animalsList.add(lion);
                writeText(fileName,"Added new Lion with name "+row[1]+" aged "+row[2]+".");
            } else if(type.equals(elephantName)){
                Elephant elephant = new Elephant(name,age);
                animalsList.add(elephant);
                writeText(fileName,"Added new Elephant with name "+row[1]+" aged "+row[2]+".");
            } else if(type.equals(penguinName)){
                Penguin penguin = new Penguin(name,age);
                animalsList.add(penguin);
                writeText(fileName,"Added new Penguin with name "+row[1]+" aged "+row[2]+".");
            } else if(type.equals(chimpanzeeName)){
                Chimpanzee chimpanzee = new Chimpanzee(name,age);
                animalsList.add(chimpanzee);
                writeText(fileName,"Added new Chimpanzee with name "+row[1]+" aged "+row[2]+".");
            }
        }
    }
    public void personMaker(List<String[]> list,String fileName){
        /* method that derives person objects according to their types and assigns the necessary properties */
        writeText(fileName,"***********************************");
        writeText(fileName,"***Initializing Visitor and Personnel information***");
        for (String[] row:list){
            String type = row[0];
            String name = row[1];
            String id = row[2];

            if(type.equals("Personnel")){
                Personnel personnel = new Personnel(name,id);
                personsList.add(personnel);
                writeText(fileName,"Added new Personnel with id "+row[2]+" and name "+row[1]+".");
            } else if(type.equals("Visitor")){
                Visitor visitor = new Visitor(name,id);
                personsList.add(visitor);
                writeText(fileName,"Added new Visitor with id "+row[2]+" and name "+row[1]+".");
            }
        }
    }
    public FoodWarehouse foodWarehouseMaker(List<String[]> list,String fileName){
        /*method that generates a food storage object and assigns information about the amount of food in the zoo.*/
        FoodWarehouse foodWarehouse = new FoodWarehouse();
        writeText(fileName,"***********************************");
        writeText(fileName,"***Initializing Food Stock***");
        for (String[] row:list){
            String type = row[0];
            double mealCount = Double.parseDouble(row[1]);

            if (type.equals("Meat")){
                foodWarehouse.setMeat(mealCount);
                writeText(fileName,String.format("There are %.3f kg of Meat in stock",foodWarehouse.getMeat()));
            } else if(type.equals("Fish")){
                foodWarehouse.setFish(mealCount);
                writeText(fileName,String.format("There are %.3f kg of Fish in stock",foodWarehouse.getFish()));
            }else if(type.equals("Plant")){
                foodWarehouse.setPlant(mealCount);
                writeText(fileName,String.format("There are %.3f kg of Plant in stock",foodWarehouse.getPlant()));
            }
        }
        return foodWarehouse;
    }

    public void executeCommands(List<String[]> commandList,String fileName,FoodWarehouse foodStock)
    {
          /*method that executes the commands in the command lists in order.*/
        for (String[] row: commandList){
            String orderType =  row[0];
            if (orderType.equals("List Food Stock")){
                listFoodStock(foodStock,fileName);
            } else if(orderType.equals("Feed Animal")){
                feedAnimalCommand(row,foodStock,personsList,animalsList,fileName);
            }else if(orderType.equals("Animal Visitation")){
                visitAnimalCommand(row,personsList,animalsList,fileName);
            }
        }
    }

    private void listFoodStock(FoodWarehouse foodWarehouse,String fileName){
        /*method to print the amount of food in a zoo*/
        writeText(fileName,"***********************************");
        writeText(fileName,"***Processing new Command***");
        writeText(fileName,"Listing available Food Stock:");
        writeText(fileName,String.format("Plant: %.3f kgs",truncateTo3Decimals(foodWarehouse.getPlant())));
        writeText(fileName,String.format("Fish: %.3f kgs",truncateTo3Decimals(foodWarehouse.getFish())));
        writeText(fileName,String.format("Meat: %.3f kgs",truncateTo3Decimals(foodWarehouse.getMeat())));
    }

    private   double truncateTo3Decimals(double value) {
        return Math.floor(value * 1000) / 1000.0;
    }

    private void feedAnimalCommand(String[] commandRow,FoodWarehouse foodWarehouse,List<People> peopleList,List<Animal> animalList,String fileName){
        //method that controls the process of saving food for animals
        writeText(fileName,"***********************************");
        writeText(fileName,"***Processing new Command***");
        //try catch block that checks if the incoming command is correct
        try {
            if(isInteger(commandRow[3])) {
                String id = commandRow[1];
                String name = commandRow[2];
                int mealCount = Integer.parseInt(commandRow[3]);
                People person = findPeople(peopleList, id);
                //try catch block that checks whether the person feeding the animal exists
                try {
                    if (person != null) {
                        //try catch block that checks whether the animal to be fed exists
                        try {
                            if (person instanceof Personnel) {
                                writeText(fileName, person.getName() + " attempts to feed " + name+".");
                                Animal animal = findAnimal(animalList, name);
                                if (animal != null) {
                                    person.feedAnimal(animal, foodWarehouse, mealCount, fileName);
                                } else {
                                    throw new AnimalDoNotExistException("Error: There are no animals with the name " + commandRow[2]);
                                }
                            }
                            if (person instanceof Visitor) {
                                writeText(fileName, person.getName() + " tried to feed " + name);
                                Animal animal = findAnimal(animalList, name);
                                person.feedAnimal(animal, foodWarehouse, mealCount, fileName);
                            }
                        } catch (AnimalDoNotExistException e) {
                            writeText(fileName, e.getMessage());
                        }
                    }
                    else {
                        throw new PeopleDoNotExistException("Error: There are no visitors or personnel with the id " + commandRow[1]);
                    }
                } catch (PeopleDoNotExistException e) {
                    writeText(fileName, e.getMessage());
                }
            }else {
                throw new NotANumberException();
            }
        }catch (NotANumberException e){
            writeText(fileName,"Error processing command: "+commandRow[0]+","+commandRow[1]+","+commandRow[2]+","+commandRow[3]);
            writeText(fileName,"Error:For input string: \""+commandRow[3]+"\"");
        }

    }
    private void visitAnimalCommand(String[] commandRow,List<People> peopleList,List<Animal> animalList,String fileName){
        //method of controlling animal visits
        writeText(fileName,"***********************************");
        writeText(fileName,"***Processing new Command***");
        //try catch block that checks whether the person feeding the animal exists
        try {
            String id=commandRow[1];
            String name=commandRow[2];
            People person= findPeople(peopleList,id);
            if (person != null) {
                //try catch block that checks whether the animal to be fed exists
                try {
                    if (person instanceof Personnel) {
                        writeText(fileName, person.getName() + " attempts to clean " + commandRow[2] + "'s habitat.");
                        Animal animal = findAnimal(animalList, name);
                        if (animal != null) {
                            person.visitAnimal(animal, fileName);
                        } else {
                            throw new AnimalDoNotExistException("Error: There are no animals with the name " + commandRow[2]+".");
                        }
                    }
                    if (person instanceof Visitor) {
                        writeText(fileName, person.getName() + " tried to register for a visit to " + commandRow[2] + ".");
                        Animal animal = findAnimal(animalList, name);
                        if (animal != null) {
                            person.visitAnimal(animal, fileName);
                        } else {
                            throw new AnimalDoNotExistException("Error: There are no animals with the name " + commandRow[2]+".");
                        }
                    }
                }catch (AnimalDoNotExistException e){
                    writeText(fileName, e.getMessage());
                }
            } else {
                throw new PeopleDoNotExistException("Error: There are no visitors or personnel with the id " + commandRow[1]);
            }
        }catch (PeopleDoNotExistException e){
            writeText(fileName, e.getMessage());
        }
    }
    private People findPeople(List<People> peopleList,String id){
        //Finds the desired person from the peopleList by his/her ID.
        for (People person : peopleList) {
            if (person.getId().equals(id)) {
                return person;
            }
        }
        return null;
    }
    private Animal findAnimal(List<Animal> animalList,String name){
        //Finds the desired animal from the animalList by its name
        for (Animal animal: animalList){
            if(animal.getName().equals(name)){
                return animal;
            }
        }
        return null;
    }
    private boolean isInteger(String string){
        /*method that checks whether the last element of the list coming from commandList is integer*/
        try{
            Integer.parseInt(string);
            return true;
        } catch (NumberFormatException e){
            return false;
        }
    }
    public static void writeText(String fileName, String text) {
        //method that prints the operations performed to a text file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(text);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class PeopleDoNotExistException extends Exception{
    //exception will be thrown when there is no one registered with the given ID at the zoo.
    public PeopleDoNotExistException(){}
    public PeopleDoNotExistException(String message){
        super(message);
    }
}

class AnimalDoNotExistException extends Exception{
    //Exception will be thrown if there is no animal registered with the given name in the zoo.
    public AnimalDoNotExistException(){}
    public AnimalDoNotExistException(String message){
        super(message);
    }
}
class NotANumberException extends Exception{
    /*exception that will be thrown if there is no numerical information about
       how many meals are given in the Feed Animal command*/
    public NotANumberException(){}

}