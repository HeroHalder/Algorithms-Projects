package phonebook;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // FXML লোড করতে পাথ আপডেট করা হয়েছে
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/phonebook_view.fxml"));
        
        // Scene তৈরি করা হয়েছে এবং ব্যাকগ্রাউন্ড কালো করা হয়েছে
        Scene scene = new Scene(loader.load(), Color.BLACK);
        
        // স্টেজের সেটিংস
        stage.setScene(scene);
        stage.setTitle("Phonebook App");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);  // অ্যাপ্লিকেশন শুরু করা হয়েছে
    }
}
