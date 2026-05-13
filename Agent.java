// Abstract class dasar semua agent
public abstract class Agent {

    protected String name;
    private int hp; // Encapsulation: HP wajib private

    // Constructor
    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP dengan validasi
    public void setHp(int hp) throws DeadAgentException {

        // Throw exception jika HP <= 0
        if (hp <= 0) {
            throw new DeadAgentException(name + " telah tumbang di Neo-Medan City!");
        }

        this.hp = hp;
    }

    // Abstract method
    public abstract void ultimateSkill();
}