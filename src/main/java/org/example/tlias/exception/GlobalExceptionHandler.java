package org.example.tlias.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/// 全局异常处理
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(Exception.class)
        public com.itheima.pojo.Result handle(Exception e) {
            log.error("程序出错");
            e.printStackTrace();
            return com.itheima.pojo.Result.error("服务器异常");
        }

}
