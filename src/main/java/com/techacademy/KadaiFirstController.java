package com.techacademy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Calendar;

@RestController
public class KadaiFirstController {
	
	@GetMapping("/dayofweek/{date}")
		public String dispDayOfWeek(@PathVariable String date) {
		String yyyy = date.substring(0, 4);
		String mm = date.substring(4, 6);
		String dd = date.substring(6);
		
		//CalenderにsetするためにStringをintに変換する
		int year = Integer.parseInt(yyyy);
		int month = Integer.parseInt(mm);
		int day = Integer.parseInt(dd);
		
		//Calendarに設定する(日曜=1, 土曜=7)
		Calendar cal = Calendar.getInstance();
		cal.set(year, month -1, day);		
		
		//dayofweekで数値を1-7で返す
		int dayofweek = cal.get(Calendar.DAY_OF_WEEK); 	
		
		//1-7を曜日の文字列に変換する
		String days;
		switch(dayofweek) {
		case 1:
			days = "Sunday";
			break;
		case 2:
			days = "Monday";
			break;
		case 3:
		    days = "Tuesday";
		    break;
		case 4:
			days = "Wednesday";
			break;
		case 5:
			days = "Thursday";
			break;
		case 6:
			days = "Friday";
			break;
		case 7:
			days = "Saturday";
			break;
		default:
			days = null;
		}
		return days;
	}
	
	@GetMapping("/plus/{val1}/{val2}")
	public String calcPlus(@PathVariable("val1")int val1, @PathVariable("val2")int val2) {
		int res = val1 + val2;
		return "実行結果：" + res;
	}
	
	@GetMapping("/minus/{val1}/{val2}")
	public String calcMinus(@PathVariable("val1")int val1, @PathVariable("val2")int val2) {
		int res = val1 - val2;
		return "実行結果：" + res;
	}
	
	@GetMapping("/times/{val1}/{val2}")
	public String calcTimes(@PathVariable("val1")int val1, @PathVariable("val2")int val2) {
		int res = val1 * val2;
		return "実行結果：" + res;
	}

	@GetMapping("/divide/{val1}/{val2}")
	public String calcDivide(@PathVariable("val1")double val1, @PathVariable("val2")double val2) {
		if(val2 == 0) {
			return "エラーです！0で割ることはできません";
		}
		double res = val1 / val2;
		return "実行結果：" + res;
	}
	
}