package com.univo.backend_app.services;

import com.univo.backend_app.models.ProductoDTO;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InteligenciaArtificialService {

    private final ChatClient chatClient;

    // Spring Boot inyecta inyecta el cliente ya configurado para hablar con Groq
    public InteligenciaArtificialService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String generarReportePredictivo(List<ProductoDTO> productos) {
        if (productos.isEmpty()) {
            return "No hay datos operativos suficientes en MySQL para generar una proyección de inventario.";
        }

        // 1. 🧮 CÁLCULOS MATEMÁTICOS PRECISOS REALIZADOS POR JAVA
        double ingresosTotales = 0;
        double costoTotalVendido = 0;
        StringBuilder alertasDesabastecimiento = new StringBuilder();
        StringBuilder propuestasReabastecimiento = new StringBuilder();

        for (ProductoDTO p : productos) {
            // Calcular ingresos por producto
            double ingresosProducto = p.getUnidadesVendidas() * p.getPrecioVenta();
            double costoProducto = p.getUnidadesVendidas() * p.getCostoAdquisicion();
            ingresosTotales += ingresosProducto;
            costoTotalVendido += costoProducto;

            // ⚠️ Alerta de Desabastecimiento Real (Stock Actual < Stock Mínimo)
            if (p.getStockActual() < p.getStockMinimo()) {
                alertasDesabastecimiento.append(String.format("- %s (Cat: %s): Stock Actual (%d) es menor que Stock Mínimo (%d). SE RECOMIENDA REABASTECER INMEDIATAMENTE.\n",
                        p.getNombre(), p.getCategoria(), p.getStockActual(), p.getStockMinimo()));

                // Calcular unidades faltantes reales para la propuesta de reabastecimiento
                int unidadesFaltantes = p.getStockMinimo() - p.getStockActual();
                double costoCompra = unidadesFaltantes * p.getCostoAdquisicion();
                propuestasReabastecimiento.append(String.format("- %s: Comprar %d unidades a $%.2f cada una (Costo total: $%.2f).\n",
                        p.getNombre(), unidadesFaltantes, p.getCostoAdquisicion(), costoCompra));
            } else {
                propuestasReabastecimiento.append(String.format("- %s: No se requiere reabastecimiento urgente (Stock Actual > Stock Mínimo).\n", p.getNombre()));
            }
        }

        // Calcular Margen de Ganancia Total
        double margenGananciaTotal = ingresosTotales > 0
                ? ((ingresosTotales - costoTotalVendido) / ingresosTotales) * 100
                : 0.0;

        // 2. 📝 CONSTRUCCIÓN DEL CONTEXTO DE DATOS SEGUROS
        StringBuilder contextoSeguro = new StringBuilder();
        contextoSeguro.append("DATOS OPERATIVOS PROCESADOS POR EL SISTEMA (ESTRICTAMENTE EXACTOS):\n\n");

        contextoSeguro.append("MÉTRICAS FINANCIERAS:\n");
        contextoSeguro.append(String.format("- Ingresos Totales Generados: $%.2f\n", ingresosTotales));
        contextoSeguro.append(String.format("- Margen de Ganancia Estimado Total: %.2f%%\n\n", margenGananciaTotal));

        contextoSeguro.append("ESTADO DE ALERTAS DE DESABASTECIMIENTO:\n");
        if (alertasDesabastecimiento.length() == 0) {
            contextoSeguro.append("- No se detectan productos en desabastecimiento crítico.\n\n");
        } else {
            contextoSeguro.append(alertasDesabastecimiento).append("\n");
        }

        contextoSeguro.append("PROPUESTAS AUTOMATIZADAS DE REABASTECIMIENTO:\n");
        contextoSeguro.append(propuestasReabastecimiento).append("\n");

        contextoSeguro.append("DETALLE DE INVENTARIO PARA ANÁLISIS COMPLEMENTARIO:\n");
        for (ProductoDTO p : productos) {
            contextoSeguro.append(String.format("- %s (Cat: %s) | Stock: %d/%d | Vendidos: %d uds.\n",
                    p.getNombre(), p.getCategoria(), p.getStockActual(), p.getStockMinimo(), p.getUnidadesVendidas()));
        }

        // 3. 🤖 CONFIGURACIÓN DEL PROMPT PARA LA IA
        String systemPrompt = """
                Eres el motor analítico avanzado de InvenMax IA, un SaaS de optimización de inventarios y ventas comerciales.
                Tu único objetivo es estructurar, dar formato ejecutivo y redactar un Informe Analítico de Inventario y Ventas Profesional.
                
                REGLAS CRÍTICAS DE NEGOCIO:
                1. NO realices sumas, restas ni cálculos de porcentajes nuevos. Utiliza ÚNICAMENTE los valores financieros, ingresos y márgenes ya calculados por el sistema que se te proporcionan en el prompt del usuario.
                2. Limítate a redactar el informe respetando fielmente las alertas de desabastecimiento y propuestas numéricas pre-calculadas en el texto del usuario.
                
                Responde en un tono estrictamente corporativo, ejecutivo y conciso utilizando viñetas claras organizadas en secciones como: Informe Analítico, Señales de Desabastecimiento, Métricas Financieras y Recomendaciones.
                """;

        return chatClient.prompt()
                .system(systemPrompt)
                .user("Por favor, redacta el informe analítico utilizando estrictamente esta estructura y datos provistos:\n\n" + contextoSeguro.toString())
                .call()
                .content();
    }

    // Este metodo recibirá las preguntas desde el controlador y nos devolverá la respuesta de Groq
    public String generarRespuestaSimple(String preguntaUsuario) {
        return chatClient.prompt()
                .user(preguntaUsuario)
                .call()
                .content();
    }
    // Este metodo recibirá el nombre de un producto nuevo y devuelva automáticamente la categoría ideal del inventario y el nivel de stock mínimo recomendado (Lógica del SaaS InvenMax)
    public String analizarDatosSaaS(String descripcionProducto) {
        String systemPrompt = "Eres el motor de IA de InvenMax. Recibe el nombre de un producto nuevo. " +
                "Responde EXCLUSIVAMENTE en este formato: CATEGORÍA: [Categoría] | STOCK MÍNIMO RECOMENDADO: [5-50] | PRECIO VENTA SUGERIDO: [Valor]. " +
                "No agregues introducciones.";

        return chatClient.prompt()
                .system(systemPrompt)
                .user(descripcionProducto)
                .call()
                .content();
    }
}