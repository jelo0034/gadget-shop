import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.util.ArrayList;

public class GadgetShop extends Application
{
    private TextField modelField;
    private TextField priceField;
    private TextField weightField;
    private TextField sizeField;
    private TextField creditField;
    private TextField memoryField;
    private TextField phoneField;
    private TextField durationField;
    private TextField downloadField;
    private TextField displayNumberField;

    private TextArea outputArea;

    private ArrayList<Gadget> gadgets;

    public GadgetShop()
    {
        gadgets = new ArrayList<Gadget>();
    }

    public void start(Stage stage)
    {
        Pane root = new Pane();

        Label modelLabel = new Label("Model");
        modelLabel.setLayoutX(20);
        modelLabel.setLayoutY(20);

        modelField = new TextField();
        modelField.setLayoutX(150);
        modelField.setLayoutY(20);

        Label priceLabel = new Label("Price");
        priceLabel.setLayoutX(20);
        priceLabel.setLayoutY(50);

        priceField = new TextField();
        priceField.setLayoutX(150);
        priceField.setLayoutY(50);

        Label weightLabel = new Label("Weight");
        weightLabel.setLayoutX(20);
        weightLabel.setLayoutY(80);

        weightField = new TextField();
        weightField.setLayoutX(150);
        weightField.setLayoutY(80);

        Label sizeLabel = new Label("Size");
        sizeLabel.setLayoutX(20);
        sizeLabel.setLayoutY(110);

        sizeField = new TextField();
        sizeField.setLayoutX(150);
        sizeField.setLayoutY(110);

        Label creditLabel = new Label("Initial credit");
        creditLabel.setLayoutX(20);
        creditLabel.setLayoutY(140);

        creditField = new TextField();
        creditField.setLayoutX(150);
        creditField.setLayoutY(140);

        Label memoryLabel = new Label("Initial memory");
        memoryLabel.setLayoutX(20);
        memoryLabel.setLayoutY(170);

        memoryField = new TextField();
        memoryField.setLayoutX(150);
        memoryField.setLayoutY(170);

        Label phoneLabel = new Label("Phone number");
        phoneLabel.setLayoutX(20);
        phoneLabel.setLayoutY(200);

        phoneField = new TextField();
        phoneField.setLayoutX(150);
        phoneField.setLayoutY(200);

        Label durationLabel = new Label("Duration");
        durationLabel.setLayoutX(20);
        durationLabel.setLayoutY(230);

        durationField = new TextField();
        durationField.setLayoutX(150);
        durationField.setLayoutY(230);

        Label downloadLabel = new Label("Download size");
        downloadLabel.setLayoutX(20);
        downloadLabel.setLayoutY(260);

        downloadField = new TextField();
        downloadField.setLayoutX(150);
        downloadField.setLayoutY(260);

        Label displayNumberLabel = new Label("Display number");
        displayNumberLabel.setLayoutX(20);
        displayNumberLabel.setLayoutY(290);

        displayNumberField = new TextField();
        displayNumberField.setLayoutX(150);
        displayNumberField.setLayoutY(290);

        Button addMobileButton = new Button("Add Mobile");
        addMobileButton.setLayoutX(350);
        addMobileButton.setLayoutY(20);

        Button addMP3Button = new Button("Add MP3");
        addMP3Button.setLayoutX(350);
        addMP3Button.setLayoutY(60);

        Button clearButton = new Button("Clear");
        clearButton.setLayoutX(350);
        clearButton.setLayoutY(100);

        Button displayAllButton = new Button("Display All");
        displayAllButton.setLayoutX(350);
        displayAllButton.setLayoutY(140);

        Button makeCallButton = new Button("Make A Call");
        makeCallButton.setLayoutX(350);
        makeCallButton.setLayoutY(180);

        Button downloadMusicButton = new Button("Download Music");
        downloadMusicButton.setLayoutX(350);
        downloadMusicButton.setLayoutY(220);

        outputArea = new TextArea();
        outputArea.setLayoutX(20);
        outputArea.setLayoutY(340);

        addMobileButton.setOnAction(e -> {
            Mobile mobile = new Mobile(getModel(), getPrice(), getWeight(), getSize(), getCredit());
            gadgets.add(mobile);
            outputArea.appendText("Mobile added" + System.lineSeparator());
        });

        addMP3Button.setOnAction(e -> {
            MP3 mp3 = new MP3(getModel(), getPrice(), getWeight(), getSize(), getMemory());
            gadgets.add(mp3);
            outputArea.appendText("MP3 added" + System.lineSeparator());
        });

        clearButton.setOnAction(e -> {
            modelField.setText("");
            priceField.setText("");
            weightField.setText("");
            sizeField.setText("");
            creditField.setText("");
            memoryField.setText("");
            phoneField.setText("");
            durationField.setText("");
            downloadField.setText("");
            displayNumberField.setText("");
        });

        displayAllButton.setOnAction(e -> {
            int i;
            outputArea.clear();

            for(i = 0; i < gadgets.size(); i++)
            {
                outputArea.appendText("Display number: " + i + System.lineSeparator());
                outputArea.appendText("Model: " + gadgets.get(i).getModel() + System.lineSeparator());
                outputArea.appendText("Price: " + gadgets.get(i).getPrice() + System.lineSeparator());
                outputArea.appendText("Weight: " + gadgets.get(i).getWeight() + System.lineSeparator());
                outputArea.appendText("Size: " + gadgets.get(i).getSize() + System.lineSeparator());

                if(gadgets.get(i) instanceof Mobile)
                {
                    Mobile mobile = (Mobile) gadgets.get(i);
                    outputArea.appendText("Credit: " + mobile.getCredit() + System.lineSeparator());
                }

                if(gadgets.get(i) instanceof MP3)
                {
                    MP3 mp3 = (MP3) gadgets.get(i);
                    outputArea.appendText("Memory: " + mp3.getMemory() + System.lineSeparator());
                }

                outputArea.appendText(System.lineSeparator());
                gadgets.get(i).display();
            }
        });

        makeCallButton.setOnAction(e -> {
            int displayNumber = getDisplayNumber();

            if(displayNumber != -1)
            {
                if(gadgets.get(displayNumber) instanceof Mobile)
                {
                    Mobile mobile = (Mobile) gadgets.get(displayNumber);
                    mobile.makeCall(getPhoneNumber(), getDuration());

                    outputArea.appendText("Call made" + System.lineSeparator());
                    outputArea.appendText("Model: " + mobile.getModel() + System.lineSeparator());
                    outputArea.appendText("Credit: " + mobile.getCredit() + System.lineSeparator());
                    outputArea.appendText(System.lineSeparator());
                }
                else
                {
                    showError("The selected gadget is not a mobile.");
                }
            }
        });

        downloadMusicButton.setOnAction(e -> {
            int displayNumber = getDisplayNumber();

            if(displayNumber != -1)
            {
                if(gadgets.get(displayNumber) instanceof MP3)
                {
                    MP3 mp3 = (MP3) gadgets.get(displayNumber);
                    mp3.downloadMusic(getDownloadSize());

                    outputArea.appendText("Music downloaded" + System.lineSeparator());
                    outputArea.appendText("Model: " + mp3.getModel() + System.lineSeparator());
                    outputArea.appendText("Memory: " + mp3.getMemory() + System.lineSeparator());
                    outputArea.appendText(System.lineSeparator());
                }
                else
                {
                    showError("The selected gadget is not an MP3.");
                }
            }
        });

        root.getChildren().addAll(
            modelLabel, modelField,
            priceLabel, priceField,
            weightLabel, weightField,
            sizeLabel, sizeField,
            creditLabel, creditField,
            memoryLabel, memoryField,
            phoneLabel, phoneField,
            durationLabel, durationField,
            downloadLabel, downloadField,
            displayNumberLabel, displayNumberField,
            addMobileButton, addMP3Button, clearButton,
            displayAllButton, makeCallButton, downloadMusicButton,
            outputArea
        );

        Scene scene = new Scene(root, 600, 600);
        stage.setTitle("Gadget Shop");
        stage.setScene(scene);
        stage.show();
    }

    public String getModel()
    {
        return modelField.getText();
    }

    public double getPrice()
    {
        return Double.parseDouble(priceField.getText());
    }

    public int getWeight()
    {
        return Integer.parseInt(weightField.getText());
    }

    public String getSize()
    {
        return sizeField.getText();
    }

    public int getCredit()
    {
        return Integer.parseInt(creditField.getText());
    }

    public int getMemory()
    {
        return Integer.parseInt(memoryField.getText());
    }

    public String getPhoneNumber()
    {
        return phoneField.getText();
    }

    public int getDuration()
    {
        return Integer.parseInt(durationField.getText());
    }

    public int getDownloadSize()
    {
        return Integer.parseInt(downloadField.getText());
    }

    public int getDisplayNumber()
    {
        int displayNumber = -1;

        try
        {
            displayNumber = Integer.parseInt(displayNumberField.getText());

            if(displayNumber < 0 || displayNumber >= gadgets.size())
            {
                showError("Display number out of range.");
                displayNumber = -1;
            }
        }
        catch(NumberFormatException e)
        {
            showError("Display number must be an integer.");
        }

        return displayNumber;
    }

    public void showError(String message)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Input error");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}