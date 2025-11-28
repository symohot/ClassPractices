package com.mftplus.second.model.repository;

import com.mftplus.second.etc.ConnectionProvider;
import com.mftplus.second.model.entity.Person;
import lombok.SneakyThrows;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PersonRepository implements GenericRepository <Person,String> {
    @Override
    @SneakyThrows
    public void save(Person person) {
        Connection connection = ConnectionProvider.cp();
        PreparedStatement ps = connection.prepareStatement("INSERT INTO PERSON VALUES (?,?,?,?)");
        ps.setString(1, person.getNationalCode());
        ps.setString(2, person.getFirstName());
        ps.setString(3, person.getLastName());
        ps.setString(4,person.getAddress());
        ps.executeUpdate();
        ps.close();
        connection.close();
    }

    @Override
    @SneakyThrows
    public void delete(String s) {
        Connection connection = ConnectionProvider.cp();
        PreparedStatement ps = connection.prepareStatement("DELETE FROM PERSON WHERE NATIONALCODE=?");
        ps.setString(1,s);
        ps.executeUpdate();
        ps.close();
        connection.close();
    }

    @Override
    @SneakyThrows
    public Person get(String s) {
        Connection connection = ConnectionProvider.cp();
        PreparedStatement ps = connection.prepareStatement("SELECT NATIONALCODE,FIRSTNAME,LASTNAME,ADDRESS FROM PERSON WHERE NATIONALCODE=?");
        ps.setString(1,s);
        ResultSet resultSet = ps.executeQuery();
        resultSet.next();
        Person person = new Person(resultSet.getString("NATIONALCODE"),resultSet.getString("FIRSTNAME"),resultSet.getString("LASTNAME"),resultSet.getString("ADDRESS"));
        resultSet.close();
        ps.close();
        connection.close();
        return person;
    }
}
