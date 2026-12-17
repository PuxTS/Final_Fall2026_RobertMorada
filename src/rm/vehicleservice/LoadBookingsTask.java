package rm.vehicleservice;

import java.sql.SQLException;
import java.util.List;

import javafx.application.Platform;
import rm.vehicleservice.dao.BookingDao;
import rm.vehicleservice.model.Booking;

// Runs the SELECT on a background thread so the window does not freeze
public class LoadBookingsTask implements Runnable {

	private final BookingView view;

	public LoadBookingsTask(BookingView view) {
		this.view = view;
	}

	@Override
	public void run() {
		try {
			BookingDao bookingDao = new BookingDao();
			List<Booking> bookings = bookingDao.getAllBookings();

			Platform.runLater(() -> {
				view.showBookings(bookings);
				view.setStatus("Loaded " + bookings.size() + " booking(s).", false);
			});

		} catch (SQLException ex) {
			Platform.runLater(() -> view.setStatus("Database error: " + ex.getMessage(), true));
		} catch (Exception ex) {
			Platform.runLater(() -> view.setStatus("Unexpected error: " + ex.getMessage(), true));
		}
	}
}