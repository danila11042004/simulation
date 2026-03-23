package enums;

public enum Enum_obj {

    Tree("🌲"),
    Rock("🗻"),
    Grass("🌿"),
    Herbivore("🐷"),
    Predator("🐯");
    final public String icon;

    Enum_obj(String icon) {
        this.icon = icon;
    }
}

