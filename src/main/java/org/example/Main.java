package org.example;

import javax.sound.midi.Soundbank;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
  public static void main(String[] args) {
    List<Empleado> empleados = new ArrayList<Empleado>();

    empleados.add(new Empleado("Luis", "Gonsalez", 150000f, "Telefonico"));
    empleados.add(new Empleado("Chikorita", "Poke", 350000f, "Gerente"));
    empleados.add(new Empleado("Achu", "Sca", -50000f, "Gerente"));
    empleados.add(new Empleado("pepe", "asd", 50000f, "Gerente"));
    empleados.add(new Empleado("Luis", "biri", 40000f, "Seguridad"));
    List<Empleado> gerentes = empleados.stream()
        .filter(g -> g.getPuesto().equals("Gerente")).collect(Collectors.toList());

    gerentes.forEach(g-> {
      try {
      g.validar();
        System.out.println(g.getDatos());
      } catch (SalarioInvalido |NombreInvalidoException e) {
        System.out.println("Error en : "+g.getNombre() + " "+g.getApellido() +" "+ e.getMessage());

      }
    });
}
}