package com.cowave.zoo.framework.support.mybatis.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.cowave.zoo.framework.access.Access;
import org.apache.ibatis.reflection.MetaObject;

import java.util.Date;

/**
 * @author shanhuiming
 */
public class AccessMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        // 创建人/创建时间为空时，从当前上下文获取
        String operator = Access.userAccount();
        Date time = Access.accessTime();
        strictInsertFill(metaObject, "createBy", String.class, operator);
        strictInsertFill(metaObject, "createTime", Date.class, time);
        // 更新人/更新时间为空时，使用创建人/创建时间
        Object createBy = getFieldValByName("createBy", metaObject);
        Object createTime = getFieldValByName("createTime", metaObject);
        String updateBy = createBy instanceof String account ? account : operator;
        Date updateTime = createTime instanceof Date timestamp ? timestamp : time;
        strictInsertFill(metaObject, "updateBy", String.class, updateBy);
        strictInsertFill(metaObject, "updateTime", Date.class, updateTime);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        strictUpdateFill(metaObject, "updateBy", String.class, Access.userAccount());
        strictUpdateFill(metaObject, "updateTime", Date.class, Access.accessTime());
    }
}
