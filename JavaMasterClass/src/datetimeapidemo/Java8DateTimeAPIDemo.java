package datetimeapidemo;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Java8DateTimeAPIDemo {

	public static void main(String[] args) {
//		LocalDate date = LocalDate.now();
//		System.out.println(date);
//		
//		LocalTime time = LocalTime.now();
//		System.out.println(time);
//		
//		LocalDateTime dt = LocalDateTime.now();
//		System.out.println(dt);
//		
//		LocalDate d = LocalDate.of(2026, 1, 26);
//		System.out.println(d);
//
//		LocalTime t = LocalTime.of(10, 30, 45);
//		System.out.println(t);
//		
//		LocalDateTime dt1 = LocalDateTime.of(2025, 11, 13, 10, 30);
//		System.out.println(dt1);
		
//		LocalDate today = LocalDate.now();
//		LocalDate tomorrow = today.plusDays(1);
//		LocalDate previousMonth = today.minusMonths(1);
//		
//		System.out.println(today);
//		System.out.println(tomorrow);
//		System.out.println(previousMonth);
		
//		LocalDate date = LocalDate.now();
//		String formatted = date.format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
//		System.out.println(formatted);

//		String s = "14-11-2025";
//		LocalDate date = LocalDate.parse(s, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
//		System.out.println(date);
		
		ZoneId zone = ZoneId.of("Asia/Kolkata");
		ZonedDateTime zdt = ZonedDateTime.now(zone);
		System.out.println(zdt);
	}

}
