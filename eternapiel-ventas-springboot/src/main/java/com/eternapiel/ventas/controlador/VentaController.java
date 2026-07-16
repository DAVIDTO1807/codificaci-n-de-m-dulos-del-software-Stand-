package com.eternapiel.ventas.controlador;

import com.eternapiel.ventas.modelo.Venta;
import com.eternapiel.ventas.servicio.VentaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controlador web del modulo de ventas de EternaPiel.
 *
 * Expone las rutas para listar, registrar, editar y eliminar ventas,
 * y delega toda la logica de negocio en VentaService. Las vistas se
 * renderizan con plantillas Thymeleaf ubicadas en
 * src/main/resources/templates/ventas/.
 */
@Controller
@RequestMapping("/ventas")
public class VentaController {

    private final VentaService ventaService;

    @Autowired
    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    // Lista todas las ventas registradas.
    @GetMapping
    public String listar(Model modelo) {
        modelo.addAttribute("ventas", ventaService.listarTodas());
        return "ventas/listar";
    }

    // Muestra el formulario vacio para registrar una venta nueva.
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model modelo) {
        modelo.addAttribute("venta", new Venta());
        return "ventas/formulario";
    }

    // Muestra el formulario precargado con los datos de una venta existente.
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Integer idVenta, Model modelo) {
        Venta venta = ventaService.obtenerPorId(idVenta)
                .orElseThrow(() -> new IllegalArgumentException("Venta no encontrada: " + idVenta));
        modelo.addAttribute("venta", venta);
        return "ventas/formulario";
    }

    // Procesa el envio del formulario (sirve tanto para insertar como para actualizar).
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("venta") Venta venta, BindingResult resultado) {
        if (resultado.hasErrors()) {
            // Si hay errores de validacion, se vuelve a mostrar el formulario
            // con los mensajes correspondientes.
            return "ventas/formulario";
        }
        ventaService.guardar(venta);
        return "redirect:/ventas";
    }

    // Elimina una venta por su id.
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Integer idVenta) {
        ventaService.eliminar(idVenta);
        return "redirect:/ventas";
    }
}
