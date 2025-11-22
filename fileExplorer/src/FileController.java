import java.awt.event.*;
import java.io.File;

public class FileController implements ActionListener, ItemListener, MouseListener, WindowListener {
    private final FileModel model;
    private final FileView view;

    public FileController(FileModel model, FileView view) {
        this.model = model;
        this.view = view;
        view.addListeners(this, this, this, this);
        showRoots();
    }

    private void showRoots() {
        File[] roots = model.loadRoots();
        view.setPathText("Partitions");
        view.updateFileList(roots, true);
        if (roots.length == 0) {
            view.setInfoText("No roots found.");
        } else {
            view.setInfoText("Select a partition and press Open.");
        }
    }

    private void openFile(File f) {
        if (f == null) return;
        if (f.isDirectory()) {
            File[] files = model.listDirectory(f);
            if (files != null) {
                view.setPathText(f.getPath());
                view.updateFileList(files, false);
                view.setInfoText("Items: " + files.length);
            } else {
                view.setInfoText("Access denied or not a directory.");
            }
        } else {
           //shows details about a file
            view.setInfoText("Selected file: " + f.getName());
        }
    }

    private void refreshCurrentDir() {
        File current = model.getCurrentDir();
        if (current != null) {
            openFile(current);
        } else {
            showRoots();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        // Navigation buttons
        if (source == view.getBtnPartitions()) {
            showRoots();
        }
        else if (source == view.getBtnBack()) {
            File current = model.getCurrentDir();
            if (current != null) {
                File parent = current.getParentFile();
                if (parent != null) openFile(parent);
                else showRoots();
            }
        }
        else if (source == view.getBtnOpen()) {
            int idx = view.getFileList().getSelectedIndex();
            openFile(model.getFileAtIndex(idx));
        }
        // zip button
        else if (source == view.getBtnZip()) {
            int idx = view.getFileList().getSelectedIndex();
            File selected = model.getFileAtIndex(idx);

            if (selected != null) {
                view.setInfoText("Archiving " + selected.getName() + "...");
                model.zipFile(selected);
                refreshCurrentDir(); // Refresh for zip to show
                view.setInfoText("Archived successfully!");
            } else {
                view.setInfoText("Please select a file to zip (not a folder yet).");
            }
        }
        // unzip button
        else if (source == view.getBtnUnzip()) {
            int idx = view.getFileList().getSelectedIndex();
            File selected = model.getFileAtIndex(idx);

            if (selected != null && selected.getName().endsWith(".zip")) {
                view.setInfoText("Unzipping " + selected.getName() + "...");
                model.unzipFile(selected);
                refreshCurrentDir(); // Refresh for unzip to show
                view.setInfoText("Unzipped successfully!");
            } else {
                view.setInfoText("Please select a .zip file.");
            }
        }
    }
    @Override
    public void itemStateChanged(ItemEvent e) {//when we select something from the file list
        int index = view.getFileList().getSelectedIndex();
        File selected = model.getFileAtIndex(index);
        String props = model.getFileProperties(selected);
        view.setInfoText(props);
    }

    @Override
    public void mouseClicked(MouseEvent e) {//when we click on something
        if (e.getSource() == view.getFileList() && e.getClickCount() == 2) {
            int index = view.getFileList().getSelectedIndex();
            File selected = model.getFileAtIndex(index);
            openFile(selected);
        }
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public void windowClosing(WindowEvent e) {
        view.dispose();
        System.exit(0);
    }
    public void windowOpened(WindowEvent e) {}
    public void windowClosed(WindowEvent e) {}
    public void windowIconified(WindowEvent e) {}
    public void windowDeiconified(WindowEvent e) {}
    public void windowActivated(WindowEvent e) {}
    public void windowDeactivated(WindowEvent e) {}
}