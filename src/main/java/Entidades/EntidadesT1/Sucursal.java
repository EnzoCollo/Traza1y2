package Entidades.EntidadesT1;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

import lombok.*;


@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude="empresaSuc")
public class Sucursal {
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private Boolean es_casa_matriz;

    private Domicilio domicilioSuc;
    private Empresa empresaSuc;

    @Builder.Default
    private Set<SucursalArticulo> Articulossucursal = new HashSet<>();
}
