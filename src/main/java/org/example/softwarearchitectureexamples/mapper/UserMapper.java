package org.example.softwarearchitectureexamples.mapper;

import com.mybatisflex.core.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.softwarearchitectureexamples.entity.User;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
