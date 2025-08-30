package com.techacademy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Calendar;

@RestController
public class KadaiFirstController {
	
	@GetMapping("/dayofweek/{date}")
	/*DayOfWeekは、7曜日(月曜日、火曜日、水曜日、木曜日、金曜日、土曜日、日曜日)を表す列挙型です。
    テキストの列挙名に加えて、各曜日にint値があります。 1 (月曜日)から7 (日曜日)までになります*/
	public String dispDayOfWeek(@PathVariable String date) {
		String yyyy = date.substring(0, 4);
		String mm = date.substring(4, 6);
		String dd = date.substring(6);
		
		//CalenderにsetするためにStringをintに変換する
		int year = Integer.parseInt(yyyy);
		int month = Integer.parseInt(mm);
		int day = Integer.parseInt(dd);
		
		//Calendarに設定する
		Calendar cal = Calendar.getInstance();
		cal.set(year, month -1, day);		
		
		//dayofweekで数値を1-7で返す
		int dayofweek = cal.get(Calendar.DAY_OF_WEEK); 	
		
		//1-7を曜日の文字列に変換する Lesson4 switch か　if　分岐
		String days;
		switch(dayofweek) {
		case Calendar.MONDAY:
			days = "Monday";
			break;
		case Calendar.TUESDAY:
			days = "Tuesday";
			break;
		case Calendar.WEDNESDAY:
		    days = "Wednesday";
		    break;
		case Calendar.THURSDAY:
			days = "Thursday";
			break;
		case Calendar.FRIDAY:
			days = "Friday";
			break;
		case Calendar.SATURDAY:
			days = "Saturday";
			break;
		case Calendar.SUNDAY:
			days = "Sunday";
			break;
		default:
			days = null;
		}
		return days;
	}	
	
}