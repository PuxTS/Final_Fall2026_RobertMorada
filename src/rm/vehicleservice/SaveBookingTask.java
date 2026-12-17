package rm.vehicleservice;

import java.sql.SQLException;

import javafx.application.Platform;
import rm.vehicleservice.dao.BookingDao;
import rm.vehicleservice.model.Booking;

// Runs the INSERT on a background thread so the window does not freeze
public class SaveBookingTask implements Runnable {

	private final BookingView view;
	private final Booking booking;

	public SaveBookingTask(BookingView view, Booking booking) {
		this.view = view;
		this.booking = booking;
	}

	@Override
	public void run() {
		try {
			BookingDao bookingDao = new BookingDao();
			int count = bookingDao.saveBooking(booking);

			Platform.runLater(() -> {
				if (count == 1) {
					view.setStatus("Booking saved for " + booking.getCustomerName() + ".", false);
					view.clearFields();
				} else {
					view.setStatus("No booking was inserted.", true);
				}
			});

		} catch (SQLException ex) {
			Platform.runLater(() -> view.setStatus("Database error: " + ex.getMessage(), true));
		} catch (Exception ex) {
			Platform.runLater(() -> view.setStatus("Unexpected error: " + ex.getMessage(), true));
		}
	}
}