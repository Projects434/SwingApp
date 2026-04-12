package MultiPanels;

import org.junit.jupiter.api.Test;
import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class MultiPanelsTest {

     MultiPanels multiPanels = new MultiPanels();

    @Test
    void testCreateHomePanel() {
        JPanel homePanel = multiPanels.createHomePanel();
        assertTrue(homePanel.getLayout() instanceof BorderLayout);
        assertEquals(Color.LIGHT_GRAY, homePanel.getBackground());
        Component[] components = homePanel.getComponents();
        assertEquals(1, components.length);
        assertTrue(components[0] instanceof JLabel);

        JLabel label = (JLabel) components[0];
        assertEquals("WELCOME THIS IS THE HOMEPAGE", label.getText());
        assertEquals(JLabel.CENTER, label.getHorizontalAlignment());
        assertEquals("Arial", label.getFont().getName());
        assertEquals(Font.BOLD, label.getFont().getStyle());
        assertEquals(20, label.getFont().getSize());
    }

    @Test
    void testCreateSettingPanel() {
        JPanel settingPanel = multiPanels.createSettingPanel();
        assertTrue(settingPanel.getLayout() instanceof GridLayout);
        assertEquals(Color.LIGHT_GRAY, settingPanel.getBackground());
        Component[] components = settingPanel.getComponents();
        assertEquals(6, components.length);


        assertTrue(components[0] instanceof JLabel);
        assertEquals("User Name:", ((JLabel) components[0]).getText());

        assertTrue(components[1] instanceof JTextField);

        assertTrue(components[2] instanceof JLabel);
        assertEquals("Password:", ((JLabel) components[2]).getText());

        assertTrue(components[3] instanceof JTextField);

        assertTrue(components[4] instanceof JLabel);
        assertEquals("Notifications:", ((JLabel) components[4]).getText());

        assertTrue(components[5] instanceof JCheckBox);
        assertEquals("Enable", ((JCheckBox) components[5]).getText());
    }

    @Test
    void testCreateAboutPanel() {
        JPanel aboutPanel = multiPanels.createAboutPanel();
        assertEquals(Color.WHITE, aboutPanel.getBackground());
        Component[] components = aboutPanel.getComponents();
        assertEquals(1, components.length);
        assertTrue(components[0] instanceof JTextArea);

        JTextArea textArea = (JTextArea) components[0];
        assertFalse(textArea.isEditable());
        assertTrue(textArea.getText().contains("Java Swing Application"));
        assertTrue(textArea.getText().contains("JMenu usage"));
        assertTrue(textArea.getText().contains("CardLayout"));
    }
}
