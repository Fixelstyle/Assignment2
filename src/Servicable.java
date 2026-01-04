// interface describes vehicles that can be serviced

public interface Servicable {

// This method describes what happens during service

void performService();

//returns how often the vehicle needs service

int getServiceIntervalKm();
}