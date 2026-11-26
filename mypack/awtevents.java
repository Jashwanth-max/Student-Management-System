package mypack;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class awtevents extends statements{
   protected Label lbstatus=new Label("status");
   protected Button clear=new Button("clear");
    protected Button back=new Button("back");
    public void addstudent(Connection con){
Frame f = new Frame("Add Student");
f.setLayout(new GridBagLayout());

f.addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                f.dispose();
            }
        });

Label lb2 = new Label("           Name:", Label.LEFT);
Label lb3 = new Label("           Roll no:", Label.LEFT);
Label lb4 = new Label("           Class:", Label.LEFT);

lb2.setFont(new Font("Arial", Font.BOLD, 20));
lb3.setFont(new Font("Arial", Font.BOLD, 20));
lb4.setFont(new Font("Arial", Font.BOLD, 20));

TextField tf1 = new TextField(10);
TextField tf2 = new TextField(10);
TextField tf3 = new TextField(10);
TextField t=new TextField();

tf1.setBackground(Color.YELLOW);
tf2.setBackground(Color.YELLOW);
tf3.setBackground(Color.YELLOW);

tf1.setFont(new Font("Arial", Font.PLAIN, 22));
tf2.setFont(new Font("Arial", Font.PLAIN, 22));
tf3.setFont(new Font("Arial", Font.PLAIN, 22));

Button sub = new Button("submit");
sub.setBackground(new Color(200, 230, 255));
 sub.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                
                awtevents.this.addstu(con,tf1,tf2,tf3,t);
            }
           });
  clear.setBackground(new Color(200, 230, 255));
  clear.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                tf1.setText(null);
                tf2.setText(null);
                tf3.setText(null);
                t.setText(null);
            }
           });
  back.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                
                awtevents.this.homepagefun(con);
            }
           });        
Panel p = new Panel(new GridLayout(6, 2, 10, 15));

p.add(lb2);
p.add(tf1);

p.add(lb3);
p.add(tf2);

p.add(lb4);
p.add(tf3);

p.add(sub);
p.add(lbstatus);

p.add(clear);
p.add(t);

p.add(back);

f.add(p);

f.setSize(1920, 1200);
f.setLocationRelativeTo(null);
f.setVisible(true);

}
public void selectstu(Connection con){
    Frame f = new Frame("Add Student");
f.setLayout(new GridBagLayout());

f.addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                f.dispose();
            }
        });
        Label lb1 = new Label("Roll no:", Label.LEFT);
Label lb2 = new Label("Class:", Label.LEFT);

lb1.setFont(new Font("Arial", Font.BOLD, 20));
lb2.setFont(new Font("Arial", Font.BOLD, 20));

TextField tf1 = new TextField(10);
TextField tf2 = new TextField(10);

tf1.setBackground(Color.YELLOW);
tf2.setBackground(Color.YELLOW);

tf1.setFont(new Font("Arial", Font.PLAIN, 22));
tf2.setFont(new Font("Arial", Font.PLAIN, 22));

Button b = new Button("FIND");
b.setBackground(Color.CYAN);
b.setFont(new Font("Arial", Font.BOLD, 18));

TextArea ta = new TextArea();
ta.setFont(new Font("Arial", Font.PLAIN, 18));

clear.setBackground(new Color(200, 230, 255));
clear.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                tf1.setText(null);
                tf2.setText(null);
            }
           });  
Panel form = new Panel(new GridLayout(4, 2, 15, 20));

form.add(lb1);
form.add(tf1);

form.add(lb2);
form.add(tf2);

form.add(lbstatus);
form.add(b);

form.add(clear);
form.add(back);
back.setBackground(new Color(200, 230, 255));
 back.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                
                awtevents.this.homepagefun(con);
            }
           });
Panel p=new Panel(new BorderLayout(0, 15));
p.add(form, BorderLayout.NORTH);
p.add(ta, BorderLayout.CENTER);
f.add(p);

 b.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){

            awtevents.this.forselectstu(con, tf1, tf2, ta);
            }
           });
