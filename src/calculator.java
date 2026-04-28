import java.awt.*;
import java.awt.event.*;

class simplecalculator extends Frame implements ActionListener{
    TextField t;
    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0;
    Button add, mul, sub, div, eq, clr;
    double num1, num2, result;
    char op;


    simplecalculator(){
        super("Calculator");
        t = new TextField(40);
        add(t, BorderLayout.NORTH);

        b1 = new Button("1");
        b2 = new Button("2");
        b3 = new Button("3");
        b4 = new Button("4");
        b5 = new Button("5");
        b6 = new Button("6");
        b7 = new Button("7");
        b8 = new Button("8");
        b9 = new Button("9");
        b0 = new Button("0");

        add = new Button("+");
        sub = new Button("-");
        mul = new Button("*");
        div = new Button("/");
        eq = new Button("=");
        clr = new Button("C");

        Panel p = new Panel();
        p.setLayout(new GridLayout(4, 4, 5, 5));
        p.add(b7);
        p.add(b8);
        p.add(b9);
        p.add(div);
        p.add(b4);
        p.add(b5);
        p.add(b6);
        p.add(mul);
        p.add(b1);
        p.add(b2);
        p.add(b3);
        p.add(sub);
        p.add(b0);
        p.add(clr);
        p.add(eq);
        p.add(add);
        add(p,BorderLayout.CENTER);

        b0.addActionListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        eq.addActionListener(this);
        clr.addActionListener(this);

    }
    public void actionPerformed(ActionEvent e){
        String s = e.getActionCommand();
        // number
        if(s.charAt(0)>= '0' && s.charAt(0)<='9'){
            t.setText(t.getText() + s);
        }
        // clear
        else if(s.equals("C")){
            t.setText("");
        }
        // operator
        else if(s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")){
            if(t.getText().equals("")){
                return;
            }
            num1 = Double.parseDouble(t.getText());
            op = s.charAt(0);
            t.setText("");
        }
        // equals
        else if(s.equals("=")){
            if(t.getText().equals("")){
                return;
            }
            num2 = Double.parseDouble(t.getText());
            switch(op){
                case '+': result = num1 + num2;
                    break;
                case'-' : result = num1 -num2;
                    break;
                case'*' : result = num1 *num2;
                    break;
                case'/' : result = num1 /num2;
                    break;
            }
            t.setText("" + result);
        }
    }

}
public class calculator {
    public static void main(String[] args) {
        simplecalculator sc = new simplecalculator();
        sc.setSize(300,400);
        sc.setVisible(true);
    }
}
