/*  
 * 
 * Written By Rory Wingo 
 *  
 */

import java.util.Scanner;

public class CSCE145ZodiacSign 
{

	public static void main(String[] args)
	{

		Scanner keyboard = new Scanner(System.in);

		// get birthday.
		System.out.println("What is your birthday - in numeric Months and Days, in this format 9 26");

		String input = keyboard.nextLine();

		// got from the player parse class example
		String copyInput = input;
		int workingIndex = copyInput.indexOf(" ");

		// getting the month in string form
		String month = copyInput.substring(0, workingIndex);
		
		// making month int
		int birthMonth = Integer.parseInt(month);

		// getting the day in string form
		String day = copyInput.substring(workingIndex + 1);

		// making day into an int
		int birthDay = Integer.parseInt(day); 
		
		// valid 
		if (birthMonth < 1 || birthMonth > 12) 
		{
			// stop running code.
			System.out.println("Failed - Invaild Month");
			keyboard.close();
			return; 

		}

		if ((birthMonth == 4 || birthMonth == 6 || birthMonth == 9 || birthMonth == 11) 
				&& (birthDay < 1 || birthDay > 30)) 
		{ 
			System.out.println("Failed - Invaild Day");
			keyboard.close();  
			return;  
			
		}
		if (birthMonth == 2 && (birthDay < 1 ||birthDay > 29)) 
		{ 
			System.out.println("Failed - Invaild Day");
			keyboard.close();  
			return; 
		} 
		
		if ((birthMonth == 1 || birthMonth == 3 || birthMonth == 5|| birthMonth == 7|| 
				birthMonth == 8|| birthMonth == 10|| birthMonth == 12) && (birthDay < 1 || birthDay > 31)) 
		
		{   
			System.out.println("Failed - Invaild Day");
			keyboard.close();  
			return; 
		}
		
		String sign = "";
		
		if ((birthMonth == 3 && birthDay >= 21) || (birthMonth == 4 && birthDay <= 19))
		{
			sign = "Aries";
		} 
		else if ((birthMonth == 4 && birthDay >= 20) || (birthMonth == 5 && birthDay <= 20)) 
		{
			sign = "Taurus";
		} 
		else if ((birthMonth == 5 && birthDay >= 21) || (birthMonth == 6 && birthDay <= 20))
		{
			sign = "Gemini";
		}
		else if ((birthMonth == 6 && birthDay >= 21) || (birthMonth == 7 && birthDay <= 22)) 
		{
			sign = "Cancer";
		} 
		else if ((birthMonth == 7 && birthDay >= 23) || (birthMonth == 8 && birthDay <= 22)) 
		{
			sign = "Leo";
		} 
		else if ((birthMonth == 8 && birthDay >= 23) || (birthMonth == 9 && birthDay <= 22)) 
		{
			sign = "Virgo";
		} 
		else if ((birthMonth == 9 && birthDay >= 23) || (birthMonth == 10 && birthDay <= 22)) 
		{
			sign = "Libra";
		} 
		else if ((birthMonth == 10 && birthDay >= 23) || (birthMonth == 11 && birthDay <= 21)) 
		{
			sign = "Scorpio";
		}
		else if ((birthMonth == 11 && birthDay >= 22) || (birthMonth == 12 && birthDay <= 21)) 
		{
			sign = "Sagittarius";
		} 
		else if ((birthMonth == 12 && birthDay >= 22) || (birthMonth == 1 && birthDay <= 19))
		{
			sign = "Capricorn";
		} 
		else if ((birthMonth == 1 && birthDay >= 20) || (birthMonth == 2 && birthDay <= 18))
		{
			sign = "Aquarius";
		} 
		else if ((birthMonth == 2 && birthDay >= 19) || (birthMonth == 3 && birthDay <= 20)) 
		{
			sign = "Pisces";
		}
	
	
	
		System.out.println(sign);

		keyboard.close();
	}

}
