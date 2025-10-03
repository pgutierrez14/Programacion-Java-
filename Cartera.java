import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;


public class Cartera {
 private String nombre;
 private ArrayList<Operacion> operaciones;
 private Cuenta cuentaAsociada;

 public Cartera(String nombre, Cuenta cuentaAsociada) {
  this.nombre = nombre;
  operaciones = new ArrayList<>();
  this.cuentaAsociada = cuentaAsociada;
 }


 public Boolean comprar(Activo activo, LocalDate fecha, int numero, double precio, double comision) {
  boolean resultado = false;
  if (activo.getNegociable() && cuentaAsociada.getSaldo() > precio * numero) {
   for (int i = 0; i < numero; i++) {
    TipoOperacion tipoOperacion = TipoOperacion.COMPRA;
    cuentaAsociada.setSaldo(cuentaAsociada.getSaldo() - precio - comision);
    Operacion nuevaOperacion = new Operacion(activo, fecha, precio, comision, tipoOperacion);
    operaciones.add(nuevaOperacion);
    resultado = true;
   }
  } else {
   System.out.println("El activo que intentas comprar no es negociable o no posee el dinero suficiente para realizar la operación");
  }
  return resultado;
 }


 public Boolean vender(Activo activo, LocalDate fecha, int numero, double precio, double comision) {
  boolean resultado = false;
  if (activo.getNegociable()) {
   for (int i = 0; i < numero; i++) {
    TipoOperacion tipoOperacion = TipoOperacion.VENTA;
    cuentaAsociada.setSaldo(cuentaAsociada.getSaldo() + (precio - (comision)));
    Operacion nuevaOperacion = new Operacion(activo, fecha, precio, comision, tipoOperacion);
    operaciones.add(nuevaOperacion);
    resultado = true;
   }
  } else {
   System.out.println("El activo que intentas vender no existe");
  }
  return resultado;
 }

 public void cobrarDividendos(Activo activo, LocalDate fecha, double valor, double comision) {
  try {
   if(BuscaActivo(activo.getSimbolo())){
   TipoOperacion tipoOperacion = TipoOperacion.DIVIDENDOS;
   Operacion nuevaOperacion = new Operacion(activo, fecha, valor, comision, tipoOperacion);
   cuentaAsociada.setSaldo(cuentaAsociada.getSaldo() + (valor - comision));
   operaciones.add(nuevaOperacion);}
   else{
    System.out.println("No dispones de este activo");
   }
  } catch (Exception e) {
   System.out.println("No dispone de ese activo");
  }
 }

 public Double rentabilidad(LocalDate fecha) throws IOException, NumberFormatException {
  double rentabilidad, vCompras = 0, vDividendos = 0, vVentas = 0, vActualv = 0, vActualC = 0, vActualTot=0;
  String simbolo;
  TipoOperacion tipoOperacion;
  Activo activo = null;

  for (Operacion operacion : operaciones) {
   tipoOperacion = operacion.getTipoOperacion();
   if (tipoOperacion == TipoOperacion.DIVIDENDOS) {
    vDividendos += operacion.getPrecio() - operacion.getComision();
   } else if (tipoOperacion == TipoOperacion.VENTA) {
    vVentas +=operacion.getPrecio() - operacion.getComision();
    vActualv += activo.buscaPrecio(activo.getSimbolo(), fecha);
   } else {
    activo = operacion.getActivo();
    vCompras += operacion.getPrecio() - operacion.getComision();
    simbolo = activo.getSimbolo();
    vActualC+= activo.buscaPrecio(simbolo , fecha);
   }
   vActualTot = vActualC-vActualv;
  }
  rentabilidad = (((vActualTot + vVentas +vDividendos)/vCompras) - 1)*100;

  return rentabilidad;
 }


 public boolean BuscaActivo(String simbolo) {
  boolean encontrado = false;
  for (Operacion operacion : operaciones) {
   encontrado = operacion.getActivo().getSimbolo().equals(simbolo);
  }
  if (!encontrado) {
   System.out.println("Activo no encontrado");
  }
  return encontrado;
 }

 public Activo sacaActivo(String simbolo) {
  Activo activo = null;
  for (Operacion operacion : operaciones) {
   if (operacion.getActivo().getSimbolo().equals(simbolo)) {
    activo = operacion.getActivo();
   } 

  }
  return activo;
 }

 public void operacionesEntreFechas(LocalDate fechaInicial, LocalDate fechaFinal) {
  LocalDate fechaComparar;
  for (Operacion operacion : operaciones) {
   fechaComparar = operacion.getFecha();
   if (fechaComparar.isAfter(fechaInicial) && (fechaComparar.isBefore(fechaFinal))) {
    System.out.println(operacion);
   } else {
    System.out.print("No existen operaciones entre las fechas introducidas");
   }
  }
 }

 public int contarOperaciones(Operacion operacion1) {
  int numOperaciones = 0;
  for (Operacion operacion : operaciones) {
   if ((operacion.getFecha() == operacion1.getFecha()) && (operacion.getTipoOperacion() == operacion1.getTipoOperacion())) {
    ++numOperaciones;
   }
  }
  return numOperaciones;
 }

 public void escribirOperaciones() {
  Operacion operacion1;
  int numero;
  double total;
  for (int i = 0; i < operaciones.size();) {
   operacion1 = operaciones.get(i);
   numero = contarOperaciones(operacion1);
   total = numero * operacion1.getPrecio() - operacion1.getComision();
   System.out.println(operacion1.getTipoOperacion() + " " + operacion1.getFecha() + " " + numero + " " + operacion1.getActivo().getSimbolo() + " a " + operacion1.getPrecio() + " Total: " + total);
    i += numero;

  }

 }
}