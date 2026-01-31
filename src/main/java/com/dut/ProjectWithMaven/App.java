package com.dut.ProjectWithMaven;

import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.dut.Entity.Student;

public class App {
	public static void main(String[] args) throws SecurityException, RollbackException, HeuristicMixedException,
			HeuristicRollbackException, SystemException {
		System.out.println();
		System.out.println("My First Hibernate Project has been start........!!!!");
		Configuration config = new Configuration();
		config.configure("hibernate.cfg.xml");
		SessionFactory factory = config.buildSessionFactory();

		// We can write as same below
		// SessionFactory factory = new
		// Configuration().configure().buildSessionFactory();

//		System.out.println(factory);
//		System.out.println(factory.isClosed());

		Student std = new Student();
		std.setId(104);
		std.setName("Prakash Patil");
		std.setCity("Kolhapur");

		System.out.println(std);

		Session session = factory.openSession();
		Transaction txn = (Transaction) session.beginTransaction();

		// Insert Student Info
//		session.save(std);

		// Get student Info
		Student std1 = session.get(Student.class, 104);
		System.out.println(std1);

		txn.commit();
		session.close();

	}
}
