package com.julio.curso.springboot.jpa.springboot_jpa.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.julio.curso.springboot.jpa.springboot_jpa.dto.PersonDTO;
import com.julio.curso.springboot.jpa.springboot_jpa.entities.Person;
import com.julio.curso.springboot.jpa.springboot_jpa.repositories.PersonRepository;

@Service
public class PersonServiceImp implements PersonService {

	private PersonRepository objPersonRepository;

	public PersonServiceImp(PersonRepository objPersonRepository) {
		this.objPersonRepository = objPersonRepository;
	}

	@Override
	@Transactional
	public Person create(Person objPerson) {
		Person person = objPersonRepository.save(objPerson);
		return person;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Person> findAll() {
		return (List<Person>) objPersonRepository.findAll();
	}

	@Override
	@Transactional
	public Person update(Person objPerson) {
		if (!objPersonRepository.existsById(objPerson.getId())) {
			throw new RuntimeException("unidentified person");
		}
		return objPersonRepository.save(objPerson);
	}

	@Override
	@Transactional
	public boolean delete(Person objPerson) {
		if (!objPersonRepository.existsById(objPerson.getId())) {
			throw new RuntimeException("unidentified person");
		}

		objPersonRepository.deleteById(objPerson.getId());
		return true;
	}

	@Override
	@Transactional(readOnly = true)
	public void ListPersons() {
		List<Person> objList = (List<Person>) objPersonRepository.findByProgrammingLanguage("Java");
		List<Person> objListMod = objPersonRepository.findByModId();
		List<Object[]> objListObjects = objPersonRepository.fetchPersonValue();

		System.out.println("Primera lista");
		objList.stream().forEach(person -> System.out.println(person));
		System.out.println("Lista por lenguajes");
		objListMod.stream().forEach(person -> System.out.println(person));
		System.out.println("Lista con  valores []");
		objListObjects.stream().forEach(person -> System.out.println(person[0] + " es experto en " + person[1]));
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Person> findById(Long id) {
		return objPersonRepository.findById(id);
	}

	/* Metodos personalizados */
	/* No tiene uso ya que solo creo para entender el funcionamiento */
	@Transactional
	public boolean deleteLambda(Person objPerson) {
		if (!objPersonRepository.existsById(objPerson.getId())) {
			throw new RuntimeException("unidentified person");
		}

		Optional<Person> objOptional = objPersonRepository.findById(objPerson.getId());
		objOptional.ifPresentOrElse(person -> objPersonRepository.delete(person),
				() -> new RuntimeException("invalited delete"));
		return true;
	}

	@Override
	@Transactional(readOnly = true)
	public void findOne() {
		Optional<Person> objPerson = objPersonRepository.findById(2L);
		if (!objPerson.isPresent()) {
			System.out.println(objPerson.orElseThrow(() -> new RuntimeException("The person dosn't exist")));
			return;
		}
		System.out.println(objPerson.get());
	}

	@Transactional(readOnly = true)
	public void findOneName() {
		List<Person> objPersonName = objPersonRepository.findOneName("Julio");
		if (objPersonName.isEmpty()) {
			return;
		}

		for (Person person : objPersonName) {
			System.out.println(person.toString());
		}
	}

	 @Transactional(readOnly = true)
	 public List<PersonDTO> findAllPersonDto(){
		return objPersonRepository.findAllPersonDto();
	 }

	@Transactional(readOnly = true)
	public Object personFindById(Long id) {
		return objPersonRepository.personFindById(id);
	}

	@Transactional(readOnly = true)
	public void findOneLike() {
		System.out.println("Imprimiendo por caracteres iguales en el nombre como pueden ser las inciales");
		List<Person> objPersonLike = objPersonRepository.findOneLikeName("J");
		if (objPersonLike.isEmpty()) {
			System.out.println("No hay coincidencias");
			return;
		}

		for (Person person : objPersonLike) {
			System.out.println(person.toString());
		}
	}

	@Transactional(readOnly = true)
	public void findOneLambda() {
		// Para un profesional usaria una lambda
		objPersonRepository.findById(3L).ifPresentOrElse(person -> System.out.println(person),
				() -> System.out.println("No existe la persona"));
	}
}
