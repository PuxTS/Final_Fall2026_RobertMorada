package rm.vehicleservice;

import java.time.LocalDate;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import rm.vehicleservice.model.Booking;

public class Main extends Application {

	private BookingView view;

	@Override
	public void start(Stage stage) {
		view = new BookingView();

		// Event handling
		view.bookButton.setOnAction(e -> bookService());
		view.viewButton.setOnAction(e -> viewBookings());

		stage.setTitle("Vehicle Service Booking System");
		stage.setScene(new Scene(view, 1150, 480));
		stage.show();
	}

	// Book Service button: collect, validate, then INSERT on a background thread
	private void bookService() {
		String customerId = view.customerIdField.getText().trim();
		String customerName = view.customerNameField.getText().trim();
		String phone = view.phoneField.getText().trim();
		String registration = view.registrationField.getText().trim().toUpperCase();
		String vehicleModel = view.vehicleModelField.getText().trim();
		String serviceType = view.serviceTypeBox.getValue();
		LocalDate appointmentDate = view.appointmentDatePicker.getValue();
		String appointmentTime = view.appointmentTimeBox.getValue();

		if (customerId.isEmpty() || customerName.isEmpty() || phone.isEmpty()
				|| registration.isEmpty() || vehicleModel.isEmpty() || serviceType == null) {
			view.setStatus("Please complete all fields.", true);
			return;
		}

		if (!customerId.matches("\\d+")) {
			view.setStatus("Customer ID must contain digits only.", true);
			return;
		}

		if (!phone.matches("\\d{10}")) {
			view.setStatus("Phone number must be 10 digits, e.g. 4165551234.", true);
			return;
		}

		if (!registration.matches("[A-Z0-9]{2,8}")) {
			view.setStatus("Registration must be 2-8 letters or digits, e.g. ABCD123.", true);
			return;
		}

		if (appointmentDate == null) {
			view.setStatus("Please pick an appointment date.", true);
			return;
		}

		if (appointmentDate.isBefore(LocalDate.now())) {
			view.setStatus("Appointment date cannot be in the past.", true);
			return;
		}

		if (appointmentTime == null) {
			view.setStatus("Please select an appointment time.", true);
			return;
		}

		Booking booking = createBookingObject(customerId, customerName, phone, registration,
				vehicleModel, serviceType, appointmentDate, appointmentTime);

		view.setStatus("Saving booking...", false);
		Thread thread = new Thread(new SaveBookingTask(view, booking));
		thread.start(); 
	}

	// View Bookings button: SELECT on a background thread
	private void viewBookings() {
		view.setStatus("Loading bookings...", false);
		Thread thread = new Thread(new LoadBookingsTask(view));
		thread.start();
	}

	public Booking createBookingObject(String customerId, String customerName, String phone,
			String registration, String vehicleModel, String serviceType,
			LocalDate appointmentDate, String appointmentTime) {
		Booking booking = new Booking();
		booking.setCustomerId(customerId);
		booking.setCustomerName(customerName);
		booking.setPhoneNumber(phone);
		booking.setVehicleRegistration(registration);
		booking.setVehicleModel(vehicleModel);
		booking.setServiceType(serviceType);
		booking.setAppointmentDate(appointmentDate);
		booking.setAppointmentTime(appointmentTime);
		return booking;
	}

	public static void main(String[] args) {
		launch(args);
	}
}