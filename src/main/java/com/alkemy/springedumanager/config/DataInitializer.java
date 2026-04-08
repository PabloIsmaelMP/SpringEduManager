package com.alkemy.springedumanager.config;

import com.alkemy.springedumanager.model.Curso;
import com.alkemy.springedumanager.model.Estudiante;
import com.alkemy.springedumanager.service.CursoService;
import com.alkemy.springedumanager.service.EstudianteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(CursoService cursoService, EstudianteService estudianteService) {
        return args -> {
            // Crear cursos de prueba
            Curso curso1 = new Curso("Desarrollo Java Full Stack", "Aprende Java, Spring y SQL.");
            Curso curso2 = new Curso("Seguridad con Spring Security", "Protección de aplicaciones web.");
            cursoService.save(curso1);
            cursoService.save(curso2);

            // Crear estudiantes de prueba
            Estudiante e1 = new Estudiante("Juan", "Pérez", "juan.perez@example.com");
            e1.setCurso(curso1);
            estudianteService.save(e1);

            Estudiante e2 = new Estudiante("María", "López", "maria.lopez@example.com");
            e2.setCurso(curso2);
            estudianteService.save(e2);
        };
    }
}
