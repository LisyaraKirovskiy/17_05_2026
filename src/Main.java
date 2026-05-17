import javax.swing.*;
import java.awt.*;

void main() {

    JButton button=new JButton("Start");
    JFrame frame=new JFrame("Counter");
    JTextArea textArea=new JTextArea();

    frame.setLayout(new BorderLayout());
    frame.add(button, BorderLayout.NORTH);
    frame.add(new JScrollPane(textArea), BorderLayout.CENTER);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(300,300);
    frame.setVisible(true);

    Thread[] thread= {null};
    button.addActionListener(e -> {
        if(thread[0] != null && thread[0].isAlive()) {
            SwingUtilities.invokeLater(() -> {
                button.setText("Start");
            });
            thread[0].interrupt();
        }else{
            SwingUtilities.invokeLater(() -> {
                button.setText("Stop");
                textArea.setText("");
            });
            thread[0]=new Thread(()->{
                for (int i=1;i<=10;i++){
                    final int value=i;
                    SwingUtilities.invokeLater(() -> {
                        textArea.append(value+"\n");
                    });
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        System.out.println("Поток завершен");
                        break;
                    }
                }
                SwingUtilities.invokeLater(() -> {
                    button.setText("Start");
                });
            });
            thread[0].start();
        }
    });
}
