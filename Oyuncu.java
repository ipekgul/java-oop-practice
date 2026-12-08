
public class Oyuncu {
    private String name;
    private int level;
    private int health;


public void setName(String name) {
    this.name=name;
}
public String getName() {
    return name;
 }

public void setLevel(int level) {
    this.level=level;
}
public int getLevel() {
    return level;
}

public void setHealth(int health) {
    this.health=health;
}
public int getHealth() {
    return health;
}
 
public Oyuncu(String name, int level, int health) {
    this.name=name;
    this.level=level;
    this.health=health;
}

}
