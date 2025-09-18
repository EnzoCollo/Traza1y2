package Entidades.EntidadesT1;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Domicilio {
    private String calle;
    private String numero;
    private Integer cp;
    private Localidad localidadDom;
    private Sucursal sucursalDom;
}
