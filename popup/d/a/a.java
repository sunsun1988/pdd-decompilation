package com.xunmeng.pinduoduo.popup.d.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("max_clipboard_content_length")
    private int f = 512;
    @SerializedName("min_background_foreground_switch_time")
    private int g = VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS;
    @SerializedName("regex_list")
    private List<String> h = new ArrayList();
    @SerializedName("first_wait_time")
    private int i = 500;
    @SerializedName("second_wait_time")
    private int j = com.pushsdk.a.e;
    @SerializedName("observe_clipboard_change_time")
    private int k = com.pushsdk.a.e;

    public List<Pattern> b() {
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : a()) {
                arrayList.add(Pattern.compile(str));
            }
        } catch (Throwable th) {
            Logger.e("UniPopup.CipherConfig", "error when get regex pattern list", th);
        }
        return arrayList;
    }

    public List<String> a() {
        return this.h;
    }

    public int c() {
        return this.i;
    }

    public int d() {
        return this.j;
    }

    public int e() {
        return this.k;
    }
}
