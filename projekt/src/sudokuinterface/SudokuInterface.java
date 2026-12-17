package sudokuinterface;

// Importerar hela swing och hela awt
import javax.swing.*;
import java.awt.*;


import solver.SudokuSolver;


public class SudokuInterface {
   public SudokuInterface(SudokuSolver solver) {
      SwingUtilities.invokeLater(() -> createWindow(solver));
    }


// skapar fönstret och ger det en ram och arbetsyta
    private void createWindow(SudokuSolver solver) {
        JFrame frame = new JFrame("Sudoku Solver");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container pane = frame.getContentPane();


        
// skapar brädet med 9*9 textrutor
        JTextField[][] brade = new JTextField[9][9];
        JPanel idk = new JPanel(new GridLayout (9,9));

// skapar färgerna som används sen
        Color[] colors = {
        new Color(120, 180, 240), 
        new Color(190, 140, 230),  
        new Color(100, 200, 150),  
        new Color(245, 180, 90), 
        new Color(130, 170, 210),  
        new Color(240, 130, 150),  
        new Color(100, 195, 200),  
        new Color(230, 200, 100),  
        new Color(170, 140, 220)   
    };
    
// gör mönstret finare och ger bakgrundsfärgerna
        for(int row = 0; row<9; row++){
            for (int col = 0; col<9; col++){
                JTextField ruta = new JTextField();
                ruta.setHorizontalAlignment(JTextField.CENTER);
                ruta.setFont(new Font("", Font.PLAIN, 55));
                int block = (row / 3) * 3 + col / 3;
                ruta.setBackground(colors[block]);
                brade[row][col] = ruta;
                idk.add(ruta);
            }
        }

// Skapar solve knappen och det funktion
        JButton solve = new JButton("Solve");
        solve.addActionListener(e-> {
            solver.clearAll();

   //  Koden den ska köra om inget går fel
            try{
                for (int row = 0; row < 9; row++) {
                    for (int col = 0; col < 9; col++) {                    //för varje ruta 
                        String text = brade[row][col].getText().trim();          //tar fram värdet i alla rutor

                        if (! text.isEmpty()){
                            int value = Integer.parseInt(text);
                            if (value < 1 || value > 9) {                        //ser till att det är i intervallet
                                throw new IllegalArgumentException();
                            }
                            solver.set(row, col, value);                         //sätter in värdet i solvern
                        }
                    }
                }

   //Kollar så man får börja i detta läget innan man solvar                
                if (! solver.isAllValid()){
                    JOptionPane.showMessageDialog(frame, "Ej tillåtet startläge.");
                    return;
                }

   //solvar, och om det lyckas så fylls textrutorna i enligt solvern
                if (solver.solve()){
                    for (int row = 0; row < 9; row++) {
                        for (int col = 0; col < 9; col++) {
                            brade[row][col].setText(String.valueOf(solver.get(row, col))); 
                        }
                    }
                }
   //Annars så säger det att det inte va lösbart
                else{
                    JOptionPane.showMessageDialog(frame, "Sudokut saknar lösning!");
                }

   // Catchar alla felmeddelanden och visar upp ett dialogruta
            }
            catch (NumberFormatException exception){
                JOptionPane.showMessageDialog(frame, "Du får bara skriva in siffror i rutorna!");
            }
            catch (IllegalArgumentException exception){
                JOptionPane.showMessageDialog(frame, "Siffrorna måste vara mellan 1-9");
            }
        });

//skapar clear knappen och dess funktion
        JButton clear = new JButton("Clear");
        clear.addActionListener(e-> {
            solver.clearAll();                                 //clear all
   //sätter alla textrutor till tomma
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    brade[row][col].setText(""); 
                }
            }
        });


// Lägger till knappar på pannelen och pannelen och rutnätet på rutan    
        JPanel panel = new JPanel();
        panel.add(solve);
        panel.add(clear);
        pane.add(panel, BorderLayout.SOUTH);

        pane.add(idk, BorderLayout.CENTER);
        

        frame.setSize(750,750);              //Bra storlek
        frame.setLocationRelativeTo(null);   //Mitten av skärmen
        frame.setVisible(true);              //Gör den synlig
    }
}    
