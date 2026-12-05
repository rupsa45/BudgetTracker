package api.BudgetTracket.Dto;

public record AuthResponse(
    String token,
    String id,
    String name,
    String email) {
}
