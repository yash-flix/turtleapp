import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import uk.ac.leedsbeckett.oop.LBUGraphics;

public class SimpleTurtleApp extends LBUGraphics {
    
    private JTextField commandField = new JTextField();
    private JTextArea logArea = new JTextArea(7, 40);
    private Map<String, Color> colors = new HashMap<>();

    public SimpleTurtleApp() {
        super();
        initColors();
        createUI();
        log("Ready! Try: pendown, move 100, right, red, new");
    }

    private void initColors() {
        colors.put("red", Color.RED);
        colors.put("green", Color.GREEN);
        colors.put("blue", Color.BLUE);
        colors.put("black", Color.BLACK);
        colors.put("yellow", Color.YELLOW);
        colors.put("magenta", Color.MAGENTA);
        colors.put("cyan", Color.CYAN);
    }

    private void createUI() {
        JFrame frame = new JFrame("Turtle Graphics");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        
        frame.add(this, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(new JLabel(" Command: "), BorderLayout.WEST);
        bottomPanel.add(commandField, BorderLayout.CENTER);
        
        logArea.setEditable(false);
        bottomPanel.add(new JScrollPane(logArea), BorderLayout.SOUTH);
        
        frame.add(bottomPanel, BorderLayout.SOUTH);
        
        commandField.addActionListener(this::handleCommand);
        
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleCommand(ActionEvent e) {
        String cmd = commandField.getText().trim();
        if (!cmd.isEmpty()) {
            executeCommand(cmd);
            commandField.setText("");
        }
    }

    private void executeCommand(String command) {
        String cmd = command.toLowerCase().trim();
        log("> " + command);

        // Single word commands
        switch (cmd) {
            case "penup": penUp(); log("Pen up"); return;
            case "pendown": penDown(); log("Pen down"); return;
            case "right": turnRight(); log("Turned right"); return;
            case "left": turnLeft(); log("Turned left"); return;
            case "reset": reset(); log("Reset position"); return;
            case "new": clear(); log("Screen cleared"); return;
        }

        // Color commands
        if (colors.containsKey(cmd)) {
            setPenColour(colors.get(cmd));
            log("Color: " + cmd);
            return;
        }

        // Movement commands with distance
        if (cmd.startsWith("move ")) {
            handleMove(cmd.substring(5), true);
        } else if (cmd.startsWith("reverse ")) {
            handleMove(cmd.substring(8), false);
        } else {
            log("ERROR: Unknown command '" + cmd + "'");
            log("Available: penup, pendown, right, left, move <number>, reverse <number>");
            log("Colors: " + colors.keySet() + ", reset, new");
        }
    }

    private void handleMove(String distanceStr, boolean forward) {
        try {
            int distance = Integer.parseInt(distanceStr.trim());
            
            if (distance <= 0) {
                log("ERROR: Distance must be positive, got: " + distance);
                return;
            }
            if (distance > 1000) {
                log("ERROR: Distance too large (max 1000), got: " + distance);
                return;
            }
            
            if (forward) {
                forward(distance);
                log("Moved forward " + distance);
            } else {
                backward(distance);
                log("Moved backward " + distance);
            }
            
        } catch (NumberFormatException ex) {
            log("ERROR: '" + distanceStr + "' is not a valid number");
        }
    }

    private void log(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SimpleTurtleApp::new);
    }
}
