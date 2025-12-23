package week_1;
public class Main {
    static void main(String[] ignoredArgs) {
        System.out.println("=== Gym Managment System ===\n");

        Member m1 = new Member("Ayanat", "Askarkyzy", 18, "Basic", true);
        Member m2 = new Member();
        Trainer t1 = new Trainer("Aruzhan", "Fitness", 7, 5000.0);
        Workout w1 = new Workout("Cardio", 45, 3000.0, "High");
        Workout w2 = new Workout("Strength", 60, 4000.0, "Medium");

        System.out.println("--- Objects---");
        System.out.println(m1);
        System.out.println(w1);
        System.out.println(t1);
        System.out.println(w2);


        System.out.println("\n--- Testing Getters/Setters ---");
        m2.setFirstName("Aruzhan");
        System.out.println("New m2 name: " + m2.getFirstName());

        System.out.println("\n--- Testing Methods ---");
        w1.extendDuration(15);
        System.out.println("Updated w1 duration: " + w1.getDurationMinutes());

        System.out.println("\n=== Program Complete ===");


    }
}



