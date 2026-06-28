package org.example.repasop;

public class Animal {
    private int id;
    private String nombre;
    private String raza;
    private int edad;

    public Animal(int id,String nombre, String raza, int edad) {
        this.id=id;
        setEdad(edad);
        setRaza(raza);
        setNombre(nombre);
    }

    public void camposVacios(String dato,String varible){
        if(dato.trim().isEmpty()){
            throw new IllegalArgumentException("El campo " + varible + "no puede estar vacio.");
        }
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        camposVacios(nombre,"nombre");
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        camposVacios(raza,"raza");
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if(edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        this.edad = edad;
    }

    public int getId() {
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
}
