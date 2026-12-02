
package workshop;

import javax.swing.*;
public class WorkShop {

   static int total=0;
   static int additional=0;
    public static void main(String[] args) {
        JFrame frame = new JFrame("Workshop Reigstration System");
        JPanel panel = new JPanel();
        
        JLabel name = new JLabel("Participant Name");
        JTextField field = new JTextField("",15);
        String[] workshop = {"Select Workshop","Robotics : 150 TL","Design : 100 TL","Coding : 120 TL"};
        JComboBox combo = new JComboBox(workshop);
        
        
        JLabel label2 = new JLabel("Session");
        JRadioButton morning = new JRadioButton("Morning");
        JRadioButton afternoon = new JRadioButton("Afternoon");
        ButtonGroup session = new ButtonGroup();
        session.add(morning);
        session.add(afternoon);
        JLabel label3 = new JLabel("Optional Materials");
        JCheckBox check = new JCheckBox("Material Kits : 30 TL");
        
        JLabel label4 = new JLabel("Total Fee : "+total +"TL");
        
        JButton confirm = new JButton("Confirm");
            
            
             JTextArea area = new JTextArea(20, 20);
        area.setEditable(false);
        JButton clear = new JButton("Clear");
        
        combo.addActionListener(e ->{
            
            if(combo.getSelectedItem().equals("Robotics : 150 TL")) {
                total=150;
                label4.setText("Total Fee : "+ total+" TL");
            }else if(combo.getSelectedItem().equals("Design : 100 TL")) {
                total=100;
                label4.setText("Total Fee : "+ total+" TL");
            }else if(combo.getSelectedItem().equals("Coding : 120 TL")) {
                total=120;
                label4.setText("Total Fee : "+ total+" TL");
            }else if(combo.getSelectedItem().equals("Select Workshop")) {
                total=0;
                label4.setText("Total Fee : "+total+" TL");
            }
        });
        
        check.addActionListener(e -> {
           
            if(check.isSelected() && total>0) {
              additional=30;
               label4.setText(" Fee : "+(total+additional)+" TL");
            }else {
                label4.setText(" Fee : "+(total)+" TL");
            }
        
                
            
                
            
        });
        confirm.addActionListener(e -> {
            
            if (field.getText().trim().isEmpty()) {
        area.setText("Please enter participant name.");
    } else if (combo.getSelectedIndex() <= 0) {
        area.setText("Please select a workshop.");
    } else if (!morning.isSelected() && !afternoon.isSelected()) {
        area.setText("Please select a session.");
    } else {
        String sesion = morning.isSelected() ? "Morning" : "Afternoon";
        String kit = check.isSelected() ? "Yes (+30 TL)" : "No";
        area.setText(
                "Name: " + field.getText().trim() + "\n"
                + "Workshop: " + combo.getSelectedItem() + "\n"
                + "Session: " + sesion + "\n"
                + "Kit: " + kit + "\n"
                + "Total Fee: " + (total+additional) + " TL"
        );
    }
        });
        
        clear.addActionListener(e -> {
           field.setText("");
    combo.setSelectedIndex(0);
    session.clearSelection(); 
    check.setSelected(false);
    area.setText("");
    total = 0;
    label4.setText("Total Fee : 0 TL"); 
        } );
        
       
        
       
        panel.add(name);
        panel.add(field);
        panel.add(combo);
        panel.add(label2);
        panel.add(morning);
        panel.add(afternoon);
        panel.add(label3);
        panel.add(label4);
        panel.add(check);
        panel.add(confirm);
       
        panel.add(clear);
        panel.add(area);
        frame.add(panel);
        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
                
    }
    
}
