package shop.discount;

public interface DiscountStrategy {

    // besar potongan rupiah untuk subtotal tertentu
    long discountFor(long subtotal);

}
