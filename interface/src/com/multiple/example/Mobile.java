package com.multiple.example;

public class Mobile extends ElectronicDevice implements Camera,MusicPlayer{
	String model;
	Mobile(String model){
		this.model=model;
	}
	@Override
	public void clickphotos(int pixels) {
		System.out.println("Clicking photos in:"+model+" "+"with" + pixels + "MP camera");
	}
	@Override
	public void playmusic(String speakerType) {
		System.out.println("PLaying music in:"+model+" "+"Having" + speakerType);
	}
	
}
