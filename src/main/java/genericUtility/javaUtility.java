package genericUtility;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.regex.Pattern;

import org.apache.commons.collections4.CollectionUtils;

public class javaUtility {
	 private static final Pattern EMAIL_PATTERN =Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
	 private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+?[0-9]{10,15}$");
	 
	 public static boolean isValidEmail(String email) {
	        return email != null && EMAIL_PATTERN.matcher(email).matches();
	    }
	 public static boolean isValidPhoneNumber(String phone) {
	        return phone != null && PHONE_PATTERN.matcher(phone).matches();
	    }
	public int gatRandomNumber() {
		Random ran = new Random();
		return ran.nextInt(1000);
	}
	public String getSystemTime() {
		return LocalDateTime.now().toString().replace(":", "-");
	}
	public boolean isEven(int number) {
	        return number % 2 == 0;
	}
	public boolean isPrime(int number) {
	    if (number < 2) return false;
	    for (int i = 2; i <= Math.sqrt(number); i++) {
	            if (number % i == 0) return false;}
	        return true;
	}
	public static int sum(List<Integer> numbers) {
	        if (CollectionUtils.isEmpty(numbers)) return 0;
	        return numbers.stream().mapToInt(Integer::intValue).sum();
	    }

    public static int max(List<Integer> numbers) {
	        if (CollectionUtils.isEmpty(numbers)) return 0;
	        return numbers.stream().mapToInt(Integer::intValue).max().orElse(0);
	    }

	public static int min(List<Integer> numbers) {
	        if (CollectionUtils.isEmpty(numbers)) return 0;
	        return numbers.stream().mapToInt(Integer::intValue).min().orElse(0);
	    }


	
	
}
