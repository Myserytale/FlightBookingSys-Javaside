package org.example.utils;

import org.hibernate.dialect.DatabaseVersion;
import org.hibernate.dialect.Dialect;
import org.hibernate.dialect.identity.IdentityColumnSupport;
import org.hibernate.dialect.identity.IdentityColumnSupportImpl;
import org.hibernate.dialect.pagination.LimitHandler;
import org.hibernate.dialect.pagination.LimitOffsetLimitHandler;
import org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import org.hibernate.type.SqlTypes;

import java.sql.Types;
import java.util.HashMap;
import java.util.Map;

public class SQLiteDialect extends Dialect {
    private final Map<Integer, String> sqlTypeToSqlTypeNameMap = new HashMap<>();

    public SQLiteDialect() {
        this(DatabaseVersion.make(3, 0));
        registerColumnType(SqlTypes.INTEGER, "integer");
        registerColumnType(SqlTypes.TINYINT, "tinyint");
        registerColumnType(SqlTypes.SMALLINT, "smallint");
        registerColumnType(SqlTypes.BIGINT, "bigint");
        registerColumnType(SqlTypes.FLOAT, "float");
        registerColumnType(SqlTypes.REAL, "real");
        registerColumnType(SqlTypes.DOUBLE, "double");
        registerColumnType(SqlTypes.NUMERIC, "numeric");
        registerColumnType(SqlTypes.DECIMAL, "decimal");
        registerColumnType(SqlTypes.CHAR, "char");
        registerColumnType(SqlTypes.VARCHAR, "varchar");
        registerColumnType(SqlTypes.LONGVARCHAR, "longvarchar");
        registerColumnType(SqlTypes.DATE, "date");
        registerColumnType(SqlTypes.TIME, "time");
        registerColumnType(SqlTypes.TIMESTAMP, "timestamp");
        registerColumnType(SqlTypes.BINARY, "blob");
        registerColumnType(SqlTypes.VARBINARY, "blob");
        registerColumnType(SqlTypes.LONGVARBINARY, "blob");
        registerColumnType(SqlTypes.BLOB, "blob");
        registerColumnType(SqlTypes.CLOB, "clob");
        registerColumnType(SqlTypes.BOOLEAN, "boolean");
    }

    public SQLiteDialect(DatabaseVersion version) {
        super(version);
    }

    protected void registerColumnType(int code, String name) {
        sqlTypeToSqlTypeNameMap.put(code, name);
    }

    // Remove @Override annotation as this method doesn't override anything in the parent class
    public String getTypeName(int code) {
        return sqlTypeToSqlTypeNameMap.get(code);
    }

    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return new SQLiteIdentityColumnSupport();
    }

    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return true;
    }

    @Override
    public boolean supportsCascadeDelete() {
        return false;
    }

    @Override
    public LimitHandler getLimitHandler() {
        return new LimitOffsetLimitHandler();
    }

    public static class SQLiteIdentityColumnSupport extends IdentityColumnSupportImpl {
        @Override
        public boolean supportsIdentityColumns() {
            return true;
        }

        @Override
        public String getIdentitySelectString(String table, String column, int type) {
            return "select last_insert_rowid()";
        }

        @Override
        public String getIdentityColumnString(int type) {
            return "integer";
        }
    }
}