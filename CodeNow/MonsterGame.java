import java.util.*;

public class MonsterGame {

    static class Monster {
        int power;
        int bonus;

        Monster(int power, int bonus) {
            this.power = power;
            this.bonus = bonus;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long experience = sc.nextLong();

        int[] powers = new int[n];
        int[] bonus = new int[n];

        for(int i = 0; i < n; i++){
            powers[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++){
            bonus[i] = sc.nextInt();
        }

        List<Monster> monsters = new ArrayList<>();
        for(int i = 0; i < n; i++){
            monsters.add(new Monster(powers[i], bonus[i]));
        }

        Collections.sort(monsters, (a, b) -> a.power - b.power);

        int defeated = 0;
        for(Monster monster : monsters){
            if(experience >= monster.power) {
                experience += monster.bonus;
                defeated++;
            } else {
                break;
            }
        }

        System.out.println(defeated);
        sc.close();
    }
}
