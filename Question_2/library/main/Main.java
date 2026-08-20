package library.main;

import library.model.Book;
import library.model.DigitalResource;
import library.model.LibraryResource;
import library.service.LibraryService;
import library.util.InputValidator;
import library.model.Printable;

public class Main {

    public static void main(String[] args) {

        LibraryResource[] resources = new LibraryResource[5];

        resources[0] = new Book(101, "Java Programming", "James Gosling");
        resources[1] = new Book(102, "Data Structures", "Mark Allen");
        resources[2] = new DigitalResource(103, "AI Basics", "Andrew Ng");
        resources[3] = new DigitalResource(104, "Machine Learning", "Tom Mitchell");
        resources[4] = new Book(105, "Operating Systems", "Galvin");

        int[] overdueDays = {5, 2, 10, 4, 0};

        for (int i = 0; i < resources.length; i++) {

            if (InputValidator.validateResourceId(
                    resources[i].getResourceId())
                    && InputValidator.validateFineDays(overdueDays[i])) {

                ((Printable) resources[i]).printDetails();

                System.out.println(
                        "Overdue Days: " + overdueDays[i]);

                System.out.println(
                        "Fine: Rs. " +
                        resources[i].calculateFine(overdueDays[i]));

                System.out.println("---------------------------");
            }
        }

        double totalFine =
                LibraryService.calculateTotalFine(
                        resources, overdueDays);

        System.out.println("Total Fine: Rs. " + totalFine);

        LibraryResource.displayTotalResources();
    }
}