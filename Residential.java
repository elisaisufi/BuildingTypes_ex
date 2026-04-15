package OOPbonus;

/* Krijo nje class Residential qe trashegon klasen Building dhe ka fushen int apartmentsNr.
Krijo metodat get dhe set per secilen fushe. Beji override metoden public void printAddress()
e cila printon adresen e nderteses bashkengjitur mesazhit "Residential Building address is " .
 */

class Residential extends Building {
    int apartmentsNr;

    public int getApartmentsNr() {
        return apartmentsNr;
    }

    public void setApartmentsNr(int apartmentsNr) {
        this.apartmentsNr = apartmentsNr;
    }

    // Override method
    @Override
    public void printAddress() {
        System.out.println("Residential Building address is " + address);
    }
}

