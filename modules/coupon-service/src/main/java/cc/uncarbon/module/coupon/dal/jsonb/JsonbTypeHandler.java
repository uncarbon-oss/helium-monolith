package cc.uncarbon.module.coupon.dal.jsonb;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedJdbcTypes;
import org.apache.ibatis.type.MappedTypes;
import org.postgresql.util.PGobject;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * jsonb 列与 String 互转的 TypeHandler
 * <p>仅用于只读快照类字段（rule_snapshot、pricing_trace、payload 等），写库时以 jsonb 类型绑定，避免 PG 报
 * "column is of type jsonb but expression is of type character varying"；非 PG 驱动（如 MySQL json 列）退化为普通字符串绑定</p>
 */
@MappedTypes(String.class)
@MappedJdbcTypes(JdbcType.OTHER)
public class JsonbTypeHandler extends BaseTypeHandler<String> {

    private static final String PG_JSONB_TYPE = "jsonb";

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, String parameter, JdbcType jdbcType) throws SQLException {
        try {
            PGobject jsonObject = new PGobject();
            jsonObject.setType(PG_JSONB_TYPE);
            jsonObject.setValue(parameter);
            ps.setObject(i, jsonObject);
        } catch (NoClassDefFoundError e) {
            // 类路径上没有 PG 驱动时，按普通字符串绑定
            ps.setString(i, parameter);
        }
    }

    @Override
    public String getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return rs.getString(columnName);
    }

    @Override
    public String getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        return rs.getString(columnIndex);
    }

    @Override
    public String getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return cs.getString(columnIndex);
    }

}
