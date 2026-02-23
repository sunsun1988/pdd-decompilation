package com.xunmeng.pinduoduo.power_monitor.frame;

import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private JSONObject d;
    private List<String> e;
    private Set<String> f;

    public String a(String str) {
        JSONObject jSONObject = this.d;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString(str, com.pushsdk.a.d);
    }

    public String b(String str) {
        List<String> list = this.e;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(this.e);
            while (V.hasNext()) {
                String str2 = (String) V.next();
                if (str.contains(str2)) {
                    return str2;
                }
            }
        }
        return str;
    }

    public boolean c(String str) {
        Set<String> set = this.f;
        if (set != null && !set.isEmpty() && this.f.contains(str)) {
            return true;
        }
        return false;
    }

    public a() {
        String configuration = Configuration.getInstance().getConfiguration("power_stats.consumer_name_to_biz_map_6120", com.pushsdk.a.d);
        if (configuration != null && !TextUtils.isEmpty(configuration)) {
            try {
                this.d = new JSONObject(configuration);
            } catch (Throwable th) {
                Logger.e("PDD.PowerBiz", th);
            }
        }
        String configuration2 = Configuration.getInstance().getConfiguration("power_stats.consumer_name_polymerize_list_6160", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration2)) {
            this.e = JSONFormatUtils.fromJson2List(configuration2, String.class);
        }
        String configuration3 = Configuration.getInstance().getConfiguration("power_stats.configured_cpu_biz_names_6200", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration3)) {
            List fromJson2List = JSONFormatUtils.fromJson2List(configuration3, String.class);
            HashSet hashSet = new HashSet();
            this.f = hashSet;
            hashSet.addAll(fromJson2List);
        }
    }
}
