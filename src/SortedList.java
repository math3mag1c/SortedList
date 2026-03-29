import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Objects;

public class SortedList {
    private ArrayList<String> sortedList = new ArrayList<>();

    public void addNewString(String newString) {
        int index = findIndex(newString);
        sortedList.add(index, newString);
    }

    public int findIndex(String searchString) {
        int low = 0;
        int high = sortedList.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = sortedList.get(mid).compareTo(searchString);

            if (cmp < 0) {
                low = mid + 1;
            } else if (cmp > 0) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return low;
    }

    public void createGUI() {
        JFrame frame = new JFrame("Sorted List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        JTextField inputField = new JTextField(15);
        JButton addButton = new JButton("Add String");
        JButton searchButton = new JButton("Search String");
        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Input:"));
        inputPanel.add(inputField);
        inputPanel.add(addButton);
        inputPanel.add(searchButton);

        addButton.addActionListener(e -> {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                addNewString(text);
                displayArea.setText("Added: " + text + "\nFull List: " + sortedList.toString());
                inputField.setText("");
            }
        });

        searchButton.addActionListener(e -> {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                int index = findIndex(text);

                if (index < sortedList.size() && sortedList.get(index).equals(text)) {
                    displayArea.append("\nFound: '" + text + "' at index " + index);
                } else {
                    displayArea.append("\n" + text + " would be at index " + index);
                }
            }
        });

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        Toolkit tk = Toolkit.getDefaultToolkit();

        Dimension screenSize = tk.getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        int frameWidth = (int) (screenWidth * 0.6);
        int frameHeight = (int) (screenHeight * 0.6);

        frame.setSize(frameWidth, frameHeight);

        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        SortedList sortedList = new SortedList();
        sortedList.createGUI();
    }
}
