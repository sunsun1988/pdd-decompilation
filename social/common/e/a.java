package com.xunmeng.pinduoduo.social.common.e;

import android.text.TextUtils;
import android.util.Log;
import com.android.efix.d;
import com.android.efix.e;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.k;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21809a;
    public static a b = new a();
    private JSONObject v;

    public int c() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23277);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("quoter_user_page_size")) > 0) {
            return optInt;
        }
        return 201;
    }

    public int d() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23278);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_limit")) > 0) {
            return optInt;
        }
        return 10;
    }

    public int e() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23280);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_request_retry_limit")) > 0) {
            return optInt;
        }
        return 5;
    }

    public int f() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23283);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_comment_limit")) > 0) {
            return optInt;
        }
        return 201;
    }

    public int g() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23284);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_comment_page_size")) > 0) {
            return optInt;
        }
        return 201;
    }

    public int h() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23287);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("quoter_detail_limit")) > 0) {
            return optInt;
        }
        return 201;
    }

    public int i() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23289);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_detail_comment_page_size")) > 0) {
            return optInt;
        }
        return 201;
    }

    public int j() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23290);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_interaction_limit")) > 0) {
            return optInt;
        }
        return 20;
    }

    public int k() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23294);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_detail_load_more_comment_limit")) > 0) {
            return optInt;
        }
        return 50;
    }

    public List<String> l() {
        e c = d.c(new Object[0], this, f21809a, false, 23296);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(0);
        try {
            JSONArray c2 = k.c(Configuration.getInstance().getConfiguration("timeline.manufacturer_white_list", "[\"push_enhance\",\"pxq_red_env_asstn\",\"pxq_dsktp_ntf\",\"pxq_mfr_widge\"]"));
            if (c2.length() > 0) {
                for (int i = 0; i < c2.length(); i++) {
                    arrayList.add(c2.get(i).toString());
                }
            }
        } catch (JSONException e) {
            PLog.logE("MomentsConfig", "fetchMomentManufacturerWhiteList json error: " + Log.getStackTraceString(e), "0");
        }
        return arrayList;
    }

    public String m() {
        e c = d.c(new Object[0], this, f21809a, false, 23297);
        if (c.f1422a) {
            return (String) c.b;
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null) {
            String optString = jSONObject.optString("moment_comment_pre_update_at_color");
            if (!TextUtils.isEmpty(optString)) {
                return optString;
            }
            return "#5F7296";
        }
        return "#5F7296";
    }

    public int n() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23298);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_tick_interval_time")) > 0) {
            return optInt;
        }
        return 2;
    }

    public String o() {
        e c = d.c(new Object[0], this, f21809a, false, 23299);
        if (c.f1422a) {
            return (String) c.b;
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null) {
            String optString = jSONObject.optString("moment_pxq_event_lego_template_default_mix");
            if (!TextUtils.isEmpty(optString)) {
                return optString;
            }
            return "{\n    \"file_info\":{\n        \"lego_version\":\"v8\",\n        \"template_content\":\"\",\n        \"rp_mode\":\"0\"\n    }\n}";
        }
        return "{\n    \"file_info\":{\n        \"lego_version\":\"v8\",\n        \"template_content\":\"\",\n        \"rp_mode\":\"0\"\n    }\n}";
    }

    public int p() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23300);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_pxq_entry_default_avatar_limit_size")) > 0) {
            return optInt;
        }
        return 3;
    }

    public int q() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23301);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_pxq_refactor_msg_bubble_trigger_interval")) > 0) {
            return optInt;
        }
        return 2;
    }

    public int r() {
        int optInt;
        e c = d.c(new Object[0], this, f21809a, false, 23302);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null && (optInt = jSONObject.optInt("moment_pxq_loading_more_normal_pre_offset")) > 0) {
            return optInt;
        }
        return 50;
    }

    public long s() {
        e c = d.c(new Object[0], this, f21809a, false, 23303);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null) {
            long optLong = jSONObject.optLong("moment_pxq_entry_update_my_info_default_delay_time");
            if (optLong > 0) {
                return optLong;
            }
            return 200L;
        }
        return 200L;
    }

    public long t() {
        e c = d.c(new Object[0], this, f21809a, false, 23304);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null) {
            long optLong = jSONObject.optLong("moment_pxq_entry_refresh_on_pxq_home_page_quit_delay_time");
            if (optLong > 0) {
                return optLong;
            }
            return 500L;
        }
        return 500L;
    }

    public String u() {
        e c = d.c(new Object[0], this, f21809a, false, 23306);
        if (c.f1422a) {
            return (String) c.b;
        }
        JSONObject jSONObject = this.v;
        if (jSONObject != null) {
            String optString = jSONObject.optString("moment_pxq_duoduomaicai_tag_url");
            if (!TextUtils.isEmpty(optString)) {
                return optString;
            }
            return "https://funimg.pddpic.com/pinxiaoquan/2020-10-09/4414b699-5279-4f51-8887-0e9b442116ef.png.slim.png";
        }
        return "https://funimg.pddpic.com/pinxiaoquan/2020-10-09/4414b699-5279-4f51-8887-0e9b442116ef.png.slim.png";
    }

    private a() {
        try {
            String configuration = Configuration.getInstance().getConfiguration("timeline.common_element_limit", com.pushsdk.a.d);
            if (TextUtils.isEmpty(configuration)) {
                this.v = new JSONObject();
            } else {
                this.v = new JSONObject(configuration);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }
}
