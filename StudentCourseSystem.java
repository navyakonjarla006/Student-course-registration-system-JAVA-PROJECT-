import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;
public class StudentCourseSystem {

    static final String DRIVER = "oracle.jdbc.driver.OracleDriver";
    static final String URL = "jdbc:oracle:thin:@localhost:1521/XE";
    static final String USER = "SYSTEM";
    static final String PASSWORD = "password";
	
static Connection getDBConnection()
{
 	Connection con=null;
	try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);
		
        } catch (Exception e) {
            e.printStackTrace();
        }
	return con;
}


	JFrame frame;

    ArrayList<String> students = new ArrayList<>();
    ArrayList<String> courses = new ArrayList<>();
    ArrayList<String> registrations = new ArrayList<>();

    // ----------- ROSE BROWN THEME COLORS -----------
    Color bgColor     = new Color(245, 230, 232); // Rose
    Color panelColor = new Color(235, 215, 218);
    Color btnColor   = new Color(150, 90, 80);   // Brown
    Color btnHover   = new Color(130, 75, 65);
    Color textColor  = new Color(90, 45, 35);

    // ---------------- LOGIN MODULE ----------------
    void loginUI() {
        frame = new JFrame("Login");
        frame.setSize(400,300);
        frame.setLayout(null);
        frame.getContentPane().setBackground(bgColor);

        JLabel title = new JLabel("Login");
        title.setFont(new Font("Segoe UI",Font.BOLD,22));
        title.setForeground(textColor);
        title.setBounds(160,20,100,30);

        JLabel u = new JLabel("Username");
        u.setBounds(50,80,100,25);
        u.setForeground(textColor);

        JTextField user = new JTextField();
        user.setBounds(150,80,180,25);
        user.setBorder(BorderFactory.createLineBorder(btnColor));

        JLabel p = new JLabel("Password");
        p.setBounds(50,120,100,25);
        p.setForeground(textColor);

        JPasswordField pass = new JPasswordField();
        pass.setBounds(150,120,180,25);
        pass.setBorder(BorderFactory.createLineBorder(btnColor));

        JButton login = new JButton("Login");
        styleButton(login);
        login.setBounds(150,170,180,35);

        login.addActionListener(e -> {

    String username = user.getText();
    String password = new String(pass.getPassword());

    if(username.equals("prassu") && password.equals("12345")) {
        frame.dispose();
        mainMenu();
    } 
    else {
        JOptionPane.showMessageDialog(frame,"Invalid Username or Password");
    }

});
        frame.add(title);
        frame.add(u); frame.add(user);
        frame.add(p); frame.add(pass);
        frame.add(login);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // ---------------- MAIN MENU ----------------
    void mainMenu() {
        frame = new JFrame("Main Menu");
        frame.setSize(450,400);
        frame.setLayout(null);
        frame.getContentPane().setBackground(bgColor);

        JButton b1 = new JButton("Student Registration");
        JButton b2 = new JButton("Course Management");
        JButton b3 = new JButton("Course Registration");
        JButton b4 = new JButton("View Data");
        JButton b5 = new JButton("Logout");

        JButton[] btns = {b1,b2,b3,b4,b5};
        int y = 40;

        for(JButton b:btns){
            styleButton(b);
            b.setBounds(80,y,280,40);
            frame.add(b);
            y+=55;
        }

        b1.addActionListener(e->{ frame.dispose(); addStudent(); });
        b2.addActionListener(e->{ frame.dispose(); addCourse(); });
        b3.addActionListener(e->{ frame.dispose(); registerCourse(); });
        b4.addActionListener(e->{ frame.dispose(); viewData(); });
        b5.addActionListener(e->{ frame.dispose(); loginUI(); });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ---------------- STUDENT REGISTRATION ----------------
    void addStudent(){
        frame = new JFrame("Student Registration");
        frame.setSize(420,350);
        frame.setLayout(null);
        frame.getContentPane().setBackground(bgColor);

        JLabel l1 = label("Student ID:",120,60);
        JLabel l2 = label("Name:",120,100);
        JLabel l3 = label("Department:",120,140);

        JTextField id = field(220,60);
        JTextField name = field(220,100);
        JTextField dept = field(220,140);

        JButton add = new JButton("Add Student");
        JButton back = new JButton("Back");
        styleButton(add); styleButton(back);

        add.setBounds(140,190,140,30);
        back.setBounds(140,230,140,30);

        add.addActionListener(e->{
            students.add(id.getText()+" - "+name.getText()+" - "+dept.getText());
		try
		{
		Connection con=StudentCourseSystem.getDBConnection();
		PreparedStatement ps = con.prepareStatement("INSERT INTO students VALUES(?,?,?)");
                ps.setString(1, id.getText());
                ps.setString(2, name.getText());
                ps.setString(3, dept.getText());
                ps.executeUpdate();
		con.close();
		}
		catch(SQLException e1)
		{
			System.out.println(e1);
		}

            JOptionPane.showMessageDialog(frame,"Student Added");
        });

        back.addActionListener(e->{ frame.dispose(); mainMenu(); });

        frame.add(l1); frame.add(l2); frame.add(l3);
        frame.add(id); frame.add(name); frame.add(dept);
        frame.add(add); frame.add(back);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ---------------- COURSE MANAGEMENT ----------------
    void addCourse(){
        frame = new JFrame("Course Management");
        frame.setSize(420,300);
        frame.setLayout(null);
        frame.getContentPane().setBackground(bgColor);

        JLabel l1 = label("Course ID:",120,80);
        JLabel l2 = label("Course Name:",120,120);

        JTextField id = field(220,80);
        JTextField name = field(220,120);

        JButton add = new JButton("Add Course");
        JButton back = new JButton("Back");
        styleButton(add); styleButton(back);

        add.setBounds(140,170,140,30);
        back.setBounds(140,210,140,30);
     add.addActionListener(e->{

if(id.getText().isEmpty() || name.getText().isEmpty())
{
    JOptionPane.showMessageDialog(frame,"Enter Course ID and Course Name");
}
else
{
    try
    {
        Connection con = StudentCourseSystem.getDBConnection();

        PreparedStatement ps = con.prepareStatement(
        "INSERT INTO COURSES VALUES(?,?)"
        );

        ps.setInt(1, Integer.parseInt(id.getText()));
        ps.setString(2, name.getText());

        ps.executeUpdate();

        con.close();

        JOptionPane.showMessageDialog(frame,"Course Added");
    }
    catch(SQLException e1)
    {
        System.out.println(e1);
    }
}

});

 // BACK BUTTON
    back.addActionListener(e -> {
        frame.dispose();
        mainMenu();
    });       
 frame.add(l1); frame.add(l2);
        frame.add(id); frame.add(name);
        frame.add(add); frame.add(back);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ---------------- COURSE REGISTRATION ----------------
    // ---------------- COURSE REGISTRATION ----------------
void registerCourse(){

    frame = new JFrame("Course Registration");
    frame.setSize(420,300);
    frame.setLayout(null);
    frame.getContentPane().setBackground(bgColor);

    JLabel l1 = label("Student ID:",120,80);
    JLabel l2 = label("Course ID:",120,120);

    JTextField sid = field(220,80);
    JTextField cid = field(220,120);

    JButton reg = new JButton("Register");
    JButton back = new JButton("Back");

    styleButton(reg);
    styleButton(back);

    reg.setBounds(140,170,140,30);
    back.setBounds(140,210,140,30);


    // REGISTER BUTTON
    reg.addActionListener(e -> {

        if(sid.getText().isEmpty() || cid.getText().isEmpty())
        {
            JOptionPane.showMessageDialog(frame,"Enter Student ID and Course ID");
            return;
        }

        try
        {
            Connection con = StudentCourseSystem.getDBConnection();

            PreparedStatement ps = con.prepareStatement(
            "INSERT INTO REGISTRATIONS VALUES(?,?)"
            );

            ps.setInt(1, Integer.parseInt(sid.getText()));
            ps.setInt(2, Integer.parseInt(cid.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(frame,"Course Registered Successfully");

            sid.setText("");
            cid.setText("");

            con.close();
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(frame,"Error : "+ex.getMessage());
        }

    });


    // BACK BUTTON
    back.addActionListener(e -> {
        frame.dispose();
        mainMenu();
    });


    frame.add(l1);
    frame.add(l2);
    frame.add(sid);
    frame.add(cid);
    frame.add(reg);
    frame.add(back);

    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
}

    // ---------------- VIEW DATA ----------------
    void viewData(){

    frame = new JFrame("View Data");
    frame.setSize(500,400);

    JTextArea area = new JTextArea();
    area.setEditable(false);

    try
    {
        Connection con = StudentCourseSystem.getDBConnection();

        area.append("------ STUDENTS ------\n");

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM STUDENTS");

        while(rs.next())
        {
            area.append(
            rs.getString(1)+"  |  "+
            rs.getString(2)+"  |  "+
            rs.getString(3)+"\n"
            );
        }


        area.append("\n------ COURSES ------\n");

        rs = st.executeQuery("SELECT * FROM COURSES");

        while(rs.next())
        {
            area.append(
            rs.getInt(1)+"  |  "+
            rs.getString(2)+"\n"
            );
        }


        area.append("\n------ REGISTRATIONS ------\n");

        rs = st.executeQuery("SELECT * FROM REGISTRATIONS");

        while(rs.next())
        {
            area.append(
            rs.getInt(1)+"  |  "+
            rs.getInt(2)+"\n"
            );
        }

        con.close();
    }
    catch(Exception e)
    {
        System.out.println(e);
    }

    JButton back = new JButton("Back");
    styleButton(back);

    back.addActionListener(e->{ frame.dispose(); mainMenu(); });

    frame.add(new JScrollPane(area),BorderLayout.CENTER);
    frame.add(back,BorderLayout.SOUTH);

    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
}

    // ----------- HELPER METHODS -----------
    JLabel label(String text,int x,int y){
        JLabel l = new JLabel(text);
        l.setBounds(x,y,200,25);
        l.setForeground(textColor);
        return l;
    }

    JTextField field(int x,int y){
        JTextField t = new JTextField();
        t.setBounds(x,y,150,25);
        t.setBorder(BorderFactory.createLineBorder(btnColor));
        return t;
    }

    void styleButton(JButton b){
        b.setBackground(btnColor);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder());
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(btnHover);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(btnColor);
            }
        });
    }

    public static void main(String[] args) {
        new StudentCourseSystem().loginUI();
    }
}