package com.xunmeng.pinduoduo.image_search.new_version;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ax {
    private static volatile ax c;
    @SerializedName("up_list_top_header_title")
    private String d = ImString.get(R.string.app_image_search_result_up_list_top_header_title);
    @SerializedName("down_list_top_header_title")
    private String e = ImString.get(R.string.app_image_search_result_down_list_top_header_title);

    public static ax a() {
        if (c == null) {
            synchronized (ax.class) {
                if (c == null) {
                    c = new ax();
                }
            }
        }
        return c;
    }

    private ax() {
    }

    public void b() {
        ax axVar = (ax) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("search.image_search_result", com.pushsdk.a.d), ax.class);
        if (axVar != null) {
            this.d = axVar.d;
            this.e = axVar.e;
        }
    }
}
