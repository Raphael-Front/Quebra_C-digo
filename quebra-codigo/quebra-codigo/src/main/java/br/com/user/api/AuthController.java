package br.com.user.api;

import br.com.user.model.Usuario;
import br.com.user.repo.UsuarioRepo;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UsuarioRepo repo;

    public AuthController(UsuarioRepo repo) { this.repo = repo; }

    public record UsernameReq(@JsonProperty("username") @NotBlank String username) {}

    @PostMapping("/username")
    public ResponseEntity<?> setUsername(@RequestBody @Valid UsernameReq req, HttpSession session, HttpServletResponse resp) {
        String nome = req.username().trim();
        if (nome.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "username obrigatório"));
        }

        Usuario u = repo.findByNome(nome).orElseGet(() -> {
            Usuario novo = new Usuario();
            novo.setNome(nome);
            novo.setEmail(nome.toLowerCase() + "@example.local");
            return repo.save(novo);
        });

        session.setAttribute("username", u.getNome());
        session.setAttribute("userId", u.getId());

        Cookie c = new Cookie("username", u.getNome());
        c.setHttpOnly(false);
        c.setPath("/");
        c.setMaxAge((int) Duration.ofDays(30).getSeconds());
        resp.addCookie(c);

        return ResponseEntity.ok(Map.of("id", u.getId(), "username", u.getNome()));
    }
}