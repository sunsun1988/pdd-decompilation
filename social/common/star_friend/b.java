package com.xunmeng.pinduoduo.social.common.star_friend;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static <T extends FriendInfo> boolean a(String str, List<T> list) {
        if (list != null && !list.isEmpty() && str != null && !TextUtils.isEmpty(str)) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (friendInfo != null && !TextUtils.isEmpty(friendInfo.getScid()) && l.R(str, friendInfo.getScid())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.util.List<com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity> r3, java.lang.String r4) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "removeOneStarFriend:deletedScid="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StarFriendCommonUtils"
            java.lang.String r2 = "0"
            com.tencent.mars.xlog.PLog.logI(r1, r0, r2)
            if (r3 == 0) goto L49
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L49
            if (r4 == 0) goto L49
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L49
            java.util.Iterator r3 = com.xunmeng.pinduoduo.aop_defensor.l.V(r3)
        L2c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r0 = r3.next()
            com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity r0 = (com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity) r0
            if (r0 == 0) goto L44
            java.lang.String r0 = r0.getScid()
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r4, r0)
            if (r0 == 0) goto L2c
        L44:
            r4 = 1
            r3.remove()
            goto L4a
        L49:
            r4 = 0
        L4a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r0 = "removeOneStarFriend:isChanged="
            r3.append(r0)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.mars.xlog.PLog.logI(r1, r3, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.social.common.star_friend.b.b(java.util.List, java.lang.String):boolean");
    }

    public static List<StarFriendEntity> c(List<StarFriendEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                StarFriendEntity starFriendEntity = (StarFriendEntity) V.next();
                if (starFriendEntity != null && !starFriendEntity.getUnReadBroadcastSnSet().isEmpty()) {
                    arrayList.add(starFriendEntity);
                }
            }
        }
        return arrayList;
    }

    public static void d(int i) {
        if (i != 10002) {
            MessageCenter.getInstance().send(new Message0("PDDMomentsDelayRefreshOnShareSucc"));
        }
    }
}
