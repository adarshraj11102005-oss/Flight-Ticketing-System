import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
 JButton submit,reset,close;
 JTextField tfusername;
 JPasswordField tfpassword;

     public Login(){
         getContentPane().setBackground(Color.WHITE);
         setLayout(null);

         JLabel lblusername= new JLabel("Username");
         lblusername.setBounds(20,20,100,20);
         add(lblusername);

          tfusername= new JTextField();
         tfusername.setBounds(130,20,200,20);
         add(tfusername);

         JLabel lblpassword= new JLabel("password");
         lblpassword.setBounds(20,60,100,20);
         add(lblpassword);

          tfpassword= new JPasswordField();
         tfpassword.setBounds(130,60,200,20);
         add(tfpassword);

         reset = new JButton("Reset");
         reset.setBounds(40,120,120,20);
         reset.addActionListener(this);
         add(reset);

          submit =new JButton("Submit");
         submit.setBounds(190,120,120,20);
         submit.addActionListener(this);
         add(submit);

          close= new JButton("Close");
         close.setBounds(120,160,120,20);
         close.addActionListener(this);
         add(close);


         setSize(400,250);
         setLocation(600,250);
         setVisible(true);

     }

     public void actionPerformed(ActionEvent ae){
         if(ae.getSource()==submit) {
             String username = tfusername.getText().trim();
             String password= tfpassword.getText().trim();

             try{
                 Connection con = new Conn().c;
                 String query = " SELECT * FROM login WHERE username = ? AND password =? ";
                  PreparedStatement pst = con.prepareStatement(query);
                  pst.setString(1,username);
                  pst.setString(2,password);
                  ResultSet rs = pst.executeQuery();
                  if (rs.next()){
                      new Home();
                      setVisible(false);
                  } else {
                      JOptionPane.showMessageDialog(null,"Invalid username and password");
                      setVisible(false);
                  }

             } catch (Exception e)
             {
                 e.printStackTrace();
             }
         }else if (ae.getSource()== close){
             setVisible(false);

         }else if (ae.getSource()==reset){
             tfusername.setText("");
             tfpassword.setText("");

         }

     }

    public static void main(String[] args){
        new Login();
    }


}
