package oop.fuszball;

public class Programm {
    public static void main() {
        var trainer = new Trainer("Harrald", (byte)62, (byte)2);
        var player = new Spieler("Arik", (byte)16, (byte)1, (byte)2, (byte)1, 7);

        System.out.println(trainer);
        System.out.println(player);

        trainer.setAge((byte)(trainer.getAge() + 1));
        player.setGoals(player.getGoals() + 1);

        System.out.println(trainer);
        System.out.println(player);
    }
}
