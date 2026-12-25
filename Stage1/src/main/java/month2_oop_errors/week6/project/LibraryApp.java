package month2_oop_errors.week6.project;

import month2_oop_errors.week6.project.controller.LibraryController;
import month2_oop_errors.week6.project.model.LibraryService;
import month2_oop_errors.week6.project.model.fee.GraceFeePolicy;
import month2_oop_errors.week6.project.view.ConsoleView;

import java.util.Scanner;

public final class LibraryApp {
    private LibraryApp() {
    }

    public static void main(String[] args) {
        var view = new ConsoleView(new Scanner(System.in), System.out);
        var library = new LibraryService(new GraceFeePolicy(), view::show);
        new LibraryController(library, view).run();
    }
}
