// Hacker adalah turunan Agent dan bisa Hackable
public class Hacker extends Agent implements Hackable {

    // Constructor
    public Hacker(String name, int hp) {
        super(name, hp);
    }

    // Override ultimateSkill
    @Override
    public void ultimateSkill() {
        System.out.println(name + ": Menyebarkan Virus EMP!");
    }

    // Override method dari interface
    @Override
    public void bypassFirewall() {
        System.out.println(name + ": Firewall jebol dalam 3 detik.");
    }
}
