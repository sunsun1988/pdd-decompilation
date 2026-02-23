package com.xunmeng.pinduoduo.category.e;

import android.net.Uri;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.r;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(Map<String, String> map, Map<String, String> map2) {
        if (map != null && map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    l.I(map, key, value);
                }
            }
        }
    }

    public static void b(Map<String, String> map, String str, String str2) {
        if (map != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            l.I(map, str, str2);
        }
    }

    public static String d(String str, String str2, String str3, String str4) {
        JSONObject jSONObject;
        boolean isEmpty = TextUtils.isEmpty(str3);
        String str5 = com.pushsdk.a.d;
        if (isEmpty) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072PY", "0");
            return com.pushsdk.a.d;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (TextUtils.isEmpty(str)) {
                str = com.pushsdk.a.d;
            }
            String path = Uri.parse(str3).getPath();
            Map<String, String> b = r.b(str3);
            jSONObject2.put("title", str);
            jSONObject2.put("type", 4);
            jSONObject2.put("thumb_url", str4);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("link_url", str3);
            jSONObject2.put("extra", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("show_create_group", true);
            jSONObject4.put("type", 8);
            if (b != null) {
                jSONObject = new JSONObject(b);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("msg_type", "page_share");
            jSONObject.put("path", path);
            jSONObject.put("title", str);
            jSONObject.put("description", str2);
            jSONObject.put("thumb_url", str4);
            jSONObject.put("link_url", str3);
            jSONObject4.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject);
            jSONObject2.put("pxq_friends_info", jSONObject4);
        } catch (Exception e) {
            String s = l.s(e);
            if (s != null) {
                str5 = s;
            }
            c.b(204, str5, null, null);
        }
        return jSONObject2.toString();
    }

    public static int c(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] v = ((StaggeredGridLayoutManager) layoutManager).v(null);
            return Math.max(l.b(v, 0), l.b(v, v.length - 1));
        }
        return -1;
    }
}
