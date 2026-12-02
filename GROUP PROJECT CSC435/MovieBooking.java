
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class MovieBooking extends JFrame {

    private ArrayList<Movie> movieList;

    private JComboBox<Movie> movieComboBox;
    private JTextArea movieDetailsArea;
    private JSpinner ticketSpinner;
    private JLabel totalLabel;

    private Movie selectedMovie;
    private int ticketQuantity;
    private double totalPrice;
    private Customer customer;
    private HallBooking hallBooking;
     

    public MovieBooking(ArrayList<Movie> movieList,
                    Customer customer,
                    HallBooking hallBooking)                    
        {

        this.movieList = movieList;
        this.customer = customer;
        this.hallBooking = hallBooking;

        setTitle("Cinema - Movie Booking");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();

        if (!this.movieList.isEmpty()) 
        {
             displayMovieDetails();
        }
     
       }

    // Create Movie Booking GUI
    private void createGUI() {

        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
                "MOVIE BOOKING",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setBorder(new EmptyBorder(20, 10, 15, 10));

        add(heading, BorderLayout.NORTH);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(
                mainPanel, BoxLayout.Y_AXIS));

        mainPanel.setBorder(new EmptyBorder(10, 25, 10, 25));

        // Movie selection
        JLabel selectLabel = new JLabel("Select Movie:");
        selectLabel.setFont(new Font("Arial", Font.BOLD, 15));

        movieComboBox = new JComboBox<>(
                movieList.toArray(new Movie[0]));

        movieComboBox.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);

                if (value instanceof Movie) {
                    Movie movie = (Movie) value;

                    setText(movie.getMovieTitle()
                            + " - " + movie.getShowTime());
                }

                return this;
            }
        });

        movieComboBox.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 35));

        movieComboBox.addActionListener(e -> displayMovieDetails());

        // Movie details
        JLabel detailsLabel = new JLabel("Movie Details:");
        detailsLabel.setFont(new Font("Arial", Font.BOLD, 15));

        movieDetailsArea = new JTextArea(9, 35);
        movieDetailsArea.setEditable(false);
        movieDetailsArea.setFont(
                new Font("Arial", Font.PLAIN, 14));
        movieDetailsArea.setLineWrap(true);
        movieDetailsArea.setWrapStyleWord(true);

        JScrollPane detailsScroll = new JScrollPane(movieDetailsArea);

        // Ticket quantity
        JLabel quantityLabel = new JLabel("Number of Tickets:");
        quantityLabel.setFont(new Font("Arial", Font.BOLD, 15));

        ticketSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 20, 1));

        ticketSpinner.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 35));

        ticketSpinner.addChangeListener(e -> calculateTotal());

        // Total price
        totalLabel = new JLabel("Total: RM 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        totalLabel.setForeground(new Color(200, 40, 50));

        // Add components
        mainPanel.add(selectLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(movieComboBox);
        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(detailsLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(detailsScroll);
        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(quantityLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(ticketSpinner);
        mainPanel.add(Box.createVerticalStrut(15));

        mainPanel.add(totalLabel);

        add(mainPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 15));

        JButton confirmButton = new JButton("Confirm Booking");
        JButton cancelButton = new JButton("Cancel");

        confirmButton.addActionListener(e -> confirmBooking());

        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    // Display selected movie details
    private void displayMovieDetails() {

        selectedMovie = (Movie) movieComboBox.getSelectedItem();

        if (selectedMovie == null) {
            movieDetailsArea.setText("No movie available.");
            totalLabel.setText("Total: RM 0.00");
            return;
        }

        movieDetailsArea.setText(selectedMovie.toString());

        calculateTotal();
    }

    // Calculate ticket price
    private void calculateTotal() {

        selectedMovie = (Movie) movieComboBox.getSelectedItem();

        if (selectedMovie == null) {
            return;
        }

        ticketQuantity = (int) ticketSpinner.getValue();

        totalPrice = selectedMovie.getTicketPrice()
                * ticketQuantity;

        totalLabel.setText(
                "Total: RM " + String.format("%.2f", totalPrice));
    }

    // Confirm movie booking
    private void confirmBooking() {

        selectedMovie = (Movie) movieComboBox.getSelectedItem();

        if (selectedMovie == null) {
            JOptionPane.showMessageDialog(
                    this, "Please select a movie.");
            return;
        }

        ticketQuantity = (int) ticketSpinner.getValue();

        calculateTotal();

        String message =
                "MOVIE BOOKING CONFIRMED\n\n"
                + "Movie: " + selectedMovie.getMovieTitle()
                + "\nShowtime: " + selectedMovie.getShowTime()
                + "\nNumber of Tickets: " + ticketQuantity
                + "\nTicket Price: RM "
                + String.format("%.2f", selectedMovie.getTicketPrice())
                + "\nTotal: RM "
                + String.format("%.2f", totalPrice);

        JOptionPane.showMessageDialog(
                this,
                message,
                "Booking Confirmation",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Getter methods for connection to other modules
    public Movie getSelectedMovie() {
        return selectedMovie;
    }

    public int getTicketQuantity() {
        return ticketQuantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
    
}
