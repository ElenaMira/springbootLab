package cn.iocoder.boot.springsecurity.core;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserTypeEnum {
    /**
     *  用户类型
     */
    private Integer value;

    /**
     *  用户类型名称
     */
    private String name;

    MEMBER(1,"管理员"),
    MEMBER(2,"用户");

    public static final

}
