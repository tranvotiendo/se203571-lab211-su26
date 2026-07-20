package util;

public interface Acceptable {

    String STUDENT_ID_VALID = "^[SsHhDdQqCc][Ee]\\d{6}$";
    String CAMPUS_ID_VAILD = "^[SsHhDdQqCc][Ee]";
    String NAME_VALID = "^[A-Za-z ]{2,20}$";
    String DOUBLE_VALID = "^\\d+(\\.\\d+)?$";
    String INTEGER_VALID = "^\\d+$";
    String PHONE_VALID = "^0\\d{9}$";
    String VIETTEL_VALID = "^(032|033|034|035|036|037|038|039|086|096|097|098)\\d{7}$";
    String VNPT_VALID = "^(081|082|083|084|085|088|091|094)\\d{7}$";
    String EMAIL_VALID = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
    double FEE_DEFAULT = 6_000_000;

    public static boolean isValid(String data, String pattern) {
        return data.matches(pattern);
    }

}
