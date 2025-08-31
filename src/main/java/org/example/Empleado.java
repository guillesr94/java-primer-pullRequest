package org.example;

public class Empleado {
  private String nombre;
  private String apellido;
  private Float sueldo;
  private String puesto;

  public Empleado(String nombre,String apellido,Float sueldo,String puesto){
    this.nombre = nombre;
    this.apellido = apellido;
    this.sueldo = sueldo;
    this.puesto = puesto;
  }



  public String getNombre() {
    return this.nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getApellido() {
    return apellido;
  }

  public void setApellido(String apellido) {
    this.apellido = apellido;
  }

  public Float getSueldo() {
    return sueldo;
  }

  public void setSueldo(Float sueldo) {
    this.sueldo = sueldo;
  }

  public String getPuesto() {
    return puesto;
  }

  public void setPuesto(String puesto) {
    this.puesto = puesto;
  }

public void validar(){
    if(this.nombre == null || this.nombre.trim().isEmpty() ){
      throw new NombreInvalidoException("El nombre no puede estar vacio");
    }else if(this.apellido == null || this.apellido.trim().isEmpty()){
      throw new NombreInvalidoException("El apellido no puede estar vacio");
    }else if(sueldo <= 0){
      throw new SalarioInvalido("El salario no puede ser menor a 0"+"\n");
    }
}

  public String getDatos(){
    return  "Nombre: "+nombre + "\n" +
        "Apellido: " + apellido + "\n"+
        "Sueldo: " + sueldo+"\n" +
        "Puesto: " +puesto+"\n";
  }
}
