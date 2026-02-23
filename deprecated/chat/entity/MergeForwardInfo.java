package com.xunmeng.pinduoduo.deprecated.chat.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MergeForwardInfo implements BaseInfo {
    private List<LstMessage> msg_list;
    private String title;
    private List<UserInfo> user_list;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class MallServiceInfo {
        public String avatar;
        public String nickname;
        public String uid;
    }

    public static UserInfo getUserInfoByUid(String str, List<UserInfo> list) {
        if (list != null && l.u(list) != 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                UserInfo userInfo = (UserInfo) V.next();
                if (TextUtils.equals(userInfo.uid, str)) {
                    return userInfo;
                }
            }
        }
        return null;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class UserInfo {
        public String avatar;
        public List<MallServiceInfo> cs_list;
        private String host_id;
        public String nickname;
        public String uid;
        private String user_type;

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public void setCs_list(List<MallServiceInfo> list) {
            this.cs_list = list;
        }

        public void setNickname(String str) {
            this.nickname = str;
        }

        public void setUid(String str) {
            this.uid = str;
        }

        public String getAvatar() {
            return this.avatar;
        }

        public List<MallServiceInfo> getCs_list() {
            return this.cs_list;
        }

        public String getNickname() {
            return this.nickname;
        }

        public String getUid() {
            return this.uid;
        }
    }

    public void setMsg_list(List<LstMessage> list) {
        this.msg_list = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUser_list(List<UserInfo> list) {
        this.user_list = list;
    }

    public List<LstMessage> getMsg_list() {
        return this.msg_list;
    }

    public String getTitle() {
        return this.title;
    }

    public List<UserInfo> getUser_list() {
        return this.user_list;
    }
}
