package report;

import java.util.ArrayList;
import java.util.List;

public class ReporteCompuesto implements ComponenteReporte {

    private final String titulo;
    private final List<ComponenteReporte> hijos = new ArrayList<>();

    public ReporteCompuesto(String titulo) {
        this.titulo = titulo;
    }

    public ReporteCompuesto agregar(ComponenteReporte componente) {
        hijos.add(componente);
        return this;
    }

    @Override
    public String getTitulo() {
        return titulo;
    }

    @Override
    public String generarHtml() {

        StringBuilder sb = new StringBuilder();

        sb.append("<section class=\"grupo-reporte\">");
        sb.append("<h3>").append(titulo).append("</h3>");
        sb.append("<div class=\"grid-metricas\">");

        for (ComponenteReporte hijo : hijos) {
            sb.append(hijo.generarHtml());
        }

        sb.append("</div></section>");

        return sb.toString();

    }
}
