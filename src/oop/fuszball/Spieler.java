package oop.fuszball;

public class Spieler {

    private String name;
    private byte age;
    private byte strength;
    private byte goalshot;
    private byte motivation;
    private long goals;

    public Spieler(
            String name,
            byte age,
            byte strength,
            byte goalshot,
            byte motivation,
            long goals) {
        this.name = name;
        this.age = age;
        this.strength = strength;
        this.goalshot = goalshot;
        this.motivation = motivation;
        this.goals = goals;
    }

    //region Getters and Setters
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public byte getAge() {
        return this.age;
    }

    public void setAge(byte age) {
        this.age = age;
    }

    public byte getStrength() {
        return this.strength;
    }

    public void setStrength(byte strength) {
        this.strength = strength;
    }

    public byte getGoalshot() {
        return this.goalshot;
    }

    public void setGoalshot(byte goalshot) {
        this.goalshot = goalshot;
    }

    public byte getMotivation() {
        return this.motivation;
    }

    public void setMotivation(byte motivation) {
        this.motivation = motivation;
    }

    public long getGoals() {
        return this.goals;
    }

    public void setGoals(long goals) {
        this.goals = goals;
    }
    //endregion

    @Override
    public String toString() {
        return String.format("Spieler(Name=%s, Age=%d, Strength=%d, Goalshot=%d, Motivation=%d, Goals=%d)",
                             this.name,
                             this.age,
                             this.strength,
                             this.goalshot,
                             this.motivation,
                             this.goals);
    }
}
