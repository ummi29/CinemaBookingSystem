
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class HomePageGUI extends JFrame {

    private ArrayList<Movie> movieList;
    private DataStorage dataStorage;

    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;

    private JComboBox<Movie> movieComboBox;
    private JTextArea movieDetailsArea;
    private JLabel posterLabel;

    private JButton bookButton;
    private JButton uploadButton;

    private String selectedPosterPath;
    
    private HallBooking hallBooking;

    public HomePageGUI(ArrayList<Movie> movieList,
                   HallBooking hallBooking) {

    this.movieList = movieList;
    this.hallBooking = hallBooking;

    // Keep the rest of your existing GUI setup here
   }

    private void createGUI() {

        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
            "WELCOME TO CINEMA BOOKING SYSTEM",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setBorder(new EmptyBorder(20, 10, 15, 10));

        add(heading, BorderLayout.NORTH);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        // Customer information panel
        JPanel customerPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        customerPanel.setBorder(
            BorderFactory.createTitledBorder("Customer Information")
        );

        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        customerPanel.add(new JLabel("Customer Name:"));
        customerPanel.add(nameField);

        customerPanel.add(new JLabel("Email Address:"));
        customerPanel.add(emailField);

        customerPanel.add(new JLabel("Phone Number:"));
        customerPanel.add(phoneField);

        // Movie selection panel
        JPanel moviePanel = new JPanel(new BorderLayout(10, 10));

        moviePanel.setBorder(
            BorderFactory.createTitledBorder("Available Movies")
        );

        movieComboBox = new JComboBox<>(
            movieList.toArray(new Movie[0])
        );

        movieComboBox.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                JList<?> list,
                Object value,
                int index,
                boolean isSelected,
                boolean cellHasFocus
            ) {

                super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof Movie) {
                    Movie movie = (Movie) value;

                    setText(
                        movie.getMovieTitle()
                        + " - " + movie.getShowTime()
                    );
                }

                return this;
            }
        });

        movieComboBox.addActionListener(e -> displayMovieDetails());

        moviePanel.add(movieComboBox, BorderLayout.NORTH);

        // Movie details
        movieDetailsArea = new JTextArea(10, 25);
        movieDetailsArea.setEditable(false);
        movieDetailsArea.setFont(new Font("Arial", Font.PLAIN, 14));
        movieDetailsArea.setLineWrap(true);
        movieDetailsArea.setWrapStyleWord(true);

        JScrollPane detailsScroll = new JScrollPane(movieDetailsArea);

        // Poster panel
        JPanel posterPanel = new JPanel(new BorderLayout(5, 5));

        posterPanel.setBorder(
            BorderFactory.createTitledBorder("Movie Poster")
        );

        posterLabel = new JLabel(
            "No poster available",
            SwingConstants.CENTER
        );

        posterLabel.setPreferredSize(new Dimension(220, 280));

        uploadButton = new JButton("Upload Movie Poster");

        uploadButton.addActionListener(e -> uploadPoster());

        posterPanel.add(posterLabel, BorderLayout.CENTER);
        posterPanel.add(uploadButton, BorderLayout.SOUTH);

        // Movie information layout
        JPanel movieInfoPanel = new JPanel(new GridLayout(1, 2, 10, 10));

        movieInfoPanel.add(detailsScroll);
        movieInfoPanel.add(posterPanel);

        moviePanel.add(movieInfoPanel, BorderLayout.CENTER);

        // Combine customer and movie panels
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(customerPanel, BorderLayout.NORTH);
        centerPanel.add(moviePanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 20, 15)
        );

        bookButton = new JButton("Book Movie");
        JButton exitButton = new JButton("Exit");

        bookButton.addActionListener(e -> openMovieBooking());

        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(bookButton);
        buttonPanel.add(exitButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    // Display selected movie details and poster
    private void displayMovieDetails() {

        Movie selectedMovie =
            (Movie) movieComboBox.getSelectedItem();

        if (selectedMovie == null) {
            movieDetailsArea.setText("No movie available.");
            posterLabel.setIcon(null);
            posterLabel.setText("No poster available");
            return;
        }

        movieDetailsArea.setText(selectedMovie.toString());

        // Get saved poster path
        String imagePath =
            dataStorage.getPosterPath(selectedMovie.getMovieID());

        selectedPosterPath = imagePath;

        displayPoster(imagePath);
    }

    // Display movie poster
    private void displayPoster(String imagePath) {

        posterLabel.setIcon(null);
        posterLabel.setText("No poster available");

        if (imagePath == null || imagePath.isEmpty()) {
            return;
        }

        File imageFile = new File(imagePath);

        if (!imageFile.exists()) {
            return;
        }

        ImageIcon originalIcon = new ImageIcon(imagePath);

        Image image = originalIcon.getImage().getScaledInstance(
            200, 260, Image.SCALE_SMOOTH
        );

        posterLabel.setIcon(new ImageIcon(image));
        posterLabel.setText("");
    }

    // Upload poster from computer
    private void uploadPoster() {

        Movie selectedMovie =
            (Movie) movieComboBox.getSelectedItem();

        if (selectedMovie == null) {
            JOptionPane.showMessageDialog(
                this, "Please select a movie first."
            );
            return;
        }

        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setDialogTitle("Select Movie Poster");

        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedFile = fileChooser.getSelectedFile();

            selectedPosterPath = selectedFile.getAbsolutePath();

            // Save poster path using movie ID
            dataStorage.savePosterPath(
                selectedMovie.getMovieID(),
                selectedPosterPath
            );

            displayPoster(selectedPosterPath);

            JOptionPane.showMessageDialog(
                this, "Movie poster uploaded successfully!"
            );
        }
    }

    // Open movie booking
    private void openMovieBooking() {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter all customer information."
            );

            return;
        }

        if (movieList.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "No movies available."
            );

            return;
        }

        // Create customer object
        Customer customer = new nonMember(
            "C001", name, email, phone
        );

        // Open movie booking and pass customer and movie list
        MovieBooking booking =
        new MovieBooking(movieList, customer, hallBooking);

        booking.setVisible(true);
    }

    // Get customer information
    public String getCustomerName() {
        return nameField.getText();
    }

    public String getCustomerEmail() {
        return emailField.getText();
    }

    public String getCustomerPhone() {
        return phoneField.getText();
    }
}
