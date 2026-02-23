package com.xunmeng.pinduoduo.timeline.momentchat.c;

import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.momentchat.entity.MomentsChatUserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m {
    public static List<FriendInfo> a(List<MomentsChatUserInfo> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MomentsChatUserInfo momentsChatUserInfo = (MomentsChatUserInfo) V.next();
            if (momentsChatUserInfo != null) {
                arrayList.add(momentsChatUserInfo.convertToFriendInfo());
            }
        }
        return arrayList;
    }
}
