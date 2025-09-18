package Entidades.EntidadesT1;
import lombok.*;
import Entidades.EntidadesT2.Articulo;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"articulo", "sucursal"})

public class SucursalArticulo {//Clase intermedia usada para modelar la relacion n-m entre articulos y sucursales
    private Integer stockActual;
    private Integer stockMinimo;
    private Integer stockMaximo;
    private Articulo articulo;
    private Sucursal sucursal;
}
