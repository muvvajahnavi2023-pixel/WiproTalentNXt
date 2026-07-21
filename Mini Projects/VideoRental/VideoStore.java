public class VideoStore {

    // Member variables
    private Video[] store;
    private int count;

    // Initialize an empty inventory
    public VideoStore() {
        store = new Video[10];
        count = 0;
    }

    // Grow the backing array when it runs out of space
    private void ensureCapacity() {
        if (count == store.length) {
            Video[] newStore = new Video[store.length * 2];
            for (int i = 0; i < store.length; i++) {
                newStore[i] = store[i];
            }
            store = newStore;
        }
    }

    // Find the index of a video by name, -1 if not found
    private int findIndex(String name) {
        for (int i = 0; i < count; i++) {
            if (store[i].getName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    public void addVideo(String name) {
        if (findIndex(name) != -1) {
            System.out.println("Video \"" + name + "\" already exists in the inventory.");
            return;
        }
        ensureCapacity();
        store[count] = new Video(name);
        count++;
        System.out.println("Video \"" + name + "\" added successfully.");
    }

    public void doCheckout(String name) {
        int idx = findIndex(name);
        if (idx == -1) {
            System.out.println("Video \"" + name + "\" not found in the inventory.");
            return;
        }
        if (store[idx].getCheckout()) {
            System.out.println("Video \"" + name + "\" is already checked out.");
            return;
        }
        store[idx].doCheckout();
        System.out.println("Video \"" + name + "\" checked out successfully.");
    }

    public void doReturn(String name) {
        int idx = findIndex(name);
        if (idx == -1) {
            System.out.println("Video \"" + name + "\" not found in the inventory.");
            return;
        }
        if (!store[idx].getCheckout()) {
            System.out.println("Video \"" + name + "\" was not checked out.");
            return;
        }
        store[idx].doReturn();
        System.out.println("Video \"" + name + "\" returned successfully.");
    }

    public void receiveRating(String name, int rating) {
        int idx = findIndex(name);
        if (idx == -1) {
            System.out.println("Video \"" + name + "\" not found in the inventory.");
            return;
        }
        store[idx].receiveRating(rating);
        System.out.println("Rating for video \"" + name + "\" updated successfully.");
    }

    public void listInventory() {
        if (count == 0) {
            System.out.println("Inventory is empty.");
            return;
        }
        System.out.println("-----------------------------------------------------------");
        System.out.printf("%-20s|%-22s|%-10s%n", "Video Name", "Checkout Status", "Rating");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-20s|%-22s|%-10d%n",
                    store[i].getName(),
                    store[i].getCheckout(),
                    store[i].getRating());
        }
        System.out.println("-----------------------------------------------------------");
    }
}
