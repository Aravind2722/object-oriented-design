package org.object_oriented_design.Inheritence;

class Labrador extends Dog {
    private Labrador(String name) {
        super(name);
    }
    public static Labrador create(String name) {
        return new Labrador(name);
    }
}
