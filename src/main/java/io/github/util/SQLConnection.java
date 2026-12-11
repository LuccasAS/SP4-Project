package io.github.util;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.*;

public class SQLConnection {
    private final String username;
    private final String password;
    private final String url;
    private final HikariConfig config = new HikariConfig();
    private HikariDataSource ds;

    public SQLConnection(String username, String password, String instanceConnectionName, String database, int poolSize) {
        this.username = username;
        this.password = password;
        this.url = "jdbc:mysql:///" + database
                + "?cloudSqlInstance=" + instanceConnectionName
                + "&socketFactory=com.google.cloud.sql.mysql.SocketFactory";
        setup(poolSize);
    }


    private void setup(int poolsize) {
        config.setJdbcUrl(url);
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");

        config.setUsername(username);
        config.setPassword(password);
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        config.addDataSourceProperty("characterEncoding", "utf8");
        config.addDataSourceProperty("useUnicode", "true");

        config.setMaximumPoolSize(poolsize);
        config.setLeakDetectionThreshold(30000);
        config.setAutoCommit(true);
        ds = new HikariDataSource(config);
    }

    public Connection getConnection() {
        try {
            return ds.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void disable() {
        ds.close();
    }

    public void closeAll(Statement stmt, ResultSet resultSet, Connection con) {
        try {
            if (resultSet != null)
                resultSet.close();
        } catch (SQLException ignored) {
        }
        try {
            if (stmt != null)
                stmt.close();
        } catch (SQLException ignored) {
        }
        try {
            if (con != null)
                con.close();
        } catch (SQLException ignored) {
        }
    }


    public void execute(String sqlString, Object... args) {
        Connection con = this.getConnection();
        if (con == null) return;
        PreparedStatement statement = null;
        try {
            statement = con.prepareStatement(sqlString);
            setArgs(statement, args);
            statement.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeAll(statement, null, con);
        }
    }

    public int insert(String sqlString, Object... args) {
        Connection con = this.getConnection();
        if (con == null) return -1;
        PreparedStatement statement = null;
        ResultSet keys = null;
        try {
            statement = con.prepareStatement(sqlString, Statement.RETURN_GENERATED_KEYS);
            setArgs(statement, args);
            statement.executeUpdate();
            keys = statement.getGeneratedKeys();
            if (keys.next()) {
                return keys.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeAll(statement, keys, con);
        }
        return -1;
    }

    public void query(String sqlString, RowCallbackHandler rowCallbackHandler, Object... args) {
        Connection con = this.getConnection();
        if (con == null) return;
        PreparedStatement statement = null;
        ResultSet rs = null;
        try {
            statement = con.prepareStatement(sqlString);
            setArgs(statement, args);
            rs = statement.executeQuery();
            while (rs.next()) {
                rowCallbackHandler.processRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            this.closeAll(statement, rs, con);
        }
    }

    private void setArgs(PreparedStatement statement, Object... args) throws SQLException {
        for (int i = 1; i <= args.length; i++) {
            statement.setObject(i, args[i - 1]);
        }
    }
}