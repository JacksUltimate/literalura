public enum Idioma {
    ESPANOL("es", "Español"),
    INGLES("en", "Inglés"),
    FRANCES("fr", "Francés"),
    PORTUGUES("pt", "Portugués");

    private String codigo;
    private String idioma;

    Idioma(String codigo, String idioma) {
        this.codigo = codigo;
        this.idioma = idioma;
    }

    public String getCodigo() {
        return codigo;
    }

    public static Idioma fromString(String text) {
        for (Idioma idioma : Idioma.values()) {
            if (idioma.codigo.equalsIgnoreCase(text)) {
                return idioma;
            }
        }
        throw new IllegalArgumentException("Ningun idioma encontrado: " + text);
    }

    public String getIdioma() {
        return idioma;
    }
}