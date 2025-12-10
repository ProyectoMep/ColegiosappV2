package com.example.colegiosapp.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.colegiosapp.entity.Cita;
import com.example.colegiosapp.entity.Institucion;
import com.example.colegiosapp.entity.Usuario;
import com.example.colegiosapp.repository.CitaRepository;
import com.example.colegiosapp.repository.InstitucionRepository;
import com.example.colegiosapp.repository.UsuarioRepository;

/**
 * Controlador para gestionar la lógica propia de los usuarios con rol Gestor.
 * Un gestor está asociado a una institución específica y puede completar la
 * información de su institución, revisar las citas programadas para ella y
 * en un futuro administrar cursos y estudiantes.
 */
@Controller
@RequestMapping("/gestor")
public class GestorController {

    private final UsuarioRepository usuarioRepository;
    private final InstitucionRepository institucionRepository;
    private final CitaRepository citaRepository;

    public GestorController(UsuarioRepository usuarioRepository,
                            InstitucionRepository institucionRepository,
                            CitaRepository citaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.institucionRepository = institucionRepository;
        this.citaRepository = citaRepository;
    }

    /**
     * Muestra el panel de control del gestor. Si la institución asociada no tiene completa
     * la información obligatoria (misión o visión), se redirige al formulario para completarla.
     * De lo contrario, se muestra una vista con los accesos a las funciones disponibles.
     */
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        // Recuperar al usuario actual de forma segura
        Usuario usuario = usuarioRepository.findByCorreo(authentication.getName()).orElse(null);
        if (usuario == null) {
            // Usuario no encontrado: redirige al login con mensaje de error
            return "redirect:/login?error=true";
        }
        Long institucionId = usuario.getInstitucionId();
        if (institucionId == null) {
            // El gestor no tiene institución asignada
            return "gestor/no_institucion";
        }
        Institucion inst = institucionRepository.findById(institucionId).orElse(null);
        if (inst == null) {
            // La institución asignada no existe
            return "gestor/no_institucion";
        }
        // Comprobar si faltan misión o visión; si es así, cargar el formulario de completado
        boolean necesitaCompletar = (inst.getMision() == null || inst.getMision().isBlank())
                || (inst.getVision() == null || inst.getVision().isBlank());
        if (necesitaCompletar) {
            model.addAttribute("institucion", inst);
            // Listas de grados y jornadas usando Arrays.asList (compatibilidad Java 8)
            List<String> grados = java.util.Arrays.asList(
                    "Primero", "Segundo", "Tercero", "Cuarto", "Quinto",
                    "Sexto", "Séptimo", "Octavo", "Noveno", "Décimo", "Undécimo");
            List<String> jornadas = java.util.Arrays.asList(
                    "Diurna", "Nocturna", "Completa", "Sabatina");
            model.addAttribute("grados", grados);
            model.addAttribute("jornadas", jornadas);
            return "gestor/completar_institucion";
        }
        // Si todo está completo, mostrar el panel del gestor
        return "gestor/dashboard";
    }

    /**
     * Procesa el formulario de completado de institución y persiste los cambios.
     * Convierte las listas de grados y jornadas en cadenas separadas por comas.
     */
    @PostMapping("/completar-institucion")
    public String completarInstitucion(@ModelAttribute("institucion") Institucion institucion,
                                       @RequestParam(value = "gradosSeleccionados", required = false) List<String> gradosSeleccionados,
                                       @RequestParam(value = "jornadasSeleccionadas", required = false) List<String> jornadasSeleccionadas,
                                       @RequestParam(value = "cuposPorGrado", required = false) String cuposPorGrado) {
        if (gradosSeleccionados != null) {
            institucion.setGradosAcademicos(String.join(",", gradosSeleccionados));
        }
        if (jornadasSeleccionadas != null) {
            institucion.setJornadas(String.join(",", jornadasSeleccionadas));
        }
        institucion.setCuposPorGrado(cuposPorGrado);
        institucionRepository.save(institucion);
        return "redirect:/gestor/dashboard";
    }

    /**
     * Muestra la lista de citas programadas para la institución del gestor.
     */
    @GetMapping("/citas-programadas")
    public String citasProgramadas(Authentication authentication, Model model) {
        // Obtener al usuario de forma segura
        Usuario usuario = usuarioRepository.findByCorreo(authentication.getName()).orElse(null);
        if (usuario == null) {
            return "redirect:/login?error=true";
        }
        Long institucionId = usuario.getInstitucionId();
        if (institucionId == null) {
            return "gestor/no_institucion";
        }
        List<Cita> citas = citaRepository.findByInstitucionId(institucionId);
        model.addAttribute("citas", citas);
        return "gestor/citas_programadas";
    }

    /**
     * Vista placeholder para la gestión de cursos. Se puede implementar después.
     */
    @GetMapping("/cursos")
    public String cursos() {
        return "gestor/cursos";
    }
}
