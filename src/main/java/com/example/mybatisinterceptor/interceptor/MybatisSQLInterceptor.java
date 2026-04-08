package com.example.mybatisinterceptor.interceptor;

import org.apache.ibatis.cache.CacheKey;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Signature;
import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.RowBounds;
import org.springframework.beans.factory.annotation.Value;
import org.apache.ibatis.executor.Executor;

import java.lang.reflect.InvocationTargetException;

@Intercepts({
        @Signature(type = Executor.class, method = "update",
                args = {MappedStatement.class, Object.class}),
        @Signature(type = Executor.class, method = "query",
                args = {MappedStatement.class, Object.class, RowBounds.class, ResultHandler.class}),
        @Signature(type = Executor.class, method = "query",
                args = {MappedStatement.class, Object.class, RowBounds.class, ResultHandler.class, CacheKey.class, BoundSql.class})
})
public class MybatisSQLInterceptor implements Interceptor {
    @Value("${app.sqlLog}")
    private boolean printSQL;

    @Override
    public Object intercept(Invocation invocation) throws Exception {
        // 拦截的三个方法，第一个参数都是 MappedStatement，第二个参数都是 Object
        MappedStatement mappedStatement = (MappedStatement) invocation.getArgs()[0];
        Object parameter = invocation.getArgs()[1];

        BoundSql boundSql = mappedStatement.getBoundSql(parameter);
        String sql = boundSql.getSql();

        Object result;
        try {
            result = invocation.proceed();
            if (printSQL) {
                // 打印 sql
            }
        } catch (Exception e) {
            throw e;
        }
        return result;
    }
}