/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.jzy3d.plot3d.primitives;

import java.awt.Font;
import java.util.Locale;
import org.jogamp.vecmath.Point3d;
import org.jzy3d.colors.Color;
import org.jzy3d.maths.Coord3d;
import org.jzy3d.plot3d.text.drawable.DrawableText;

/**
 * A factory to create a label
 * @author Dominik Scharnagl
 */
public class LabelFactory {
    private static final int LABEL_SIZE = 14;
    private static final String LABEL_FACE = boldFace();
    
    private static LabelFactory singelton;
    private final float labelOffset = 0.5f;
    
    /**
     * Private constructor for singeltons
     */
    private LabelFactory(){
        
    }

    // Jzy3d's native desktop painter constructs a PLAIN font from the name and size.
    // Give it the resolved bold face so it keeps the weight when drawing the label.
    private static String boldFace() {
        for (String family : new String[]{"Helvetica", "Arial", "DejaVu Sans", "Liberation Sans"}) {
            Font font = new Font(family, Font.BOLD, LABEL_SIZE);
            if (!Font.DIALOG.equals(font.getFamily(Locale.ROOT))) {
                return font.getFontName(Locale.ROOT);
            }
        }
        return Font.SANS_SERIF;
    }
    
    /**
     * Returns the singelton instance of the label factory
     * @return the label factory singelton
     */
    public static LabelFactory getInstance(){
        if(singelton == null){
            singelton = new LabelFactory();
        }
        return singelton;
    }
    
    /**
     * Creates a new label
     * @param location the location of the label
     * @param text the text of the label
     * @param color the color of the text
     * @return the label as a text instance
     */
    public DrawableText addLabel(Point3d location, String text, Color color){
        Coord3d coord3d = new Coord3d();
        coord3d.set((float) location.x, (float) location.y, (float) location.z);
        DrawableText label = new DrawableText(text, coord3d, color);
        label.setDefaultFont(new org.jzy3d.painters.Font(LABEL_FACE, Font.BOLD, LABEL_SIZE));
        return label;
    }
    
    /**
     * Returns the current offset
     * @return the offset. 
     */
    public float getOffset(){
        return this.labelOffset;
    }
}
