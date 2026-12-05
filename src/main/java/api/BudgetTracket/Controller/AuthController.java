package api.BudgetTracket.Controller;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import api.BudgetTracket.Dto.AuthResponse;
import api.BudgetTracket.Dto.LoginRequest;
import api.BudgetTracket.Dto.RegisterRequest;
import api.BudgetTracket.Service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/register")
  public ResponseEntity<String> register(
      @Valid @RequestBody RegisterRequest request) {

    authService.register(request);

    return ResponseEntity.ok("Registration successful");
  }

  @PostMapping("/login")
  public AuthResponse login(
      @Valid @RequestBody LoginRequest request) {

    return authService.login(request);
  }
}