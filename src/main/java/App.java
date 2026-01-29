//import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.*;
import java.util.HashMap;
import java.util.Map;

public class App
{
    public static void main( String[] args )
    {
        try {
            // Load JRXML from resources
            String jrxmlPath = "src/main/resources/reports/static_report.jrxml";

            // Compile report
            JasperReport jasperReport =
                    JasperCompileManager.compileReport(jrxmlPath);

            // Parameters
            Map<String, Object> params = new HashMap<>();
            params.put("REPORT_TITLE", "Hello from JasperReports 🚀");

            // Fill report (NO DB)
            JasperPrint jasperPrint =
                    JasperFillManager.fillReport(
                            jasperReport,
                            params,
                            new JREmptyDataSource()
                    );

            // Export PDF
            JasperExportManager.exportReportToPdfFile(
                    jasperPrint,
                    "static_report.pdf"
            );

            System.out.println("✅ Static report generated successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
