public class AccessDeniedException extends Exception {
    public AccessDeniedException() {
        super("Accès refusé - Abonnement requis");
    }
    public AccessDeniedException(String message) {
        super(message);
    }
    public AccessDeniedException(String message, Throwable cause) {
        super(message, cause);
    }
}