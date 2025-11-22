import java.awt.*;
import java.awt.event.*;

public class FileView extends Frame {
    private final TextField pathField;
    private final java.awt.List fileList;
    private final TextArea infoArea;
    private final Button btnBack, btnPartitions, btnOpen, btnZip, btnUnzip;

    public FileView() {
        super("File Explorer");

        // setup layout
        setLayout(new BorderLayout(6, 6));

        // top panel
        Panel top = new Panel(new BorderLayout(4, 4));
        pathField = new TextField();
        pathField.setEditable(false);
        top.add(pathField, BorderLayout.CENTER);

        Panel buttons = new Panel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        btnBack = new Button("Back");
        btnPartitions = new Button("Partitions");
        btnOpen = new Button("Open");
        btnZip= new Button("Zip");
        btnUnzip= new Button("Unzip");
        buttons.add(btnBack);
        buttons.add(btnPartitions);
        buttons.add(btnOpen);
        buttons.add(btnZip);
        buttons.add(btnUnzip);
        top.add(buttons, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);

        // center panel
        Panel center = new Panel(new GridLayout(1, 2, 6, 6));
        fileList = new java.awt.List();
        fileList.setMultipleMode(false);
        center.add(fileList);

        infoArea = new TextArea();
        infoArea.setEditable(false);
        center.add(infoArea);

        add(center, BorderLayout.CENTER);

        // window setup
        setSize(800, 480);
        setLocationRelativeTo(null);
    }

    // listeners
    public void addListeners(ActionListener actionListener, ItemListener itemListener, MouseListener mouseListener, WindowListener windowListener) {
        btnBack.addActionListener(actionListener);
        btnPartitions.addActionListener(actionListener);
        btnOpen.addActionListener(actionListener);
        btnZip.addActionListener(actionListener);
        btnUnzip.addActionListener(actionListener);

        fileList.addItemListener(itemListener);
        fileList.addMouseListener(mouseListener);

        this.addWindowListener(windowListener);
    }

    // update ui
    public void setPathText(String text) {
        pathField.setText(text);
    }

    public void setInfoText(String text) {
        infoArea.setText(text);
    }

    public void updateFileList(java.io.File[] files, boolean isRoot) {
        fileList.removeAll();
        if (files == null || files.length == 0) {
            fileList.add(isRoot ? "(no roots found)" : "(empty)");
        } else {
            for (java.io.File f : files) {
                String name = f.getName();
                if (name == null || name.isEmpty()) name = f.getPath(); // Pt roots
                if (f.isDirectory()) name += java.io.File.separator;
                fileList.add(name);
            }
        }
    }

    // getters
    public Button getBtnBack() { return btnBack; }
    public Button getBtnPartitions() { return btnPartitions; }
    public Button getBtnOpen() { return btnOpen; }
    public Button getBtnZip(){ return btnZip; }
    public Button getBtnUnzip(){ return btnUnzip; }
    public java.awt.List getFileList() { return fileList; }
}