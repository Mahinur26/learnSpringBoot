package com.mahi;

import org.springframework.data.jpa.repository.JpaRepository;

// This is an interface
// JpaRepository<T, ID>; T is a placeholder for the type of class (can be a custom class or something generic like String or Integer), ID is the datatype of the id variable
// Note there are different types of interfaces worth exploring
public interface LarperRepository extends JpaRepository<Larper, Integer>{
    
}
