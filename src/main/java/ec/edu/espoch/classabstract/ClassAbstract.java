
package ec.edu.espoch.classabstract;

public class ClassAbstract {

    public static void main(String[] args) {
        //create objects
        Animal animalOne = new Cats();
        Animal animalTwo= new Lions();
        Animal animalThree= new Wolves();
        Animal animalFour = new Dogs();
        //create arrays 
        Animal[] animals= new Animal[4];
        animals[0]= animalOne;
        animals[1]= animalTwo;
        animals[2]= animalThree;
        animals[3]= animalFour;
        
        for (int i = 0; i < animals.length; i++) {
            System.out.println("Nombre cientifico: "+animals[i].getscientificName());
            System.out.println("Sonido: "+animals[i].getsounds());
            System.out.println("Alimentos: "+animals[i].getfood());
            System.out.println("Habitat: "+animals[i].gethabitat());
        }
    }
}
