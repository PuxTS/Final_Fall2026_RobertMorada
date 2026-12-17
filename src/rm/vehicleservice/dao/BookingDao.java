package rm.vehicleservice.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import rm.vehicleservice.model.Booking;

public class BookingDao {

	// INSERT one booking. Returns the number of rows inserted.
	public int saveBooking(Booking booking) throws SQLException {
		String query = "INSERT INTO service_booking (customer_id, customer_name, phone_number, "
				+ "vehicle_registration, vehicle_model, service_type, appointment_date, appointment_time) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection connection = DatabaseConnection.getDBConnection();
				PreparedStatement statement = connection.prepareStatement(query)) {

			statement.setString(1, booking.getCustomerId());
			statement.setString(2, booking.getCustomerName());
			statement.setString(3, booking.getPhoneNumber());
			statement.setString(4, booking.getVehicleRegistration());
			statement.setString(5, booking.getVehicleModel());
			statement.setString(6, booking.getServiceType());
			statement.setDate(7, Date.valueOf(booking.getAppointmentDate()));
			statement.setString(8, booking.getAppointmentTime());

			return statement.executeUpdate();
		}
	}

	// SELECT all bookings
	public List<Booking> getAllBookings() throws SQLException {
		String query = "SELECT booking_id, customer_id, customer_name, phone_number, vehicle_registration, "
				+ "vehicle_model, service_type, appointment_date, appointment_time "
				+ "FROM service_booking ORDER BY booking_id";
		List<Booking> bookings = new ArrayList<>();

		try (Connection connection = DatabaseConnection.getDBConnection();
				PreparedStatement statement = connection.prepareStatement(query);
				ResultSet resultSet = statement.executeQuery()) {

			while (resultSet.next()) {
				Booking booking = new Booking();
				booking.setBookingId(resultSet.getInt("booking_id"));
				booking.setCustomerId(resultSet.getString("customer_id"));
				booking.setCustomerName(resultSet.getString("customer_name"));
				booking.setPhoneNumber(resultSet.getString("phone_number"));
				booking.setVehicleRegistration(resultSet.getString("vehicle_registration"));
				booking.setVehicleModel(resultSet.getString("vehicle_model"));
				booking.setServiceType(resultSet.getString("service_type"));
				// java.sql.Date -> LocalDate (the type the DatePicker uses)
				booking.setAppointmentDate(resultSet.getDate("appointment_date").toLocalDate());
				booking.setAppointmentTime(resultSet.getString("appointment_time"));
				bookings.add(booking);
			}
		}
		return bookings;
	}
}