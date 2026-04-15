package OOPbonus;

/* 1.Krijo nje class me emrin Building dhe vendos brenda klases nje fushe id e tipit Long (private),
nje fushe name e tipit String (public) ,nje fushe address e tipit String (public).
Krijo metodat get dhe set per secilen fushe. Krijo nj metode public void printAddress()
e cila printon adresen e ndertesen bashkengjitur mesazhit "Building address is " .
 */
public class Building {

    private long id;
    public String name;
    public String address;

    // Getter
    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    // Setter

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void printAddress() {
        System.out.println("Building address is " + getAddress());
    }
}
