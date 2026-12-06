package org.example.softwarearchitectureexamples.mapper;

import com.mybatisflex.core.BaseMapper;
import com.mybatisflex.core.query.QueryChain;
import com.mybatisflex.core.row.Db;
import com.mybatisflex.core.row.Row;
import com.mybatisflex.core.row.RowUtil;
import org.apache.ibatis.annotations.Mapper;
import org.example.softwarearchitectureexamples.entity.Address;
import org.example.softwarearchitectureexamples.entity.table.AddressTableDef;

import java.util.List;

@Mapper
public interface AddressMapper extends BaseMapper<Address> {
    // select * from address a where a.user_id=60042316193856;
//    default List<Address> findByUserId(long uid) {
//        var sql = """
//                select * from address a where a.user_id=?;
//                """;
//        List<Row> rows = Db.selectListBySql(sql, uid);
//        return RowUtil.toEntityList(rows, Address.class);
//    }

    default List<Address> findByUserId(long uid) {
        return QueryChain.of(this)
                .select(AddressTableDef.ADDRESS.DEFAULT_COLUMNS)
                .from(AddressTableDef.ADDRESS)
                .where(AddressTableDef.ADDRESS.USER_ID.eq(uid))
                .list();
    }
}
