package factory;

import config.RenderType;
import input.ConsoleInputReader;
import input.InputReader;
import renderer.ConsoleTableRenderer;
import renderer.HtmlTableRenderer;
import renderer.TableRendererInterface;

public class TableFactory {
    
    public static TableRendererInterface createRenderer(RenderType type) {
        return switch (type) {
            case CONSOLE -> new ConsoleTableRenderer();
            case HTML -> new HtmlTableRenderer();
        };
    }
    
    public static InputReader createInputReader() {
        return new ConsoleInputReader();
    }
}
