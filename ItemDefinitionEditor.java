package com.rs.tools;

import com.rs.cache.Cache;
import com.rs.cache.loaders.ItemDefinitions;
import com.rs.utils.Utils;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Optional;


public class ItemDefinitionEditor extends Application {



    private TextField loadedField, nameField, valueInput, baseModelInput, modelZoomInput, modelPitchInput,
            groundOptionsInput, inventoryOptionsInput, femaleEquip2Input, femaleEquip1Input, maleEquip2Input,
            maleEquip1Input, membersOnlyInput, stackableInput, modelTranslateYInput, modelTranslateXInput,
            modelRollInput, unnotedInput, maleEquipModelId3Input, femaleEquipModelId3Input, originalModelColorsInput,
            originalTextureColorsInput, modifiedModelColorsInput, modifiedTextureColorsInput, certIdInput,
            certTemplateIdInput, stackIdsInput, stackAmountsInput, teamIdInput, equipSlotInput, equipTypeInput, notedInput,
            lendedInput, lendIdInput, lendTemplateIdInput, tradableInput, unknownArray1Input, unknownArray2Input,
            unknownArray3Input, unknownArray4Input, unknownArray5Input, unknownArray6Input, unknownInt1Input,
            unknownInt2Input, unknownInt3Input, unknownInt4Input, unknownInt5Input, unknownInt6Input, resizeXInput,
            resizeYInput, resizeZInput, ambientInput, contrastInput, unknownInt12Input, unknownInt13Input,
            unknownInt14Input, unknownInt15Input, unknownInt16Input, unknownInt17Input, unknownInt18Input, unknownInt19Input,
            unknownInt20Input, unknownInt21Input, unknownInt22Input, unknownInt23Input, clientScriptDataInput;

    private final HashMap<Integer, Object> map = new HashMap<>();
    private Stage popupStage = new Stage();


    private String searchedText = "";




