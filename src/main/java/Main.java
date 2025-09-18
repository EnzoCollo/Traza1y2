import Entidades.EntidadesT1.*;
import Entidades.EntidadesT2.*;
import Repositorios.*;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        //Inicializar repositorios
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        InMemoryRepository<Categoria> categoriaRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloInsumo> articuloInsumoRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloManufacturado> articuloManufacturadoRepository = new InMemoryRepository<>();
        InMemoryRepository<UnidadMedida> unidadMedidaRepository = new InMemoryRepository<>();

        //Crear objetos y establecer relaciones
        Pais Argentina = Pais.builder().nombrePais("Argentina").build();

        Provincia BuenosAires = Provincia.builder().nombreProvincia("Buenos Aires").paisProv(Argentina).build();
        Provincia Cordoba = Provincia.builder().nombreProvincia("Córdoba").paisProv(Argentina).build();

        Localidad CABA = Localidad.builder().nombreLocalidad("CABA").provinciaLoc(BuenosAires).build();
        Localidad LaPlata = Localidad.builder().nombreLocalidad("La Plata").provinciaLoc(BuenosAires).build();
        Localidad CordobaCapital = Localidad.builder().nombreLocalidad("Córdoba Capital").provinciaLoc(Cordoba).build();
        Localidad CiudadMendoza = Localidad.builder().nombreLocalidad("Ciudad de Mendoza").provinciaLoc(Provincia.builder().nombreProvincia("Mendoza").paisProv(Argentina).build()).build();

        Domicilio domicilio1 = Domicilio.builder().calle("Calle 1").numero("100").cp(1000).localidadDom(CABA).build();
        Domicilio domicilio2 = Domicilio.builder().calle("Calle 2").numero("200").cp(2000).localidadDom(LaPlata).build();
        Domicilio domicilio3 = Domicilio.builder().calle("Calle 3").numero("300").cp(3000).localidadDom(CordobaCapital).build();
        Domicilio domicilio4 = Domicilio.builder().calle("Calle 4").numero("400").cp(4000).localidadDom(CiudadMendoza).build();

        Sucursal sucursal1 = Sucursal.builder().nombre("Sucursal 1").domicilioSuc(domicilio1).build();
        Sucursal sucursal2 = Sucursal.builder().nombre("Sucursal 2").domicilioSuc(domicilio2).build();
        Sucursal sucursal3 = Sucursal.builder().nombre("Sucursal 3").domicilioSuc(domicilio3).build();
        Sucursal sucursal4 = Sucursal.builder().nombre("Sucursal 4").domicilioSuc(domicilio4).build();

        Empresa empresa1 = Empresa.builder().nombre("Empresa 1").cuit(20218406).sucursales(new HashSet<>(Set.of(sucursal1, sucursal2))).build();
        Empresa empresa2 = Empresa.builder().nombre("Empresa 2").cuit(20218406).sucursales(new HashSet<>(Set.of(sucursal3, sucursal4))).build();

        Categoria pizzas = Categoria.builder().denominacion("Pizzas").esInsumo(false).build();
        Categoria sandwiches = Categoria.builder().denominacion("Sandwiches").esInsumo(false).build();
        Categoria bebidas = Categoria.builder().denominacion("Bebidas").esInsumo(false).build();
        Categoria insumos = Categoria.builder().denominacion("Insumos").esInsumo(true).build();

        UnidadMedida kg = UnidadMedida.builder().denominacion("Kg").build();
        UnidadMedida litro = UnidadMedida.builder().denominacion("Litro").build();
        UnidadMedida gramos = UnidadMedida.builder().denominacion("Gramos").build();

        ArticuloInsumo sal = ArticuloInsumo.builder().denominacion("Sal").precioCompra(5.0).stockActual(150).stockMinimo(30).stockMaximo(500).esParaElaborar(true).unidadMedida(gramos).categoria(insumos).build();
        ArticuloInsumo harina = ArticuloInsumo.builder().denominacion("Harina").precioCompra(3.0).stockActual(80).stockMinimo(20).stockMaximo(300).esParaElaborar(true).unidadMedida(kg).categoria(insumos).build();
        ArticuloInsumo carne = ArticuloInsumo.builder().denominacion("Carne").precioCompra(10.0).stockActual(60).stockMinimo(15).stockMaximo(200).esParaElaborar(true).unidadMedida(kg).categoria(insumos).build();
        ArticuloInsumo aceite = ArticuloInsumo.builder().denominacion("Aceite").precioCompra(8.0).stockActual(40).stockMinimo(10).stockMaximo(150).esParaElaborar(true).unidadMedida(litro).categoria(insumos).build();

        ImagenArticulo img1 = ImagenArticulo.builder().name("HawaianaPizza1").url("http://example.com/pizza1").build();
        ImagenArticulo img2 = ImagenArticulo.builder().name("HawaianaPizza2").url("http://example.com/pizza2").build();
        ImagenArticulo img3 = ImagenArticulo.builder().name("HawaianaPizza3").url("http://example.com/pizza3").build();
        ImagenArticulo img4 = ImagenArticulo.builder().name("LomoCompletoLomo1").url("http://example.com/lomo1").build();
        ImagenArticulo img5 = ImagenArticulo.builder().name("LomoCompletoLomo2").url("http://example.com/lomo2").build();
        ImagenArticulo img6 = ImagenArticulo.builder().name("LomoCompletoLomo3").url("http://example.com/lomo3").build();

        ArticuloManufacturadoDetalle detalle1PizzaHawaina = ArticuloManufacturadoDetalle.builder().cantidad(1).articuloInsumo(sal).build();
        ArticuloManufacturadoDetalle detalle2PizzaHawaina = ArticuloManufacturadoDetalle.builder().cantidad(2).articuloInsumo(harina).build();
        ArticuloManufacturadoDetalle detalle3PizzaHawaina = ArticuloManufacturadoDetalle.builder().cantidad(1).articuloInsumo(aceite).build();
        ArticuloManufacturadoDetalle detalle1LomoCompleto = ArticuloManufacturadoDetalle.builder().cantidad(1).articuloInsumo(sal).build();
        ArticuloManufacturadoDetalle detalle2LomoCompleto = ArticuloManufacturadoDetalle.builder().cantidad(1).articuloInsumo(aceite).build();
        ArticuloManufacturadoDetalle detalle3LomoCompleto = ArticuloManufacturadoDetalle.builder().cantidad(2).articuloInsumo(carne).build();

        ArticuloManufacturado pizzaHawaina = ArticuloManufacturado.builder().denominacion("Pizza Hawaina").precioVenta(12.0).descripcion("Pizza con piña y jamón").tiempoEstimadoMinutos(20).preparacion("Hornear por 20 minutos").categoria(pizzas).unidadMedida(kg).imagenes(new HashSet<>(Set.of(img1, img2, img3))).articuloManufacturadoDetalles(new HashSet<>(Set.of(detalle1PizzaHawaina, detalle2PizzaHawaina, detalle3PizzaHawaina))).build();
        ArticuloManufacturado lomoCompleto = ArticuloManufacturado.builder().denominacion("Lomo Completo").precioVenta(15.0).descripcion("Lomo completo con todos los ingredientes").tiempoEstimadoMinutos(25).preparacion("Cocinar a la parrilla por 25 minutos").categoria(sandwiches).unidadMedida(kg).imagenes(new HashSet<>(Set.of(img4, img5, img6))).articuloManufacturadoDetalles(new HashSet<>(Set.of(detalle1LomoCompleto, detalle2LomoCompleto, detalle3LomoCompleto))).build();

        //Guardar en repositorios
        sucursal1.setEmpresaSuc(empresa1);
        sucursal2.setEmpresaSuc(empresa1);
        sucursal3.setEmpresaSuc(empresa2);
        sucursal4.setEmpresaSuc(empresa2);

        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        categoriaRepository.save(pizzas);
        categoriaRepository.save(sandwiches);
        categoriaRepository.save(bebidas);
        categoriaRepository.save(insumos);

        unidadMedidaRepository.save(kg);
        unidadMedidaRepository.save(litro);
        unidadMedidaRepository.save(gramos);

        articuloInsumoRepository.save(sal);
        articuloInsumoRepository.save(harina);
        articuloInsumoRepository.save(aceite);
        articuloInsumoRepository.save(carne);

        articuloManufacturadoRepository.save(pizzaHawaina);
        articuloManufacturadoRepository.save(lomoCompleto);

        //Consultas y metodos para mostrar en pantalla
        System.out.println("Empresas guardadas:");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);

        Optional<Empresa> empresaEncontrada = empresaRepository.findById(1L);
        empresaEncontrada.ifPresent(e -> System.out.println("Empresa encontrada por ID 1: " + e));

        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println("Empresas encontradas llamadas 'Empresa1':");
        empresasPorNombre.forEach(System.out::println);

        Empresa empresaActualizada = Empresa.builder().id(1L).nombre("Empresa 1 Actualizada").RazonSocial("Razon Social 1 Actualizada").cuit(20218406).sucursales(empresa1.getSucursales()).build();

        empresaRepository.genericUpdate(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(1L);
        empresaVerificada.ifPresent(e -> System.out.println("Empresa después de la actualización: " + e));

        empresaRepository.genericDelete(1L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(1L);
        if (empresaEliminada.isEmpty()) {
            System.out.println("La empresa con ID 1 ha sido eliminada.");
        }

        System.out.println("Todas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);
        System.out.println("Sucursales de una empresa determinada");

        Optional<Empresa> empresa = empresaRepository.findById(2L);
        if (empresa.isPresent()) {
            System.out.println("Sucursales de la empresa con ID "+ 2L + ":");
            Set<Sucursal> sucursales = empresa.get().getSucursales();
            sucursales.forEach(System.out::println);
        } else {
            System.out.println("Empresa con ID " + 2L + " no encontrada.");
        }

        System.out.println("Todas las categorías:");
        List<Categoria> todasLasCategorias = categoriaRepository.findAll();
        todasLasCategorias.forEach(System.out::println);

        System.out.println("Todos los artículos insumos:");
        List<ArticuloInsumo> todosLosArticulosInsumos = articuloInsumoRepository.findAll();
        todosLosArticulosInsumos.forEach(System.out::println);

        System.out.println("Todos los artículos manufacturados:");
        List<ArticuloManufacturado> todosLosArticulosManufacturados = articuloManufacturadoRepository.findAll();
        todosLosArticulosManufacturados.forEach(System.out::println);

        Optional<ArticuloManufacturado> articuloEncontrado = articuloManufacturadoRepository.findById(1L);
        articuloEncontrado.ifPresent(a -> System.out.println("Artículo manufacturado encontrado por ID 1: " + a));

        ArticuloManufacturado pizzaHawainaActualizada = ArticuloManufacturado.builder().id(1L).denominacion("Pizza Hawaina Actualizada").precioVenta(14.0)
                .descripcion("Pizza con piña, jamón y queso extra")
                .tiempoEstimadoMinutos(22)
                .preparacion("Hornear por 22 minutos")
                .categoria(pizzas)
                .unidadMedida(kg)
                .imagenes(new HashSet<>(Set.of(img1, img2, img3)))
                .articuloManufacturadoDetalles(new HashSet<>(Set.of(detalle1PizzaHawaina, detalle2PizzaHawaina, detalle3PizzaHawaina)))
                .build();

        articuloManufacturadoRepository.genericUpdate(1L, pizzaHawainaActualizada);
        Optional<ArticuloManufacturado> articuloVerificado = articuloManufacturadoRepository.findById(1L);
        articuloVerificado.ifPresent(a -> System.out.println("Artículo manufacturado después de la actualización: " + a));

        articuloManufacturadoRepository.genericDelete(1L);
        Optional<ArticuloManufacturado> articuloEliminado = articuloManufacturadoRepository.findById(1L);
        if (articuloEliminado.isEmpty()) {
            System.out.println("El artículo manufacturado con ID 1 ha sido eliminado.");
        }

        System.out.println("Todos los artículos manufacturados restantes:");
        todosLosArticulosManufacturados = articuloManufacturadoRepository.findAll();
        todosLosArticulosManufacturados.forEach(System.out::println);

        //Conexión entre traza1 y traza2
        List<Articulo> insumoss = List.of(sal, aceite, carne, harina);
        List<Sucursal> sucursales = List.of(sucursal1, sucursal2, sucursal3, sucursal4);

        // Relacionar Pizza Hawaina con sucursal1 y sucursal2
        for (Sucursal sucursal : List.of(sucursal1, sucursal2)) {
            SucursalArticulo sa = new SucursalArticulo();
            sa.setArticulo(pizzaHawaina);
            sa.setSucursal(sucursal);
            sa.setStockActual(50);
            sa.setStockMinimo(10);
            sa.setStockMaximo(100);

            pizzaHawaina.getSucursalesarticulo().add(sa);
            sucursal.getArticulossucursal().add(sa);
        }

        // Relacionar Lomo Completo con sucursal3 y sucursal4
        for (Sucursal sucursal : List.of(sucursal3, sucursal4)) {
            SucursalArticulo sa = new SucursalArticulo();
            sa.setArticulo(lomoCompleto);
            sa.setSucursal(sucursal);
            sa.setStockActual(40);
            sa.setStockMinimo(8);
            sa.setStockMaximo(80);

            lomoCompleto.getSucursalesarticulo().add(sa);
            sucursal.getArticulossucursal().add(sa);
        }

        // Relacionar insumos con todas las sucursales
        for (Articulo insumo : insumoss) {
            for (Sucursal sucursal : sucursales) {
                SucursalArticulo sa = new SucursalArticulo();
                sa.setArticulo(insumo);
                sa.setSucursal(sucursal);
                sa.setStockActual(200);
                sa.setStockMinimo(30);
                sa.setStockMaximo(500);

                insumo.getSucursalesarticulo().add(sa);
                sucursal.getArticulossucursal().add(sa);
            }
        }

        //Mostrar los articulos que tiene cada sucursal
        for (Sucursal sucursal : sucursales) {
            System.out.println("Sucursal: " + sucursal.getNombre());

            Set<SucursalArticulo> articulosSucursal = sucursal.getArticulossucursal();
            if (articulosSucursal.isEmpty()) {
                System.out.println(" No hay articulos asignados");
            } else {
                for (SucursalArticulo sa : articulosSucursal) {
                    Articulo articulo = sa.getArticulo();
                    System.out.println("  - Articulo: " + articulo.getDenominacion()
                            + " Stock actual: " + sa.getStockActual()
                            + " Stock Mínimo: " + sa.getStockMinimo()
                            + " Stock Máximo: " + sa.getStockMaximo());
                }
            }
            System.out.println();
        }

    }
}
