package com.restoran;

// nyimpen 1 item pesanan: menu + jumlah qty
public class ItemPesanan {

    private Menu menu;
    private int qty;

    public ItemPesanan(Menu menu, int qty) {
        this.menu = menu;
        this.qty = qty;
    }

    public Menu getMenu() {
        return menu;
    }

    public int getQty() {
        return qty;
    }

    public int getSubtotal() {
        return menu.getHarga() * qty;
    }
}
