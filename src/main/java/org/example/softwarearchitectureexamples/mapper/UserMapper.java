package org.example.softwarearchitectureexamples.mapper;

import com.mybatisflex.core.BaseMapper;
import com.mybatisflex.core.query.QueryChain;
import org.apache.ibatis.annotations.Mapper;
import org.example.softwarearchitectureexamples.entity.User;
import org.example.softwarearchitectureexamples.entity.table.UserTableDef;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    default User findByAccount(String account) {
        return QueryChain.of(this)
                .select(UserTableDef.USER.DEFAULT_COLUMNS)
                .from(UserTableDef.USER)
                .where(UserTableDef.USER.ACCOUNT.eq(account))
                .one();
    }
}
