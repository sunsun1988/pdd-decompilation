package com.xunmeng.pinduoduo.chat.daren.userinfo.http.bean;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.daren.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class UserInfoResponse {
    public String error_code;
    public String error_msg;
    public List<UserInfoVO> result;
    public boolean success;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class ExtraInfo {
        public boolean silence_state;
        public int tag_type;

        public ExtraInfo() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class UserInfoVO {
        public String avatar;
        public ExtraInfo extra_info;
        public String nickname;
        public String uid;

        public UserInfoVO() {
        }
    }

    public static List<UserInfo> convertToUserInfo(List<UserInfoVO> list) {
        boolean z;
        if (list != null && l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                UserInfoVO userInfoVO = (UserInfoVO) V.next();
                UserInfo userInfo = new UserInfo();
                userInfo.setUid(userInfoVO.uid);
                userInfo.setAvatar(userInfoVO.avatar);
                userInfo.setNickname(userInfoVO.nickname);
                int i = 0;
                if (userInfoVO.extra_info != null && userInfoVO.extra_info.silence_state) {
                    z = true;
                } else {
                    z = false;
                }
                userInfo.setSilenceState(z);
                if (userInfoVO.extra_info != null) {
                    i = userInfoVO.extra_info.tag_type;
                }
                userInfo.setTagType(i);
                arrayList.add(userInfo);
            }
            return arrayList;
        }
        return new ArrayList();
    }
}
