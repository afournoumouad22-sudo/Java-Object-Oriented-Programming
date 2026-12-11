package banque.config;

import java.sql.SQLException;

@FunctionalInterface
public interface ActionBD {
    void executer() throws SQLException;
}
