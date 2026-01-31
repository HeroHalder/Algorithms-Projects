package maproutefinder;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import maproutefinder.Graph;
import maproutefinder.Dijkstra;

public class MapRouteFinderGUI extends Application {

    private Graph graph;
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Map Route Finder");

        // UI Elements for graph actions
        TextField tfCityCount = new TextField();
        Button btnSetCities = new Button("Set Cities");

        TextField tfRoadCount = new TextField();
        Button btnSetRoads = new Button("Set Roads");

        TextField tfStart = new TextField();
        Button btnBFS = new Button("BFS");
        Button btnDFS = new Button("DFS");

        Button btnMST = new Button("Prim's MST");

        TextField tfSource = new TextField();
        TextField tfDest = new TextField();
        Button btnDijkstra = new Button("Dijkstra");

        Button btnShowMap = new Button("Show Real Map");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setWrapText(true);

        VBox inputBox = new VBox(10,
                new Label("Number of Cities:"), tfCityCount, btnSetCities,
                new Label("Number of Roads:"), tfRoadCount, btnSetRoads,
                new Label("Start City Index (BFS/DFS):"), tfStart, new HBox(10, btnBFS, btnDFS),
                btnMST,
                new Label("Dijkstra Source Index:"), tfSource,
                new Label("Dijkstra Destination Index:"), tfDest, btnDijkstra,
                btnShowMap
        );
        inputBox.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setLeft(inputBox);
        root.setCenter(outputArea);

        Scene scene = new Scene(root, 900, 600);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Graph logic
        btnSetCities.setOnAction(e -> {
            try {
                int cityCount = Integer.parseInt(tfCityCount.getText());
                graph = new Graph(cityCount);

                for (int i = 0; i < cityCount; i++) {
                    String name = prompt("Enter name for city " + i + ":");
                    graph.setCityName(i, name);
                }

                outputArea.appendText("Cities set successfully.\n");

            } catch (Exception ex) {
                outputArea.appendText("Invalid city count.\n");
            }
        });

        btnSetRoads.setOnAction(e -> {
            try {
                int roadCount = Integer.parseInt(tfRoadCount.getText());

                for (int i = 0; i < roadCount; i++) {
                    String input = prompt("Enter road " + (i + 1) + " (u v w):");
                    String[] parts = input.trim().split("\\s+");
                    int u = Integer.parseInt(parts[0]);
                    int v = Integer.parseInt(parts[1]);
                    int w = Integer.parseInt(parts[2]);
                    graph.addEdge(u, v, w);
                }

                outputArea.appendText("Roads added successfully.\n");
                graph.printGraphToOutput(outputArea);

            } catch (Exception ex) {
                outputArea.appendText("Invalid road input.\n");
            }
        });

        btnBFS.setOnAction(e -> {
            try {
                int start = Integer.parseInt(tfStart.getText());
                graph.bfsToOutput(start, outputArea);
            } catch (Exception ex) {
                outputArea.appendText("Invalid BFS input.\n");
            }
        });

        btnDFS.setOnAction(e -> {
            try {
                int start = Integer.parseInt(tfStart.getText());
                graph.dfsToOutput(start, outputArea);
            } catch (Exception ex) {
                outputArea.appendText("Invalid DFS input.\n");
            }
        });

        btnMST.setOnAction(e -> {
            try {
                graph.primMSTToOutput(outputArea);
            } catch (Exception ex) {
                outputArea.appendText("MST error.\n");
            }
        });

        btnDijkstra.setOnAction(e -> {
            try {
                int source = Integer.parseInt(tfSource.getText());
                int dest = Integer.parseInt(tfDest.getText());
                Dijkstra.findShortestPathToOutput(graph, source, dest, outputArea);
            } catch (Exception ex) {
                outputArea.appendText("Invalid Dijkstra input.\n");
            }
        });

        // Show WebView with real map
        btnShowMap.setOnAction(e -> {
            try {
                WebView webView = new WebView();
                WebEngine webEngine = webView.getEngine();
                webEngine.load(getClass().getResource("/map.html").toExternalForm());

                StackPane mapRoot = new StackPane(webView);
                Scene mapScene = new Scene(mapRoot, 800, 600);
                Stage mapStage = new Stage();
                mapStage.setTitle("Real Map View");
                mapStage.setScene(mapScene);
                mapStage.show();
            } catch (Exception ex) {
                outputArea.appendText("Could not load map.html. Make sure it's in resources.\n");
            }
        });
    }

    private String prompt(String message) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Input");
        dialog.setHeaderText(message);
        dialog.setContentText(null);
        return dialog.showAndWait().orElse("");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
