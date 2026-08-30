package com.designpatterns.builder;

public class Hero {
    private final String name;
    private final String profession;
    private final String weapon;
    private final boolean hasArmor;

    private Hero(Builder builder) {
        this.name = builder.name;
        this.profession = builder.profession;
        this.weapon = builder.weapon;
        this.hasArmor = builder.hasArmor;
    }

    @Override
    public String toString() {
        return "Hero{name='" + name + "', class='" + profession + "', weapon='" + weapon + "', armor=" + hasArmor + "}";
    }

    public static class Builder {
        private final String name;
        private String profession = "Крестьянин";
        private String weapon = "Кулаки";
        private boolean hasArmor = false;

        public Builder(String name) {
            this.name = name;
        }

        public Builder setProfession(String profession) {
            this.profession = profession;
            return this;
        }

        public Builder setWeapon(String weapon) {
            this.weapon = weapon;
            return this;
        }

        public Builder setArmor(boolean hasArmor) {
            this.hasArmor = hasArmor;
            return this;
        }

        public Hero build() {
            return new Hero(this);
        }
    }
}