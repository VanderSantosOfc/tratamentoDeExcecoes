package model.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

import model.exception.DomainException;

public class Reservation {
	public static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private Integer roomNumber;
	private LocalDate checkin;
	private LocalDate checkout;
	
	public Reservation() {
	}

	public Reservation(Integer roomNumber, LocalDate checkin, LocalDate checkout) throws DomainException{
		LocalDate dateNow = LocalDate.now();
		if(checkin.isBefore(dateNow)) {
			throw new DomainException("ATTENTION: the check-in date must be future.");
		}
		if(checkout.isBefore(checkin)) {
			throw new DomainException("ATTENTION: the check-out date must be after check-in.");
		}
		if(checkout.isEqual(checkin)) {
			throw new DomainException("ATTENTION: check-in and check-out cannot be on the same dates.");
		}
		this.roomNumber = roomNumber;
		this.checkin = checkin;
		this.checkout = checkout;
	}

	public Integer getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}

	public LocalDate getCheckin() {
		return checkin;
	}

	public LocalDate getCheckout() {
		return checkout;
	}
	
	public long duration() {
		return ChronoUnit.DAYS.between(checkin, checkout);
	}
	
	public void updateDate(LocalDate in, LocalDate out) throws DomainException {
		checkin = in;
		checkout = out;
		LocalDate dateNow = LocalDate.now();
		if(checkin.isBefore(dateNow)) {
			throw new DomainException("ATTENTION: the check-in update date must be future.");
		}
		if(checkout.isBefore(checkin)) {
			throw new DomainException("ATTENTION: the check-out update date must be after check-in.");
		}
		if(checkout.isEqual(checkin)) {
			throw new DomainException("ATTENTION: check-in and check-out cannot be on the same dates.");
		}
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("RESERVATION DATES \n");
		sb.append(" \n");
		sb.append("Room Number: " + roomNumber + ", ");
		sb.append("Check-in: " + checkin.format(dtf) + ", ");
		sb.append("Check-out: " + checkout.format(dtf) + ", ");
		sb.append("Duration: " + duration() + " nights");
		return sb.toString();
	}
	
	
	

}
