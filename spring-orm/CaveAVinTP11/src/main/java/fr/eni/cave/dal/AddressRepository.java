package fr.eni.cave.dal;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.eni.cave.bo.Address;

public interface AddressRepository extends JpaRepository<Address, Integer>{

}
