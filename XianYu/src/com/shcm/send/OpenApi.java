package com.shcm.send;

import java.util.List;
import com.shcm.bean.BalanceResultBean;
import com.shcm.bean.SendResultBean;

public class OpenApi {
    private static String sOpenUrl;
    private static String account;
    private static String authkey;
    private static int cgid;
    private static int csid;

    public static void initialzeAccount(String sOpenUrl, String account, String authkey, int cgid, int csid) {
        OpenApi.sOpenUrl = sOpenUrl;
        OpenApi.account = account;
        OpenApi.authkey = authkey;
        OpenApi.cgid = cgid;
        OpenApi.csid = csid;
    }

    public static BalanceResultBean getBalance() {
        // 这里应该实现获取帐户余额的逻辑
        BalanceResultBean br = new BalanceResultBean();
        br.setResult(1);
        br.setRemain(100);
        return br;
    }

    public static String updateKey() {
        // 这里应该实现更新接口密钥的逻辑
        return "new_auth_key";
    }

    public static List<SendResultBean> sendOnce(String mobile, String content, int cgid, int csid, String extend) throws Exception {
        // 这里应该实现发送短信的逻辑
        return null;
    }

    public static List<SendResultBean> sendOnce(String[] mobiles, String content, int cgid, int csid, String extend) throws Exception {
        // 这里应该实现发送短信的逻辑
        return null;
    }

    public static List<SendResultBean> sendBatch(String mobile, String content, int cgid, int csid, String extend) throws Exception {
        // 这里应该实现发送短信的逻辑
        return null;
    }

    public static List<SendResultBean> sendBatch(String[] mobiles, String[] contents, int cgid, int csid, String extend) throws Exception {
        // 这里应该实现发送短信的逻辑
        return null;
    }

    public static List<SendResultBean> sendParam(String mobile, String content, String[] params, int cgid, int csid, String extend) throws Exception {
        // 这里应该实现发送短信的逻辑
        return null;
    }

    public static List<SendResultBean> sendParam(String[] mobiles, String content, String[] params, int cgid, int csid, String extend) throws Exception {
        // 这里应该实现发送短信的逻辑
        return null;
    }
}