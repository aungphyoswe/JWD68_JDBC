package ui;

import java.time.LocalDate;
import java.util.Scanner;

import model.PassportBean;
import repository.PassportRepository;

public class PassportUI {

	Scanner scanner=new Scanner(System.in);
	PassportRepository passRepo=new PassportRepository();
	
	public void chooseOption(int userId) {
		System.out.println("1. Create Passport\n2. Show Passport\n3. Update Passport\n4. Select Passport");
		System.out.println("Enter Option: ");
		int option=scanner.nextInt();
		switch(option) {
		case 1: createPassport(userId);break;
		case 2: getPassport();break;
		case 3: break;
		case 4: break;
		}
	}
	
	public void createPassport(int userId) {
		System.out.println("***Create Passport Form***");
		System.out.println("Enter Pasport type :");
		String type=scanner.next();
		System.out.println("Enter Pasport Number :");
		String number=scanner.next();
		System.out.println("Enter Nationality :");
		String nationality=scanner.next();
		
		PassportBean obj=new PassportBean();
		obj.setPassportType(type);
		obj.setPassportNumber(number);
		obj.setNationlity(nationality);
		obj.setIssueDate(LocalDate.now());
		
		int year=obj.getIssueDate().getYear()+5;
		int month=obj.getIssueDate().getMonth().getValue();
		int day=obj.getIssueDate().getDayOfMonth();
		
		obj.setExpireDate(LocalDate.of(year, month, day));
		
		System.out.println("issue : "+obj.getIssueDate());
		System.out.println("expire :"+obj.getExpireDate());
		
		int i=passRepo.insertPassport(userId,obj);
		if(i>0) {
			System.out.println("Passport Create Successful!");
			
		}
	}
	public void getPassport() {
		
	}
}
