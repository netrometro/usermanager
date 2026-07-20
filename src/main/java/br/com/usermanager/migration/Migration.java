package br.com.usermanager.migration;

import java.sql.Connection;
import java.sql.SQLException;

public interface Migration {

    int getVersion();

    String getDescription();

    void execute(Connection connection)
            throws SQLException;

}