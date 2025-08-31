package org.example;

public class SalarioInvalido extends RuntimeException{

  public SalarioInvalido(String mensaje){
      super(mensaje);
  }
}
