package org.example;

public class NombreInvalidoException  extends  RuntimeException{
  public NombreInvalidoException(String mensaje){
    super(mensaje);
  }
}
