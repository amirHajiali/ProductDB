package mft.model.da;

import java.sql.SQLException;

public class Connection {
public Connection getConnection() throws SQLException {
Connection connection = getConnection("jdbc:@localhost:1521","java","Amir");
return Connection;
}
}
