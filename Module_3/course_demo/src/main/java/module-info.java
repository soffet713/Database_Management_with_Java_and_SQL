module com.example.course_demo {
	requires javafx.controls;
	requires javafx.fxml;


	opens com.example.course_demo to javafx.fxml;
	exports com.example.course_demo;
}