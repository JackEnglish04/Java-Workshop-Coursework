package lab11.suppliers;

import lab11.extrole.ExternalRole;

public interface Supplier extends ExternalRole {
    void sendOrder(String item, int quantity); 
}
