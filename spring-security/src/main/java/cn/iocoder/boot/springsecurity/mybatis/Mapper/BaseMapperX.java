package cn.iocoder.boot.springsecurity.mybatis.Mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.fasterxml.jackson.databind.ser.Serializers;
import com.github.yulichang.base.MPJBaseMapper;

/**
 * @author xiaosheng
 */
public interface BaseMapperX<T> extends MPJBaseMapper<T> {

    default T selectOne(SFunction<T, ?> field, Object value) {
        return selectOne(new LambdaQueryWrapper<T>().eq(field,value));
    }
}
