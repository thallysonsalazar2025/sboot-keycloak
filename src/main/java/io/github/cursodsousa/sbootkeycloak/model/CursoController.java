package io.github.cursodsousa.sbootkeycloak.model;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("cursos")
public class CursoController {

    @GetMapping("/java")
    public ResponseEntity<Curso> obterCursoJava() {
        return ResponseEntity.ok(new Curso(UUID.randomUUID(), "Java", "Programação"));
    }

    @GetMapping("/spring")
    public ResponseEntity<Curso> obterCursoSpring() {
        return ResponseEntity.ok(new Curso(UUID.randomUUID(), "Spring", "Programação"));
    }

    @GetMapping("/exclusivos")
    public ResponseEntity<List<Curso>> obterCursosExclusivos() {
        var angular = new Curso(UUID.randomUUID(), "Angular", "Programação");
        var react = new Curso(UUID.randomUUID(), "React", "Programação");
        var estruturaDeDados = new Curso(UUID.randomUUID(), "Estrutura de Dados", "Programação");

        return ResponseEntity.ok(List.of(angular, react, estruturaDeDados));
    }
    @GetMapping("/exclusivosAbertos")
    public ResponseEntity<List<Curso>> obterCursosAbertos() {
        var mysql = new Curso(UUID.randomUUID(), "MYSQL", "Programação");
        var dbOracle = new Curso(UUID.randomUUID(), "ORACLE", "Programação");
        return ResponseEntity.ok(List.of(mysql, dbOracle));
    }

    @PreAuthorize("hasRole('admin')")
    @GetMapping("/admin")
    public ResponseEntity<Curso> obterCursoAdmin() {
        return ResponseEntity.ok(new Curso(UUID.randomUUID(), "Admin", "Programação"));
    }

    @PreAuthorize("hasRole('user')")
    @GetMapping("/user")
    public ResponseEntity<Curso> obterCursoUser() {
        return ResponseEntity.ok(new Curso(UUID.randomUUID(), "User", "Programação"));
    }

    @PreAuthorize("hasAnyRole('admin', 'user')")
    @GetMapping("/admin-user")
    public ResponseEntity<Curso> obterCursoAdminUser() {
        return ResponseEntity.ok(new Curso(UUID.randomUUID(), "Admin-User", "Programação"));
    }

}
