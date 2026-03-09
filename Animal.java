import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public abstract class Animal {
    private String name;
    private int age;
    private double dailyMealSize;

    public Animal(String name,int age){
        /*When an object  is created, the constructor automatically fills in the properties of the object.*/
        setName(name);
        setAge(age);
        setDailyMealSize(calculateMealSize());
    }
    protected abstract double calculateMealSize();
    public abstract void eatFood(FoodWarehouse foodWarehouse,int numberOfMeal,String fileName);
    public abstract void cleaningHabitat(String fileName);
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
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public double getDailyMealSize() {
        return dailyMealSize;
    }
    public void setDailyMealSize(double dailyMealSize) {
        this.dailyMealSize = dailyMealSize;
    }
}

class Lion extends Animal{
    private  final int defaultMealSize=5;
    private  final int defaultAge=5;
    private  final double increaseOrDecreaseRate=0.05;
    public Lion(String name,int age){
        super(name,age);
    }
    @Override
    protected double calculateMealSize(){
        /*A method that calculates the daily food amount of a lion by
          increasing or decreasing it by a certain amount according to its age.*/
        int ageDifference=getAge()-getDefaultAge();
        double rateOfChance=ageDifference*getIncreaseOrDecreaseRate();
        return getDefaultMealSize()+rateOfChance;
    }
    public  void eatFood(FoodWarehouse foodWarehouse,int numberOfMeal,String fileName){
        /*method to check how much food should be given to a lion when it is fed and whether there is enough food*/
        double meal=getDailyMealSize()*numberOfMeal;
        //try block that checks if there is enough meat  and throws an exception if there is none
        try {
            if (foodWarehouse.getMeat() >= meal) {
                foodWarehouse.setMeat(foodWarehouse.getMeat() - meal);
                writeText(fileName,  String.format("%s has been given %.3f kgs of meat",getName(),meal));
            } else {
                throw new NotEnoughFoodException("Error: Not enough Meat");
            }
        }catch (NotEnoughFoodException e){
            writeText(fileName, "Error: Not enough Meat");
        }
    }
    public void cleaningHabitat(String fileName){
        //method that prints what happens when a lion's habitat is cleared
        writeText(fileName,"Cleaning "+getName()+"'s habitat: Removing bones and refreshing sand.");
    }
    public int getDefaultMealSize() {
        return defaultMealSize;
    }
    public int getDefaultAge() {
        return defaultAge;
    }
    public double getIncreaseOrDecreaseRate() {
        return increaseOrDecreaseRate;
    }
}


class Elephant extends Animal{
    private final int defaultAge=20;
    private final int defaultMealSize=10;
    private final double increaseOrDecreaseRate=0.015;
    public Elephant(String name,int age){
        super(name,age);
    }
    @Override
    protected double calculateMealSize(){
        /*A method that calculates the daily food amount of an elephant by
          increasing or decreasing it by a certain amount according to its age.*/
        int ageDifference=getAge()-getDefaultAge();
        double rateOfChance=ageDifference*getIncreaseOrDecreaseRate();
        return getDefaultMealSize()+rateOfChance;
    }
    public  void eatFood(FoodWarehouse foodWarehouse,int numberOfMeal,String fileName){
        /*Method to check how much food should be given when feeding an elephant and whether there is enough food*/
        double meal=getDailyMealSize()*numberOfMeal;
        ////try block that checks if there is enough  plant and throws an exception if there is none
        try {
            if (foodWarehouse.getPlant() >= meal) {
                foodWarehouse.setPlant(foodWarehouse.getPlant() - meal);
                writeText(fileName, String.format("%s has been given %.3f kgs assorted fruits and hay",getName(),meal) );
            } else {
                throw new NotEnoughFoodException("Error: Not enough Plant");
            }
        }catch (NotEnoughFoodException e){
            writeText(fileName, e.getMessage());
        }
    }
    public void cleaningHabitat(String fileName){
        //method that prints what happens when an elephant's habitat is cleared
        writeText(fileName,"Cleaning "+getName()+"'s habitat: Washing the water area.");
    }
    public int getDefaultAge() {
        return defaultAge;
    }
    public int getDefaultMealSize() {
        return defaultMealSize;
    }
    public double getIncreaseOrDecreaseRate() {
        return increaseOrDecreaseRate;
    }
}

