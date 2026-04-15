package OOPbonus;

/* Krijo nje klase Main dhe brenda metodes main krijo nje objekt te tipit Building, nje objekt te tipit
Residential dhe nje objekt te tipit Commercial. Per secilin objekt therrit metoden printAddress();.
Nga objekti i tipit Commercial provo te aksesosh fushen officeNr.
 */

public class Main {
    public static void main(String[] args) {

        Building b = new Building();
        b.setAddress("Qytet Studenti");

        Residential r = new Residential();
        r.setAddress("Sauk");
        r.setApartmentsNr(20);

        Commercial c = new Commercial();
        c.setAddress("Sheshi Nene Tereza");
        c.setOfficeNr(50);

        b.printAddress();
        r.printAddress();
        c.printAddress();

        // This will print because we have written the getter.
        System.out.println(r.getApartmentsNr());
        // c.officeNr , will not work because it is private and you cannot access it directly
        // we need to write the getter for this variable in commercial class
    }
}
