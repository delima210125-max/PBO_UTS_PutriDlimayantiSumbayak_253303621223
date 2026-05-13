public class GuildMain {

    public static void main(String[] args) {

        // ===============================
        // Upcasting ke Array Agent[]
        // ===============================
        Agent[] guildAgents = {
            new Hacker("ZeroByte", 100),
            new Cyborg("Titan-X", 150)
        };

        // ===============================
        // Dynamic Dispatch Polymorphism
        // ===============================
        for (Agent agent : guildAgents) {

            // Memanggil method sesuai object asli
            agent.ultimateSkill();

            // Mengecek apakah object bisa hacking
            if (agent instanceof Hackable) {

                // Downcasting untuk akses method interface
                Hackable hackerAgent = (Hackable) agent;
                hackerAgent.bypassFirewall();
            }

            System.out.println();
        }

        // ===============================
        // Try-Catch Custom Exception
        // ===============================
        try {

            System.out.println("=== Simulasi Pertarungan ===");

            // Mengurangi HP sampai minus
            guildAgents[0].setHp(-50);

        } catch (DeadAgentException e) {

            // Menangkap exception agar program tidak force close
            System.out.println("ERROR SYSTEM: " + e.getMessage());
        }

        System.out.println("Sistem Guild tetap berjalan...");
    }
}
