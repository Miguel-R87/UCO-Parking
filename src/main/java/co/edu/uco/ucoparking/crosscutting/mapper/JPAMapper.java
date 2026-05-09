package co.edu.uco.ucoparking.crosscutting.mapper;

public interface JPAMapper <E, J> {

E ToJPA(J JPA);
J ToEntity(E Entity);
}
