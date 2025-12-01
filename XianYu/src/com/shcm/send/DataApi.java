package com.shcm.send;

import java.util.List;
import com.shcm.bean.ReplyBean;
import com.shcm.bean.SendStateBean;

public class DataApi {
    private static String sDataUrl;
    private static String account;
    private static String authkey;

    public static void initialzeAccount(String sDataUrl, String account, String authkey) {
        DataApi.sDataUrl = sDataUrl;
        DataApi.account = account;
        DataApi.authkey = authkey;
    }

    public static List<SendStateBean> getSendState() {
        // 这里应该实现获取发送状态报告的逻辑
        return null;
    }

    public static List<ReplyBean> getReply() {
        // 这里应该实现获取回复信息的逻辑
        return null;
    }
}