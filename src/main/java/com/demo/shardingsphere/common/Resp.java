package com.demo.shardingsphere.common;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.io.Serializable;

@Setter
@Getter
public class Resp<T> implements Serializable {
    //是否成功
    private Boolean success;
    //状态码
    private int code;
    //提示信息
    private String msg;
    //数据
    private T data;

    public Resp() {
    }

    //自定义返回结果的构造方法
    public static Resp ok(Object data) {
        return ok("", data);
    }

    //自定义返回结果的构造方法
    public static Resp ok(String msg, Object data) {
        Resp r = new Resp();
        r.success = true;
        r.code = HttpStatus.OK.value();
        r.msg = msg;
        r.data = data;
        return r;
    }

    public static Resp fail(String msg){
        return fail(msg, HttpStatus.BAD_REQUEST);
    }

    public static Resp fail(final String msg, @NonNull final HttpStatus status){
        Resp r = new Resp();
        r.success = false;
        r.code = status.value();
        r.msg = msg;
        r.data = "";
        return r;
    }
}
