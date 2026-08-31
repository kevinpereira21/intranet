package intranet.com.intranet.application.usecase.digitaldocument;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentSignature;
import lombok.AllArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Entities;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.sql.Timestamp;

@Service
@AllArgsConstructor
public class GenerateDigitalDocumentPdf {

    private final FindDigitalDocumentById findDigitalDocumentById;

    public byte[] execute(Integer documentId) {
        DigitalDocument document = findDigitalDocumentById.execute(documentId)
                .orElseThrow(() -> new IllegalArgumentException("Documento não encontrado"));

        return renderPdf(buildHtml(document));
    }

    private byte[] renderPdf(String html) {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(html, null);
            builder.toStream(outputStream);
            builder.run();
            return outputStream.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("Não foi possível gerar o PDF do documento", e);
        }
    }

    private String buildHtml(DigitalDocument document) {
        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8" />
                    <style>
                        @page { size: A4; margin: 20mm; }
                        body {
                            font-family: Arial, Helvetica, sans-serif;
                            color: #111827;
                            font-size: 12px;
                            line-height: 1.5;
                        }
                        h1, h2, h3 { margin: 0 0 12px 0; }
                        p { margin: 0 0 10px 0; }
                        .document-content { min-height: 620px; }
                        .document-signatures {
                            border-top: 1px solid #d1d5db;
                            margin-top: 32px;
                            padding-top: 16px;
                            page-break-inside: avoid;
                        }
                        .signature-item {
                            border: 1px solid #d1d5db;
                            padding: 10px;
                            margin-top: 8px;
                        }
                        .muted { color: #6b7280; }
                    </style>
                </head>
                <body>
                    <main>
                        <div class="document-content">
                            %s
                        </div>
                        <div class="document-signatures">
                            <h3>Assinaturas</h3>
                            %s
                        </div>
                    </main>
                </body>
                </html>
                """.formatted(toXhtmlBody(document.getContentHtml()), buildSignaturesHtml(document));
    }

    private String buildSignaturesHtml(DigitalDocument document) {
        if (document.getSignatures() == null || document.getSignatures().isEmpty()) {
            return "<p class=\"muted\">Nenhuma assinatura registrada.</p>";
        }

        StringBuilder html = new StringBuilder();
        for (DigitalDocumentSignature signature : document.getSignatures()) {
            html.append("""
                    <div class="signature-item">
                        <strong>Assinado eletronicamente</strong><br />
                        <span>%s</span><br />
                        <small>%s</small>
                    </div>
                    """.formatted(escape(signature.getSignerName()), formatDate(signature.getDate())));
        }
        return html.toString();
    }

    private String toXhtmlBody(String html) {
        Document document = Jsoup.parseBodyFragment(html == null ? "" : html);
        document.outputSettings()
                .syntax(Document.OutputSettings.Syntax.xml)
                .escapeMode(Entities.EscapeMode.xhtml)
                .charset("UTF-8")
                .prettyPrint(false);
        return document.body().html();
    }

    private String formatDate(Timestamp value) {
        return value != null ? value.toString() : "";
    }

    private String escape(String value) {
        return value == null
                ? ""
                : value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#039;");
    }
}
