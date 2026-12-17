package rm.vehicleservice;

import java.time.LocalDate;
import java.util.List;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import rm.vehicleservice.model.Booking;

// The screen: BorderPane is the main layout, GridPane holds the form
public class BookingView extends BorderPane {

	final TextField customerIdField = new TextField();
	final TextField customerNameField = new TextField();
	final TextField phoneField = new TextField();
	final TextField registrationField = new TextField();
	final TextField vehicleModelField = new TextField();
	final ComboBox<String> serviceTypeBox = new ComboBox<>();
	final DatePicker appointmentDatePicker = new DatePicker();
	final ComboBox<String> appointmentTimeBox = new ComboBox<>();
	final Button bookButton = new Button("Book Service");
	final Button viewButton = new Button("View Bookings");

	private final TableView<Booking> bookingTable = new TableView<>();
	private final Label statusLabel = new Label("Enter booking details.");

	public BookingView() {
		setPadding(new Insets(15));

		Label heading = new Label("Vehicle Service Booking System");
		heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
		heading.setPadding(new Insets(0, 0, 15, 0));

		// ---------- GridPane form ----------
		GridPane form = new GridPane();
		form.setHgap(10);
		form.setVgap(10);
		form.setPadding(new Insets(0, 15, 0, 0));

		customerIdField.setPromptText("e.g. 1001");
		phoneField.setPromptText("e.g. 4165551234");
		registrationField.setPromptText("e.g. ABCD123");
		serviceTypeBox.getItems().addAll("Oil Change", "Tire Service", "Brake Inspection", "General Maintenance");
		serviceTypeBox.setPromptText("Select service");
		appointmentTimeBox.getItems().addAll("09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00");
		appointmentTimeBox.setPromptText("Select time");
		appointmentDatePicker.setEditable(false);

		addRow(form, 0, "Customer ID:", customerIdField);
		addRow(form, 1, "Customer Name:", customerNameField);
		addRow(form, 2, "Phone Number:", phoneField);
		addRow(form, 3, "Vehicle Registration:", registrationField);
		addRow(form, 4, "Vehicle Make/Model:", vehicleModelField);
		addRow(form, 5, "Service Type:", serviceTypeBox);
		addRow(form, 6, "Appointment Date:", appointmentDatePicker);
		addRow(form, 7, "Appointment Time:", appointmentTimeBox);

		HBox buttons = new HBox(10, bookButton, viewButton);
		form.add(buttons, 1, 8);

		// ---------- TableView ----------
		createTableColumns();

		// ---------- BorderPane regions ----------
		setTop(heading);
		setLeft(form);
		setCenter(bookingTable);
		setBottom(statusLabel);
	}

	private void addRow(GridPane grid, int row, String text, Control control) {
		Label label = new Label(text);
		grid.add(label, 0, row);
		grid.add(control, 1, row);
	}

	// Each column reads one getter from Booking
	private void createTableColumns() {
		TableColumn<Booking, Integer> idColumn = new TableColumn<>("ID");
		idColumn.setCellValueFactory(new PropertyValueFactory<>("bookingId"));

		TableColumn<Booking, String> customerIdColumn = new TableColumn<>("Customer ID");
		customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));

		TableColumn<Booking, String> nameColumn = new TableColumn<>("Name");
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));

		TableColumn<Booking, String> phoneColumn = new TableColumn<>("Phone");
		phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

		TableColumn<Booking, String> registrationColumn = new TableColumn<>("Registration");
		registrationColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleRegistration"));

		TableColumn<Booking, String> modelColumn = new TableColumn<>("Vehicle");
		modelColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleModel"));

		TableColumn<Booking, String> serviceColumn = new TableColumn<>("Service");
		serviceColumn.setCellValueFactory(new PropertyValueFactory<>("serviceType"));

		TableColumn<Booking, LocalDate> dateColumn = new TableColumn<>("Date");
		dateColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentDate"));

		TableColumn<Booking, String> timeColumn = new TableColumn<>("Time");
		timeColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));

		bookingTable.getColumns().add(idColumn);
		bookingTable.getColumns().add(customerIdColumn);
		bookingTable.getColumns().add(nameColumn);
		bookingTable.getColumns().add(phoneColumn);
		bookingTable.getColumns().add(registrationColumn);
		bookingTable.getColumns().add(modelColumn);
		bookingTable.getColumns().add(serviceColumn);
		bookingTable.getColumns().add(dateColumn);
		bookingTable.getColumns().add(timeColumn);
	}

	// Green for success, red for errors
	public void setStatus(String message, boolean error) {
		statusLabel.setText(message);
		statusLabel.setStyle(error ? "-fx-text-fill: red;" : "-fx-text-fill: green;");
	}

	public void showBookings(List<Booking> bookings) {
		bookingTable.getItems().setAll(bookings);
	}

	public void clearFields() {
		customerIdField.clear();
		customerNameField.clear();
		phoneField.clear();
		registrationField.clear();
		vehicleModelField.clear();
		serviceTypeBox.setValue(null);
		appointmentDatePicker.setValue(null);
		appointmentTimeBox.setValue(null);
	}
}