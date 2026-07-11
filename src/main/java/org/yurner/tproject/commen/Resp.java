package org.yurner.tproject.commen;

import lombok.Data;

/**
 * 封装响应结果的类
 */
@Data
public class Resp {
    // 状态码
    private Integer code;
    // 提示信息
    private String message;
    // 返回数据
    private Object data;
}
