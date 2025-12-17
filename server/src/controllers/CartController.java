import java.util.LinkedList;

public class CartController{

    public CartController(){

    }

    //Contains an array of coupon codes applied to the cart.
    public LinkedList<String> applied_coupons = new LinkedList<>();

    //Contains an array of removed cart items so we can restore them if needed.
    public LinkedList<int> removed_cart_contents = new LinkedList<>();

    //Store calculated totals.
    public int total;

    //Add additional fee to the cart.
    public void add_fee();

    //Add a product to the cart.
    public void add_to_cart();

    //Applies a coupon code passed to the method.
    public void apply_coupon();

    //Uses the shipping class to calculate shipping then gets the totals when its finished.
    public void calculate_shipping();

    //Calculate totals for the items in the cart.
    public int calculate_totals();

    //Check cart coupons for errors.
    public void check_cart_coupons();

    //Looks through the cart to check each item is in stock. If not, add an error.
    public void check_cart_item_stock();

    //Looks through cart items and checks the posts are not trashed or deleted.
    public void check_cart_item_validity();

    //Check all cart items for errors.
    public void check_cart_items();

    //Check for user coupons (now that we have billing email). If a coupon is invalid, add an error.
    public void check_customer_coupons();

    //Coupons enabled function. Filterable.
    public void coupons_enabled();

    //Check if product is in the cart and return cart item key.
    public String find_product_in_cart();

    //Returns the contents of the cart in an array.
    public int[] get_cart();

    //Gets cart contents.
    public int[] get_cart_contents();

    //Gets cart tax amount.
    public float get_cart_contents_tax();

    //Gets cart total. This is the total of items in the cart, but after discounts. Subtotal is before discounts.
    public float get_cart_contents_total();

    //Get the total of all cart discounts.
    public float get_cart_discount_total();

    //Gets the shipping total (after calculation).
    public String get_cart_shipping_total();

    //Gets the sub total (after calculation).
    public float get_cart_subtotal();

    //Gets the cart tax (after calculation).
    public float get_cart_tax();

    //Gets the cart contents total (after calculation).
    public float get_cart_total()

    //Get the discount amount for a used coupon.
    public float get_coupon_discount_amount();

    //Return items removed from the cart.
    public void get_removed_cart_contents();


    public static void main(String[] args){

    }

}