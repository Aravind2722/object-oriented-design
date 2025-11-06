package org.object_oriented_design.Inheritence;

public class InheritenceRunner {
    static void main() {
        Labrador labrador = Labrador.create("simba");
        System.out.println(labrador.name); // private variable cannot be accessed
        Animal animal = (Animal) labrador;
        System.out.println(animal.name); // same here...
    }
}
