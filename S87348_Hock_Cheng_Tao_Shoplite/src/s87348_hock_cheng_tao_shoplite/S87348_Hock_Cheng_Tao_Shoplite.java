/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package s87348_hock_cheng_tao_shoplite;

/**
 *
 * @author User
 */

import java.util.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class S87348_Hock_Cheng_Tao_Shoplite {

     // CONSTANT AND ARRAY DECLARATIONS
    static final String PROMO_CATEGORY = "BEVERAGES";
    static final double MEMBER_DISCOUNT_RATE = 0.13;
    static final int BUY_X_FREE_1 = 3;
    static final double TAX_RATE = 0.10;

    static final int MAX_PRODUCTS = 50;
    static final int MAX_MEMBERS = 100;
    static final int MAX_CART_ITEMS = 50;
    static final int MAX_SALES = 500;
    static final int MAX_SALE_LINES = MAX_SALES * MAX_PRODUCTS;

    static final int LOW_STOCK_THRESHOLD = 5;

    static final String CATEGORY_1 = "BEVERAGES";
    static final String CATEGORY_2 = "SNACKS";
    static final String CATEGORY_3 = "PERSONAL_CARE";
    static final String CATEGORY_4 = "HOUSEHOLD";
    static final String[] VALID_CATEGORIES = {
        CATEGORY_1, CATEGORY_2, CATEGORY_3, CATEGORY_4
    };

    static String[] productID = new String[MAX_PRODUCTS];
    static String[] productName = new String[MAX_PRODUCTS];
    static String[] productCategory = new String[MAX_PRODUCTS];
    static double[] productPrice = new double[MAX_PRODUCTS];
    static int[] productStock = new int[MAX_PRODUCTS];
    static int productCount = 0;

    static String[] memberID = new String[MAX_MEMBERS];
    static String[] memberName = new String[MAX_MEMBERS];
    static String[] memberPhone = new String[MAX_MEMBERS];
    static String[] memberRegisterDate = new String[MAX_MEMBERS];
    static int memberCount = 0;

    static String[] cartProductID = new String[MAX_PRODUCTS];
    static int[] cartPaidQuantity = new int[MAX_PRODUCTS];
    static int cartCount = 0;

    // String is used here in accordance with the sales-array design on PDF page 10
    // and the generated String transaction ID in the pseudocode on PDF page 46.
    static String[] salesID = new String[MAX_SALES];
    static String[] salesMemberID = new String[MAX_SALES];
    static String[] salesDateTime = new String[MAX_SALES];
    static double[] salesSubtotal = new double[MAX_SALES];
    static double[] salesDiscount = new double[MAX_SALES];
    static double[] salesTax = new double[MAX_SALES];
    static double[] salesTotal = new double[MAX_SALES];
    static int[] salesItemCount = new int[MAX_SALES];
    static int salesCount = 0;

    static String[] saleDetailSalesID = new String[MAX_SALE_LINES];
    static String[] saleDetailProductID = new String[MAX_SALE_LINES];
    static String[] saleDetailProductName = new String[MAX_SALE_LINES];
    static double[] saleDetailUnitPrice = new double[MAX_SALE_LINES];
    static int[] saleDetailPaidQuantity = new int[MAX_SALE_LINES];
    static int[] saleDetailFreeQuantity = new int[MAX_SALE_LINES];
    static double[] saleDetailLineTotal = new double[MAX_SALE_LINES];
    static int saleDetailCount = 0;
    
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("--------------------------SHOPLITE--------------------------");
            System.out.println("MAIN MENU");
            System.out.println("1. Register Product ");
            System.out.println("2. Display Product ");
            System.out.println("3. Search Product ");
            System.out.println("4. Restock Product ");
            System.out.println("5. Register Member ");
            System.out.println("6. Search Member ");
            System.out.println("7. Display Members ");
            System.out.println("8. Process Purchase ");
            System.out.println("9. Display Sales History ");
            System.out.println("0. Exit ");

            choice = Integer.parseInt(input.nextLine());

            switch (choice) {
                case 1:
                    RegisterProduct();
                    break;
                case 2:
                    DisplayProducts();
                    break;
                case 3:
                    SearchProduct();
                    break;
                case 4:
                    RestockProduct();
                    break;
                case 5:
                    RegisterMember();
                    break;
                case 6:
                    SearchMember();
                    break;
                case 7:
                    DisplayMembers();
                    break;
                case 8:
                    ProcessPurchase();
                    break;
                case 9:
                    DisplaySalesHistory();
                    break;
                case 0:
                    System.out.println("Thank you for using ShopLite :) ");
                    break;
                default:
                    System.out.println("Error: Invalid menu selection. ");
            }
        } while (choice != 0);
    }

    static int FindProductID(String searchProductID) {
        searchProductID = searchProductID.trim().toUpperCase();

        for (int i = 0; i <= productCount - 1; i++) {
            if (productID[i].equals(searchProductID)) {
                return i;
            }
        }

        return -1;
    }

    static boolean IsValidCategory(String inputCategory) {
        inputCategory = inputCategory.trim().toUpperCase();

        for (int i = 0; i <= VALID_CATEGORIES.length - 1; i++) {
            if (VALID_CATEGORIES[i].equals(inputCategory)) {
                return true;
            }
        }

        return false;
    }

    static String StandardizeProductCategory(String inputCategory) {
        String standardizedCategory = inputCategory.trim().toUpperCase();

        if (standardizedCategory.equals(CATEGORY_1)) {
            return CATEGORY_1;
        } else if (standardizedCategory.equals(CATEGORY_2)) {
            return CATEGORY_2;
        } else if (standardizedCategory.equals(CATEGORY_3)) {
            return CATEGORY_3;
        } else if (standardizedCategory.equals(CATEGORY_4)) {
            return CATEGORY_4;
        } else
            return;
    }

    // MAIN FEATURE 1: PRODUCT REGISTRATION AND VALIDATE PRODUCT INFORMATION
    static void RegisterProduct() {
        if (productCount >= MAX_PRODUCTS) {
            System.out.println("Product storage is full");
            return;
        }

        System.out.println("Enter the ID number of the new product: ");
        String newProductID = input.nextLine();
        newProductID = newProductID.trim().toUpperCase();

        if (newProductID.isEmpty()) {
            System.out.println("Product ID cannot be empty");
            return;
        }

        int productIndex = FindProductID(newProductID);

        if (productIndex != -1) {
            System.out.println("Error: Product ID already exists");
            return;
        }

        System.out.print("Enter the name of the new product (All lowercase): ");
        String newProductName = input.nextLine();
//        System.out.println("Categories: BEVERAGES, SNACKS, PERSONAL_CARE, HOUSEHOLD");
//        System.out.println("Enter the category of the new product: ");
//        String newProductCategory = input.nextLine().toUpperCase();
        System.out.print("Enter the price of the new product: RM");
        double newProductPrice = Double.parseDouble(input.nextLine());
        System.out.print("Enter the stock quantity of the new product: ");
        int newProductStock = Integer.parseInt(input.nextLine());

        if (ValidateProductInfo(newProductName, newProductPrice,
                newProductCategory, newProductStock) == false) {
            return;
        }

        productID[productCount] = newProductID;
        productName[productCount] = newProductName.trim();
        productCategory[productCount] = newProductCategory;
        productPrice[productCount] = newProductPrice;
        productStock[productCount] = newProductStock;

        if (productStock[productCount] <= LOW_STOCK_THRESHOLD) {
            System.out.println("WARNING: LOW STOCK");
        }

        productCount += 1;
        System.out.println("Product registered successfully");
    }

    static boolean ValidateProductInfo(String newProductName, double newProductPrice,
            String newProductCategory, int newProductStock) {
        if (newProductName == null || newProductName.trim().isEmpty()) {
            System.out.println("Error: Product name cannot be empty or contain only spaces.");
            return false;
        }

        if (newProductPrice <= 0) {
            System.out.println("Error: Product price must be greater than 0.");
            return false;
        }

        if (newProductCategory == null || newProductCategory.trim().isEmpty()) {
            System.out.println("Error: Product category cannot be empty or contain only spaces.");
            return false;
        }

        if (newProductStock < 0) {
            System.out.println("Error: Stock quantity must not be negative.");
            return false;
        }

        return true;
    }

    // MAIN FEATURE 2: PRODUCT DISPLAY
    static void DisplayProducts() {
        if (productCount == 0) {
            System.out.println("No product is registered");
            return;
        }

        for (int i = 0; i <= productCount - 1; i++) {
            System.out.println("Product ID: " + productID[i]);
            System.out.println("Product Name: " + productName[i]);
            System.out.println("Product Category: " + productCategory[i]);
            System.out.println("Product Price: RM " + productPrice[i]);
            System.out.println("Product Stock: " + productStock[i] + "unit(s)");

            if (productStock[i] <= LOW_STOCK_THRESHOLD) {
                System.out.println("WARNING: LOW STOCK");
            }
        }
    }

    // MAIN FEATURE 3: PRODUCT SEARCH
    static void SearchProduct() {
        if (productCount == 0) {
            System.out.println("No product is registered");
            return;
        }

        int productPosition = -1;

        System.out.println("1. Search by Product ID");
        System.out.println("2. Search by Product Name");
        System.out.println("3. Search by Product Category");

        int searchProductMethod = Integer.parseInt(input.nextLine());

        switch (searchProductMethod) {
            case 1: {
            System.out.print("Enter the product ID: ");
            String searchProductID = input.nextLine();
            searchProductID = searchProductID.trim();

            for (int i = 0; i <= productCount - 1; i++) {
                if (productID[i].equals(searchProductID)) {
                    productPosition = i;
                    break;
                }
            }

            if (productPosition != 0) {
                System.out.println("Product ID: " + productID[productPosition]);
                System.out.println("Product Name: " + productName[productPosition]);
                System.out.println("Product Price: RM " + productPrice[productPosition]);
                System.out.println("Product Category: " + productCategory[productPosition]);
                System.out.println("Available Stock: " + productStock[productPosition] + "unit(s)");
            } else {
                System.out.println("Error: No product found with the entered Product ID.");
            }
          } case 2: {
            System.out.println("Enter the product name: ");
            String searchText = input.nextLine();
            searchText = searchText.trim().toLowerCase();
            if (searchText.isEmpty()) {
                System.out.println("Error: Search name cannot be empty.");
                return;
            }

            int matchCount = 0;

            for (int i = 0; i <= productCount - 1; i++) {
                if (productName[i].toLowerCase().contains(searchText)) {
                    System.out.println("Product ID: " + productID[i]);
                    System.out.println("Product Name: " + productName[i]);
                    System.out.println("Product Price: RM " + productPrice[i]);
                    System.out.println("Product Category: " + productCategory[i]);
                    System.out.println("Available Stock: " + productStock[i] + "unit(s)");

                    matchCount++;
                }
            }

            if (matchCount == 0) {
                System.out.println("No product found in the entered name.");
            }

          } case 3: {
            String searchProductCategory = input.nextLine();
            searchProductCategory = searchProductCategory.trim().toUpperCase();
            if (IsValidCategory(searchProductCategory) == false) {
                System.out.println("Error: Invalid product category.");
                return;
            }

            String standardizedSearchCategory = StandardizeProductCategory(searchProductCategory);
            int matchCount = 0;
            for (int i = 0; i <= productCount - 1; i++) {
                if (productCategory[i].equals(standardizedSearchCategory)) {
                    System.out.println("Product ID: " + productID[i]);
                    System.out.println("Product Name: " + productName[i]);
                    System.out.println("Product Price: RM " + productPrice[i]);
                    System.out.println("Product Category: " + productCategory[i]);
                    System.out.println("Available Stock: " + productStock[i] + "unit(s)");

                    matchCount++;
                }
            }

            if (matchCount == 0) {
                System.out.println("No product found in the entered category.");
            }

            } default: {
            System.out.println("Invalid search option.");
        }
    }
    
    }

    // MAIN FEATURE 4: PRODUCT RESTOCK
    static void RestockProduct() {
        if (productCount == 0) {
            System.out.println("No product is registered.");
            return;
        }

        int productPosition = 0;

        System.out.println("Enter Product ID to restock: ");
        String searchProductID = input.nextLine();
        searchProductID = searchProductID.trim();

        int productIndex = FindProductID(searchProductID);
        if (productIndex == -1) {
            System.out.println("Error: Product not found.");
            return;
        }

        for (int i = 0; i <= productCount - 1; i++) {
            if (productID[i].equals(searchProductID)) {
                productPosition = i;
                break;
            }
        }

        if (productPosition != 0) {
            System.out.println("Product ID: " + productID[productPosition]);
            System.out.println("Product Name: " + productName[productPosition]);
            System.out.println("Current Stock: " + productStock[productPosition] + " unit(s)");

            System.out.print("Enter additional stock quantity: ");
            int additionalQuantity = Integer.parseInt(input.nextLine());

            if (additionalQuantity <= 0) {
                System.out.println("Restock quantity must be greater than 0.");
                return;
            }

            productStock[productPosition] += additionalQuantity;

            System.out.println("Stock updated successfully!");
            System.out.println("Product ID: " + productID[productPosition]);
            System.out.println("Product Name: " + productName[productPosition]);
            System.out.println("Additional Quantity: +" + additionalQuantity + " unit(s)");
            System.out.println("Updated Stock Quantity: " + productStock[productPosition] + " unit(s)");

            if (productStock[productPosition] <= LOW_STOCK_THRESHOLD) {
                System.out.println("WARNING: LOW STOCK");
            }
        }
    }

    // MAIN FEATURE 5: MEMBER REGISTRATION
    static int CheckExistMemberByID(String inputMemberID) {
        for (int i = 0; i <= memberCount - 1; i++) {
            if (memberID[i].equals(inputMemberID)) {
                return i;
            }
        }

        return -1;
    }

    static void RegisterMember() {
        if (memberCount >= MAX_MEMBERS) {
            System.out.println("MEMBER STORAGE IS FULL");
            return;
        }

        System.out.println("Enter the new member ID: ");
        String newMemberID = input.nextLine();
        newMemberID = newMemberID.trim();

        if (newMemberID == null || newMemberID.trim().isEmpty()) {
            System.out.println("Error: Member ID cannot be empty. ");
            return;
        }

        int memberIndex = CheckExistMemberByID(newMemberID);

        if (memberIndex != -1) {
            System.out.println("Error: Member ID already exists.");
            return;
        }

        System.out.println("Enter the new member's name : ");
        String newMemberName = input.nextLine();
        newMemberName = newMemberName.trim();

        if (newMemberName == null || newMemberName.trim().isEmpty()) {
            System.out.println("Error: Member's name cannot be empty. ");
            return;
        }

        System.out.println("Enter the new member's phone (digits only) : ");
        String newMemberPhone = input.nextLine();
        newMemberPhone = newMemberPhone.trim();

        if (newMemberPhone == null || newMemberPhone.trim().isEmpty()) {
            System.out.println("Error: Member's phone cannot be empty. ");
            return;
        }

        for (int i = 0; i <= newMemberPhone.length() - 1; i++) {
            if (newMemberPhone.charAt(i) < '0' || newMemberPhone.charAt(i) > '9') {
                System.out.println("Error: Phone number must contain digits only.");
                return;
            }
        }

        String newRegisterDate = LocalDate.now().toString();

        memberID[memberCount] = newMemberID;
        memberName[memberCount] = newMemberName;
        memberPhone[memberCount] = newMemberPhone;
        memberRegisterDate[memberCount] = newRegisterDate;

        memberCount++;
        System.out.println("Member registered successfully");
    }

    // MAIN FEATURE 6: MEMBER SEARCH
    static void SearchMember() {
        if (memberCount == 0) {
            System.out.println("No member is registered.");
            return;
        }

        int memberPosition = 0;

        System.out.println("1. Search by Member ID");
        System.out.println("2. Search by Member Name");
        System.out.println("3. Search by Member Phone");

        int searchMemberMethod = Integer.parseInt(input.nextLine());

        if (searchMemberMethod == 1) {
            System.out.println("Enter the ID of member: ");
            String searchMemberID = input.nextLine();
            searchMemberID = searchMemberID.trim();

            memberPosition = CheckExistMemberByID(searchMemberID);
            for (int i = 0; i <= memberCount - 1; i++) {
                if (memberID[i].equals(searchMemberID)) {
                    memberPosition = i;
                    break;
                }
            }

            if (memberPosition != 0) {
                System.out.println("Member ID: " + memberID[memberPosition]);
                System.out.println("Member Name: " + memberName[memberPosition]);
                System.out.println("Member Phone: " + memberPhone[memberPosition]);
                System.out.println("Date Registered: " + memberRegisterDate[memberPosition]);
            } else {
                System.out.println("Error: No member found with the entered Member ID.");
            }

        } else if (searchMemberMethod == 2) {
            System.out.println("Enter the name of member: ");
            String searchMemberName = input.nextLine();
            searchMemberName = searchMemberName.trim();

            if (searchMemberName.equals("")) {
                System.out.println("Error: Search name cannot be empty.");
                return;
            }

            int matchCount = 0;

            for (int i = 0; i <= memberCount - 1; i++) {
                if (memberName[i].contains(searchMemberName)) {
                    System.out.println("Member ID: " + memberID[i]);
                    System.out.println("Member Name: " + memberName[i]);
                    System.out.println("Member Phone: " + memberPhone[i]);
                    System.out.println("Date Registered: " + memberRegisterDate[i]);

                    matchCount++;
                }
            }

            if (matchCount == 0) {
                System.out.println("Member name not found.");
            }

        } else if (searchMemberMethod == 3) {
            System.out.println("Enter the phone of member (without hyphen '-'): ");
            String searchMemberPhone = input.nextLine();
            searchMemberPhone = searchMemberPhone.trim();
            if (searchMemberPhone.equals("")) {
                System.out.println("Error: Search phone number cannot be empty.");
                return;
            }

            int matchCount = 0;

            for (int i = 0; i <= memberCount - 1; i++) {
                if (memberPhone[i].contains(searchMemberPhone)) {
                    System.out.println("Member ID: " + memberID[i]);
                    System.out.println("Member Name: " + memberName[i]);
                    System.out.println("Member Phone: " + memberPhone[i]);
                    System.out.println("Date Registered: " + memberRegisterDate[i]);

                    matchCount++;
                }
            }

            if (matchCount == 0) {
                System.out.println("Member phone not found.");
            }

        } else {
            System.out.println("Invalid search option.");
        }
    }

    // MAIN FEATURE 7: MEMBER DISPLAY
    static void DisplayMembers() {
        if (memberCount == 0) {
            System.out.println("No member is registered");
            return;
        }

        for (int i = 0; i <= memberCount - 1; i++) {
            System.out.println("Member ID: " + memberID[i]);
            System.out.println("Member Name: " + memberName[i]);
            System.out.println("Member Phone: " + memberPhone[i]);
            System.out.println("Date Registered: " + memberRegisterDate[i]);
        }
    }

    // MAIN FEATURE 8: PURCHASING PROCESS
    static int FindCartPosition(String searchCartProductID) {
        for (int i = 0; i <= cartCount - 1; i++) {
            if (cartProductID[i].equals(searchCartProductID)) {
                return i;
            }
        }

        return -1;
    }

    static int CalculateFreeQuantity(int productIndex, int purchaseQuantity) {
        int freeQuantity;

        if (productCategory[productIndex].equals(PROMO_CATEGORY)) {
            freeQuantity = purchaseQuantity / BUY_X_FREE_1;
        } else {
            freeQuantity = 0;
        }

        return freeQuantity;
    }

    static void ProcessPurchase() {
        cartCount = 0;
        boolean checkoutOption = false;
        boolean cancelPurchaseOption = false;
        int freeQuantity = 0;

        do {
            System.out.println("--------------------------Purchase Menu--------------------------");
            System.out.println("1. Add product ");
            System.out.println("2. Modify purchase quantity ");
            System.out.println("3. Remove product ");
            System.out.println("4. Proceed to checkout");
            System.out.println("5. Cancel purchase");

            int purchaseMenuOption = Integer.parseInt(input.nextLine());

            if (purchaseMenuOption == 1) {
                AddProduct();

            } else if (purchaseMenuOption == 2) {
                ModifyQuantity();

            } else if (purchaseMenuOption == 3) {
                RemoveProduct();

            } else if (purchaseMenuOption == 4) {
                checkoutOption = true;
                CheckoutAndGenerateReceipt();
                break;

            } else if (purchaseMenuOption == 5) {
                cancelPurchaseOption = true;
                System.out.println("Purchase cancelled successfully. ");
                break;

            } else {
                System.out.println("Error: Invalid menu selection. ");
            }
        } while (checkoutOption == false && cancelPurchaseOption == false);
    }

    static void AddProduct() {
        if (productCount == 0) {
            System.out.println("No product is available for purchase.");
            return;
        }

        System.out.println("Enter Product ID to add to cart:");
        String selectedProductID = input.nextLine();
        selectedProductID = selectedProductID.trim();

        int productIndex = FindProductID(selectedProductID);
        if (productIndex == -1) {
            System.out.println("Error: Product ID does not exist.");
            return;
        }

        System.out.println("Product Name: " + productName[productIndex]);
        System.out.println("Available Stock: " + productStock[productIndex]);
        System.out.println("Enter paid purchase quantity:");
        int quantityToAdd = Integer.parseInt(input.nextLine());

        if (quantityToAdd <= 0) {
            System.out.println("Error: Purchase quantity must be greater than 0.");
            return;
        }

        int cartPosition = FindCartPosition(selectedProductID);
        int updatedPaidQuantity;
        if (cartPosition == -1) {
            updatedPaidQuantity = quantityToAdd;
        } else {
            updatedPaidQuantity = cartPaidQuantity[cartPosition] + quantityToAdd;
        }

        int updatedFreeQuantity = CalculateFreeQuantity(productIndex, updatedPaidQuantity);
        int requiredStock = updatedPaidQuantity + updatedFreeQuantity;

        if (requiredStock > productStock[productIndex]) {
            System.out.println("Error: Insufficient stock for the paid and free quantities.");
            return;
        }

        if (cartPosition == -1) {
            if (cartCount >= MAX_PRODUCTS) {
                System.out.println("Error: Shopping cart is full.");
                return;
            }

            cartProductID[cartCount] = selectedProductID;
            cartPaidQuantity[cartCount] = updatedPaidQuantity;
            cartCount++;
        } else {
            cartPaidQuantity[cartPosition] = updatedPaidQuantity;
        }

        System.out.println("Product added to cart successfully.");
        System.out.println("Total Paid Quantity: " + updatedPaidQuantity);
        System.out.println("Promotional Free Quantity: " + updatedFreeQuantity);
    }

    static void ModifyQuantity() {
        System.out.println("Enter Product ID to modify:");
        String selectedProductID = input.nextLine();
        selectedProductID = selectedProductID.trim();

        int cartPosition = FindCartPosition(selectedProductID);
        if (cartPosition == -1) {
            System.out.println("Error: Product is not in the shopping cart.");
            return;
        }

        int productIndex = FindProductID(selectedProductID);
        if (productIndex == -1) {
            System.out.println("Error: Product no longer exists in inventory.");
            return;
        }

        System.out.println("Current Paid Quantity: " + cartPaidQuantity[cartPosition]);
        System.out.println("Enter the new paid purchase quantity:");
        int newPaidQuantity = Integer.parseInt(input.nextLine());

        if (newPaidQuantity <= 0) {
            System.out.println("Error: Purchase quantity must be greater than 0.");
            return;
        }

        int newFreeQuantity = CalculateFreeQuantity(productIndex, newPaidQuantity);
        int requiredStock = newPaidQuantity + newFreeQuantity;

        if (requiredStock > productStock[productIndex]) {
            System.out.println("Error: Insufficient stock for the paid and free quantities.");
            return;
        }

        cartPaidQuantity[cartPosition] = newPaidQuantity;

        System.out.println("Purchase quantity updated successfully.");
        System.out.println("Updated Paid Quantity: " + cartPaidQuantity[cartPosition]);
        System.out.println("Updated Free Quantity: " + newFreeQuantity);
    }

    static void RemoveProduct() {
        System.out.println("Enter Product ID to remove from cart:");
        String selectedProductID = input.nextLine();
        selectedProductID = selectedProductID.trim();

        int cartPosition = FindCartPosition(selectedProductID);
        if (cartPosition == -1) {
            System.out.println("Error: Product is not in the shopping cart.");
            return;
        }

        System.out.println("Current Paid Quantity: " + cartPaidQuantity[cartPosition]);
        System.out.println("Confirm removal? Enter 1 for Yes or 0 for No:");
        int removeConfirmation = Integer.parseInt(input.nextLine());

        if (removeConfirmation == 1) {
            for (int i = cartPosition; i <= cartCount - 2; i++) {
                cartProductID[i] = cartProductID[i + 1];
                cartPaidQuantity[i] = cartPaidQuantity[i + 1];
            }

            cartCount--;
            System.out.println("Product removed successfully.");

        } else if (removeConfirmation == 0) {
            System.out.println("Product removal cancelled.");
        } else {
            System.out.println("Error: Invalid confirmation option.");
        }
    }

    static boolean CheckoutAndGenerateReceipt() {
        if (cartCount == 0) {
            System.out.println("Error: Shopping cart is empty.");
            return false;
        }

        if (salesCount >= MAX_SALES) {
            System.out.println("Error: Sales record storage is full.");
            return false;
        }

        for (int i = 0; i <= cartCount - 1; i++) {
            int productIndex = FindProductID(cartProductID[i]);

            if (productIndex == -1) {
                System.out.println("Error: A cart product cannot be found in inventory.");
                return false;
            }

            int freeQuantity = CalculateFreeQuantity(productIndex, cartPaidQuantity[i]);
            int requiredStock = cartPaidQuantity[i] + freeQuantity;

            if (requiredStock > productStock[productIndex]) {
                System.out.println("Error: Insufficient stock for Product ID " + cartProductID[i]);
                return false;
            }
        }

        String currentMemberID = "";
        boolean isMember = false;

        System.out.println("Is the customer a registered member? (1 / 0):");
        int membershipOption = Integer.parseInt(input.nextLine());

        if (membershipOption == 1) {
            System.out.println("Enter Member ID:");
            String enteredMemberID = input.nextLine();
            enteredMemberID = enteredMemberID.trim();

            int memberIndex = CheckExistMemberByID(enteredMemberID);
            if (memberIndex != -1) {
                isMember = true;
                currentMemberID = memberID[memberIndex];
            } else {
                System.out.println("Member ID not found. No member discount will be applied.");
            }

        } else if (membershipOption != 0) {
            System.out.println("Error: Invalid membership option.");
            return false;
        }

        double subtotal = 0.00;
        for (int i = 0; i <= cartCount - 1; i++) {
            int productIndex = FindProductID(cartProductID[i]);
            double lineTotal = cartPaidQuantity[i] * productPrice[productIndex];
            subtotal = subtotal + lineTotal;
        }

        double discountAmount;
        if (isMember == true) {
            discountAmount = Math.round(subtotal * MEMBER_DISCOUNT_RATE * 100.0) / 100.0;
        } else {
            discountAmount = 0.00;
        }

        double taxableAmount = Math.round((subtotal - discountAmount) * 100.0) / 100.0;
        double taxAmount = Math.round(taxableAmount * TAX_RATE * 100.0) / 100.0;
        double finalTotal = Math.round((taxableAmount + taxAmount) * 100.0) / 100.0;

        LocalDateTime currentDateTime = LocalDateTime.now();
        String currentSalesID = "A" + currentDateTime.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + String.format("%03d", salesCount + 1);
        String currentSalesDateTime = currentDateTime.toString();
        String receiptFileName = "Receipt_" + currentSalesID + ".txt";

        if (WriteReceiptFile(receiptFileName, currentSalesID, currentMemberID,
                currentSalesDateTime, subtotal, discountAmount,
                taxAmount, finalTotal) == false) {
            System.out.println("Error: Receipt file could not be created. Sale was not completed.");
            return false;
        }

        salesID[salesCount] = currentSalesID;
        salesMemberID[salesCount] = currentMemberID;
        salesDateTime[salesCount] = currentSalesDateTime;
        salesSubtotal[salesCount] = subtotal;
        salesDiscount[salesCount] = discountAmount;
        salesTax[salesCount] = taxAmount;
        salesTotal[salesCount] = finalTotal;
        salesItemCount[salesCount] = cartCount;

        // Store one sales-detail record for each cart product. All detail arrays
        // use the same detail position. The Sales ID links each line to its header.
        for (int i = 0; i <= cartCount - 1; i++) {
            int productIndex = FindProductID(cartProductID[i]);
            int freeQuantity = CalculateFreeQuantity(productIndex, cartPaidQuantity[i]);
            double lineTotal = cartPaidQuantity[i] * productPrice[productIndex];

            saleDetailSalesID[saleDetailCount] = currentSalesID;
            saleDetailProductID[saleDetailCount] = productID[productIndex];
            saleDetailProductName[saleDetailCount] = productName[productIndex];
            saleDetailUnitPrice[saleDetailCount] = productPrice[productIndex];
            saleDetailPaidQuantity[saleDetailCount] = cartPaidQuantity[i];
            saleDetailFreeQuantity[saleDetailCount] = freeQuantity;
            saleDetailLineTotal[saleDetailCount] = lineTotal;

            // Deduct both paid and free units from inventory.
            productStock[productIndex] = productStock[productIndex]
                    - cartPaidQuantity[i] - freeQuantity;

            saleDetailCount++;
        }

        salesCount++;

        System.out.println("Checkout completed successfully.");
        System.out.println("Sales ID: " + currentSalesID);
        System.out.println("Subtotal: RM " + String.format("%.2f", subtotal));
        System.out.println("Member Discount: RM " + String.format("%.2f", discountAmount));
        System.out.println("Tax (10%): RM " + String.format("%.2f", taxAmount));
        System.out.println("Final Total: RM " + String.format("%.2f", finalTotal));
        System.out.println("Receipt saved as: " + receiptFileName);

        return true;
    }

    static boolean WriteReceiptFile(String fileName, String transactionID,
            String transactionMemberID, String transactionDateTime,
            double subtotal, double discountAmount, double taxAmount, double finalTotal) {
        try (PrintWriter receiptFile = new PrintWriter(new FileWriter(fileName))) {
            receiptFile.println("================ SHOPLITE RECEIPT ================");
            receiptFile.println("Sales ID: " + transactionID);
            receiptFile.println("Date/Time: " + transactionDateTime);

            if (transactionMemberID.equals("")) {
                receiptFile.println("Member ID: Walk-in Customer");
            } else {
                receiptFile.println("Member ID: " + transactionMemberID);
            }

            receiptFile.println("---------------------------------------------------");
            receiptFile.println("Product | Unit Price | Paid Qty | Free Qty | Amount");
            receiptFile.println("---------------------------------------------------");

            for (int i = 0; i <= cartCount - 1; i++) {
                int productIndex = FindProductID(cartProductID[i]);
                int freeQuantity = CalculateFreeQuantity(productIndex, cartPaidQuantity[i]);
                double lineTotal = cartPaidQuantity[i] * productPrice[productIndex];

                receiptFile.println(productName[productIndex] + " | RM "
                        + String.format("%.2f", productPrice[productIndex]) + " | "
                        + cartPaidQuantity[i] + " | " + freeQuantity
                        + " | RM " + String.format("%.2f", lineTotal));
            }

            receiptFile.println("---------------------------------------------------");
            receiptFile.println("Subtotal: RM " + String.format("%.2f", subtotal));
            receiptFile.println("Member Discount: RM " + String.format("%.2f", discountAmount));
            receiptFile.println("Tax (10%): RM " + String.format("%.2f", taxAmount));
            receiptFile.println("TOTAL: RM " + String.format("%.2f", finalTotal));
            receiptFile.println("===================================================");
            receiptFile.println("Thank you for shopping with ShopLite!");

            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // MAIN FEATURE 9: DISPLAYING SALES HISTORY
    static void DisplaySalesHistory() {
        if (salesCount == 0) {
            System.out.println("No completed sales are recorded during this session.");
            return;
        }

        for (int i = 0; i <= salesCount - 1; i++) {
            System.out.println("===================================================");
            System.out.println("Sales ID: " + salesID[i]);
            System.out.println("Date/Time: " + salesDateTime[i]);

            if (salesMemberID[i].equals("")) {
                System.out.println("Member ID: Walk-in Customer");
            } else {
                System.out.println("Member ID: " + salesMemberID[i]);
            }

            System.out.println("Subtotal: RM " + String.format("%.2f", salesSubtotal[i]));
            System.out.println("Discount: RM " + String.format("%.2f", salesDiscount[i]));
            System.out.println("Tax: RM " + String.format("%.2f", salesTax[i]));
            System.out.println("Total: RM " + String.format("%.2f", salesTotal[i]));
            System.out.println("Purchased Products:");

            for (int j = 0; j <= saleDetailCount - 1; j++) {
                if (saleDetailSalesID[j].equals(salesID[i])) {
                    System.out.println("Product ID: " + saleDetailProductID[j]);
                    System.out.println("Product Name: " + saleDetailProductName[j]);
                    System.out.println("Unit Price: RM " + String.format("%.2f", saleDetailUnitPrice[j]));
                    System.out.println("Paid Quantity: " + saleDetailPaidQuantity[j]);
                    System.out.println("Free Quantity: " + saleDetailFreeQuantity[j]);
                    System.out.println("Line Total: RM " + String.format("%.2f", saleDetailLineTotal[j]));
                }
            }
        }
    }
}
