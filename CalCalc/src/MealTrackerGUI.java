import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class MealTrackerGUI extends JFrame {

    private final ArrayList<MealRecord> meals = new ArrayList<>();
    private final DefaultTableModel tableModel;

    public MealTrackerGUI() {

        // --------  DARK THEME --------
        Color bg = new Color(18, 18, 18);
        Color card = new Color(28, 28, 28);
        Color text = new Color(230, 230, 230);

        UIManager.put("Panel.background", bg);
        UIManager.put("Button.background", new Color(40, 40, 40));
        UIManager.put("Button.foreground", text);
        UIManager.put("Label.foreground", text);
        UIManager.put("Table.background", new Color(25, 25, 25));
        UIManager.put("Table.foreground", text);

        setTitle("Meal Tracker");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bg);

        // -------- TITLE --------
        JLabel title = new JLabel("MEAL TRACKER", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(title, BorderLayout.NORTH);

        // -------- TABLE (MAIN AREA) --------
        String[] columns = {"Meal", "Food", "Calories", "Protein(g)", "Carbs(g)", "Fats(g)"};
        tableModel = new DefaultTableModel(columns, 0);

        JTable table = new JTable(tableModel);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        add(new JScrollPane(table), BorderLayout.CENTER);

        // --------BUTTON BAR --------
        JPanel bottomBar = new JPanel(new GridLayout(1, 5, 10, 10));
        bottomBar.setBackground(card);
        bottomBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton addBtn = bigButton("➕ Add Meal");
        JButton totalsBtn = bigButton("📊 Daily Totals");
        JButton saveBtn = bigButton("💾 Save");
        JButton clearBtn = bigButton("🗑 Clear");
        JButton exitBtn = bigButton("❌ Exit");

        bottomBar.add(addBtn);
        bottomBar.add(totalsBtn);
        bottomBar.add(saveBtn);
        bottomBar.add(clearBtn);
        bottomBar.add(exitBtn);

        add(bottomBar, BorderLayout.SOUTH);

        // -------- BUTTON ACTIONS --------
        addBtn.addActionListener(e -> addMealDialog());
        totalsBtn.addActionListener(e -> showTotals());
        saveBtn.addActionListener(e -> saveToFile());
        clearBtn.addActionListener(e -> clearTable());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    // -------- STYLE BUTTON --------
    private JButton bigButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(160, 60));
        btn.setFocusPainted(false);
        return btn;
    }

    // -------- ADD MEAL FORM (ENTER = NEXT FIELD) --------
    private void addMealDialog() {

        String[] mealTypes = {"Breakfast", "Lunch", "Dinner", "Snacks"};

        JComboBox<String> mealBox = new JComboBox<>(mealTypes);
        JTextField name = new JTextField();
        JTextField calories = new JTextField();
        JTextField protein = new JTextField();
        JTextField carbs = new JTextField();
        JTextField fats = new JTextField();

        // Make ENTER move to next field instead of error
        addEnterKeyNavigation(name, calories);
        addEnterKeyNavigation(calories, protein);
        addEnterKeyNavigation(protein, carbs);
        addEnterKeyNavigation(carbs, fats);
        addEnterKeyNavigation(fats, mealBox); // last field loops back

        JPanel panel = new JPanel(new GridLayout(6, 2, 8, 8));
        panel.add(new JLabel("Meal Type:")); panel.add(mealBox);
        panel.add(new JLabel("Food Name:")); panel.add(name);
        panel.add(new JLabel("Calories:")); panel.add(calories);
        panel.add(new JLabel("Protein (g):")); panel.add(protein);
        panel.add(new JLabel("Carbs (g):")); panel.add(carbs);
        panel.add(new JLabel("Fats (g):")); panel.add(fats);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Add Meal",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            try {
                FoodInfo food = new FoodInfo();
                food.setName(name.getText());
                food.setCalories(Integer.parseInt(calories.getText()));
                food.setProtein(Integer.parseInt(protein.getText()));
                food.setCarbs(Integer.parseInt(carbs.getText()));
                food.setFats(Integer.parseInt(fats.getText()));

                String mealType = (String) mealBox.getSelectedItem();
                meals.add(new MealRecord(mealType, food));

                tableModel.addRow(new Object[]{
                        mealType,
                        food.getName(),
                        food.getCalories(),
                        food.getProtein(),
                        food.getCarbs(),
                        food.getFats()
                });

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid numbers.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // -------- HELPER: Move to next field when ENTER is pressed --------
    private void addEnterKeyNavigation(JComponent current, JComponent next) {
        current.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    next.requestFocus();
                }
            }
        });
    }

    // -------- DAILY TOTALS --------
    private void showTotals() {
        int c = 0, p = 0, car = 0, f = 0;

        for (MealRecord m : meals) {
            FoodInfo x = m.getFood();
            c += x.getCalories();
            p += x.getProtein();
            car += x.getCarbs();
            f += x.getFats();
        }

        String msg = "DAILY TOTALS\n\n"
                + "Calories: " + c + "\n"
                + "Protein: " + p + "g\n"
                + "Carbs: " + car + "g\n"
                + "Fats: " + f + "g";

        JOptionPane.showMessageDialog(this, msg,
                "Daily Totals",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // -------- SAVE TO FILE --------
    private void saveToFile() {
        try (FileWriter writer = new FileWriter("meal_log.txt")) {
            for (MealRecord m : meals) {
                writer.write(m.toString() + "\n");
            }
            JOptionPane.showMessageDialog(this, "Saved to meal_log.txt");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Save failed.");
        }
    }

    // -------- CLEAR TABLE --------
    private void clearTable() {
        meals.clear();
        tableModel.setRowCount(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MealTrackerGUI().setVisible(true));
    }
}
