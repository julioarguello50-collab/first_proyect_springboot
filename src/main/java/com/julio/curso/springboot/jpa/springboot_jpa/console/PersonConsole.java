package com.julio.curso.springboot.jpa.springboot_jpa.console;

import java.util.List;
import java.util.OptionalLong;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.julio.curso.springboot.jpa.springboot_jpa.entities.Person;
import com.julio.curso.springboot.jpa.springboot_jpa.services.PersonService;

@Component
public class PersonConsole implements CommandLineRunner {

	private final PersonService objPersonService;

	public PersonConsole(PersonService objPersonService) {
		this.objPersonService = objPersonService;
	}

	private Scanner sc = new Scanner(System.in);

	@Override
	public void run(String... args) throws Exception {
		this.menuOptions();
	}

	public void menuOptions() {
		boolean band = false;
		String opc;
		while (!band) {
			System.out.println("1 - create\n2 - read all\n3 - update\n4 - delete\n5 - exit");
			opc = sc.nextLine().trim();
			switch (opc) {
				case "1":
					this.createPerson();
					break;
				case "2":
					this.listAll();
					break;
				case "3":
					this.updatePerson();
					break;
				case "4":
					this.deletePerson();
					break;
				case "5":
					band = true;
					break;
				default:
					System.out.println("invalited option");
					break;
			}
		}
	}

	private Person readScanner() {
		System.out.println("digitize your name");
		String name = sc.nextLine();
		System.out.println("digitize your lastname");
		String lastname = sc.nextLine();
		System.out.println("digitize your favorita languague programming");
		String language = sc.nextLine();
		return new Person(null, name, lastname, language);

	}

	public void createPerson() {
		Person objPerson = this.readScanner();
		objPersonService.create(objPerson);
		objPersonService.findById(objPerson.getId()).ifPresentOrElse(person -> System.out.println(person),
				() -> System.out.println("No se registro correctamente"));
	}

	public void listAll() {
		List<Person> objList = objPersonService.findAll();
		if (objList.isEmpty()) {
			System.out.println("La lista esta vacia");
			return;
		}
		objList.forEach(person -> System.out.println(person));
	}

	public void updatePerson() {
		System.out.println("enter the id to search");
		OptionalLong optionalLong = this.validLong();

		Long id = optionalLong.getAsLong();

		Person objPerson = objPersonService.findById(id).orElseThrow(() -> new RuntimeException("unidentified person"));

		System.out.println(objPerson.toString());
		System.out.println(
				"what will you update the person?\n1 - Name\n2 -lastname\n3 - language programming\nenter your option");
		String opc = sc.nextLine().trim();

		if (!this.menuOptionUpdate(objPerson, opc))
			return;

		System.out.println(objPersonService.update(objPerson));
	}

	public void deletePerson() {
		System.out.println("enter the id to search");
		OptionalLong optionalLong = this.validLong();

		Long id = optionalLong.getAsLong();

		Person objPerson = objPersonService.findById(id).orElseThrow(() -> new RuntimeException("unidentified person"));
		System.out.println(objPerson.toString());

		if (objPersonService.delete(objPerson)) {
			System.out.println("successful removal");
		} else {
			System.out.println("Failed deletion");
		}
	}

	public OptionalLong validLong() {
		try {
			return OptionalLong.of(Long.parseLong(sc.nextLine().trim()));
		} catch (NumberFormatException e) {
			System.out.println("the id must be a number");
			return OptionalLong.empty();
		}
	}

	private boolean menuOptionUpdate(Person objPerson2, String opc) {
		switch (opc) {
			case "1":
				System.out.println("enter the name");
				objPerson2.setName(sc.nextLine());
				break;
			case "2":
				System.out.println("enter the lastname");
				objPerson2.setLastname(sc.nextLine());
				break;
			case "3":
				System.out.println("enter the lenguague programming");
				objPerson2.setProgrammingLanguage(sc.nextLine());
				break;

			default:
				System.err.println("invalited option");
				return false;
		}
		return true;
	}

	/*
	 * public void newPerson() {
	 * System.out.println("enter the id to search");
	 * OptionalLong optionalLong = this.validLong();
	 * 
	 * Long id = optionalLong.getAsLong();
	 * 
	 * Object[] objObject = (Object[]) objPersonService.personFindById(id);
	 * System.out.println("Person:\n id = " + objObject[0] + "\n name = " +
	 * objObject[1] + "\n lastname "
	 * + objObject[2] + "\n programming = " + objObject[3]);
	 * } no usar solo se uso para entender el funcionamiento de las consultas
	 * personalizadas
	 */

	/*public void newPerson() {
		System.out.println("Consulta de pobla y devuelve objeto dto de una clase personalida");
		List<String> objList = objPersonService.findAll();
		objList.forEach(person -> System.out.println(person));
	}*/

}
