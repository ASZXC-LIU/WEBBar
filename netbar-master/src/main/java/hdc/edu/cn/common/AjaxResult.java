package hdc.edu.cn.common;

import hdc.edu.cn.utils.StringUtils;

import java.util.HashMap;
import java.util.Objects;

/**
 * 操作消息提醒
 */
public class AjaxResult extends HashMap<String, Object> {
    private static final long serialVersionUID = 1L;
    public static final String CODE_TAG = "code"; //状态码
    public static final String MSG_TAG = "msg"; //返回内容
    public static final String DATA_TAG = "data"; //数据对象

    /**
     * 初始化一个新创建的AjaxResult对象，表示一个空消息
     */
    public AjaxResult() {
    }

    /**
     * 初始化一个新创建的AjaxResult对象
     *
     * @param code
     * @param msg
     */
    public AjaxResult(int code, String msg) {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
    }

    /**
     * 初始化一个新创建的AjaxResult对象
     *
     * @param code
     * @param msg
     * @param data
     */
    public AjaxResult(int code, String msg, Object data) {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
        if (StringUtils.isNotNull(data)) {
            super.put(DATA_TAG, data);
        }
    }

    /**
     * 返回成功消息
     * @param msg
     * @param data
     * @return
     */
    public static AjaxResult success(String msg, Object data) {
        return new AjaxResult(HttpStatus.SUCCESS, msg, data);
    }

    /**
     * 返回成功消息，消息内容固定，数据对象自定
     * @param data
     * @return
     */
    public static AjaxResult success(Object data) {
        return AjaxResult.success("操作成功", data);
    }

    /**
     * 返回成功消息，消息内容自定，数据对象为空
     * @param msg
     * @return
     */
    public static AjaxResult success(String msg) {
        return AjaxResult.success(msg, null);
    }

    /**
     * 返回成功消息，消息内容固定，数据对象为空
     * @return
     */
    public static AjaxResult success() {
        return AjaxResult.success("操作成功");
    }

    /**
     * 返回错误消息 （数据对象为空）
     * @param code
     * @param msg
     * @return
     */
    public static AjaxResult error(int code,String msg){
        return new AjaxResult(code,msg,null);
    }

    /**
     * 返回错误消息
     * @param msg
     * @param data
     * @return
     */
    public static AjaxResult error(String msg,Object data){
        return new AjaxResult(HttpStatus.ERROR,msg,data);
    }

    /**
     * 返回错误消息
     * @param msg
     * @return
     */
    public static AjaxResult error(String msg){
        return AjaxResult.error(msg,null);
    }

    /**
     * 返回错误消息
     * @return
     */
    public static AjaxResult error(){
        return AjaxResult.error("操作失败");
    }

    /**
     * 返回警告消息
     * @param msg
     * @param data
     * @return
     */
    public static AjaxResult warn(String msg,Object data){
        return new AjaxResult(HttpStatus.WARN,msg,data);
    }

    /**
     * 返回警告消息
     * @param msg
     * @return
     */
    public static AjaxResult warn(String msg){
        return AjaxResult.warn(msg,null);
    }

    /**
     * 是否为成功消息
     * @return
     */
    public boolean isSuccess(){
        return Objects.equals(HttpStatus.SUCCESS,this.get(CODE_TAG));
    }
    /**
     * 是否为错误消息
     * @return
     */
    public boolean isError(){
        return Objects.equals(HttpStatus.ERROR,this.get(CODE_TAG));
    }
    /**
     * 是否为警告消息
     * @return
     */
    public boolean isWarn(){
        return Objects.equals(HttpStatus.WARN,this.get(CODE_TAG));
    }

    /**
     * 方便链式调用
     * @param key 键
     * @param value 值
     * @return
     */
    @Override
    public AjaxResult put(String key,Object value){
        super.put(key,value);
        return this;
    }
}
