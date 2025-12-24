package accessmodifiers;

import accessmodifiers.Mobile;
import accessmodifiers.Laptops;


public class Models{

	public static void main(String[] args) {
		
		System.out.println("Print Testing...in ... Eclipse");
		Mobile nokia = new Mobile();
		nokia.MobileBrand="Nokia";
		nokia.Mobileprice=20000;
		nokia.BatteryMaH = 5000;
		Mobile Redmi = new Mobile();
		Redmi.MobileBrand2="Redmi";
		Redmi.Mobileprice2=30000;
		Redmi.BatteryMaH2=6000;
		Mobile Vivo= new Mobile();
		Vivo.MobileBrand3="Vivo";
		Vivo.Mobileprice3=60000;
		Vivo.BatteryMaH3=6000;
		System.out.println("nokia Specifications : "+nokia.MobileBrand +" nokia mobile price :"+nokia.Mobileprice +"battery backup :"+ nokia.BatteryMaH);
		System.out.println("Redmi Specifications :"+Redmi.MobileBrand2 +" Redmi mobile price :" +Redmi.Mobileprice2 +"battery backup :"+Redmi.BatteryMaH2);
		System.out.println("Vivo Specifications : " +Vivo.MobileBrand3 +" Vivo mobile price :" +Vivo.Mobileprice3 +" battery backup :" +Vivo.BatteryMaH3);
		Laptops hp = new Laptops();
		hp.LaptopBrand = "HP";
		hp.Laptopprice = 50000;
		hp.Laptopprocessor =  "intel";
		Laptops Dell= new Laptops();
		Dell.LaptopBrand1 = "Dell";
		Dell.Laptopprice1 = 60000;
		Dell.Laptopprocessor1 =  "AMD";
		Laptops Mac = new Laptops();
		Mac.LaptopBrand2 = "HP";
		Mac.Laptopprice2 = 50000;
		Mac.Laptopprocessor2 =  "Apple Silicon";
		System.out.println("HP Laptop Specifications : "+hp.LaptopBrand +", HP Laptop price :"+hp.Laptopprice +" Laptop Processor type :"+ hp.Laptopprocessor);
		System.out.println("Dell Specifications :"+Dell.LaptopBrand1 +", Dell Laptop price :" +Dell.Laptopprice1 +" Laptop Processor type :"+ Dell.Laptopprocessor1);
		System.out.println("Mac Specifications : " +Mac.LaptopBrand2 +" ,Mac Laptop price :" +Mac.Laptopprice2 +" Laptop Processor type : " + Mac.Laptopprocessor2);
		
		

	}

}
