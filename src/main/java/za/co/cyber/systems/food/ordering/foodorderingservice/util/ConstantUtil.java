package za.co.cyber.systems.food.ordering.foodorderingservice.util;

import lombok.NonNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class ConstantUtil {

public static final String DATE_TIME_FORMAT = "dd-MM-yyyy HH:mm:ss";
public static final String ORDER_NUMBER_DATE_FORMAT = "dd-MM-yyyy";
public static final int ONE = 1;
public static final int FOUR = 1;
public static final String LEADING_ZEROS = "100";
    public static final double PARTNER_SERVICE_FEE = 2.20;
    public static final int FIRST_INDEX = 0;
    public static final String PAYMENT_TYPE_CASH ="CASH" ;
    public static final String PAYMENT_TYPE_WALLET = "WALLET";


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


    public static final String SIX_DECIMAL_FORMAT = "%.6f";



    public static String formatCashAmount(BigDecimal amount){
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        decimalFormatSymbols.setGroupingSeparator(' ');
        String strWalletBal = new DecimalFormat("0.00", decimalFormatSymbols).format(amount);
        return  strWalletBal;
    }
    public static double formatCashAmount(String amount){
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        decimalFormatSymbols.setGroupingSeparator(' ');
        String trimmed = amount.trim();
        //String strWalletBal = new DecimalFormat("#,##0.00", decimalFormatSymbols).format((amount));

        System.out.println("Trimmed Amount: "+trimmed);
       return Double.valueOf(amount.replaceAll("\\s", ""));

    }


    public String coordinateFormatter(double coordinate){
        return String.format(Locale.ROOT, SIX_DECIMAL_FORMAT, coordinate);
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
    }
    public static InputStream bitmap2InputStream(Bitmap bm) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bm.compress(Bitmap.CompressFormat.JPEG, 100, baos);
        InputStream is = new ByteArrayInputStream(baos.toByteArray());
        return is;
    }

    public static InputStream bitmap2InputStream(Bitmap bm, int quality) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bm.compress(Bitmap.CompressFormat.PNG, quality, baos);
        InputStream is = new ByteArrayInputStream(baos.toByteArray());
        return is;
    }
*/}
