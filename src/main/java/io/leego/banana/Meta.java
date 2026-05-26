package io.leego.banana;

import java.util.Map;

/**
 * @author Yihleego
 */
public class Meta {

    private Font font;

    private Option option;

    private Map<Integer, String[]> figletMap;

    private String comment;

    public Meta(Font font, Option option, Map<Integer, String[]> figletMap, String comment) {
        this.font = font;
        this.option = option;
        this.figletMap = figletMap;
        this.comment = comment;
    }

    public Font getFont() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFont(Font font) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Option getOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOption(Option option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<Integer, String[]> getFigletMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFigletMap(Map<Integer, String[]> figletMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setComment(String comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
