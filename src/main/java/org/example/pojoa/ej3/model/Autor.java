package org.example.pojoa.ej3.model;

import java.util.Objects;

public class Autor {

    private String name;
    private String nif;
    private String surName;

    public Autor(String name, String nif, String surName){
        this.name=name;
        this.nif =nif;
        this.surName=surName;
    }
    public void showInfo(){
        System.out.println("Los datos del autor son: " + name + ", " + surName + " y " + nif);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getSurName() {
        return surName;
    }

    public void setSurName(String surName) {
        this.surName = surName;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Autor autor = (Autor) o;
        return Objects.equals(name, autor.name) && Objects.equals(nif, autor.nif) && Objects.equals(surName, autor.surName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, nif, surName);
    }

    @Override
    public String toString() {
        return "Autor{" +
                "name='" + name + '\'' +
                ", NIF='" + nif + '\'' +
                ", surName='" + surName + '\'' +
                '}';
    }
}
