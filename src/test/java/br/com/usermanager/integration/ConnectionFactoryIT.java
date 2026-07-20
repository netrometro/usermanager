package br.com.usermanager.integration;

import static org.junit.Assert.assertNotNull;
import java.sql.Connection;
import org.junit.Test;
import br.com.usermanager.util.ConnectionFactory;

public class ConnectionFactoryIT {

    @Test
    public void deveAbrirConexaoComBanco() throws Exception {

        Connection connection = null;

        try {
            connection = ConnectionFactory.getConnection();

            assertNotNull(connection);
        } finally {
            if (connection != null) {
                connection.close();
            }
        }
    }
}