public class ContentNotFoundException extends Exception {
    public ContentNotFoundException() {
        super("Contenu non trouvé");
    }
        public ContentNotFoundException(String message) {
        super(message);
    }
    public ContentNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}