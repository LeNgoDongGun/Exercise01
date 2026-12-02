package com.shop;

import com.shop.composite.CartItem;
import com.shop.composite.Combo;
import com.shop.composite.Product;
import com.shop.decorator.ExpressShippingDecorator;
import com.shop.decorator.GiftWrapDecorator;
import com.shop.iterator.CartIterator;
import com.shop.iterator.ShoppingCart;
import com.shop.strategy.Checkout;
import com.shop.strategy.FixedAmountDiscount;
import com.shop.strategy.PercentageDiscount;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Main {
    private static final DecimalFormat MONEY =
            new DecimalFormat("#,###", DecimalFormatSymbols.getInstance(Locale.GERMANY));

    private static String money(long value) {
        return MONEY.format(value) + "đ";
    }

    public static void main(String[] args) {
        // 1. Hai sản phẩm lẻ
        Product book = new Product("Sách Design Patterns", 300_000);
        Product notebook = new Product("Bút ký", 50_000);

        // 2. Combo Sinh Viên
        Combo studentCombo = new Combo("Combo Sinh Viên");
        studentCombo.add(new Product("Tai nghe", 400_000));
        studentCombo.add(new Product("Chuột", 200_000));

        // 3. Thêm vào giỏ, duyệt bằng Iterator
        ShoppingCart cart = new ShoppingCart();
        cart.add(book);
        cart.add(notebook);
        cart.add(studentCombo);

        System.out.println("=== HÓA ĐƠN CHI TIẾT ===");
        CartIterator it = cart.createIterator();
        while (it.hasNext()) {
            CartItem item = it.next();
            System.out.println("- " + item.getName() + ": " + money(item.getPrice()));
            if (item instanceof Combo) {
                for (CartItem child : ((Combo) item).getChildren()) {
                    System.out.println("    + " + child.getName() + ": " + money(child.getPrice()));
                }
            }
        }
        System.out.println("Tổng tiền gốc: " + money(cart.getPrice()));

        // 4. Decorator: Gói quà + Giao hỏa tốc
        CartItem order = new ExpressShippingDecorator(new GiftWrapDecorator(cart));
        System.out.println("\n" + order.getName());
        System.out.println("Tổng sau dịch vụ: " + money(order.getPrice()));

        // 5. Strategy: giảm 10%, rồi đổi sang giảm trực tiếp 150.000đ
        Checkout checkout = new Checkout();
        checkout.setDiscountStrategy(new PercentageDiscount(10));
        System.out.println("\nGiảm 10% -> Thanh toán: " + money(checkout.pay(order)));

        checkout.setDiscountStrategy(new FixedAmountDiscount(150_000, 500_000));
        System.out.println("Giảm 150.000đ -> Thanh toán: " + money(checkout.pay(order)));
    }
}
