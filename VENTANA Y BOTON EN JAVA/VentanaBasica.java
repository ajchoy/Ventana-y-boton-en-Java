import javax.swing.*;  // Importa las clases de Swing

public class VentanaBasica {
    public static void main(String[] args) {
        // Crear la ventana
        JFrame ventana = new JFrame("Mi primera ventana");
         // Tamaño ancho x alto

        ventana.setSize(300, 200);

                ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
               ventana.setLayout(null); 

        // Crear un botón
        JButton boton = new JButton("Presióname");
        boton.setBounds(80, 70, 120, 30); 

        boton.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Hola");
        });

        
        ventana.add(boton);

        
        ventana.setVisible(true);
    }
}