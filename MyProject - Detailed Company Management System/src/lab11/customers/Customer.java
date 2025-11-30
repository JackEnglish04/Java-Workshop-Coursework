package lab11.customers;

import lab11.extrole.ExternalRole;

public interface Customer extends ExternalRole {
    void sendReceipt(String item, int price);
}