class Penguin extends Animal{
    private final int defaultAge=4;
    private final int defaultMealSize=3;
    private final double increaseOrDecreaseRate=0.04;
    public Penguin(String name,int age){
        super(name,age);
    }
    @Override
    protected double calculateMealSize(){
        /*A method that calculates the daily food amount of a penguin by
          increasing or decreasing it by a certain amount according to its age.*/
        int ageDifference=getAge()-getDefaultAge();
        double rateOfChance=ageDifference*getIncreaseOrDecreaseRate();
        return getDefaultMealSize()+rateOfChance;
    }
    public  void eatFood(FoodWarehouse foodWarehouse,int numberOfMeal,String fileName){
        /*Method to check how much food should be given when feeding a penguin and whether there is enough food*/
        double meal=getDailyMealSize()*numberOfMeal;
        ////try block that checks if there is enough fish and throws an exception if there is none
        try {
            if (foodWarehouse.getFish() >= meal) {
                foodWarehouse.setFish(foodWarehouse.getFish() - meal);
                writeText(fileName,  String.format("%s has been given %.3f kgs of various kinds of fish",getName(),meal));
            } else {
                throw new NotEnoughFoodException("Error: Not enough Fish");
            }
        }catch (NotEnoughFoodException e){
            writeText(fileName, e.getMessage());
        }
    }
    public void cleaningHabitat(String fileName){
        //method that prints what happens when a penguin's habitat is cleared
        writeText(fileName,"Cleaning "+getName()+"'s habitat: Replenishing ice and scrubbing walls.");
    }
    public int getDefaultAge() {
        return defaultAge;
    }
    public int getDefaultMealSize() {
        return defaultMealSize;
    }
    public double getIncreaseOrDecreaseRate() {
        return increaseOrDecreaseRate;
    }
}

class Chimpanzee extends Animal{
    private final int defaultAge=10;
    private final int defaultMealSize=6;
    private final double increaseOrDecreaseRate=0.025;
    public Chimpanzee (String name,int age){
        super(name,age);
    }
    @Override
    protected double calculateMealSize(){
        /*A method that calculates the daily food amount of a lion by
          increasing or decreasing it by a certain amount according to its age.*/
        int ageDifference=getAge()-getDefaultAge();
        double rateOfChange=ageDifference*getIncreaseOrDecreaseRate();
        return getDefaultMealSize()+rateOfChange;
    }
    public  void eatFood(FoodWarehouse foodWarehouse,int numberOfMeal,String fileName){
        /*Method to check how much food should be given when feeding a chimpanzee and whether there is enough food*/
        double meal=(getDailyMealSize()*numberOfMeal)/2;
        //try block that checks if there is enough meat or plant and throws an exception if there is none
        try{
            if(foodWarehouse.getMeat()>=meal){
                if(foodWarehouse.getPlant()>=meal){
                    foodWarehouse.setPlant(foodWarehouse.getPlant()-meal);
                    foodWarehouse.setMeat(foodWarehouse.getMeat()-meal);
                    writeText(fileName,String.format("%s has been given %.3f kgs of meat and %.3f kgs of leaves",getName(),meal,meal));
                }else {
                    throw new NotEnoughFoodException("Error: Not enough Plant");
                }
            }else {
                throw new NotEnoughFoodException("Error: Not enough Meat");
            }
        } catch (NotEnoughFoodException e) {
            writeText(fileName, e.getMessage());
        }
    }
    public void cleaningHabitat(String fileName){
        //method that prints what happens when a chimpanzee's habitat is cleared
        writeText(fileName,"Cleaning "+getName()+"'s habitat: Sweeping the enclosure and replacing branches.");
    }
    public int getDefaultAge() {
        return defaultAge;
    }
    public int getDefaultMealSize() {
        return defaultMealSize;
    }
    public double getIncreaseOrDecreaseRate() {
        return increaseOrDecreaseRate;
    }
}

class NotEnoughFoodException extends Exception{
    /*An exception that will be thrown if there is not enough food in the zoo's food warehouse.*/
    public NotEnoughFoodException (){}
    public NotEnoughFoodException (String message){
        super(message);
    }
}
