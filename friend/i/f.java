package com.xunmeng.pinduoduo.friend.i;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    private static boolean i(FriendInfo friendInfo) {
        return friendInfo == null || friendInfo.getFriendShipStatus() != 5;
    }

    public static void c(List<FriendInfo> list, int i) {
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (friendInfo != null) {
                    friendInfo.setFriendType(i);
                }
            }
        }
    }

    public static JSONObject f(FriendInfo friendInfo, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("other_scid", friendInfo.getScid());
            jSONObject.put("display_name", friendInfo.getDisplayName());
            jSONObject.put("avatar", friendInfo.getAvatar());
            jSONObject.put("rela_type", friendInfo.getRelaType());
            jSONObject.put("is_friend", z);
            jSONObject.put("pmkt", friendInfo.getPmkt());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject;
    }

    public static JSONObject g(FriendInfo friendInfo, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("other_scid", friendInfo.getScid());
            jSONObject.put("display_name", friendInfo.getDisplayName());
            jSONObject.put("avatar", friendInfo.getAvatar());
            jSONObject.put("rela_type", friendInfo.getRelaType());
            jSONObject.put("soc_from", str);
            jSONObject.put("pmkt", friendInfo.getPmkt());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject;
    }

    public static boolean h(FriendInfo friendInfo) {
        if (friendInfo != null && !TextUtils.isEmpty(friendInfo.getScid())) {
            return false;
        }
        return true;
    }

    public static void a(List<FriendInfo> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            FriendInfo friendInfo = (FriendInfo) V.next();
            if (friendInfo == null || TextUtils.isEmpty(friendInfo.getScid()) || TextUtils.isEmpty(friendInfo.getAvatar()) || TextUtils.isEmpty(friendInfo.getDisplayName())) {
                V.remove();
            }
        }
    }

    public static void b(List<FriendInfo> list) {
        CollectionUtils.removeNull(list);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            if (i((FriendInfo) V.next())) {
                V.remove();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073wy", "0");
            }
        }
    }

    public static void d(List<FriendInfo> list) {
        CollectionUtils.removeNull(list);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            ((FriendInfo) V.next()).setFriendShipStatus(5);
        }
    }

    public static boolean e(List<FriendInfo> list, List<FriendInfo> list2) {
        CollectionUtils.removeNull(list);
        CollectionUtils.removeNull(list2);
        if (list == null || list2 == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) != com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
            return false;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            if (!list.equals(list2)) {
                return false;
            }
        }
        return true;
    }
}