    @Override
    public void start(Stage primaryStage) throws IOException {
        popupStage.setTitle("Pancake's Item Defintions Editor v1.1");


            Cache.init();


        ListView<String> listView = new ListView<>();
        ObservableList<String> items = FXCollections.observableArrayList();


        for (int i = 0; i < Utils.getItemDefinitionsSize(); i++) {
            ItemDefinitions itemdef = ItemDefinitions.getItemDefinitions(i);
            items.add("Item " + i+" - "+itemdef.getName());

        }
        listView.setItems(items);

        Button editButton = new Button("Edit Selected");
        editButton.setOnAction(event -> {
            String selectedItem = listView.getSelectionModel().getSelectedItem();
            int selectedId = -1;
            for (int i = 0; i < items.size(); i++) {
                if (selectedItem.equals(items.get(i))) {
                    selectedId = i;
                    break;
                }
            }
            if (selectedId != -1) {
                popupStage = new Stage();
                popupStage.setTitle(ItemDefinitions.getItemDefinitions(selectedId).name+": -  ID: "+selectedId+" - Pancake's Item Defintions Editor v1.1");
                sendDefinitions(popupStage, selectedId);
                System.out.println("1st occurrence; Selected Item ID: " + selectedId);
            }
        });

        TextField searchBar = new TextField();
        searchBar.setStyle("-fx-background-color: #DBFFFD; -fx-border-width: 1; -fx-border-color: #AFF7FF;");
        searchBar.setPadding(new Insets(5, 10, 5, 10));
        searchBar.setPromptText("Enter your search...");

        searchBar.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                searchBar.setPromptText("");
            } else {
                searchBar.setPromptText("Enter your search...");
            }
        });

        Button searchButton = new Button("Search");
        searchButton.setPadding(new Insets(5, 10, 5, 10));
        searchButton.setOnAction(event -> {
            String searchTerm = searchBar.getText();
            searchedText  = searchTerm;
            ObservableList<String> filteredItems = FXCollections.observableArrayList();
            for (String item : items) {
                if (item.toLowerCase().contains(searchTerm.toLowerCase())) {
                    filteredItems.add(item);
                }
            }
            listView.setItems(filteredItems);
        });

        Button clearSearchButton = new Button("Clear");
        clearSearchButton.setPadding(new Insets(5, 5, 5, 10));
        clearSearchButton.setAlignment(Pos.TOP_RIGHT);
        clearSearchButton.setOnAction(event -> {
            listView.setItems(items);
            searchBar.clear();
        });


        listView.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                String selectedItem = listView.getSelectionModel().getSelectedItem();
                int selectedId = -1;
                for (int i = 0; i < items.size(); i++) {
                    if (selectedItem.equals(items.get(i))) {
                        selectedId = i;
                        break;
                    }
                }
                if (selectedId != -1) {
                    popupStage = new Stage();
                    popupStage.setTitle(ItemDefinitions.getItemDefinitions(selectedId).name+": -  ID: "+selectedId+" - Pancake's Item Defintions Editor v1.1");
                    sendDefinitions(popupStage, (selectedId));
                    popupStage.show();
                    System.out.println("second occurrence; Selected Item ID: " + selectedId);
                }
            }
        });

        searchBar.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                searchButton.fire();
            }
        });




        Button copyButton = new Button("Copy Selected");
        copyButton.setOnAction(event -> {
            String selectedItem = listView.getSelectionModel().getSelectedItem();
            int selectedId = -1;
            for (int i = 0; i < items.size(); i++) {
                if (selectedItem.equals(items.get(i))) {
                    selectedId = i;
                    break;
                }
            }
            if (selectedId != -1) {

                TextInputDialog dialog = new TextInputDialog();
                dialog.setTitle("Item Duplication");
                dialog.setHeaderText("Enter the new Item ID\n" +
                        "The ID you wish to copy to");
                dialog.setContentText("Item ID:");

                Optional<String> result = dialog.showAndWait();
                if (result.isPresent()) {
                   System.out.println("Item ID being copied to: "+result.get());
                   ItemDefinitions defsForNewItem = ItemDefinitions.getItemDefinitions(Integer.parseInt(result.get()));
                   ItemDefinitions defsForSelectedItem = ItemDefinitions.getItemDefinitions(selectedId);
                    System.err.println("Item oldname copying TO: "+defsForNewItem.name);
                    System.err.println("Item name being copied FROM: "+defsForSelectedItem.name);
                       defsForNewItem = defsForSelectedItem;
                           defsForNewItem.id = Integer.parseInt(result.get());
                           defsForNewItem.name = defsForSelectedItem.name;

                    try {
                        items.remove(defsForNewItem.id);
                        items.add("Item " + result.get()+" - "+defsForNewItem.name);
                        encodeForCopy(defsForNewItem);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }





                    try {
                        reloadList(new Stage(), defsForNewItem);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }


                    primaryStage.close();
                    System.out.println("Selected Item ID: " + defsForNewItem.id);

                }








            }
        });




        HBox buttonsContainer = new HBox(editButton, copyButton);
        HBox searchContainer = new HBox(searchBar, searchButton);
        VBox root = new VBox(listView, buttonsContainer,  searchContainer, clearSearchButton);
        root.setPadding(new Insets(10, 10, 10, 10));

        Scene scene = new Scene(root, 300, 490);
        root.setBackground(new Background(new BackgroundFill(Color.GRAY, CornerRadii.EMPTY, Insets.EMPTY)));
        searchBar.setStyle("-fx-control-inner-background: darkgray;");
        listView.setStyle("-fx-control-inner-background: darkgray;");
        primaryStage.setScene(scene);
        primaryStage.setX(10);
        primaryStage.setY(10);
        primaryStage.show();
        primaryStage.setTitle("Pancake's Item Defintions Editor v1.1");

        primaryStage.setResizable(false);
    }





    public void reloadList(Stage primaryStage, ItemDefinitions lastItem) throws IOException {
        popupStage.setTitle("Pancake's Item Defintions Editor v1.1");


        Cache.init();


        ListView<String> listView = new ListView<>();
        ObservableList<String> items = FXCollections.observableArrayList();


        for (int i = 0; i < Utils.getItemDefinitionsSize(); i++) {
            ItemDefinitions itemdef = ItemDefinitions.getItemDefinitions(i);
            if (i == lastItem.id) {
                itemdef = lastItem;
                System.err.println("Last Item ID: "+lastItem.id);
            }
            items.add("Item " + i+" - "+itemdef.getName());

        }
        listView.setItems(items);



        String searchTerm2 = searchedText;

        ObservableList<String> filteredItems2 = FXCollections.observableArrayList();
        for (String item : items) {
            if (item.toLowerCase().contains(searchTerm2.toLowerCase())) {
                filteredItems2.add(item);
            }
        }
        listView.setItems(filteredItems2);
        popupStage.setTitle(lastItem.name+": -  ID: "+lastItem.id+" - Pancake's Item Defintions Editor v1.1");
        sendDefinitions(popupStage, lastItem.id);
        System.err.println("third occurrence, selected Item ID: " + lastItem.id);



        Button editButton = new Button("Edit Selected");
        editButton.setOnAction(event -> {
            String selectedItem = listView.getSelectionModel().getSelectedItem();
            int selectedId = -1;
            for (int i = 0; i < items.size(); i++) {
                if (selectedItem.equals(items.get(i))) {
                    selectedId = i;
                    break;
                }
            }
            if (selectedId != -1 && selectedId != lastItem.id) {
                popupStage = new Stage();
                popupStage.setTitle(ItemDefinitions.getItemDefinitions(selectedId).name+": -  ID: "+selectedId+" - Pancake's Item Defintions Editor v1.1");
                sendDefinitions(popupStage, (selectedId));
                System.out.println("4th occurrence Selected Item ID: " + selectedId);
            }
            if (selectedId != -1 && selectedId == lastItem.id) {

                popupStage = new Stage();
                popupStage.setTitle(lastItem.name+": -  ID: "+selectedId+" - Pancake's Item Defintions Editor v1.1");
                sendDefinitions(popupStage, lastItem.id);
                System.out.println("5th occurrence Selected Item ID: " + selectedId);

            }

        });

        TextField searchBar = new TextField();
        searchBar.setStyle("-fx-background-color: #DBFFFD; -fx-border-width: 1; -fx-border-color: #AFF7FF;");
        searchBar.setPadding(new Insets(5, 10, 5, 10));
        searchBar.setPromptText("Enter your search...");

        searchBar.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                searchBar.setPromptText("");
            } else {
                searchBar.setPromptText("Enter your search...");
            }
        });

        Button searchButton = new Button("Search");
        searchButton.setPadding(new Insets(5, 10, 5, 10));
        searchButton.setOnAction(event -> {

            String searchTerm = searchBar.getText();
            ObservableList<String> filteredItems = FXCollections.observableArrayList();
           filteredItems = FXCollections.observableArrayList();
            for (String item : items) {
                if (item.toLowerCase().contains(searchTerm.toLowerCase())) {
                    filteredItems.add(item);
                }
            }
            listView.setItems(filteredItems);
        });

        Button clearSearchButton = new Button("Clear");
        clearSearchButton.setPadding(new Insets(5, 5, 5, 10));
        clearSearchButton.setAlignment(Pos.TOP_RIGHT);
        clearSearchButton.setOnAction(event -> {
            listView.setItems(items);
            searchBar.clear();
        });


        listView.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                String selectedItem = listView.getSelectionModel().getSelectedItem();
                int selectedId = -1;
                for (int i = 0; i < items.size(); i++) {
                    if (selectedItem.equals(items.get(i))) {
                        selectedId = i;
                        break;
                    }
                }
                if (selectedId != -1 && selectedId != lastItem.id) {
                    popupStage = new Stage();
                    popupStage.setTitle(ItemDefinitions.getItemDefinitions(selectedId).name+": -  ID: "+selectedId+" - Pancake's Item Defintions Editor v1.1");
                    sendDefinitions(popupStage, (selectedId));
                    popupStage.show();
                    System.out.println("6th occurrance Selected Item ID: " + selectedId);
                }
                if (selectedId != -1 && selectedId == lastItem.id) {

                    popupStage = new Stage();
                    popupStage.setTitle(lastItem.name+": -  ID: "+selectedId+" - Pancake's Item Defintions Editor v1.1");
                    sendDefinitions(popupStage, lastItem.id);
                    System.out.println("7th occurrence Selected Item ID: " + selectedId);

                }
            }
        });

        searchBar.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                searchButton.fire();
            }
        });




        Button copyButton = new Button("Copy Selected");
        copyButton.setOnAction(event -> {
            String selectedItem = listView.getSelectionModel().getSelectedItem();
            int selectedId = -1;
            for (int i = 0; i < items.size(); i++) {
                if (selectedItem.equals(items.get(i))) {
                    selectedId = i;
                    break;
                }
            }
            if (selectedId != -1) {

                TextInputDialog dialog = new TextInputDialog();
                dialog.setTitle("Item Duplication");
                dialog.setHeaderText("Enter the new Item ID\n" +
                        "The ID you wish to copy to");
                dialog.setContentText("Item ID:");

                Optional<String> result = dialog.showAndWait();
                if (result.isPresent()) {
                    System.out.println("Item ID being copied to: "+result.get());
                    ItemDefinitions defsForNewItem = ItemDefinitions.getItemDefinitions(Integer.parseInt(result.get()));
                    ItemDefinitions defsForSelectedItem = ItemDefinitions.getItemDefinitions(selectedId);
                    System.err.println("Item oldname copying TO: "+defsForNewItem.name);
                    System.err.println("Item name being copied FROM: "+defsForSelectedItem.name);
                    defsForNewItem = defsForSelectedItem;
                    defsForNewItem.id = Integer.parseInt(result.get());
                    defsForNewItem.name = defsForSelectedItem.name;

                    try {
                        encodeForCopy(defsForNewItem);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                    primaryStage.close();

                    System.out.println("Selected Item ID: " + defsForNewItem.id);

                }








            }
        });




        HBox buttonsContainer = new HBox(editButton, copyButton);
        HBox searchContainer = new HBox(searchBar, searchButton);
        VBox root = new VBox(listView, buttonsContainer,  searchContainer, clearSearchButton);
        root.setPadding(new Insets(10, 10, 10, 10));

        Scene scene = new Scene(root, 300, 490);
        root.setBackground(new Background(new BackgroundFill(Color.GRAY, CornerRadii.EMPTY, Insets.EMPTY)));
        searchBar.setStyle("-fx-control-inner-background: darkgray;");
        listView.setStyle("-fx-control-inner-background: darkgray;");
        primaryStage.setScene(scene);
        primaryStage.setX(10);
        primaryStage.setY(10);
        primaryStage.show();
        primaryStage.setTitle("Pancake's Item Defintions Editor v1.1");

        primaryStage.setResizable(false);
    }






    public void sendDefinitions(Stage primaryStage, int itemId) {
        try {
            Cache.init();
        } catch (IOException e) {
            e.printStackTrace();
        }

        GridPane root = new GridPane();
        root.setPadding(new Insets(10, 10, 10, 10));
        root.setVgap(8);
        root.setHgap(10);

        /**
         * COLUMN ONE BEGINS
         */

        ItemDefinitions def = ItemDefinitions.getItemDefinitions(itemId);

            Label idLabel = new Label("Viewing Item: "+ def.getId()+" -");
            Label topNameLabel = new Label(""+ def.name);
            topNameLabel.setStyle("-fx-text-fill: purple");

            GridPane.setConstraints(idLabel, 0, 0);
        GridPane.setConstraints(topNameLabel, 1, 0);
           idLabel.setFont(new Font("Arial", 20));
           topNameLabel.setFont(new Font("Arial", 20));

            Label nameLabel = new Label("Name:");
            GridPane.setConstraints(nameLabel, 0, 1);
            nameField = new TextField(def.name);
            GridPane.setConstraints(nameField, 1, 1);

            Label valueLabel = new Label("Price:");
            GridPane.setConstraints(valueLabel, 0, 2);
            valueInput = new TextField(String.valueOf(def.value));
            GridPane.setConstraints(valueInput, 1, 2);

            Label teamIdLabel = new Label("Team Id:");
            GridPane.setConstraints(teamIdLabel, 0, 3);
           teamIdInput = new TextField(def.teamId + "");
            GridPane.setConstraints(teamIdInput, 1, 3);

            Label stackableLabel = new Label("Stackable:");
            GridPane.setConstraints(stackableLabel, 0, 4);
             stackableInput = new TextField(String.valueOf(def.stackable));
            GridPane.setConstraints(stackableInput, 1, 4);


            Label membersOnlyLabel = new Label("Members Only?");
            GridPane.setConstraints(membersOnlyLabel, 0, 5);
            membersOnlyInput = new TextField(def.membersOnly + "");
            GridPane.setConstraints(membersOnlyInput, 1, 5);

            Label unnotedLabel = new Label("Unnoted?");
            GridPane.setConstraints(unnotedLabel, 0, 6);
            unnotedInput = new TextField(def.unnoted + "");
            GridPane.setConstraints(unnotedInput, 1, 6);

            Label stackIdsLabel = new Label("Stack IDs:");
            GridPane.setConstraints(stackIdsLabel, 0, 7);
            stackIdsInput = new TextField(Arrays.toString(def.stackIds).replace("[", "").replace("]", "").replace(" ", ""));
            GridPane.setConstraints(stackIdsInput, 1, 7);

            Label stackAmountsLabel = new Label("Stack Amounts:");
            GridPane.setConstraints(stackAmountsLabel, 0, 8);
            stackAmountsInput = new TextField(Arrays.toString(def.stackAmounts).replace("[", "").replace("]", "").replace(" ", ""));
            GridPane.setConstraints(stackAmountsInput, 1, 8);

            Label certIdLabel = new Label("Noted Item ID:");
            GridPane.setConstraints(certIdLabel, 0, 9);
            certIdInput = new TextField(def.certId + "");
            GridPane.setConstraints(certIdInput, 1, 9);

            Label certTemplateIdLabel = new Label("Note Template ID:");
            GridPane.setConstraints(certTemplateIdLabel, 0, 10);
            certTemplateIdInput = new TextField(def.certTemplateId + "");
            GridPane.setConstraints(certTemplateIdInput, 1, 10);

            Label notedLabel = new Label("Noted?:");
            GridPane.setConstraints(notedLabel, 0, 11);
            notedInput = new TextField(def.noted + "");
            GridPane.setConstraints(notedInput, 1, 11);

            Label lendIdLabel = new Label("Lend Id:");
            GridPane.setConstraints(lendIdLabel, 0, 12);
            lendIdInput = new TextField(def.lendId + "");
            GridPane.setConstraints(lendIdInput, 1, 12);

            Label lendTemplateIdLabel = new Label("Lend Template Id:");
            GridPane.setConstraints(lendTemplateIdLabel, 0, 13);
            lendTemplateIdInput = new TextField(def.lendTemplateId + "");
            GridPane.setConstraints(lendTemplateIdInput, 1, 13);

            Label lendedLabel = new Label("Lended Item ID:");
            GridPane.setConstraints(lendedLabel, 0, 14);
            lendedInput = new TextField(def.lended + "");
            GridPane.setConstraints(lendedInput, 1, 14);

            Label groundOptionsLabel = new Label("Ground Options:");
            GridPane.setConstraints(groundOptionsLabel, 0, 15);
            groundOptionsInput = new TextField(Arrays.toString(def.groundOptions).replace("[", "").replace("]", "").replace(" ", ""));
            GridPane.setConstraints(groundOptionsInput, 1, 15);

            // inventoryOptions
            Label inventoryOptionsLabel = new Label("Inventory Options:");
            GridPane.setConstraints(inventoryOptionsLabel, 0, 16);
           inventoryOptionsInput = new TextField(Arrays.toString(def.inventoryOptions).replace("[", "").replace("]", ""));//.replace(" ", ""));
            GridPane.setConstraints(inventoryOptionsInput, 1, 16);

            Label clientScriptDataLabel = new Label("Client Script Data:");
            GridPane.setConstraints(clientScriptDataLabel, 0, 17);

            if (def.clientScriptData == null){
                def.clientScriptData = ItemDefinitions.getItemDefinitions(0).clientScriptData;
            }
            clientScriptDataInput = new TextField(def.clientScriptData.entrySet().toString().replace("[", "").replace("]", "").replace(" ", ""));


            GridPane.setConstraints(clientScriptDataInput, 1, 17);




        /**
         * END COLUMN ZERO/ONE BEGIN NEW -  COLUMN TWO/THREE
         */


            Label loadedLabel = new Label("loaded?");
            GridPane.setConstraints(loadedLabel, 2, 1);
            loadedField = new TextField(String.valueOf(def.loaded));
            GridPane.setConstraints(loadedField, 3, 1);

            Label tradableLabel = new Label("Tradable?");
            GridPane.setConstraints(tradableLabel, 2, 2);
            tradableInput = new TextField(def.tradable + "");
            GridPane.setConstraints(tradableInput, 3, 2);

            Label equipSlotLabel = new Label("Equip Slot:");
            GridPane.setConstraints(equipSlotLabel, 2, 4);
            equipSlotInput = new TextField(def.equipSlot + "");
            GridPane.setConstraints(equipSlotInput, 3, 4);

            Label equipTypeLabel = new Label("Equip Type:");
            GridPane.setConstraints(equipTypeLabel, 2, 5);
            equipTypeInput = new TextField(def.equipType + "");
            GridPane.setConstraints(equipTypeInput, 3, 5);

            Label baseModelLabel = new Label("Inventory Model:");
            GridPane.setConstraints(baseModelLabel, 2, 6);
            baseModelInput = new TextField(String.valueOf(def.baseModel));
            GridPane.setConstraints(baseModelInput, 3, 6);

            Label modelZoomLabel = new Label("Model Zoom:");
            GridPane.setConstraints(modelZoomLabel, 2, 7);
            modelZoomInput = new TextField(String.valueOf(def.modelZoom));
            GridPane.setConstraints(modelZoomInput, 3, 7);

            Label modelPitchLabel = new Label("Model Pitch:");
            GridPane.setConstraints(modelPitchLabel, 2, 8);
            modelPitchInput = new TextField(String.valueOf(def.modelPitch));
            GridPane.setConstraints(modelPitchInput, 3, 8);

            Label modelRollLabel = new Label("Model Roll:");
            GridPane.setConstraints(modelRollLabel, 2, 9);
            modelRollInput = new TextField(String.valueOf(def.modelRoll));
            GridPane.setConstraints(modelRollInput, 3, 9);

            Label modelTranslateXLabel = new Label("Model TranslateX:");
            GridPane.setConstraints(modelTranslateXLabel, 2, 10);
            modelTranslateXInput = new TextField(String.valueOf(def.modelTranslateX));
            GridPane.setConstraints(modelTranslateXInput, 3, 10);

            Label modelTranslateYLabel = new Label("Model TranslateY:");
            GridPane.setConstraints(modelTranslateYLabel, 2, 11);
            modelTranslateYInput = new TextField(String.valueOf(def.modelTranslateY));
            GridPane.setConstraints(modelTranslateYInput, 3, 11);

        // maleEquip1
                Label maleEquip1Label = new Label("Male Equip 1:");
                GridPane.setConstraints(maleEquip1Label, 2, 12);
                maleEquip1Input = new TextField(def.maleEquip1 + "");
                GridPane.setConstraints(maleEquip1Input, 3, 12);

        // femaleEquip1
                Label femaleEquip1Label = new Label("Female Equip 1:");
                GridPane.setConstraints(femaleEquip1Label, 2, 13);
                femaleEquip1Input = new TextField(def.femaleEquip1 + "");
                GridPane.setConstraints(femaleEquip1Input, 3, 13);


                Label maleEquip2Label = new Label("Male Equip 2:");
                GridPane.setConstraints(maleEquip2Label, 2, 14);
                maleEquip2Input = new TextField(def.maleEquip2 + "");
                GridPane.setConstraints(maleEquip2Input, 3, 14);


                Label femaleEquip2Label = new Label("Female Equip 2:");
                GridPane.setConstraints(femaleEquip2Label, 2, 15);
                femaleEquip2Input = new TextField(def.femaleEquip2 + "");
                GridPane.setConstraints(femaleEquip2Input, 3, 15);

            Label maleEquipModelId3Label = new Label("Male Equip Model Id 3:");
            GridPane.setConstraints(maleEquipModelId3Label, 2, 16);
            maleEquipModelId3Input = new TextField(def.maleEquipModelId3 + "");
            GridPane.setConstraints(maleEquipModelId3Input, 3, 16);

            Label femaleEquipModelId3Label = new Label("Female Equip Model Id 3:");
            GridPane.setConstraints(femaleEquipModelId3Label, 2, 17);
            femaleEquipModelId3Input = new TextField(def.femaleEquipModelId3 + "");
            GridPane.setConstraints(femaleEquipModelId3Input, 3, 17);


        /**
         * NEW COLUMNS 4/5
         * continued model colour/texture info
         * &&
         * Unknown Integer Fields & Labels
         */


        // originalModelColors
        Label originalModelColorsLabel = new Label("Original Model Colors:");
        GridPane.setConstraints(originalModelColorsLabel, 4, 1);
        originalModelColorsInput = new TextField(Arrays.toString(def.originalModelColors).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(originalModelColorsInput, 5, 1);

// modifiedModelColors
        Label modifiedModelColorsLabel = new Label("Modified Model Colors:");
        GridPane.setConstraints(modifiedModelColorsLabel, 4, 2);
        modifiedModelColorsInput = new TextField(Arrays.toString(def.modifiedModelColors).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(modifiedModelColorsInput, 5, 2);


        // originalTextureColors
        Label originalTextureColorsLabel = new Label("Original Texture Colors:");
        GridPane.setConstraints(originalTextureColorsLabel, 4, 3);
        originalTextureColorsInput = new TextField(Arrays.toString(def.originalTextureColors).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(originalTextureColorsInput, 5, 3);

        Label modifiedTextureColorsLabel = new Label("Modified Texture Colors:");
        GridPane.setConstraints(modifiedTextureColorsLabel, 4, 4);
        modifiedTextureColorsInput = new TextField(Arrays.toString(def.modifiedTextureColors).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(modifiedTextureColorsInput, 5, 4);

        Label unknownInt1Label = new Label("Unknown Int 1");
        GridPane.setConstraints(unknownInt1Label, 4, 7);
        unknownInt1Input = new TextField(def.unknownInt1 + "");
        GridPane.setConstraints(unknownInt1Input, 5, 7);

        Label unknownInt2Label = new Label("Unknown Int 2");
        GridPane.setConstraints(unknownInt2Label, 4, 8);
        unknownInt2Input = new TextField(def.unknownInt2 + "");
        GridPane.setConstraints(unknownInt2Input, 5, 8);

        Label unknownInt3Label = new Label("Unknown Int 3");
        GridPane.setConstraints(unknownInt3Label, 4, 9);
        unknownInt3Input = new TextField(def.unknownInt3 + "");
        GridPane.setConstraints(unknownInt3Input, 5, 9);

        Label unknownInt4Label = new Label("Unknown Int 4");
        GridPane.setConstraints(unknownInt4Label, 4, 10);
        unknownInt4Input = new TextField(def.unknownInt4 + "");
        GridPane.setConstraints(unknownInt4Input, 5, 10);

        Label unknownInt5Label = new Label("Unknown Int 5");
        GridPane.setConstraints(unknownInt5Label, 4, 11);
        unknownInt5Input = new TextField(def.unknownInt5 + "");
        GridPane.setConstraints(unknownInt5Input, 5, 11);

        Label unknownInt6Label = new Label("Unknown Int 6");
        GridPane.setConstraints(unknownInt6Label, 4, 12);
        unknownInt6Input = new TextField(def.unknownInt6 + "");
        GridPane.setConstraints(unknownInt6Input, 5, 12);

        Label resizeXLabel = new Label("Resize X");
        GridPane.setConstraints(resizeXLabel, 4, 13);
        resizeXInput = new TextField(def.resizeX + "");
        if (resizeXInput.getText().equals("0")) {
            resizeXInput.setText("128");
        }
        GridPane.setConstraints(resizeXInput, 5, 13);


        Label resizeYLabel = new Label("Resize Y");
        GridPane.setConstraints(resizeYLabel, 4, 14);
        resizeYInput = new TextField(def.resizeY + "");
        if (resizeYInput.getText().equals("0")) {
            resizeYInput.setText("128");
        }
        GridPane.setConstraints(resizeYInput, 5, 14);

        Label resizeZLabel = new Label("Resize Z");
        GridPane.setConstraints(resizeZLabel, 4, 15);
        resizeZInput = new TextField(def.resizeZ + "");
        if (resizeZInput.getText().equals("0")) {
            resizeZInput.setText("128");
        }
        GridPane.setConstraints(resizeZInput, 5, 15);

        Label ambientLabel = new Label("Ambient");
        GridPane.setConstraints(ambientLabel, 4, 16);
        ambientInput = new TextField(def.ambient + "");
        GridPane.setConstraints(ambientInput, 5, 16);

        Label contrastLabel = new Label("Contrast");
        GridPane.setConstraints(contrastLabel, 4, 17);
        contrastInput = new TextField(def.contrast + "");
        GridPane.setConstraints(contrastInput, 5, 17);


        /**START NEW COLUMNS 6/7**/

        Label unknownInt12Label = new Label("Unknown Int 12");
        GridPane.setConstraints(unknownInt12Label, 6, 0);
        unknownInt12Input = new TextField(def.unknownInt12 + "");
        GridPane.setConstraints(unknownInt12Input, 7, 0);

        Label unknownInt13Label = new Label("Unknown Int 13");
        GridPane.setConstraints(unknownInt13Label, 6, 1);
        unknownInt13Input = new TextField(def.unknownInt13 + "");
        GridPane.setConstraints(unknownInt13Input, 7, 1);

        Label unknownInt14Label = new Label("Unknown Int 14");
        GridPane.setConstraints(unknownInt14Label, 6, 2);
        unknownInt14Input = new TextField(def.unknownInt14 + "");
        GridPane.setConstraints(unknownInt14Input, 7, 2);

        Label unknownInt15Label = new Label("Unknown Int 15");
        GridPane.setConstraints(unknownInt15Label, 6, 3);
        unknownInt15Input = new TextField(def.unknownInt15 + "");
        GridPane.setConstraints(unknownInt15Input, 7, 3);

        Label unknownInt16Label = new Label("Unknown Int 16");
        GridPane.setConstraints(unknownInt16Label, 6, 4);
        unknownInt16Input = new TextField(def.unknownInt16 + "");
        GridPane.setConstraints(unknownInt16Input, 7, 4);

        Label unknownInt17Label = new Label("Unknown Int 17");
        GridPane.setConstraints(unknownInt17Label, 6, 5);
        unknownInt17Input = new TextField(def.unknownInt17 + "");
        GridPane.setConstraints(unknownInt17Input, 7, 5);

        Label unknownInt18Label = new Label("Unknown Int 18");
        GridPane.setConstraints(unknownInt18Label, 6, 6);
        unknownInt18Input = new TextField(def.unknownInt18 + "");
        GridPane.setConstraints(unknownInt18Input, 7, 6);

        Label unknownInt19Label = new Label("Unknown Int 19");
        GridPane.setConstraints(unknownInt19Label, 6, 7);
        unknownInt19Input = new TextField(def.unknownInt19 + "");
        GridPane.setConstraints(unknownInt19Input, 7, 7);

        Label unknownInt20Label = new Label("Unknown Int 20");
        GridPane.setConstraints(unknownInt20Label, 6, 8);
        unknownInt20Input = new TextField(def.unknownInt20 + "");
        GridPane.setConstraints(unknownInt20Input, 7, 8);

        Label unknownInt21Label = new Label("Unknown Int 21");
        GridPane.setConstraints(unknownInt21Label, 6, 9);
        unknownInt21Input = new TextField(def.unknownInt21 + "");
        GridPane.setConstraints(unknownInt21Input, 7, 9);

        Label unknownInt22Label = new Label("Unknown Int 22");
        GridPane.setConstraints(unknownInt22Label, 6, 10);
        unknownInt22Input = new TextField(def.unknownInt22 + "");
        GridPane.setConstraints(unknownInt22Input, 7, 10);

        Label unknownInt23Label = new Label("Unknown Int 23");
        GridPane.setConstraints(unknownInt23Label, 6, 11);
        unknownInt23Input = new TextField(def.unknownInt23 + "");
        GridPane.setConstraints(unknownInt23Input, 7, 11);

        Label unknownArray1Label = new Label("Unknown Array 1");
        GridPane.setConstraints(unknownArray1Label, 6, 12);
        unknownArray1Input = new TextField(Arrays.toString(def.unknownArray1).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(unknownArray1Input, 7, 12);

        Label unknownArray2Label = new Label("Unknown Array 2");
        GridPane.setConstraints(unknownArray2Label, 6, 13);
        unknownArray2Input = new TextField(Arrays.toString(def.unknownArray2).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(unknownArray2Input, 7, 13);

        Label unknownArray3Label = new Label("Unknown Array 3");
        GridPane.setConstraints(unknownArray3Label, 6, 14);
        unknownArray3Input = new TextField(Arrays.toString(def.unknownArray3).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(unknownArray3Input, 7, 14);

        Label unknownArray4Label = new Label("Unknown Array 4");
        GridPane.setConstraints(unknownArray4Label, 6, 15);
        unknownArray4Input = new TextField(Arrays.toString(def.unknownArray4).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(unknownArray4Input, 7, 15);

        Label unknownArray5Label = new Label("Unknown Array 5");
        GridPane.setConstraints(unknownArray5Label, 6, 16);
        unknownArray5Input = new TextField(Arrays.toString(def.unknownArray5).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(unknownArray5Input, 7, 16);


        Label unknownArray6Label = new Label("Unknown Array 6");
        GridPane.setConstraints(unknownArray6Label, 6, 17);
        unknownArray6Input = new TextField(Arrays.toString(def.unknownArray6).replace("[", "").replace("]", "").replace(" ", ""));
        GridPane.setConstraints(unknownArray6Input, 7, 17);
        //End Arrays

        Button packButton = new Button();
        packButton.setText("Pack To Cache");
        GridPane.setConstraints(packButton, 7, 18);
        packButton.setOnAction(event -> SaveDefinitions(def));

        Button backButton = new Button();
        backButton.setText("Back");
        backButton.setStyle("-fx-background-color: red");
        backButton.setTextFill(Color.WHITE);
        GridPane.setConstraints(backButton, 0, 19);
        backButton.setOnAction(event -> primaryStage.close());


        Button tipsButton = new Button();
        tipsButton.setText("Client Script Tips");
        GridPane.setConstraints(tipsButton, 1, 18);
        tipsButton.setOnAction(event -> {
                    TextArea textArea = new TextArea("CLIENT SCRIPT KEY TIPS:\n" +
                            "\n" +
                            "KEY 687=1 FOR SPECIAL ATTACK BAR\n\n" +
                            "KEY 686 (Attack Styles image)\n" +
                            "0 - Unarmed\n" +
                            "14921 - Dagger/Rapier\n" +
                            "14924 - Scimitar/Longsword/Teasing Stick\n" +
                            "14925 - Mace/Anchor/Fun Weapons\n" +
                            "14926 - Warhammer/Maul\n" +
                            "14928 - Pickaxe\n" +
                            "14929 - Battleaxe/Hatchet\n" +
                            "14930 - 2h/Godsword\n" +
                            "14931 - Spear/Hasta/Noose Wand\n" +
                            "14932 - Halberd\n" +
                            "14933 - Scythe\n" +
                            "14934 - Claws\n" +
                            "14935 - Whip\n" +
                            "14937 - Staff/Wand\n" +
                            "14939 - Shortbox/Longbow/Comp Bow\n" +
                            "14941 - Crossbow\n" +
                            "14942 - Fixed Device/Salamander\n" +
                            "14944 - Dart/Knife/Thrownaxe/Javelin/Snowball\n" +
                            "14947 - Chinchompa\n" +

                            "\n\n" +
                            "KEY 644=??? FOR RENDER EMOTE\n"+
                            "************ RENDER EMOTE VALUES ************\n" +
                            "26 half in ground tired, lean forward\n" +
                            "27 2h holding weapon, across chest\n" +
                            "28 one handed weapon\n" +
                            "30 injured, hand on stomach, weapon angled down.\n" +
                            "31 defensive 21, non walking.\n" +
                            "35 bob? shopkeeper?\n" +
                            "45 tippy toes/sneak look behind you\n" +
                            "49 head wobbles. Non human\n" +
                            "51 one handed weapon, outward angle\n" +
                            "52/290/442/1673 drunk\n" +
                            "53 slow/laggy walk.\n" +
                            "79 weapon up/torch\n" +
                            "81 crying\n" +
                            "93 wierd self stab/mixing with spoon?\n" +
                            "95 shield infront of body weapon ready\n" +
                            "101 deformed tornado. Non Human\n" +
                            "103/326 2h\n" +
                            "128 crazy invisable thing. non human.\n" +
                            "137 shake hands up\n" +
                            "148 twist\n" +
                            "152/163/164/188 swim\n" +
                            "155/330 balance\n" +
                            "156 side walk\n" +
                            "158 over shoulder weapon\n" +
                            "182/390 one handed weapons.\n" +
                            "189/191/267/1169/1569/1570 fly\n" +
                            "192 in ground praying\n" +
                            "182/208/215/235/236/279/184/287/294/11571171/1277/1279/1383/1613/1614 weapon in hand actions:\n" +
                            "220 godsword\n" +
                            "276 Bj?\n" +
                            "280 mining\n" +
                            "295 kneeling\n" +
                            "297 huge\n" +
                            "318 squashed\n" +
                            "324/325 dance\n" +
                            "460 push down\n" +
                            "354 statue?\n" +
                            "360 inspect weapon\n" +
                            "370 hunchback\n" +
                            "375 dig\n" +
                            "386 hands up shake\n" +
                            "433 lean back nod\n" +
                            "434 invis girlfriend\n" +
                            "463/467 scared\n" +
                            "473/474 standing knight\n" +
                            "500 sitting\n" +
                            "508/518 shop keeper stance\n" +
                            "944/375 swing weapon\n" +
                            "518 cocky stance\n" +
                            "370 lean forward movement\n" +
                            "451 head back\n" +
                            "542 ON FLOOR BACK\n" +
                            "540 massive - kree era?\n" +
                            "557 thinking/writing on bench\n" +
                            "579 suprise kinda\n" +
                            "580 cheer\n" +
                            "591/591jumping in ground\n" +
                            "593 forwasr hold weapon`\n" +
                            "594 skip (walk)\n" +
                            "608 angry walk\n" +
                            "602 on floor tired\n" +
                            "618 swag walk\n" +
                            "620 glitchy stab\n" +
                            "662 monkey bars\n" +
                            "666 floating slightly\n" +
                            "681 arms out\n" +
                            "683 posh hand behind back\n" +
                            "684 another stance\n" +
                            "685 clone event crane\n" +
                            "688 cool snazy walk\n" +
                            "689 mr ex\n" +
                            "690 wierd walk\n" +
                            "691 lying on ground\n" +
                            "693 flip weapon\n" +
                            "695 push up\n" +
                            "701 kneeling\n" +
                            "711 zombie\n" +
                            "715 float out of ground\n" +
                            "717 kneeling\n" +
                            "719 hurt\n" +
                            "721 tired\n" +
                            "736 head blows up\n" +
                            "737 high up sitting\n" +
                            "817 sit.\n" +
                            "822 carry\n" +
                            "682 hump\n" +
                            "738 action jump freeze\n" +
                            "747 squating in air\n" +
                            "755 movie chair\n" +
                            "769 macho statue\n" +
                            "771 talking drink?\n" +
                            "772 hoping out of hole\n" +
                            "778 sword from crotch\n" +
                            "793 fishing\n" +
                            "797 sled kinda dig\n" +
                            "813 dead\n" +
                            "814 carry heavy\n" +
                            "864 kneeeling\n" +
                            "867 fall on bum\n" +
                            "869 fall on face.\n" +
                            "870 statue\n" +
                            "871 ghost\n" +
                            "877 arms out - zombie\n" +
                            "883 walk.\n" +
                            "890 2h\n" +
                            "891 gaurd shield out front.\n" +
                            "898-901 action stance\n" +
                            "902-4 worn out stances.\n" +
                            "908 cool stance. head down\n" +
                            "912 really small crawl\n" +
                            "913 fly\n" +
                            "930 swim\n" +
                            "931-4 cheers\n" +
                            "944-7 skill remotes, fish chop.\n" +
                            "950 cover face shield\n" +
                            "951 bend head\n" +
                            "957 epicest sneak walk!\n" +
                            "974 low combat stance\n" +
                            "982 drunk\n" +
                            "983 drunk on ground when stopped.\n" +
                            "984 carrying something\n" +
                            "985 anchor\n" +
                            "999 in floor posed.\n" +
                            "1002 in floor/swamp\n" +
                            "1005 tired on floor\n" +
                            "1007-8 wierd web form.\n" +
                            "1009 crying in a ball\n" +
                            "1021 walking constantly on rope.\n" +
                            "1022 attack when walk\n" +
                            "1023 bent over.\n" +
                            "1026 tired? stance\n" +
                            "1027 fly again\n" +
                            "1028 constant slip\n" +
                            "1033 hide behind shield\n" +
                            "1034 walk shyly\n" +
                            "1035 scratch head\n" +
                            "1050 twist a pipe?\n" +
                            "1063 stand backwards\n" +
                            "1073 posh walk\n" +
                            "1074 retarded?\n" +
                            "1075 soldier march\n" +
                            "1076 sexy thang\n" +
                            "1080 look down walk\n" +
                            "1089 sword down pose\n" +
                            "1093 arm out pose\n" +
                            "1094 teleport\n" +
                            "1095 bend down\n" +
                            "1097 stand back walk\n" +
                            "1104 angry noob\n" +
                            "1106 kneel\n" +
                            "1111 getting drained\n" +
                            "1119-1123 SLED\n" +
                            "1124 dizzy\n" +
                            "1127 kneel hands up\n" +
                            "1128 sitting on bum\n" +
                            "1131 cruches/skip\n" +
                            "1134 shop keeper\n" +
                            "1135-1136 carrying a box?\n" +
                            "1139 in a swamp\n" +
                            "1155 non human but bouncy.\n" +
                            "1157 some torch/axe in one hand\n" +
                            "1158 sword/axe on back of shoulders\n" +
                            "1160 angel/gargoyle bent position\n" +
                            "1169-1170 gargoyel remote.\n" +
                            "1179 dwarf with warhammer?\n" +
                            "1181 dead/pray\n" +
                            "1185 sexy on ground pose FUNNY\n" +
                            "1186 on ground again. sitting\n" +
                            "1187 lying mangled on ground dead?\n" +
                            "1196 head inflate.\n" +
                            "1198 holding a scroll delivery?\n" +
                            "1199 sitting on floor legs oiut\n" +
                            "1218 crawl\n" +
                            "1245 head stretches up\n" +
                            "1248-1249 panning for gold\n" +
                            "1252 standing with sword down\n" +
                            "1253 sword over shoulder\n" +
                            "1256 shop keeper? arms folded head shake no\n" +
                            "1257 ge guy? thinks writes.\n" +
                            "1258 2nd ge guy thinks writes.\n" +
                            "1259 sitting up high. throne?\n" +
                            "1261 backwards ^\n" +
                            "1262 wierd lean turn robot thing.\n" +
                            "1271 sycthe remote\n" +
                            "1272 1 handed weapon\n" +
                            "1277 hold weapon\n" +
                            "1279 weapon one handed over shoulder\n" +
                            "1283 shield up. sword at side.\n" +
                            "1301 head windmill. :]\n" +
                            "1382 shield up , floating defensive.\n" +
                            "1383 sword up infront of face.\n" +
                            "1389 sitting sideways\n" +
                            "1393 thinking writing\n" +
                            "1395 dwarf? shakes fist? knocks?\n" +
                            "1396 lean back, croch forward head straight FUNNY\n" +
                            "1427 against a wall\n" +
                            "1429 ice slip, stuck?\n" +
                            "1482-1495 crowd cheering standing sitting\n" +
                            "1497 bent still dead?\n" +
                            "1500 safety first? shield up\n" +
                            "1534-1545 rest violin musician snake charm music\n" +
                            "1545 drummer FUNNY\n" +
                            "1547-1548 dancing dance dancer FUNNY\n" +
                            "1549-1551 rest emotes`\n" +
                            "1564 rest emote, sit hands crossed\n" +
                            "1569-1570 tears of guthix float\n" +
                            "1572 walks then frrezes looks leans on fence?\n" +
                            "1573 shield up\n" +
                            "1576 shake weapon. plant seeds?\n" +
                            "1577-1582 weapon render emotes holding\n" +
                            "1603 hand cannon\n" +
                            "1613-1616 sir amek vaze dragon fight weapon stance\n" +
                            "1617 walking over wall ^ FUNNY`\n" +
                            "1626 hunched walk in swamp wierd shield lift\n" +
                            "1628 tornado? wierd spin non human\n" +
                            "1635 glass blowing\n" +
                            "1637 agility log walk cross\n" +
                            "1650 head explode\n" +
                            "1651 chop down woodcut? axe? canoe station\n" +
                            "1652 sway back and forth kinda float fly\n" +
                            "1656 invisable shield. cool.\n" +
                            "1661-1665 on floor lying sit injured, dead, die ,death\n" +
                            "1666 float\n" +
                            "1671 wierd fighting stance/ push forward\n" +
                            "1672 tired\n" +
                            "1673 drunk with beer glass.\n" +
                            "1682 weapon on downward angle\n" +
                            "1689 dead on ground\n" +
                            "1690 angry shield sways/adjusts helmet\n" +
                            "1695 float weapon\n" +
                            "1699 very nervous looking around touching face\n" +
                            "1707 on knees injured stomach. hand out. weapon front\n" +
                            "17078on knees injured stomach. hand out. weapon side\n" +
                            "1710 smashign something? flip the table? FUNNY\n" +
                            "1713 weapon over shoulder. bit smoother than 158? one\n" +
                            "1714 cutting with scythe again\n" +
                            "1729 blue glow VERY COOL.\n" +
                            "1999 injured\n" +
                            "2182 katana swing back slice down\n" +
                            "2183 punch and block\n" +
                            "2184 bow shoot x2 block\n" +
                            "2185 slice\n" +
                            "2191 look around\n" +
                            "2192 dead on floor\n" +
                            "2198 hands up slap sword.\n" +
                            "");

                    textArea.setWrapText(true);
                    textArea.setEditable(false);
                    textArea.setPrefSize(400, 700);

                    Alert alert = new Alert(Alert.AlertType.NONE);
                    alert.getDialogPane().setContent(textArea);

            ButtonType closeButton = new ButtonType("Close");
            alert.getButtonTypes().setAll(closeButton);
            Button closeButtonNode = (Button) alert.getDialogPane().lookupButton(closeButton);
            closeButtonNode.setOnAction(closeEvent -> alert.close());
                    alert.show();
                });
        

        Button equipTipsButton = new Button();
        equipTipsButton.setText("Equip Tips");

        GridPane.setConstraints(equipTipsButton, 3, 3);




        equipTipsButton.setOnAction(event -> {
            Alert alert = new Alert(Alert.AlertType.NONE);
            alert.setTitle("********* EQUIP SLOTS & TYPES *********");
            alert.setHeaderText(null);
            alert.setContentText("\n\n" +
                    "CAN'T EQUIP = -1\n" +
                    "Hat = 0\n" +
                    "Cape = 1\n" +
                    "Amulet = 2\n" +
                    "Weapon = 3\n" +
                    "Chest = 4\n" +
                    "Shield = 5\n" +
                    "Legs = 7\n" +
                    "Hands = 9\n" +
                    "Feet = 10\n" +
                    "Ring = 12\n" +
                    "Arrow = 13\n" +
                    "Aura = 14\n" +
                    "--------------------------------------\n\n" +
                    "********* EQUIP TYPES *********\n\n" +
                    "Normal = -1\n" +
                    "2H (Bows, Staves, 2H Swords) = 5\n" +
                    "Masks (Hides Head) = 8\n" +
                    " ");
            alert.getButtonTypes().setAll(ButtonType.CLOSE);
            alert.showAndWait();
        });


        root.getChildren().addAll(packButton, backButton, tipsButton, equipTipsButton,
                idLabel, topNameLabel, loadedLabel, loadedField, baseModelLabel, baseModelInput, nameLabel, nameField, modelZoomLabel, modelZoomInput, modelPitchLabel, modelPitchInput,
                modelRollLabel, modelRollInput, modelTranslateXLabel, modelTranslateXInput, modelTranslateYLabel, modelTranslateYInput, stackableLabel, stackableInput, valueLabel, valueInput,
                membersOnlyInput, membersOnlyLabel, maleEquip1Input, maleEquip1Label, maleEquip2Input, maleEquip2Label, femaleEquip1Label, femaleEquip1Input, femaleEquip2Input, femaleEquip2Label,
                inventoryOptionsInput, inventoryOptionsLabel, groundOptionsInput, groundOptionsLabel,
                unnotedLabel, unnotedInput, maleEquipModelId3Label, maleEquipModelId3Input,
                femaleEquipModelId3Label, femaleEquipModelId3Input,
                originalModelColorsLabel, originalModelColorsInput, originalTextureColorsLabel, originalTextureColorsInput, modifiedModelColorsLabel, modifiedModelColorsInput, modifiedTextureColorsLabel, modifiedTextureColorsInput,
                certIdLabel, certIdInput, certTemplateIdLabel, certTemplateIdInput, stackIdsLabel,
                stackIdsInput, stackAmountsLabel, stackAmountsInput,
                teamIdInput, teamIdLabel, equipSlotLabel, equipSlotInput, equipTypeLabel, equipTypeInput, notedLabel, notedInput, lendedLabel, lendedInput, lendIdLabel, lendIdInput, lendTemplateIdLabel, lendTemplateIdInput,
                tradableLabel, tradableInput,
                unknownArray1Label, unknownArray1Input, unknownArray2Label, unknownArray2Input, unknownArray3Label, unknownArray3Input, unknownArray4Label, unknownArray4Input, unknownArray5Label, unknownArray5Input, unknownArray6Label, unknownArray6Input,
                unknownInt1Label, unknownInt1Input, unknownInt2Label, unknownInt2Input, unknownInt3Label, unknownInt3Input,
                unknownInt4Label, unknownInt4Input, unknownInt5Label, unknownInt5Input, unknownInt6Label, unknownInt6Input,
                resizeXInput, resizeXLabel, resizeYInput, resizeYLabel, resizeZInput, resizeZLabel, ambientInput,
                ambientLabel, contrastInput, contrastLabel, unknownInt12Input, unknownInt12Label, unknownInt13Input, unknownInt13Label, unknownInt14Input, unknownInt14Label,
                unknownInt15Input, unknownInt15Label, unknownInt16Label, unknownInt16Input, unknownInt17Input, unknownInt17Label, unknownInt18Input,
                unknownInt18Label, unknownInt19Input, unknownInt19Label, unknownInt20Input, unknownInt20Label, unknownInt21Input, unknownInt21Label, unknownInt22Input,
                unknownInt22Label, unknownInt23Input, unknownInt23Label,
                clientScriptDataLabel,
                 clientScriptDataInput);




        Scene scene = new Scene(root, 1480, 800);
        root.setBackground(new Background(new BackgroundFill(Color.GRAY, CornerRadii.EMPTY, Insets.EMPTY)));




                loadedLabel.setStyle("-fx-control-inner-background: darkgray;"); loadedField.setStyle("-fx-control-inner-background: darkgray;"); baseModelLabel.setStyle("-fx-control-inner-background: darkgray;"); baseModelInput.setStyle("-fx-control-inner-background: darkgray;"); nameLabel.setStyle("-fx-control-inner-background: darkgray;"); nameField.setStyle("-fx-control-inner-background: darkgray;"); modelZoomLabel.setStyle("-fx-control-inner-background: darkgray;"); modelZoomInput.setStyle("-fx-control-inner-background: darkgray;"); modelPitchLabel.setStyle("-fx-control-inner-background: darkgray;"); modelPitchInput.setStyle("-fx-control-inner-background: darkgray;");
                modelRollLabel.setStyle("-fx-control-inner-background: darkgray;"); modelRollInput.setStyle("-fx-control-inner-background: darkgray;"); modelTranslateXLabel.setStyle("-fx-control-inner-background: darkgray;"); modelTranslateXInput.setStyle("-fx-control-inner-background: darkgray;"); modelTranslateYLabel.setStyle("-fx-control-inner-background: darkgray;"); modelTranslateYInput.setStyle("-fx-control-inner-background: darkgray;"); stackableLabel.setStyle("-fx-control-inner-background: darkgray;"); stackableInput.setStyle("-fx-control-inner-background: darkgray;"); valueLabel.setStyle("-fx-control-inner-background: darkgray;"); valueInput.setStyle("-fx-control-inner-background: darkgray;");
                membersOnlyInput.setStyle("-fx-control-inner-background: darkgray;"); membersOnlyLabel.setStyle("-fx-control-inner-background: darkgray;"); maleEquip1Input.setStyle("-fx-control-inner-background: darkgray;"); maleEquip1Label.setStyle("-fx-control-inner-background: darkgray;"); maleEquip2Input.setStyle("-fx-control-inner-background: darkgray;"); maleEquip2Label.setStyle("-fx-control-inner-background: darkgray;"); femaleEquip1Label.setStyle("-fx-control-inner-background: darkgray;"); femaleEquip1Input.setStyle("-fx-control-inner-background: darkgray;"); femaleEquip2Input.setStyle("-fx-control-inner-background: darkgray;"); femaleEquip2Label.setStyle("-fx-control-inner-background: darkgray;");
                inventoryOptionsInput.setStyle("-fx-control-inner-background: darkgray;"); inventoryOptionsLabel.setStyle("-fx-control-inner-background: darkgray;"); groundOptionsInput.setStyle("-fx-control-inner-background: darkgray;"); groundOptionsLabel.setStyle("-fx-control-inner-background: darkgray;");
                unnotedLabel.setStyle("-fx-control-inner-background: darkgray;"); unnotedInput.setStyle("-fx-control-inner-background: darkgray;"); maleEquipModelId3Label.setStyle("-fx-control-inner-background: darkgray;"); maleEquipModelId3Input.setStyle("-fx-control-inner-background: darkgray;");
                femaleEquipModelId3Label.setStyle("-fx-control-inner-background: darkgray;"); femaleEquipModelId3Input.setStyle("-fx-control-inner-background: darkgray;");
                originalModelColorsLabel.setStyle("-fx-control-inner-background: darkgray;"); originalModelColorsInput.setStyle("-fx-control-inner-background: darkgray;"); originalTextureColorsLabel.setStyle("-fx-control-inner-background: darkgray;"); originalTextureColorsInput.setStyle("-fx-control-inner-background: darkgray;"); modifiedModelColorsLabel.setStyle("-fx-control-inner-background: darkgray;"); modifiedModelColorsInput.setStyle("-fx-control-inner-background: darkgray;"); modifiedTextureColorsLabel.setStyle("-fx-control-inner-background: darkgray;"); modifiedTextureColorsInput.setStyle("-fx-control-inner-background: darkgray;");
                certIdLabel.setStyle("-fx-control-inner-background: darkgray;"); certIdInput.setStyle("-fx-control-inner-background: darkgray;"); certTemplateIdLabel.setStyle("-fx-control-inner-background: darkgray;"); certTemplateIdInput.setStyle("-fx-control-inner-background: darkgray;"); stackIdsLabel.setStyle("-fx-control-inner-background: darkgray;");
                stackIdsInput.setStyle("-fx-control-inner-background: darkgray;"); stackAmountsLabel.setStyle("-fx-control-inner-background: darkgray;"); stackAmountsInput.setStyle("-fx-control-inner-background: darkgray;");
                teamIdInput.setStyle("-fx-control-inner-background: darkgray;"); teamIdLabel.setStyle("-fx-control-inner-background: darkgray;"); equipSlotLabel.setStyle("-fx-control-inner-background: darkgray;"); equipSlotInput.setStyle("-fx-control-inner-background: darkgray;"); equipTypeLabel.setStyle("-fx-control-inner-background: darkgray;"); equipTypeInput.setStyle("-fx-control-inner-background: darkgray;"); notedLabel.setStyle("-fx-control-inner-background: darkgray;"); notedInput.setStyle("-fx-control-inner-background: darkgray;"); lendedLabel.setStyle("-fx-control-inner-background: darkgray;"); lendedInput.setStyle("-fx-control-inner-background: darkgray;"); lendIdLabel.setStyle("-fx-control-inner-background: darkgray;"); lendIdInput.setStyle("-fx-control-inner-background: darkgray;"); lendTemplateIdLabel.setStyle("-fx-control-inner-background: darkgray;"); lendTemplateIdInput.setStyle("-fx-control-inner-background: darkgray;");
                tradableLabel.setStyle("-fx-control-inner-background: darkgray;"); tradableInput.setStyle("-fx-control-inner-background: darkgray;");
                unknownArray1Label.setStyle("-fx-control-inner-background: darkgray;"); unknownArray1Input.setStyle("-fx-control-inner-background: darkgray;"); unknownArray2Label.setStyle("-fx-control-inner-background: darkgray;"); unknownArray2Input.setStyle("-fx-control-inner-background: darkgray;"); unknownArray3Label.setStyle("-fx-control-inner-background: darkgray;"); unknownArray3Input.setStyle("-fx-control-inner-background: darkgray;"); unknownArray4Label.setStyle("-fx-control-inner-background: darkgray;"); unknownArray4Input.setStyle("-fx-control-inner-background: darkgray;"); unknownArray5Label.setStyle("-fx-control-inner-background: darkgray;"); unknownArray5Input.setStyle("-fx-control-inner-background: darkgray;"); unknownArray6Label.setStyle("-fx-control-inner-background: darkgray;"); unknownArray6Input.setStyle("-fx-control-inner-background: darkgray;");
                unknownInt1Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt1Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt2Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt2Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt3Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt3Input.setStyle("-fx-control-inner-background: darkgray;");
                unknownInt4Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt4Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt5Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt5Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt6Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt6Input.setStyle("-fx-control-inner-background: darkgray;");
                resizeXInput.setStyle("-fx-control-inner-background: darkgray;"); resizeXLabel.setStyle("-fx-control-inner-background: darkgray;"); resizeYInput.setStyle("-fx-control-inner-background: darkgray;"); resizeYLabel.setStyle("-fx-control-inner-background: darkgray;"); resizeZInput.setStyle("-fx-control-inner-background: darkgray;"); resizeZLabel.setStyle("-fx-control-inner-background: darkgray;"); ambientInput.setStyle("-fx-control-inner-background: darkgray;");
                ambientLabel.setStyle("-fx-control-inner-background: darkgray;"); contrastInput.setStyle("-fx-control-inner-background: darkgray;"); contrastLabel.setStyle("-fx-control-inner-background: darkgray;"); unknownInt12Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt12Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt13Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt13Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt14Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt14Label.setStyle("-fx-control-inner-background: darkgray;");
                unknownInt15Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt15Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt16Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt16Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt17Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt17Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt18Input.setStyle("-fx-control-inner-background: darkgray;");
                unknownInt18Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt19Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt19Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt20Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt20Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt21Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt21Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt22Input.setStyle("-fx-control-inner-background: darkgray;");
                unknownInt22Label.setStyle("-fx-control-inner-background: darkgray;"); unknownInt23Input.setStyle("-fx-control-inner-background: darkgray;"); unknownInt23Label.setStyle("-fx-control-inner-background: darkgray;");
                clientScriptDataLabel.setStyle("-fx-control-inner-background: darkgray;");
                clientScriptDataInput.setStyle("-fx-control-inner-background: darkgray;");

        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    public static void main(String[] args) throws IOException {

        launch(args);

    }



    public void SaveDefinitions(ItemDefinitions def){
        try {

        def.loaded = Boolean.parseBoolean(loadedField.getText());
        def.baseModel = Integer.parseInt(baseModelInput.getText());
        def.name = nameField.getText();
        def.modelZoom = Integer.parseInt(modelZoomInput.getText());
        def.modelPitch = Integer.parseInt(modelPitchInput.getText());
        def.modelRoll = Integer.parseInt(modelRollInput.getText());
        def.modelTranslateX = Integer.parseInt(modelTranslateXInput.getText());
        def.modelTranslateY = Integer.parseInt(modelTranslateYInput.getText());
        def.stackable = Integer.parseInt(stackableInput.getText());
        def.value = Integer.parseInt(valueInput.getText());
        def.membersOnly = Boolean.parseBoolean(membersOnlyInput.getText());
        def.maleEquip1 = Integer.parseInt(maleEquip1Input.getText());
        def.maleEquip2 = Integer.parseInt(maleEquip2Input.getText());
        def.femaleEquip1 = Integer.parseInt(femaleEquip1Input.getText());
        def.femaleEquip2 = Integer.parseInt(femaleEquip2Input.getText());



        String[] invyOptions = inventoryOptionsInput.getText().split(", ");
        for (int i = 0; i < (def.inventoryOptions).length; i++)
            def.inventoryOptions[i] = invyOptions[i].contains("null") ? null : invyOptions[i];
        String[] groundOptions = groundOptionsInput.getText().split(",");
        for (int i = 0; i < (def.groundOptions).length; i++)
            def.groundOptions[i] = groundOptions[i].contains("null") ? null : groundOptions[i];
        def.unnoted = Boolean.parseBoolean(unnotedInput.getText());
        def.maleEquipModelId3 = Integer.parseInt(maleEquipModelId3Input.getText());
        def.femaleEquipModelId3 = Integer.parseInt(femaleEquipModelId3Input.getText());





        if (!originalModelColorsInput.getText().equals("") && !originalModelColorsInput.getText().contains("null")) {
            String[] modelCols = originalModelColorsInput.getText().split(",");
            for (int len$ = modelCols.length, i$ = 0; i$ < len$; i$++) {
                int t = Integer.parseInt(modelCols[i$]);
               def.originalModelColors[i$] = t;

            }
        }
        if (!modifiedModelColorsInput.getText().equals("") && !modifiedModelColorsInput.getText().contains("null")) {
            String[] modelColsAfter = modifiedModelColorsInput.getText().split(",");
            for (int len$ = modelColsAfter.length, i$ = 0; i$ < len$; i$++) {
                int t = Integer.parseInt(modelColsAfter[i$]);
                def.modifiedModelColors[i$] = t;

            }
        }
        if (!originalTextureColorsInput.getText().equals("") && !originalTextureColorsInput.getText().contains("null")) {
            String[] individualTextures = originalTextureColorsInput.getText().split(",");
            for (short len$ = (short) individualTextures.length, i$ = 0; i$ < len$; i$++) {
                short t = (short) Integer.parseInt(individualTextures[i$]);
                def.originalTextureColors[i$] = t;

            }
        }
        if (!modifiedTextureColorsInput.getText().equals("") && !modifiedTextureColorsInput.getText().contains("null")) {
            String[] individualTexturesAfter = modifiedTextureColorsInput.getText().split(",");
            for (short len$ = (short) individualTexturesAfter.length, i$ = 0; i$ < len$; i$++) {
                short t = (short) Integer.parseInt(individualTexturesAfter[i$]);
                def.modifiedTextureColors[i$] = t;

            }
        }

        def.certId = Integer.parseInt(certIdInput.getText());
        def.certTemplateId = Integer.parseInt(certTemplateIdInput.getText());
        if (stackIdsInput.getText().equalsIgnoreCase("null")){
            stackIdsInput.setText("-1");
        }

        String[] stackIdsStr = stackIdsInput.getText().replace("[", "").replace("]", "").split(",");
        int[] stackIdsInt = new int[stackIdsStr.length];
        for (int i = 0; i < stackIdsStr.length; i++) {
            stackIdsInt[i] = Integer.parseInt(stackIdsStr[i].trim());
        }
        def.stackIds = stackIdsInt;

        if (stackAmountsInput.getText().equalsIgnoreCase("null")){
            stackAmountsInput.setText("-1");
        }

        String[] stackAmountsStr = stackAmountsInput.getText().split(",");
        int[] stackAmountsInt = new int[stackAmountsStr.length];
        for (int i = 0; i < stackAmountsStr.length; i++) {
            stackAmountsInt[i] = Integer.parseInt(stackAmountsStr[i].trim());
        }
        def.stackAmounts = stackAmountsInt;
        def.teamId = Integer.parseInt(teamIdInput.getText());
        def.equipSlot = Integer.parseInt(equipSlotInput.getText());
        def.equipType = Integer.parseInt(equipTypeInput.getText());
        def.noted = Boolean.parseBoolean(notedInput.getText());
        def.lended = Boolean.parseBoolean(lendedInput.getText());
        def.lendId = Integer.parseInt(lendIdInput.getText());
        def.lendTemplateId = Integer.parseInt(lendTemplateIdInput.getText());
        def.tradable = Boolean.parseBoolean(tradableInput.getText());
            if (!unknownArray1Input.getText().equalsIgnoreCase("null")) {
                String[] ukArray1 = unknownArray1Input.getText().split(",");
                byte[] ukArray1b = new byte[ukArray1.length];
                for (int i = 0; i < ukArray1.length; i++) {
                    ukArray1b[i] = Byte.parseByte((ukArray1[i].trim()));
                }
                def.unknownArray1 = ukArray1b;
            }



            if (!unknownArray2Input.getText().equalsIgnoreCase("null")) {
                String[] ukArray2 = unknownArray2Input.getText().split(",");
                int[] ukArray2b = new int[ukArray2.length];
                for (int i = 0; i < ukArray2.length; i++) {
                    ukArray2b[i] = Integer.parseInt((ukArray2[i].trim()));
                }
                def.unknownArray2 = ukArray2b;
            }



            if (!unknownArray3Input.getText().equalsIgnoreCase("null")) {
                String[] ukArray3 = unknownArray3Input.getText().split(",");
                byte[] ukArray3b = new byte[ukArray3.length];
                for (int i = 0; i < ukArray3.length; i++) {
                    ukArray3b[i] = Byte.parseByte((ukArray3[i].trim()));
                }
                def.unknownArray3 = ukArray3b;
            }


            if (!unknownArray4Input.getText().equalsIgnoreCase("null")) {
                String[] ukArray4 = unknownArray4Input.getText().split(",");
                int[] ukArray4b = new int[ukArray4.length];
                for (int i = 0; i < ukArray4.length; i++) {
                    ukArray4b[i] = Integer.parseInt(ukArray4[i].trim());
                }
                def.unknownArray4 = ukArray4b;
            }

            if (!unknownArray5Input.getText().equalsIgnoreCase("null")) {
                String[] ukArray5 = unknownArray5Input.getText().split(",");
                int[] ukArray5b = new int[ukArray5.length];
                for (int i = 0; i < ukArray5.length; i++) {
                    ukArray5b[i] = Integer.parseInt(ukArray5[i].trim());
                }
                def.unknownArray5 = ukArray5b;
            }


            if (!unknownArray6Input.getText().equalsIgnoreCase("null")) {
                String[] ukArray6 = unknownArray6Input.getText().split(",");
                byte[] ukArray6b = new byte[ukArray6.length];
                for (int i = 0; i < ukArray6.length; i++) {
                    ukArray6b[i] = Byte.parseByte(ukArray6[i].trim());
                }
                def.unknownArray6 = ukArray6b;
            }
       def.unknownInt1 = Integer.parseInt(unknownInt1Input.getText());
       def.unknownInt2 = Integer.parseInt(unknownInt2Input.getText());
       def.unknownInt3 = Integer.parseInt(unknownInt3Input.getText());
       def.unknownInt4 = Integer.parseInt(unknownInt4Input.getText());
       def.unknownInt5 = Integer.parseInt(unknownInt5Input.getText());
       def.unknownInt6 = Integer.parseInt(unknownInt6Input.getText());
       def.resizeX = Integer.parseInt(resizeXInput.getText());
       def.resizeY = Integer.parseInt(resizeYInput.getText());
       def.resizeZ = Integer.parseInt(resizeZInput.getText());
       def.ambient = Integer.parseInt(ambientInput.getText());
       def.contrast = Integer.parseInt(contrastInput.getText());
       def.unknownInt12 = Integer.parseInt(unknownInt12Input.getText());
       def.unknownInt13 = Integer.parseInt(unknownInt13Input.getText());
       def.unknownInt14 = Integer.parseInt(unknownInt14Input.getText());
       def.unknownInt15 = Integer.parseInt(unknownInt15Input.getText());
       def.unknownInt16 = Integer.parseInt(unknownInt16Input.getText());
       def.unknownInt17 = Integer.parseInt(unknownInt17Input.getText());
       def.unknownInt18 = Integer.parseInt(unknownInt18Input.getText());
       def.unknownInt19 = Integer.parseInt(unknownInt19Input.getText());
       def.unknownInt20 = Integer.parseInt(unknownInt20Input.getText());
       def.unknownInt21 = Integer.parseInt(unknownInt21Input.getText());
       def.unknownInt22 = Integer.parseInt(unknownInt22Input.getText());
       def.unknownInt23 = Integer.parseInt(unknownInt23Input.getText());

        String str = clientScriptDataInput.getText().replace("[", "").replace("]", "");
        for (String pair : str.split(",")) {
            String[] entry = pair.split("=");
            try {
                map.put(Integer.parseInt(entry[0]), Integer.parseInt(entry[1]));
                def.clientScriptData.remove(Integer.parseInt(entry[0]), Integer.parseInt(entry[1]));
                def.clientScriptData.putAll(map);

            } catch (NumberFormatException e) {
                map.put(Integer.parseInt(entry[0]),
                        entry[1]);
                def.clientScriptData.putAll(map);
                encode(def);
                System.err.println("Error: Invalid input - " + entry[0] + " is not a valid integer.");
            }
        }
       encode(def);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("An Exception Occurred. Check fields and try again.");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }

    }



    public void encode(ItemDefinitions def){
        Cache.STORE.getIndexes()[19].putFile(def.getArchiveId(), def.id & 0xff, def.encode());
        checkCS(ItemDefinitions.getItemDefinitions(def.id));
    }


    public void encodeForCopy(ItemDefinitions def) throws IOException {
        Cache.STORE.getIndexes()[19].putFile(def.getArchiveId(), def.id & 0xff, def.encode());
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Successfully Copied Item definitions to Item:\n ID: "+def.id+".");
        alert.initModality(Modality.APPLICATION_MODAL);
        alert.showAndWait();


    }



    public void checkCS(ItemDefinitions def){
        if (def.clientScriptData == null){
            System.err.println(("NULL CLIENTSCRIPT DATA-- ATTEMPTING TO REVERT"));
            def.clientScriptData = map;
            System.err.println("NEW CLIENTSCRIPT DATA AFTER FAILED ENCODING: \n"+def.clientScriptData.entrySet());
        }else{

            System.err.println("CHECKED CS DATA AFTER ENCODING:\n"+def.clientScriptData.entrySet());

        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Successfully Packed Item definitions for Item:\n ID: "+def.id+".");
        alert.initModality(Modality.APPLICATION_MODAL);
        alert.show();


    }





}
