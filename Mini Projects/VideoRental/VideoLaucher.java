import java.util.Scanner;

public class VideoLaucher {

    public static void main(String[] args) {

        VideoStore videoStore = new VideoStore();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        // Pre-load a couple of videos so the store isn't empty on startup
        videoStore.addVideo("Matrix");
        videoStore.addVideo("Inception");

        while (!exit) {
            System.out.println();
            System.out.println("MAIN MENU");
            System.out.println("=========");
            System.out.println("1.Add Videos:");
            System.out.println("2.Check Out Video :");
            System.out.println("3.Return Video :");
            System.out.println("4.Receive Rating :");
            System.out.println("5.List Inventory :");
            System.out.println("6.Exit :");
            System.out.print("Enter your choice (1..6): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter the name of the video to add: ");
                    String addName = scanner.nextLine();
                    videoStore.addVideo(addName);
                    break;

                case 2:
                    System.out.print("Enter the name of the video you want to Check Out: ");
                    String checkoutName = scanner.nextLine();
                    videoStore.doCheckout(checkoutName);
                    break;

                case 3:
                    System.out.print("Enter the name of the video you want to Return: ");
                    String returnName = scanner.nextLine();
                    videoStore.doReturn(returnName);
                    break;

                case 4:
                    System.out.print("Enter the name of the video: ");
                    String rateName = scanner.nextLine();
                    System.out.print("Enter the rating (1-10): ");
                    int rating;
                    try {
                        rating = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid rating.");
                        break;
                    }
                    videoStore.receiveRating(rateName, rating);
                    break;

                case 5:
                    videoStore.listInventory();
                    break;

                case 6:
                    exit = true;
                    System.out.println("Exiting...!! Thanks for using the application.");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                    break;
            }
        }

        scanner.close();
    }
}
