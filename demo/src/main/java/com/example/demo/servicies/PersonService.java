package com.example.demo.servicies;

import com.example.demo.repositories.PersonFileRepositories;

import java.io.IOException;
import java.util.*;

public class PersonService {
    private PersonFileRepositories repo = new PersonFileRepositories();

    public List<String> loadDataList() throws IOException {
        List<String> lines = repo.readAllLines(); //Recupera las lineas del archivo
        List<String> result = new ArrayList<>();//el listado de resultado con el fomato deseado
        for (String Line : lines){
            if (Line==null || Line.isBlank()) continue; // ignora las lineas nulas
            String[] parts = Line.split(",",-1);
            String name = parts[0].trim();//obtiene el nombre del arreglo
            String core = parts[1].trim(); // obtiene el core del arreglo

            result.add(name+" | "+ core);//se afrefa a la lista de resultados con el formato deseado
        }
        return result;
    }
    public void addPersone(String name, String email) throws IOException {
        validatePersone(name,email);
        String nameNoComa = name.replace(",","");
        String mailNoComa = email.replace(",","");
        repo.appendNewLine(nameNoComa + ","+mailNoComa);
    }
    private void validatePersone(String name,String email){
        if(name == null || name.isBlank() || name.length()<3) {
            throw new IllegalArgumentException("El nombre no cumple con los estandares");
        }
        String em = (email == null) ? "" : email.trim();
        if (em.isBlank() || !em.contains("@") || !em.contains(".")){
            throw new IllegalArgumentException("El correo es incorrecto");
        }
    }
}
