import javax.swing.*;

public class Main {
    public static void main(String[] args) { // to see how IntelliJ IDEA suggests fixing it.
        Asset vasya = new Asset(1000, 400, 180,300, "Vasya");

        // Создаем панель, даем ей сразу информацию про двух человечков
        // чтобы в момент отрисовки она смогла отрисовать обоих
        MyPanel panel = new MyPanel(vasya);

        // Создаем окно
        JFrame frame = new JFrame();
        frame.add(panel);        // добавляем в окно панель
        frame.setSize(1920, 1080); // делаем окно нужного размера
        frame.setVisible(true);  // делаем его видимым (ОБЯЗАТЕЛЬНО В САМЫЙ ПОСЛЕДНИЙ МОМЕНТ - когда панель уже добавлена)
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); // при закрытии окошка нужно завершить выполнение программы

        while (true) {

            frame.repaint(); // говорим окну что ему нужно рисоваться заново постоянно (это в свою очередь провоцирует отрисовку панели)
        }
    }
}