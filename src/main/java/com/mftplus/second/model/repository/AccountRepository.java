package com.mftplus.second.model.repository;

import com.mftplus.second.etc.ConnectionProvider;
import com.mftplus.second.model.entity.Account;
import lombok.SneakyThrows;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.UUID;

public class AccountRepository implements GenericRepository<Account,UUID> {
    @Override
    @SneakyThrows
    public void save(Account account) {
        Connection conn = ConnectionProvider.cp();
        PreparedStatement ps = conn.prepareStatement("INSERT INTO ACCOUNT VALUES (?,?)");
        ps.setString(1, String.valueOf(account.getId()));
        ps.setLong(2,account.getBalance());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    @Override
    @SneakyThrows
    public void delete(UUID uid) {
        Connection connection = ConnectionProvider.cp();
        PreparedStatement ps = connection.prepareStatement("DELETE FROM ACCOUNT WHERE ID=?");
        ps.setString(1,String.valueOf(uid));
        ps.executeUpdate();
        ps.close();
        connection.close();
    }

    @Override
    @SneakyThrows
    public Account get(UUID uid) {
        Connection connection = ConnectionProvider.cp();
        PreparedStatement ps = connection.prepareStatement("SELECT ID,BALANCE FROM ACCOUNT WHERE ID=?");
        ps.setString(1, String.valueOf(uid));
        ResultSet rs = ps.executeQuery();
        rs.next();
        Account account = new Account(UUID.fromString(rs.getString("ID")),rs.getLong("BALANCE"));
        ps.close();
        connection.close();
        return account;
    }
}
