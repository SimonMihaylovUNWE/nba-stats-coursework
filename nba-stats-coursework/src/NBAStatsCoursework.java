import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Vector;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

public class NBAStatsCoursework {
    static final String TOPIC = "NBA статистика на играчи";
    static final String STUDENT = "Саймън Михайлов";
    static final String FACULTY_NUMBER = "24180258";
    static final String GROUP = "1975";

    JScrollPane scrollPane;
    JTable table;
    String connectionUrl =
                    "jdbc:sqlserver://localhost:1433;"
                  + "DatabaseName=nbastats;encrypt=true;"
                  + "trustServerCertificate=true;user=sa;password=YourStrong!Pass1";

    public JMenuBar createMenuBar() {
        JMenuBar menuBar;
        JMenu menu;
        JMenuItem menuItem;

        // Създаване на меню бар
        menuBar = new JMenuBar();

        // Създаване на първото меню
        menu = new JMenu("File");
        menu.setMnemonic(KeyEvent.VK_F);

        // a JMenuItem
        menuItem = new JMenuItem("Exit", KeyEvent.VK_X);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        // Създаване на второто меню
        menu = new JMenu("Data");
        menu.setMnemonic(KeyEvent.VK_D);

        // Група от менюта JMenuItems
        menuItem = new JMenuItem("Create new", KeyEvent.VK_N);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createNew();
            }
        });
        menu.add(menuItem);
        menuItem = new JMenuItem("Delete row", KeyEvent.VK_D);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteRow();
            }
        });
        menu.add(menuItem);
        menuItem = new JMenuItem("Refresh table", KeyEvent.VK_R);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshTable();
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        // Създаване на третото меню - Help с диалогов прозорец About
        menu = new JMenu("Help");
        menu.setMnemonic(KeyEvent.VK_H);
        menuItem = new JMenuItem("About", KeyEvent.VK_A);
        menuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(scrollPane,
                        "Тема: " + TOPIC + "\n"
                        + "Изготвил: " + STUDENT + "\n"
                        + "Факултетен номер: " + FACULTY_NUMBER + "\n"
                        + "Група: " + GROUP,
                        "About", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        menu.add(menuItem);
        menuBar.add(menu);

        return menuBar;
    }

    public Container createContentPane() {
        // Създаване панела със съдържанието който ще се показва
        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setOpaque(true);

        // Създаване на таблица
        table = new JTable(selectData());
        table.setPreferredScrollableViewportSize(new Dimension(700, 300));
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);
        scrollPane = new JScrollPane(table);

        // Добавяне на таблицата към панела със съдържанието
        contentPane.add(scrollPane, BorderLayout.CENTER);

        return contentPane;
    }

    /**
     * Обновяване на таблицата
     */
    private TableModel selectData() {
        try (
            // Създаване на обект за връзка
            //  с базата данни 'Connection' с име 'conn'
            Connection conn = DriverManager.getConnection(connectionUrl);

            // Създаване на обект 'Statement' с име 'stmt' вътре
            // във връзката, която е създадена
            Statement stmt = conn.createStatement();) {
//  Писане на SQL заявка. Изпълнение на SQL заявката чрез 'Statement'
// Резултатът от заявката се връща в обект 'ResultSet' с име 'rset'
            String strSelect = "select * from players order by id";
            ResultSet rset = stmt.executeQuery(strSelect);

            // Инициализиране на колекция за имената на колоните
            Vector<String> columnNames = new Vector<>();
            columnNames.add("ID");
            columnNames.add("Name");
            columnNames.add("Team");
            columnNames.add("Pos");
            columnNames.add("Games");
            columnNames.add("PPG");
            columnNames.add("RPG");
            columnNames.add("APG");

            // Инициализиране на колекция за данните на редовете
            Vector<Vector<String>> data = new Vector<>();

            while (rset.next()) { // Повторяне на обработването на всеки ред

                // извличане на 'int'-клетка в реда
                int id = rset.getInt("id");
                // извличане на 'String'-клетки в реда
                String name = rset.getString("name");
                String team = rset.getString("team");
                String position = rset.getString("position");
                // извличане на 'int'-клетка в реда
                int games = rset.getInt("games");
                // извличане на 'double'-клетки в реда
                double ppg = rset.getDouble("ppg");
                double rpg = rset.getDouble("rpg");
                double apg = rset.getDouble("apg");

                // Инициализиране на колекция за текущия ред
                Vector<String> currentRow = new Vector<>();
                currentRow.add(id + "");
                currentRow.add(name);
                currentRow.add(team);
                currentRow.add(position);
                currentRow.add(games + "");
                currentRow.add(ppg + "");
                currentRow.add(rpg + "");
                currentRow.add(apg + "");

                // Добавяне на текущия ред към колекцията с данни за редовете
                data.add(currentRow);
            }

            // Създаване на модел на таблицата от колекцията
            // с данни за редовете със зададените имена на колоните
            return new DefaultTableModel(data, columnNames);

        } catch (SQLException ex) {
        // Показване на диалог вместо ex.printStackTrace();
            JOptionPane.showMessageDialog(scrollPane, ex.toString());
        }
        // Затваряне на conn и stmt - Автоматично се извършва
        // от try-with-resources

        return null;
    }

    /**
     * Обновяване на таблицата
     */
    private void refreshTable() {
        table.setModel(selectData());
    }

    /**
     * Създаване на UI за вмъкване на данни.
     */
    private void createNew() {
        // Създаване на прозореца.
        JFrame frame = new JFrame("Нов играч");

        //Определяне какво да се случва, когато прозореца се затвори?
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        //Създаване на компоненти и тяхното поставяне в прозореца.
        // ...създаване на празен етикет...
        JPanel contentPane = new JPanel(new FlowLayout());
        contentPane.add(new JLabel("ID"));
        JTextField tfId = new JTextField(3);
        contentPane.add(tfId);
        contentPane.add(new JLabel("Name"));
        JTextField tfName = new JTextField(15);
        contentPane.add(tfName);
        contentPane.add(new JLabel("Team"));
        JTextField tfTeam = new JTextField(3);
        contentPane.add(tfTeam);
        contentPane.add(new JLabel("Pos"));
        JTextField tfPosition = new JTextField(3);
        contentPane.add(tfPosition);
        contentPane.add(new JLabel("Games"));
        JTextField tfGames = new JTextField(3);
        contentPane.add(tfGames);
        contentPane.add(new JLabel("PPG"));
        JTextField tfPpg = new JTextField(4);
        contentPane.add(tfPpg);
        contentPane.add(new JLabel("RPG"));
        JTextField tfRpg = new JTextField(4);
        contentPane.add(tfRpg);
        contentPane.add(new JLabel("APG"));
        JTextField tfApg = new JTextField(4);
        contentPane.add(tfApg);
        Button bInsert = new Button("Вмъкни");
        bInsert.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (insertData(Integer.parseInt(tfId.getText()),
                            tfName.getText(), tfTeam.getText(), tfPosition.getText(),
                            Integer.parseInt(tfGames.getText()),
                            Double.parseDouble(tfPpg.getText()),
                            Double.parseDouble(tfRpg.getText()),
                            Double.parseDouble(tfApg.getText()))) {
                        frame.dispose();
                        refreshTable();
                    }
                } catch (Exception ex) {
                    // Показване на диалог вместо ex.printStackTrace();
                    JOptionPane.showMessageDialog(scrollPane, ex.toString());
                }
            }
        });
        contentPane.add(bInsert);
        frame.add(contentPane);

        //Задаване на размер на прозореца.
        frame.pack();

        //Показване на прозореца.
        frame.setVisible(true);
    }

    /**
     * Изтриване на избрания ред от таблицата.
     */
    private void deleteRow() {
        try (
                Connection conn = DriverManager.getConnection(connectionUrl);) {

            // Изтриване на запис
            String sqlInsert = "delete from players where id=?";

            int row = table.getSelectedRow();
            // Проверка дали е избран ред
            if (row == -1) {
                JOptionPane.showMessageDialog(scrollPane, "Изберете ред за изтриване.");
                return;
            }
            // При сортирана таблица индексът на реда се преобразува към модела
            row = table.convertRowIndexToModel(row);
            int id = Integer.parseInt(table.getModel().getValueAt(row, 0).toString());

            PreparedStatement pstmt = conn.prepareStatement(sqlInsert);
            pstmt.setInt(1, id);

            pstmt.execute();
            pstmt.close();
            refreshTable();

        } catch (SQLException ex) {
            // Показване на диалог вместо ex.printStackTrace();
            JOptionPane.showMessageDialog(scrollPane, ex.toString());
        }
    }

    /**
     * Вмъкване на нов ред в таблицата
     */
    private boolean insertData(int id, String name, String team, String position,
                                int games, double ppg, double rpg, double apg) {
        try (
                Connection conn = DriverManager.getConnection(connectionUrl);) {

            // Вмъкване на запис
            String sqlInsert = "insert into players (id, name, team, position, games, ppg, rpg, apg)"
                            + " values (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pstmt = conn.prepareStatement(sqlInsert);
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setString(3, team);
            pstmt.setString(4, position);
            pstmt.setInt(5, games);
            pstmt.setDouble(6, ppg);
            pstmt.setDouble(7, rpg);
            pstmt.setDouble(8, apg);

            pstmt.execute();
            pstmt.close();

            return true;

        } catch (SQLException ex) {
            // Показване на диалог вместо ex.printStackTrace();
            JOptionPane.showMessageDialog(scrollPane, ex.toString());
        }

        return false;
    }

   
    private static void createAndShowGUI() {
        // Създаване на прозореца и настройване на него
        JFrame frame = new JFrame(TOPIC + " - " + STUDENT + ", ф.н. " + FACULTY_NUMBER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Създаване и настройване на съдържанието на прозореца
        NBAStatsCoursework demo = new NBAStatsCoursework();
        frame.setJMenuBar(demo.createMenuBar());
        frame.setContentPane(demo.createContentPane());

        // Показване на прозореца
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        // Планиране на задача за нишката за разпределение на събития:
        // създаване и показване на графичния интерфейс на това приложение
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}
