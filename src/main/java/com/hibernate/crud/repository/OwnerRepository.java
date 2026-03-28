package com.hibernate.crud.repository;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;

import java.util.List;

public interface OwnerRepository {
    void saveOwner(Owner owner);
    Owner findOwner( int ownerId);
    void updatePetDetails(int ownerId,String PetName);
    void deleteDetails(int ownerId);
    List<Owner> findAllOwners();
}
