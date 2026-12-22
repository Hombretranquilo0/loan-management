package rra;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import rra.model.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Taxpayer> taxpayers = new ArrayList<>();

        String[] menuOptions = {"Register Taxpayer", "Display Taxpayer Summaries", "Exit"};

        while (true) {
            int choice = JOptionPane.showOptionDialog(
                null,
                "Select an option:",
                "RRA Taxpayer System",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                menuOptions,
                menuOptions[0]
            );

            // User closed the dialog — treat as Exit
            if (choice == JOptionPane.CLOSED_OPTION || choice == 2) {
                JOptionPane.showMessageDialog(null, "Goodbye.", "RRA Taxpayer System", JOptionPane.INFORMATION_MESSAGE);
                break;
            }

            switch (choice) {
                case 0: { // Register Taxpayer
                    try {
                        String[] typeOptions = {"Individual", "Business"};
                        int typeChoice = JOptionPane.showOptionDialog(
                            null,
                            "Select taxpayer type:",
                            "Register Taxpayer",
                            JOptionPane.DEFAULT_OPTION,
                            JOptionPane.PLAIN_MESSAGE,
                            null,
                            typeOptions,
                            typeOptions[0]
                        );

                        if (typeChoice == JOptionPane.CLOSED_OPTION) break;
                        int type = typeChoice + 1; // 1 = Individual, 2 = Business

                        String tin = JOptionPane.showInputDialog(null, "TIN (10 digits):", "Register Taxpayer", JOptionPane.PLAIN_MESSAGE);
                        if (tin == null) break; // cancelled
                        tin = tin.trim();

                        boolean duplicate = false;
                        for (Taxpayer t : taxpayers) {
                            if (t.getTin().equals(tin)) {
                                JOptionPane.showMessageDialog(null, "Error: TIN " + tin + " is already registered.", "Registration Error", JOptionPane.ERROR_MESSAGE);
                                duplicate = true;
                                break;
                            }
                        }
                        if (duplicate) break;

                        String name = JOptionPane.showInputDialog(null, "Name:", "Register Taxpayer", JOptionPane.PLAIN_MESSAGE);
                        if (name == null) break; // cancelled
                        name = name.trim();

                        String amountStr = JOptionPane.showInputDialog(null, "Taxable amount:", "Register Taxpayer", JOptionPane.PLAIN_MESSAGE);
                        if (amountStr == null) break; // cancelled
                        double amount = Double.parseDouble(amountStr.trim());

                        Taxpayer taxpayer;
                        if (type == 1) {
                            taxpayer = new IndividualTaxpayer(tin, name, amount);
                        } else {
                            taxpayer = new BusinessTaxpayer(tin, name, amount);
                        }

                        taxpayers.add(taxpayer);
                        JOptionPane.showMessageDialog(null, "Taxpayer registered successfully.", "RRA Taxpayer System", JOptionPane.INFORMATION_MESSAGE);

                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Error: please enter a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    } catch (IllegalArgumentException e) {
                        JOptionPane.showMessageDialog(null, "Validation error: " + e.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                }

                case 1: { // Display Taxpayer Summaries
                    if (taxpayers.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No taxpayers registered yet.", "Taxpayer Summaries", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }

                    StringBuilder sb = new StringBuilder("--- Taxpayer Summaries ---\n\n");
                    for (Taxpayer t : taxpayers) {
                        sb.append("TIN: ")       .append(t.getTin())
                          .append(" | Name: ")   .append(t.getName())
                          .append(" | Type: ")   .append(t.getTaxpayerType())
                          .append(" | Taxable: ").append(t.getTaxableAmount())
                          .append(" | Tax due: ").append(t.calculateTax())
                          .append("\n");
                    }

                    JOptionPane.showMessageDialog(null, sb.toString(), "Taxpayer Summaries", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }
            }
        }
    }
}
