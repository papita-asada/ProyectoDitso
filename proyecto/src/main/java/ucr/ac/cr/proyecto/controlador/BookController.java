/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucr.ac.cr.proyecto.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import ucr.ac.cr.proyecto.controlador.MainController;
import ucr.ac.cr.proyecto.controlador.QuestionsController;
import ucr.ac.cr.proyecto.modelo.Data;
import ucr.ac.cr.proyecto.vista.Page;

/**
 *
 * @author danie
 */
public class BookController implements ActionListener {

    private MainController mainController;
    private Data data;
    private int currentPage = 0;

    public BookController(MainController mainController) {
        this.mainController = mainController;
        data = mainController.getData();
        mainController.getMainFrame().getPage1().getBtnNext().addActionListener(this);
        mainController.getMainFrame().getPage1().getBtnBack().addActionListener(this);
        mainController.getMainFrame().getPage1().getBtnMenu().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Page page = mainController.getMainFrame().getPage1();
        if (e.getSource() == page.getBtnNext()) {
            nextPage();
        } else if (e.getSource() == page.getBtnBack()) {
            backPage();
        } else if (e.getSource() == page.getBtnMenu()) {
            mainController.showMenu();
        }
    }

    public void nextPage() {
        currentPage++;
        loadPage();
    }

    public void backPage() {
        currentPage--;
        loadPage();
    }

    public void loadPage() {
        Page page = mainController.getMainFrame().getPage1();
        page.getLbTitle().setText(data.getPages().get(currentPage).getTitle());
        page.getTxtArea().setText(data.getPages().get(currentPage).getText());
    }

}
