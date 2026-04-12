package MultiPanels;

import org.junit.jupiter.api.Test;
import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

class SwingAppTest {

    @Test
    void testCreateBorderFrame() {
        SwingApp app = new SwingApp();
        JFrame frame = app.createBorderFrame();

        assertNotNull(frame);
        assertEquals(600, frame.getWidth());
        assertEquals(400, frame.getHeight());
        assertEquals(JFrame.EXIT_ON_CLOSE, frame.getDefaultCloseOperation());

        Container contentPane = frame.getContentPane();
        assertEquals(1, contentPane.getComponentCount());
        assertTrue(contentPane.getComponent(0) instanceof JPanel);

        JPanel mainPanel = (JPanel) contentPane.getComponent(0);
        assertTrue(mainPanel.getLayout() instanceof CardLayout);

        assertEquals(3, mainPanel.getComponentCount());
        Component[] panels = mainPanel.getComponents();
        assertTrue(panels[0] instanceof JPanel);
        assertTrue(panels[1] instanceof JPanel);
        assertTrue(panels[2] instanceof JPanel);
    }

    @Test
    void testCreateJMenuBar() {
        SwingApp app = new SwingApp();
        JMenuBar menuBar = app.createJMenuBar();
        assertEquals(3, menuBar.getMenuCount());

        JMenu fileMenu = menuBar.getMenu(0);
        assertEquals("File", fileMenu.getText());
        assertEquals(1, fileMenu.getItemCount());
        assertEquals("Exit", fileMenu.getItem(0).getText());

        JMenu viewMenu = menuBar.getMenu(1);
        assertEquals("View", viewMenu.getText());
        assertEquals(3, viewMenu.getItemCount());
        assertEquals("Home", viewMenu.getItem(0).getText());
        assertEquals("Setting", viewMenu.getItem(1).getText());
        assertEquals("About", viewMenu.getItem(2).getText());

        JMenu helpMenu = menuBar.getMenu(2);
        assertEquals("Help", helpMenu.getText());
        assertEquals(1, helpMenu.getItemCount());
        assertEquals("Info", helpMenu.getItem(0).getText());
    }
}
