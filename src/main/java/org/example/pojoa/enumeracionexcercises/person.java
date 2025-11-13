package org.example.pojoa.enumeracionexcercises;

public class person {
        private String name;
        private String surName;
        private String civilState;
        private String DNI;
        private int age;

        public person(String name, String surname, String civilState, String DNI, int age){
            this.name=name;
            this.surName = surname;
            this.civilState = civilState;
            this.DNI = DNI;
            this.age = age;
        }
        public void sayHello() {
            System.out.println("Hola soy " + name + " " + surName + " y mi DNI es " + DNI);
        }
        public void sayGoodbye(){
            System.out.println("Hasta la proxima! Firmado " + name);
        }
    }

