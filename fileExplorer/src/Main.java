public class Main {
    public static void main(String[] args) {

        FileModel model = new FileModel();
        FileView view = new FileView();
        new FileController(model, view);
        view.setVisible(true);
    }
}