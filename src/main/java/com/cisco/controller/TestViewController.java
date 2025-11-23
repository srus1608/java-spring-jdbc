package com.cisco.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cisco.beans.Profile;
import com.cisco.dao.ProfileDAO;

public class TestViewController {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		ProfileDAO dao = (ProfileDAO)context.getBean("profileDAOJdbc");
		
		Profile profile = new Profile();
		profile.setName("Srushti");
		profile.setDob(LocalDate.parse("2002-08-20"));
		int status= dao.save(profile);
		System.out.println("Stored " + status + "record");
		
		System.out.println("----------------Print all records-----------------");
		List<Profile> profiles = dao.findAll();
        for (Profile p : profiles)
        {
            System.out.println(p);
        }
		System.out.println("All records are : " + profiles);
		
		System.out.println("----------Finding value by id------------------------");

		Profile foundProfile = dao.findById(5);
        if (foundProfile != null) {
            System.out.println("Found: " + foundProfile);
        } else {
            System.out.println("Profile with ID 1 not found.");
        }
        
		System.out.println("----------------Delete by id------------------------------");

        dao.deleteById(3);
        System.out.println("Profile with ID  deleted.");

		
		ClassPathXmlApplicationContext ctx = (ClassPathXmlApplicationContext)context;
		ctx.close();
	}

}
