package Entidades.EntidadesT1;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class Provincia {
    private String nombreProvincia;
    private Pais paisProv;
}
