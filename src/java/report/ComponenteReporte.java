package report;

/**
 * Patron Composite: tanto un dato simple (ReporteSimple) como un grupo
 * de datos (ReporteCompuesto) se tratan de la misma forma, para poder
 * armar el dashboard del admin combinando metricas sin condicionales.
 */
public interface ComponenteReporte {

    String getTitulo();

    String generarHtml();

}
