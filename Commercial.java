package OOPbonus;

/* Krijo klasen Commercial qe trasheong klasen Building dhe ka fushen int officeNr (private).
Krijo vetem metoden set per fushen. Beji override metoden public void printAddress()
e cila printon adresen e nderteses bashkengjitur mesazhit "Commercial Building address is ...
and it has ... offices"
 */

public class Commercial extends Building {
    private int officeNr;

    public void setOfficeNr(int officeNr) {
        this.officeNr = officeNr;
    }

    @Override
    public void printAddress() {
        System.out.println("Commercial Building address is " + address + " and it has " + officeNr + " offices.");
    }
}
