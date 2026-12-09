package com.atguigu.daijia.common.util;

import jakarta.servlet.http.HttpServletRequest;

import java.io.BufferedReader;

/**
 * @author wdc。
 * @date 2026/12/7 14:20。
 */
public class RequestUtils {
    /**
     * 读取请求体中的原始字符串（JSON/XML/文本）
     */
    public static String readData(HttpServletRequest request) {
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = null;
        try {
            reader = request.getReader();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        } catch (Exception e) {
            // 记录日志，可根据项目情况替换
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return sb.toString();
    }
}
