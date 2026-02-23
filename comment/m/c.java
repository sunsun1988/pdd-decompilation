package com.xunmeng.pinduoduo.comment.m;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static final String h = "c";
    private HashMap<String, String> i;
    private HashMap<String, String> j;
    private HashMap<String, Boolean> k;
    private final Map<String, String> l;

    public void g() {
        this.i = null;
        this.j = null;
        this.k = null;
    }

    private String o(String str) {
        HashMap<String, String> hashMap = this.i;
        if (hashMap != null && hashMap.containsKey(str)) {
            return (String) l.L(this.i, str);
        }
        if (this.l.containsKey(str)) {
            return (String) l.h(this.l, str);
        }
        return null;
    }

    private boolean p(String str) {
        if (this.k == null) {
            this.k = new HashMap<>();
        }
        Boolean bool = (Boolean) l.L(this.k, str);
        if (bool != null && p.g(bool)) {
            return true;
        }
        return false;
    }

    public void a(String str) {
        String str2 = h;
        Logger.logD(str2, "parseTrackInfo:" + str, "0");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("edit_track_map");
            if (optJSONObject != null) {
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("page_state");
                JSONObject optJSONObject3 = optJSONObject.optJSONObject("edit_biz");
                this.i = JSONFormatUtils.json2Map(optJSONObject2);
                this.j = JSONFormatUtils.json2Map(optJSONObject3);
            }
        } catch (Exception e) {
            Logger.e(h, e);
        }
    }

    public void b(EventTrackSafetyUtils.Builder builder, String str) {
        HashMap<String, String> hashMap;
        if (builder != null && (hashMap = this.i) != null) {
            builder.pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a((String) l.L(hashMap, str))).impr().track();
            if (this.k == null) {
                this.k = new HashMap<>();
            }
            l.K(this.k, str, true);
        }
    }

    public void c(Context context, String str, List<Pair<String, String>> list) {
        if (context != null && this.i != null && list != null && l.u(list) >= 2 && l.y(list, 0) != null && l.y(list, 1) != null) {
            String o = o(str);
            if (TextUtils.isEmpty(o)) {
                return;
            }
            if (this.i.containsKey(str)) {
                m(context).appendSafely((String) ((Pair) l.y(list, 0)).first, (String) ((Pair) l.y(list, 0)).second).appendSafely((String) ((Pair) l.y(list, 1)).first, (String) ((Pair) l.y(list, 1)).second).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(o)).click().track();
            } else if (this.l.containsKey(str)) {
                n(context).appendSafely((String) ((Pair) l.y(list, 0)).first, (String) ((Pair) l.y(list, 0)).second).appendSafely((String) ((Pair) l.y(list, 1)).first, (String) ((Pair) l.y(list, 1)).second).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(o)).click().track();
            }
        }
    }

    public void d(Context context, String str) {
        if (this.i != null && context != null) {
            String o = o(str);
            if (TextUtils.isEmpty(o)) {
                return;
            }
            if (this.i.containsKey(str)) {
                m(context).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(o)).click().track();
            } else if (this.l.containsKey(str)) {
                n(context).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(o)).click().track();
            }
        }
    }

    public void e(Context context, String str) {
        HashMap<String, String> hashMap = this.i;
        if (hashMap == null || context == null || TextUtils.isEmpty((String) l.L(hashMap, str)) || p(str)) {
            return;
        }
        b(m(context), str);
    }

    public void f(Context context, String str, boolean z) {
        HashMap<String, String> hashMap = this.i;
        if (hashMap == null || context == null || TextUtils.isEmpty((String) l.L(hashMap, str))) {
            return;
        }
        if (p(str) && !z) {
            return;
        }
        b(m(context), str);
    }

    public c() {
        HashMap hashMap = new HashMap(16);
        this.l = hashMap;
        l.I(hashMap, "video_edit_page_sn", "28799");
        l.I(hashMap, "video_edit_music_library_play_click", "1034199");
        l.I(hashMap, "video_edit_music_library_play_impr", "1034199");
        l.I(hashMap, "video_edit_music_library_play_status", "1588921");
        l.I(hashMap, "video_edit_music_library_use_click", "1034200");
        l.I(hashMap, "video_edit_music_library_label_click", "1034196");
        l.I(hashMap, "video_edit_music_library_label_impr", "1034196");
        l.I(hashMap, "video_edit_music_library_search_click", "1076256");
    }

    private EventTrackSafetyUtils.Builder m(Context context) {
        String str;
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(context);
        HashMap<String, String> hashMap = this.i;
        if (hashMap != null) {
            str = (String) l.L(hashMap, "video_edit_page_sn");
        } else {
            str = com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.Builder appendSafely = with.appendSafely("page_sn", str);
        HashMap<String, String> hashMap2 = this.j;
        if (hashMap2 != null) {
            for (String str2 : hashMap2.keySet()) {
                appendSafely.appendSafely(str2, (String) l.L(this.j, str2));
            }
        }
        return appendSafely;
    }

    private EventTrackSafetyUtils.Builder n(Context context) {
        EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(context).appendSafely("page_sn", (String) l.h(this.l, "video_edit_page_sn"));
        HashMap<String, String> hashMap = this.j;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                appendSafely.appendSafely(str, (String) l.L(this.j, str));
            }
        }
        return appendSafely;
    }
}
