package renderer;

import model.TableData;

/**
 * Этот класс создан для примера,
 * благодаря такому подходу с разделением интерфейсов и соблюдения принципам SOLID,
 * мы можем реализовывать разные решения в более удобной вариации,
 * через разные форматы вывода, консоль, HTML и т.д.
 */
public class HtmlTableRenderer implements TableRendererInterface {
    
    @Override
    public void render(TableData tableData) {
        int size = tableData.getSize();
        
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("    <title>Таблица умножения</title>\n");
        html.append("    <style>\n");
        html.append("        table { border-collapse: collapse; margin: 20px; }\n");
        html.append("        th, td { border: 1px solid #333; padding: 8px; text-align: center; }\n");
        html.append("        th { background-color: #f0f0f0; }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <h1>Таблица умножения</h1>\n");
        html.append("    <table>\n");

        html.append("        <tr><th></th>");
        for (int j = 1; j <= size; j++) {
            html.append("<th>").append(j).append("</th>");
        }
        html.append("</tr>\n");

        for (int i = 1; i <= size; i++) {
            html.append("        <tr><th>").append(i).append("</th>");
            for (int j = 1; j <= size; j++) {
                html.append("<td>").append(tableData.getValue(i - 1, j - 1)).append("</td>");
            }
            html.append("</tr>\n");
        }
        
        html.append("    </table>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        System.out.println(html.toString());
    }
}
