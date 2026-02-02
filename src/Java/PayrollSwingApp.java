package Java;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/* ================= INTERFACE ================= */
interface Employee {
    double calculateSalary();
    String getCategory();
}

/* ============== ABSTRACT CLASS =============== */
abstract class AbstractEmployee implements Employee {
    int id;
    String name;
    String department;
    double baseSalary;
    int hoursWorked;
    int daysWorked;

    AbstractEmployee(int id, String name, String department,
                     double baseSalary, int hoursWorked, int daysWorked) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.baseSalary = baseSalary;
        this.hoursWorked = hoursWorked;
        this.daysWorked = daysWorked;
    }
}

/* ============== EMPLOYEE TYPES =============== */
class FullTimeEmployee extends AbstractEmployee {
    FullTimeEmployee(int id, String name, String dept,
                     double salary, int days) {
        super(id, name, dept, salary, 0, days);
    }

    public double calculateSalary() {
        return baseSalary + (daysWorked * 300);
    }

    public String getCategory() { return "👨‍💼 Full-Time"; }
}

class PartTimeEmployee extends AbstractEmployee {
    PartTimeEmployee(int id, String name, String dept,
                     int hours) {
        super(id, name, dept, 0, hours, 0);
    }

    public double calculateSalary() {
        return hoursWorked * 250;
    }

    public String getCategory() { return "🧑‍💻 Part-Time"; }
}

class ContractEmployee extends AbstractEmployee {
    ContractEmployee(int id, String name, String dept,
                     double salary) {
        super(id, name, dept, salary, 0, 0);
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public String getCategory() { return "📝 Contract"; }
}

class InternEmployee extends AbstractEmployee {
    InternEmployee(int id, String name, String dept,
                   int days) {
        super(id, name, dept, 0, 0, days);
    }

    public double calculateSalary() {
        return daysWorked * 500;
    }

    public String getCategory() { return "🎓 Intern"; }
}

/* ================= DASHBOARD UI ================= */
public class PayrollSwingApp extends JFrame {

    ArrayList<AbstractEmployee> employees = new ArrayList<>();

    JTextField idField, nameField, deptField;
    JTextField salaryField, hoursField, daysField;
    JComboBox<String> typeBox;
    JTextArea output;

    public PayrollSwingApp() {

        setTitle("Payroll Management Dashboard");
        setSize(1100, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createTopBar(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);

        setVisible(true);
    }

    JPanel createTopBar() {
        JPanel top = new JPanel(new BorderLayout());
        JLabel title = new JLabel("💼 Payroll Management System");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(0, 102, 204));
        top.add(title, BorderLayout.WEST);
        return top;
    }

    JPanel createMainPanel() {
        JPanel main = new JPanel(new GridLayout(1, 2, 20, 20));
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        main.add(createFormPanel());
        main.add(createOutputPanel());
        return main;
    }

    JPanel createFormPanel() {
        JPanel form = new JPanel(new GridLayout(9, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Employee Details"));

        idField = new JTextField();
        nameField = new JTextField();
        deptField = new JTextField();
        salaryField = new JTextField();
        hoursField = new JTextField();
        daysField = new JTextField();

        typeBox = new JComboBox<>(new String[]{
                "Full-Time", "Part-Time", "Contract", "Intern"
        });

        JButton addBtn = new JButton("➕ Add");
        JButton updateBtn = new JButton("🔄 Update");
        JButton viewBtn = new JButton("👀 View All");
        JButton clearBtn = new JButton("🧹 Clear");

        addBtn.addActionListener(e -> addEmployee());
        updateBtn.addActionListener(e -> updateEmployee());
        viewBtn.addActionListener(e -> viewEmployees());
        clearBtn.addActionListener(e -> clearFields());

        form.add(new JLabel("Employee ID")); form.add(idField);
        form.add(new JLabel("Name")); form.add(nameField);
        form.add(new JLabel("Department")); form.add(deptField);
        form.add(new JLabel("Base Salary")); form.add(salaryField);
        form.add(new JLabel("Hours Worked")); form.add(hoursField);
        form.add(new JLabel("Days Worked")); form.add(daysField);
        form.add(new JLabel("Employee Type")); form.add(typeBox);
        form.add(addBtn); form.add(updateBtn);
        form.add(viewBtn); form.add(clearBtn);

        return form;
    }

    JPanel createOutputPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Employee Records"));
        output = new JTextArea();
        output.setEditable(false);
        panel.add(new JScrollPane(output));
        return panel;
    }

    /* ========== LOGIC ========== */
    void addEmployee() {
        try {
            AbstractEmployee emp = createEmployeeFromInput();
            employees.add(emp);
            output.setText("✅ Employee Added Successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Input");
        }
    }

    void updateEmployee() {
        try {
            int id = Integer.parseInt(idField.getText());
            for (int i = 0; i < employees.size(); i++) {
                if (employees.get(i).id == id) {
                    employees.set(i, createEmployeeFromInput());
                    output.setText("🔄 Employee Updated Successfully!");
                    return;
                }
            }
            output.setText("❌ Employee ID Not Found!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Update Failed");
        }
    }

    AbstractEmployee createEmployeeFromInput() {
        int id = Integer.parseInt(idField.getText());
        String name = nameField.getText();
        String dept = deptField.getText();
        double salary = salaryField.getText().isEmpty() ? 0 :
                Double.parseDouble(salaryField.getText());
        int hours = hoursField.getText().isEmpty() ? 0 :
                Integer.parseInt(hoursField.getText());
        int days = daysField.getText().isEmpty() ? 0 :
                Integer.parseInt(daysField.getText());

        return switch (typeBox.getSelectedIndex()) {
            case 0 -> new FullTimeEmployee(id, name, dept, salary, days);
            case 1 -> new PartTimeEmployee(id, name, dept, hours);
            case 2 -> new ContractEmployee(id, name, dept, salary);
            default -> new InternEmployee(id, name, dept, days);
        };
    }

    void viewEmployees() {
        output.setText("");
        String[] cats = {"👨‍💼 Full-Time","🧑‍💻 Part-Time","📝 Contract","🎓 Intern"};
        for (String c : cats) {
            output.append("\n=== " + c + " ===\n");
            for (AbstractEmployee e : employees) {
                if (e.getCategory().equals(c)) {
                    output.append(
                            "ID:" + e.id +
                            " | Name:" + e.name +
                            " | Dept:" + e.department +
                            " | Salary: ₹" + e.calculateSalary() + "\n"
                    );
                }
            }
        }
    }

    void clearFields() {
        idField.setText("");
        nameField.setText("");
        deptField.setText("");
        salaryField.setText("");
        hoursField.setText("");
        daysField.setText("");
        output.setText("");
    }

    public static void main(String[] args) {
        new PayrollSwingApp();
    }
}
