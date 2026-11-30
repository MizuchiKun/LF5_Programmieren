package oop.fuszball;

public class Trainer {
    private String name;
    private byte age;
    private byte experience;

    public Trainer(String name, byte age, byte experience) {
        this.name = name;
        this.age = age;
        this.experience = experience;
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

    public byte getExperience() {
        return this.experience;
    }

    public void setExperience(byte experience) {
        this.experience = experience;
    }
    //endregion

    @Override
    public String toString() {
        return String.format("Trainer(Name=%s, Age=%d, Experience=%d)",
                             this.name,
                             this.age,
                             this.experience);
    }
}
