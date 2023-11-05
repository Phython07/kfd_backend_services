package za.co.cyber.systems.food.ordering.foodorderingservice.util;

import lombok.NonNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;

public class ConstantUtil {

public static final String DATE_TIME_FORMAT = "dd-MM-yyyy HH:mm:ss";
public static final String ORDER_NUMBER_DATE_FORMAT = "dd-MM-yyyy";
public static final int ONE = 1;
public static final int FOUR = 1;
public static final String LEADING_ZEROS = "100";



    public static final String getCurrentDateTimeFormatter(){
        SimpleDateFormat dateFormat = new SimpleDateFormat(DATE_TIME_FORMAT);
        Calendar calendar = Calendar.getInstance();
        String date = dateFormat.format(calendar.getTime());
        return date;
    }

    public static final String getCurrentDateFormatter(String dateToFormat){

        SimpleDateFormat dateFormat = new SimpleDateFormat(ORDER_NUMBER_DATE_FORMAT);
        try {
            Date date =  dateFormat.parse(dateToFormat);

            String dates = dateFormat.format(date);

        return dates;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getLastThreeCharacters(@NonNull String dataStr){
        int  length = dataStr.length();
        //testmy23d4sc
       return dataStr.substring(18);
    }



/*    public static final String getCurrentDate(String dFormat, String dateToFormat){
        SimpleDateFormat dateFormat = new SimpleDateFormat(dFormat);
        Calendar calendar = Calendar.getInstance();
        String date = dateFormat.format(calendar.getTime());
        return date;
    }

    public String generateOrderNumber(String dateString, String shopIdString, int shopCounter){

        getCurrentDate(ORDER_NUMBER_DATE_FORMAT,dateString);


        return shopIdString + dateString + shopCounter ;
    }*/
}
