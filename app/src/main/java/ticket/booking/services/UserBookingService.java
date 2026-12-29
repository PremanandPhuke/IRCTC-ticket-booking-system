package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.util.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class UserBookingService {

    private User user;
    private List<User> userList;
//    private static final String USERS_PATH= "src/main/java/ticket/booking/localDb/users.json";
private static final String USERS_PATH = "app/src/main/java/ticket/booking/localDb/users.json";
//    we are using objectmapper because we need to serialized and deserialized data after receiving and sending to another methods
    private ObjectMapper objectMapper = new ObjectMapper();

    // jab bhi koi class ka object cal hota hai tab sabse pehle call hota hia usko bolte hai constuctor
    public UserBookingService(User user1) throws IOException {
        this.user= user1;
        loaduser();
    }

    public UserBookingService() throws IOException {
        loaduser();
    }

    public List<User> loaduser() throws IOException {
        File users = new File(USERS_PATH);
        System.out.println("Looking at: " + users.getAbsolutePath());
        System.out.println("Exists: " + users.exists());
        return userList = objectMapper.readValue(users, new TypeReference<List<User>>() {
        });
    }

//    yaha pe we are checking if the user details entered are correct or not
//            and here wa are using the lambda funtion to verify the same
//    we are using findfirst method of the optional to get the first user details when we are applying the mentioned filters
    public Boolean loginUser(){
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashedpassword());
        }).findFirst();
        return foundUser.isPresent();
    }


    public Boolean signUp(User user1){
        try{
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }

    private void saveUserListToFile() throws IOException{
        File userFile = new File(USERS_PATH);
        objectMapper.writeValue(userFile, userList);
//        here we are setailzation which means we are taking the data from the jason and saving it in the file as jason
//        desetializayion is exactly opposite of that it takes user from the json and convert it in  onject r

    }

    public void fetchBooking(){
        user.printTickets();
    }

    public Boolean cancleBooking(String ticketId){
//        to fo;
        return Boolean.FALSE;
    }

    public List<Train> getTrains(String source, String destination){

        try{
            TrainService trainService= new TrainService();
            return trainService.searchTrains(source, destination);
        }catch(IOException ex){
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public List<List<Integer>> fetchSeats(Train train){
        return train.getSeats();
    }

    public Boolean bookTrainSeat(Train train, int row, int seat) {
        try{
            TrainService trainService = new TrainService();
            List<List<Integer>> seats = train.getSeats();
            if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size()) {
                if (seats.get(row).get(seat) == 0) {
                    seats.get(row).set(seat, 1);
                    train.setSeats(seats);
                    trainService.addTrain(train);
                    return true; // Booking successful
                } else {
                    return false; // Seat is already booked
                }
            } else {
                return false; // Invalid row or seat index
            }
        }catch (IOException ex){
            return Boolean.FALSE;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
