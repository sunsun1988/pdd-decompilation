package com.xunmeng.pinduoduo.timeline.b;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ax {
    public static boolean a(JSONObject jSONObject) {
        if (jSONObject.optBoolean("has_identity_card")) {
            return false;
        }
        if (!TextUtils.isEmpty(jSONObject.optString(LiveChatRichSpan.CONTENT_TYPE_NICKNAME)) && !TextUtils.isEmpty(jSONObject.optString("avatar")) && jSONObject.optInt("gender", 0) != 0 && !TextUtils.isEmpty(jSONObject.optString("personalized_signature")) && jSONObject.opt("address") != null) {
            return false;
        }
        return true;
    }

    public static void b(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_timeline").f();
        f.putBoolean("app_timeline_profile_popup_checked_" + str, true);
    }

    public static boolean c(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_timeline").f();
        if (!com.xunmeng.pinduoduo.timeline.extension.b.b.a(str)) {
            return false;
        }
        if (f.getBoolean("app_timeline_profile_popup_checked_" + str, false)) {
            return false;
        }
        return true;
    }
}
