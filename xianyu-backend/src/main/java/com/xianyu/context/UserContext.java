package com.xianyu.context;

public class UserContext {

    private static final ThreadLocal<UserInfo> USER_INFO = new ThreadLocal<>();

    public static void setUserInfo(UserInfo userInfo) {
        USER_INFO.set(userInfo);
    }

    public static UserInfo getUserInfo() {
        return USER_INFO.get();
    }

    public static Integer getUserId() {
        UserInfo userInfo = USER_INFO.get();
        return userInfo != null ? userInfo.getUserId() : null;
    }

    public static String getUsername() {
        UserInfo userInfo = USER_INFO.get();
        return userInfo != null ? userInfo.getUsername() : null;
    }

    public static Boolean getIsAdmin() {
        UserInfo userInfo = USER_INFO.get();
        return userInfo != null ? userInfo.getIsAdmin() : false;
    }

    public static void clear() {
        USER_INFO.remove();
    }

    public static class UserInfo {
        private Integer userId;
        private String username;
        private Boolean isAdmin;

        public UserInfo() {
        }

        public UserInfo(Integer userId, String username, Boolean isAdmin) {
            this.userId = userId;
            this.username = username;
            this.isAdmin = isAdmin;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public Boolean getIsAdmin() {
            return isAdmin;
        }

        public void setIsAdmin(Boolean admin) {
            isAdmin = admin;
        }
    }
}