f.setSize(1920, 1200);
f.setLocationRelativeTo(null);
f.setVisible(true);
}

public void selectAll(Connection con){
    Frame fob = new Frame("Home page");
        fob.setLayout(new GridBagLayout());
        fob.addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                fob.dispose();
            }
        });
        Panel form = new Panel(new GridLayout(3,1, 15, 20));
        TextArea ta = new TextArea();
        form.add(ta);
        form.add(lbstatus);
        form.add(back);
        fob.add(form);
        back.setBackground(new Color(200, 230, 255));
        back.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                
                awtevents.this.homepagefun(con);
            }
           });
        fob.setSize(1920, 1200);
        fob.setLocationRelativeTo(null);
        fob.setVisible(true);
        String data=awtevents.this.forselectAll(con);
        ta.append(data);
    }
public void deletestu(Connection con){
    Frame f = new Frame("Add Student");
f.setLayout(new GridBagLayout());

f.addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                f.dispose();
            }
        });
        Label lb1 = new Label("Roll no:", Label.LEFT);
Label lb2 = new Label("Class:", Label.LEFT);

lb1.setFont(new Font("Arial", Font.BOLD, 20));
lb2.setFont(new Font("Arial", Font.BOLD, 20));

TextField tf1 = new TextField(10);
TextField tf2 = new TextField(10);

tf1.setBackground(Color.YELLOW);
tf2.setBackground(Color.YELLOW);

tf1.setFont(new Font("Arial", Font.PLAIN, 22));
tf2.setFont(new Font("Arial", Font.PLAIN, 22));

Button b = new Button("DELETE");
b.setBackground(Color.CYAN);
b.setFont(new Font("Arial", Font.BOLD, 18));

TextArea ta = new TextArea();
ta.setFont(new Font("Arial", Font.PLAIN, 18));

clear.setBackground(new Color(200, 230, 255));
  clear.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                tf1.setText(null);
                tf2.setText(null);
            }
           });  
Panel form = new Panel(new GridLayout(4, 2, 15, 20));

form.add(lb1);
form.add(tf1);

form.add(lb2);
form.add(tf2);

form.add(lbstatus);
form.add(b);

form.add(clear);
form.add(back);

Panel p=new Panel(new BorderLayout(0, 15));
p.add(form, BorderLayout.NORTH);
p.add(ta, BorderLayout.CENTER);
f.add(p);

 b.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){

            awtevents.this.fordeletestu(con, tf1, tf2, ta);
            }
           });
 back.setBackground(new Color(200, 230, 255));
 back.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                
                awtevents.this.homepagefun(con);
            }
           });          
f.setSize(1920, 1200);
f.setLocationRelativeTo(null);
f.setVisible(true);
}
     public void homepagefun(Connection con){
        Frame fob = new Frame("Home page");
        fob.setLayout(new GridBagLayout());
        fob.addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                fob.dispose();
            }
         }
        );

        Panel p = new Panel();
        p.setLayout(new GridLayout(5, 1, 0, 25));

        Button b1 = new Button("ADD STUDENT");
        Button b2 = new Button("SELECT STUDENT");
        Button b3 = new Button("SELECT ALL");
        Button b4 =  new Button("DELETE STUDENT");
        p.add(b1);
        p.add(b2);
        p.add(b3);
        p.add(b4);
        p.add(lbstatus);
        fob.add(p);
        b1.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){

            awtevents.this.addstudent(con);
            }
           });
           b2.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                awtevents.this.selectstu(con);
            }
           });
           b3.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){
                
                awtevents.this.selectAll(con);
            }
           });
            b4.addActionListener(
           new ActionListener(){
            public void actionPerformed(ActionEvent e){

            awtevents.this.deletestu(con);
            }
           });
        fob.setSize(1920, 1200);
        fob.setLocationRelativeTo(null);
        fob.setVisible(true);
    }
}