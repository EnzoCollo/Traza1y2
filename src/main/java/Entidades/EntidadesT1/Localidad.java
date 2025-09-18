package Entidades.EntidadesT1;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class Localidad {
    private String nombreLocalidad;
    private Provincia provinciaLoc;

}
