package Entidades.EntidadesT2;
import Entidades.EntidadesT1.SucursalArticulo;

import lombok.*;
import lombok.experimental.SuperBuilder;


import java.util.HashSet;
import java.util.Set;

@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@ToString(exclude = "sucursalesArticulo")
@Setter



public class Articulo  {
    protected Long id;
    protected String denominacion;
    protected Double precioVenta;



    @Builder.Default
    protected Set<ImagenArticulo> imagenes = new HashSet<>();

    @Builder.Default
    private Set<SucursalArticulo> Sucursalesarticulo= new HashSet<>();


    protected UnidadMedida unidadMedida;


    private Categoria categoria;


}

