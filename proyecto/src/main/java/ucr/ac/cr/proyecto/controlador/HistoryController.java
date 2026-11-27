package ucr.ac.cr.proyecto.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import ucr.ac.cr.proyecto.modelo.Data;
import ucr.ac.cr.proyecto.vista.HistoryOrder;

/**
 *
 * @author danie
 */
public class HistoryController implements ActionListener {

    private MainController mainController;
    private Data data;
    private ArrayList<Integer> pressed;
    private HistoryOrder history;

    public HistoryController(MainController mainController) {
        this.mainController = mainController;
        data = mainController.getData();
        pressed = new ArrayList<>();

        history = mainController.getMainFrame().getHistoryOrder1();
        history.getBtnImg1().addActionListener(this);
        history.getBtnImg2().addActionListener(this);
        history.getBtnImg3().addActionListener(this);
        history.getBtnImg4().addActionListener(this);
        history.getBtnImg5().addActionListener(this);
        history.getBtnMenu().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == history.getBtnImg1()) {
            pressImage(1, history.getBtnImg1());
        } else if (e.getSource() == history.getBtnImg2()) {
            pressImage(2, history.getBtnImg2());
        } else if (e.getSource() == history.getBtnImg3()) {
            pressImage(3, history.getBtnImg3());
        } else if (e.getSource() == history.getBtnImg4()) {
            pressImage(4, history.getBtnImg4());
        } else if (e.getSource() == history.getBtnImg5()) {
            pressImage(5, history.getBtnImg5());
        } else if (e.getSource() == history.getBtnMenu()) {
            mainController.showMenu();
        }
    }

    public void startHistory() {
        pressed.clear();
        HistoryOrder history = mainController.getMainFrame().getHistoryOrder1();
        history.getBtnImg1().setEnabled(true);
        history.getBtnImg2().setEnabled(true);
        history.getBtnImg3().setEnabled(true);
        history.getBtnImg4().setEnabled(true);
        history.getBtnImg5().setEnabled(true);
    }

    public void pressImage(int number, JButton button) {
        pressed.add(number);
        button.setEnabled(false);

        if (pressed.size() == data.getHistoryOrder().size()) {
            checkOrder();
        }
    }

    public void checkOrder() {
        if (pressed.equals(data.getHistoryOrder())) {
            JOptionPane.showMessageDialog(mainController.getMainFrame(), "¡Correcto! Ese es el orden de la historia.");
            mainController.showMenu();
        } else {
            JOptionPane.showMessageDialog(mainController.getMainFrame(), "Incorrecto. Intenta de nuevo.");
            startHistory();
        }
    }

}
