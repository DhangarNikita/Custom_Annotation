package org.example;

@CustomAnnotation(value = 10, name = "Ruchita")
public class Test {

    public static void main(String[] args) {
        Test t = new Test();

        Class c = t.getClass();
        System.out.println(c.getName());
        CustomAnnotation an = (CustomAnnotation) c.getAnnotation(CustomAnnotation.class);
        System.out.println(an.value());
        System.out.println(an.name());
    }
}
