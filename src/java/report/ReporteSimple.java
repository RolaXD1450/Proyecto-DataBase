package report;

public class ReporteSimple implements ComponenteReporte {

    private final String titulo;
    private final String valor;
    private final String icono;

    public ReporteSimple(String titulo, String valor, String icono) {
        this.titulo = titulo;
        this.valor = valor;
        this.icono = icono;
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public String generarHtml() {
        return "<div class=\"tarjeta-metrica\">"
                + "<i class=\"fa-solid " + icono + "\"></i>"
                + "<div><span class=\"valor\">" + valor + "</span>"
                + "<span class=\"titulo\">" + titulo + "</span></div>"
                + "</div>";
    }
}
