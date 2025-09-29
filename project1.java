/* Name: Mya Vargas
 Course: CNT 4714 – Fall 2025
 Assignment title: Project 1 – An Event-driven Enterprise Simulation
 Date: Sunday September 7, 2025
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class project1 extends JFrame
{
    private static final int WINDOW_WIDTH = 700;
    private static final int WINDOW_HEIGHT = 550; 
    private static final int FIELD_WIDTH = 40; 
    private storeItems item;

    private storeItems shoppingCart1;
    private storeItems shoppingCart2;
    private storeItems shoppingCart3;
    private storeItems shoppingCart4;
    private storeItems shoppingCart5;
    private int cartCount;

    private JLabel IDTag = new JLabel("Enter ID for item #1: ", SwingConstants.RIGHT);
    private JTextField IDText = new JTextField(FIELD_WIDTH);

    private JLabel QuantityTag = new JLabel("Enter quantity for item #1: ", SwingConstants.RIGHT);
    private JTextField QuantityText = new JTextField(FIELD_WIDTH);

    private JLabel DetailsTag = new JLabel("Details for item #1: ", SwingConstants.RIGHT);
    private JTextField  DetailsText = new JTextField(FIELD_WIDTH);

    private JLabel Subtotal = new JLabel("Current Subtotal for 0 item(s):", SwingConstants.RIGHT);
    private JTextField SubtotalText = new JTextField(FIELD_WIDTH);

    private JTextField  cartLine1 = new JTextField(FIELD_WIDTH);
    private JTextField  cartLine2 = new JTextField(FIELD_WIDTH);
    private JTextField  cartLine3 = new JTextField(FIELD_WIDTH);
    private JTextField  cartLine4 = new JTextField(FIELD_WIDTH);
    private JTextField  cartLine5 = new JTextField(FIELD_WIDTH);
    double subtotalNum;

    private JLabel cartTag = new JLabel("Your Shopping Cart is Currently Empty", SwingConstants.CENTER);

    private JButton searchButton = new JButton("Search for Item");
    private JButton addButton = new JButton("Add Item");
    private JButton deleteButton = new JButton("Delete Last Item");
    private JButton checkoutButton = new JButton("Check Out");
    private JButton neworderButton = new JButton("Empty Cart - Start New Order");
    private JButton exitButton = new JButton("Exit");

    private static final FlowLayout LAYOUT_STYLE = new FlowLayout();

    public project1()
    {
        setTitle("Nile.com - Fall 2025");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Container pane = getContentPane();

        GridLayout grid1 = new GridLayout(6,2,8,4);
        GridLayout grid2 = new GridLayout(3,2,8,4);
        GridLayout grid3 = new GridLayout(7,2,8,4);

        JPanel northPanel = new JPanel();
        JPanel centerPanel = new JPanel();
        JPanel southPanel = new JPanel();

        northPanel.setLayout(grid1);
        centerPanel.setLayout(grid2);
        southPanel.setLayout(grid3);

        pane.add(northPanel, BorderLayout.NORTH);
        pane.add(centerPanel, BorderLayout.CENTER);
        pane.add(southPanel, BorderLayout.SOUTH);

        pane.setBackground(Color.WHITE);
        northPanel.setBackground(Color.DARK_GRAY);
        centerPanel.setBackground(Color.LIGHT_GRAY);
        southPanel.setBackground(Color.DARK_GRAY);
        cartTag.setForeground(Color.PINK);
    
        northPanel.add(IDTag);
        northPanel.add(IDText);
        northPanel.add(QuantityTag);
        northPanel.add(QuantityText);
        northPanel.add(DetailsTag);
        northPanel.add(DetailsText);
        northPanel.add(Subtotal);
        northPanel.add(SubtotalText);

        searchButton.addActionListener(new searchFunctionality());
        exitButton.addActionListener(new exitFunctionality());
        addButton.addActionListener(new addFunctionality());
        deleteButton.addActionListener(new deleteFunctionality());
        neworderButton.addActionListener(new emptyFunctionality());
        checkoutButton.addActionListener(new checkoutFunctionality());

        southPanel.add(cartTag);
        southPanel.add(cartLine1);
        southPanel.add(cartLine2);
        southPanel.add(cartLine3);
        southPanel.add(cartLine4);
        southPanel.add(cartLine5);
        cartLine1.setEditable(false);
        cartLine2.setEditable(false);
        cartLine3.setEditable(false);
        cartLine4.setEditable(false);
        cartLine5.setEditable(false);

        centerPanel.add(searchButton);
        centerPanel.add(addButton);
        centerPanel.add(deleteButton);
        centerPanel.add(checkoutButton);
        centerPanel.add(neworderButton);
        centerPanel.add(exitButton);

        IDTag.setForeground(Color.PINK);
        QuantityTag.setForeground(Color.PINK);
        DetailsTag.setForeground(Color.PINK);
        Subtotal.setForeground(Color.PINK);

        DetailsText.setEditable(false);
        SubtotalText.setEditable(false);
        DetailsText.setBackground(Color.GRAY);
        SubtotalText.setBackground(Color.GRAY);

        addButton.setEnabled(false);
        deleteButton.setEnabled(false);
        checkoutButton.setEnabled(false);

    }

    public static void main (String[] args)
    {
        project1 gui = new project1();
        gui.setVisible(true);
    }

    private class searchFunctionality implements ActionListener
    {
        
        public void actionPerformed(ActionEvent e)
        {
            File inputFile = new File("inventory.csv");
            FileReader inputFileReader = null;
            BufferedReader inputBufReader = null;
            Scanner aScanner = null;
            String inventoryLine;
            String itemIDFromFile;
            boolean found = false;

            String searchItem = IDText.getText();

            try
            {
                inputFileReader = new FileReader(inputFile);
                inputBufReader = new BufferedReader(inputFileReader);

                inventoryLine = inputBufReader.readLine();

                while(inventoryLine != null)
                {
                    aScanner = new Scanner(inventoryLine).useDelimiter("\\s*,\\s*");
                    itemIDFromFile = aScanner.next();
                    if(itemIDFromFile.equals(searchItem))
                    {
                        found = true;
                        String[] splitName = inventoryLine.split(", ");
                        boolean stockBoolean = Boolean.parseBoolean(splitName[2]);
                        int quantity = Integer.parseInt(splitName[3]);
                        double price = Double.parseDouble(splitName[4]);
                        int quantityWanted = Integer.parseInt(QuantityText.getText());

                        if(stockBoolean == true)
                        {
                            if(quantityWanted > quantity)
                            {
                                JOptionPane.showMessageDialog(null, "Insufficient stock. Only " + quantity + " on hand. Please reduce the quantity.", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE);
                                QuantityText.setText("");
                            }
                            else
                            {
                                item = new storeItems(itemIDFromFile, splitName[1], quantityWanted, price);
                                DetailsText.setText(item.getID() + " " + item.getName() + " $" + String.format("%.2f", item.getPrice()) + " " + item.getQuantity() + " " + String.format("%.0f", item.getDiscount()) + "% $" + String.format("%.2f", item.getTotalPrice()));
                                DetailsTag.setText("Details for item #" + (cartCount+1) + ": ");
                                addButton.setEnabled(true);
                                searchButton.setEnabled(false);
                            }
                        }
                        else
                        {
                            JOptionPane.showMessageDialog(null, "Sorry... that item is out of stock, please try another item", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE);
                            IDText.setText("");
                            QuantityText.setText("");
                        }

                        break;
                    }
                    else
                    {
                        inventoryLine = inputBufReader.readLine();
                    }
                }
                if (found == false) 
                {
                    JOptionPane.showMessageDialog(null, "Error: Item ID " + searchItem + " not in file", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE);
                    IDText.setText("");
                    QuantityText.setText("");   
                }
            }

            catch(FileNotFoundException fileNotFoundException)
            {
                JOptionPane.showMessageDialog(null, "Error: File not found", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE); 
            }
            catch(IOException IOException)
            {
                JOptionPane.showMessageDialog(null, "Error: Problem reading from file", "Nile Dot Com - ERROR", JOptionPane.ERROR_MESSAGE); 
            }
        }
    }

    private class addFunctionality implements ActionListener
    {

        public void actionPerformed(ActionEvent e)
        {
            if(cartCount == 0)
            {
                shoppingCart1 = item;
                cartLine1.setText("Item 1 - SKU: " + item.getID() + ", Desc: " + item.getName() + ", Price Ea. $" + String.format("%.2f", item.getPrice()) + ", Qty: " + item.getQuantity() + ", Total: $"+ String.format("%.2f", item.getTotalPrice()));

            }
            else if (cartCount == 1)
            {
                shoppingCart2 = item;
                cartLine2.setText("Item 2 - SKU: " + item.getID() + ", Desc: " + item.getName() + ", Price Ea. $" + String.format("%.2f", item.getPrice()) + ", Qty: " + item.getQuantity() + ", Total: $"+ String.format("%.2f", item.getTotalPrice()));
            }
            else if (cartCount == 2)
            {
                shoppingCart3 = item;
                cartLine3.setText("Item 3 - SKU: " + item.getID() + ", Desc: " + item.getName() + ", Price Ea. $" + String.format("%.2f", item.getPrice()) + ", Qty: " + item.getQuantity() + ", Total: $"+ String.format("%.2f", item.getTotalPrice()));
            }
            else if (cartCount == 3)
            {
                shoppingCart4 = item;
                cartLine4.setText("Item 4 - SKU: " + item.getID() + ", Desc: " + item.getName() + ", Price Ea. $" + String.format("%.2f", item.getPrice()) + ", Qty: " + item.getQuantity() + ", Total: $"+ String.format("%.2f", item.getTotalPrice()));
            }
            else if (cartCount == 4)
            {
                shoppingCart5 = item;
                cartLine5.setText("Item 5 - SKU: " + item.getID() + ", Desc: " + item.getName() + ", Price Ea. $" + String.format("%.2f", item.getPrice()) + ", Qty: " + item.getQuantity() + ", Total: $"+ String.format("%.2f", item.getTotalPrice()));
            }

            cartCount++; 
            subtotalNum += item.getTotalPrice();  
            SubtotalText.setText("$" + String.format("%.2f", subtotalNum));
            deleteButton.setEnabled(true);
            checkoutButton.setEnabled(true);
            addButton.setEnabled(false);
            if(cartCount < 5)
            {
                searchButton.setEnabled(true);
                searchButton.setText("Search for Item #" + (cartCount+1));
                addButton.setText("Add Item to #" + (cartCount+1) + " To Cart");
            }
            else
            {
                IDText.setEnabled(false);
                QuantityText.setEnabled(false);
            }

            IDText.setText("");
            QuantityText.setText("");

            IDTag.setText("Enter item ID for item #" + (cartCount+1) + ": ");
            QuantityTag.setText("Enter quantity for item #" + (cartCount+1) + ": ");
            Subtotal.setText("Current Subtotal for " + cartCount + " item(s):");
            cartTag.setText("Your Shopping Cart Currently Contains " + (cartCount) + " item(s)");
        }
    }

    private class deleteFunctionality implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            if(cartCount == 1)
            {
                cartLine1.setText("");
                subtotalNum -= shoppingCart1.getTotalPrice();
            }
            else if (cartCount == 2)
            {
                cartLine2.setText("");
                subtotalNum -= shoppingCart1.getTotalPrice();
            }
            else if (cartCount == 3)
            {
                cartLine3.setText("");
                subtotalNum -= shoppingCart1.getTotalPrice();
            }
            else if (cartCount == 4)
            {
                cartLine4.setText("");
                subtotalNum -= shoppingCart1.getTotalPrice();
            }
            else if (cartCount == 5)
            {
                cartLine5.setText("");
                subtotalNum -= shoppingCart1.getTotalPrice();
            }

            cartCount--;

            searchButton.setText("Search for Item #" + (cartCount+1));
            addButton.setText("Add Item to #" + (cartCount+1) + " To Cart");
            IDTag.setText("Enter item ID for item #" + (cartCount+1) + ": ");
            QuantityTag.setText("Enter quantity for item #" + (cartCount+1) + ": ");
            Subtotal.setText("Current Subtotal for " + cartCount + " item(s):");
            SubtotalText.setText("$" + String.format("%.2f", subtotalNum));

            if (cartCount == 0)
            {
                cartTag.setText("Your Shopping Cart is Currently Empty");
                deleteButton.setEnabled(false);
                checkoutButton.setEnabled(false);
            }
            else
            {
                cartTag.setText("Your Shopping Cart Currently Contains " + (cartCount+1) + "item(s)");
                searchButton.setEnabled(true);
                IDText.setEnabled(true);
                QuantityText.setEnabled(true);
            }
        }
    }

    private class checkoutFunctionality implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {

            DateTimeFormatter timing = DateTimeFormatter.ofPattern("MMM d, yyyy, h:mm:ssa z");
            ZonedDateTime times = ZonedDateTime.now();

            String day = "Date: " + times.format(timing) + "\n";
            day += "Number of line items: " + cartCount + "\n" + "Item# / ID / Title / Price / Qty / Disc % / Subtotal:\n";

            if(cartCount >= 1)
                day += "1. " + shoppingCart1.getID() + " " + shoppingCart1.getName() + " " + String.format("%.2f", shoppingCart1.getPrice()) + " " + shoppingCart1.getQuantity() + " " + String.format("%.0f", shoppingCart1.getDiscount()) + "% $" + String.format("%.2f", shoppingCart1.getTotalPrice()) + "\n";
            if(cartCount >= 2)
                day += "2. " + shoppingCart2.getID() + " " + shoppingCart2.getName() + " " + String.format("%.2f", shoppingCart2.getPrice()) + " " + shoppingCart2.getQuantity() + " " + String.format("%.0f", shoppingCart2.getDiscount()) + "% $" + String.format("%.2f", shoppingCart2.getTotalPrice()) + "\n";
            if(cartCount >= 3)
                day += "3. " + shoppingCart3.getID() + " " + shoppingCart3.getName() + " " + String.format("%.2f", shoppingCart3.getPrice()) + " " + shoppingCart3.getQuantity() + " " + String.format("%.0f", shoppingCart3.getDiscount()) + "% $" + String.format("%.2f", shoppingCart3.getTotalPrice()) + "\n";
            if(cartCount >= 4)
                day += "4. " + shoppingCart4.getID() + " " + shoppingCart4.getName() + " " + String.format("%.2f", shoppingCart4.getPrice()) + " " + shoppingCart4.getQuantity() + " " + String.format("%.0f", shoppingCart4.getDiscount()) + "% $" + String.format("%.2f", shoppingCart4.getTotalPrice()) + "\n";
            if(cartCount >= 5)
                day += "5. " + shoppingCart5.getID() + " " + shoppingCart5.getName() + " " + String.format("%.2f", shoppingCart5.getPrice()) + " " + shoppingCart5.getQuantity() + " " + String.format("%.0f", shoppingCart5.getDiscount()) + "% $" + String.format("%.2f", shoppingCart5.getTotalPrice()) + "\n";
            day += "\n" + "Order subtotal: $" + String.format("%.2f", subtotalNum) + "\n";

            double tax = subtotalNum * .06;
            day += "Tax rate: 6%\n" + "Tax amount: $" + String.format("%.2f", tax) + "\n";

            double finalPrice = subtotalNum + tax;
            day += "ORDER TOTAL: $" + String.format("%.2f", finalPrice) + "\n";

            day += "Thanks for shopping at Nile Dot Com!\n";

            JOptionPane.showMessageDialog(null, day, "Nile Dot Com - FINAL INVOICE", JOptionPane.INFORMATION_MESSAGE);

            DateTimeFormatter transID = DateTimeFormatter.ofPattern("DDMYYYYHHMMSS");
            try
            {
                FileWriter outFileWriter = new FileWriter(new File("transactions.csv"), true);
                BufferedWriter outBufferedWriter = new BufferedWriter(outFileWriter);

                if(cartCount >= 1)
                    outBufferedWriter.write(times.format(transID) + ", " + shoppingCart1.getID() + ", " + shoppingCart1.getName() + ", " + String.format("%.2f", shoppingCart1.getPrice()) + ", " + shoppingCart1.getQuantity() + ", " + String.format("%.2f", shoppingCart1.getDiscount()) + ", $" + String.format("%.2f", shoppingCart1.getTotalPrice()) + ", " + times.format(timing) + "\n");
                if(cartCount >= 2)
                    outBufferedWriter.write(times.format(transID) + ", " + shoppingCart2.getID() + ", " + shoppingCart2.getName() + ", " + String.format("%.2f", shoppingCart2.getPrice()) + ", " + shoppingCart2.getQuantity() + ", " + String.format("%.2f", shoppingCart2.getDiscount()) + ", $" + String.format("%.2f", shoppingCart2.getTotalPrice()) + ", " + times.format(timing) + "\n");
                if(cartCount >= 3)
                    outBufferedWriter.write(times.format(transID) + ", " + shoppingCart3.getID() + ", " + shoppingCart3.getName() + ", " + String.format("%.2f", shoppingCart3.getPrice()) + ", " + shoppingCart3.getQuantity() + ", " + String.format("%.2f", shoppingCart3.getDiscount()) + ", $" + String.format("%.2f", shoppingCart3.getTotalPrice()) + ", " + times.format(timing) + "\n");
                if(cartCount >= 4)
                    outBufferedWriter.write(times.format(transID) + ", " + shoppingCart4.getID() + ", " + shoppingCart4.getName() + ", " + String.format("%.2f", shoppingCart4.getPrice()) + ", " + shoppingCart4.getQuantity() + ", " + String.format("%.2f", shoppingCart4.getDiscount()) + ", $" + String.format("%.2f", shoppingCart4.getTotalPrice()) + ", " + times.format(timing) + "\n");
                if(cartCount >= 5)
                    outBufferedWriter.write(times.format(transID) + ", " + shoppingCart5.getID() + ", " + shoppingCart5.getName() + ", " + String.format("%.2f", shoppingCart5.getPrice()) + ", " + shoppingCart5.getQuantity() + ", " + String.format("%.2f", shoppingCart5.getDiscount()) + ", $" + String.format("%.2f", shoppingCart5.getTotalPrice()) + ", " + times.format(timing) + "\n");
                
                outBufferedWriter.write("\n");
                outBufferedWriter.close();
            }
            catch(IOException IOException)
            {

            }

            searchButton.setEnabled(false);
            addButton.setEnabled(false);
            deleteButton.setEnabled(false);
            checkoutButton.setEnabled(false);
            IDText.setEnabled(false);
            QuantityText.setEnabled(false);
        }
    }

    private class emptyFunctionality implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            cartCount = 0;
            subtotalNum = 0;

            searchButton.setText("Search for Item #" + (cartCount+1));
            addButton.setText("Add Item to #" + (cartCount+1) + " To Cart");
            IDTag.setText("Enter item ID for item #" + (cartCount+1) + ": ");
            QuantityTag.setText("Enter quantity for item #" + (cartCount+1) + ": ");
            Subtotal.setText("Current Subtotal for " + cartCount + " item(s):");
            SubtotalText.setText("$" + String.format("%.2f", subtotalNum));

            IDTag.setText("Enter item ID for item #" + (cartCount+1) + ": ");
            QuantityTag.setText("Enter quantity for item #" + (cartCount+1) + ": ");
            Subtotal.setText("Current Subtotal for " + (cartCount) + " item(s):");
            searchButton.setText("Search for Item #" + (cartCount+1)); 
            addButton.setText("Add Item #" + (cartCount+1) + " To Cart"); 
            SubtotalText.setText("");
            cartTag.setText("You Shopping Cart is Currently Empty"); 
            searchButton.setEnabled(true);
            deleteButton.setEnabled(false);
            checkoutButton.setEnabled(false);
            addButton.setEnabled(false);
            IDText.setEnabled(true);
            QuantityText.setEnabled(true);
            IDText.setText("");
            QuantityText.setText("");
            DetailsText.setText("");
            cartLine1.setText("");
            cartLine2.setText("");
            cartLine3.setText("");
            cartLine4.setText("");
            cartLine5.setText("");
            DetailsTag.setText("Details for Item #" + (cartCount+1) + ": ");
        }
    }

    private class exitFunctionality implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            System.exit(0);
        }
    }   
}