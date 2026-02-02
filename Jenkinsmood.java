import java.util.Random;

public class Jenkinsmood {
    public static void main(String[] args) {

        String[] moods = {
            "Jenkins is HAPPY 😄 – Build Successful!",
            "Jenkins is SLEEPY 😴 – Running tests slowly...",
            "Jenkins is EXCITED 🚀 – New commit detected!",
            "Jenkins is ANGRY 😡 – Build failed!",
            "Jenkins is PROUD 🏆 – Pipeline executed perfectly!"
        };

        Random random = new Random();
        int index = random.nextInt(moods.length);

        System.out.println("🤖 Jenkins Mood Report 🤖");
        System.out.println("--------------------------");
        System.out.println(moods[index]);
    }
}
