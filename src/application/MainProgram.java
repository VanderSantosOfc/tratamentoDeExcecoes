package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Reservation;
import model.exception.DomainException;

public class MainProgram {

	public static void main(String[] args) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("The room Number: ");
			int room_num = sc.nextInt();
			System.out.println("Check-in: ");
			LocalDate check_in = LocalDate.parse(sc.next(), dtf);
			System.out.println("Check-out: ");
			LocalDate check_out = LocalDate.parse(sc.next(), dtf);
			Reservation reservation = new Reservation(room_num, check_in, check_out);
			System.out.println(reservation);
			
			System.out.println();
			System.out.println("UPDATE OF RESERVATION DATES");
			System.out.println("Check-in: ");
			check_in = LocalDate.parse(sc.next(), dtf);
			System.out.println("Check-out: ");
			check_out = LocalDate.parse(sc.next(), dtf);
			reservation.updateDate(check_in, check_out);
			System.out.println(reservation);
		}
		catch(DateTimeParseException d) {
			System.out.println("ERROR: invalid date format. Use slashes (/) for the date. \nType only number. Not letters!");
		}
		catch(DomainException d) {
			System.out.println(d.getMessage());
		}
		catch(InputMismatchException e) {
			System.out.println("Invalid room number. Try entring just the number.");
		}
		sc.close();

	}

}
