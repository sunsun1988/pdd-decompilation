package com.xunmeng.pinduoduo.deviceinfo;

import android.os.Build;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    @SerializedName("locale_list")
    public String b;
    @SerializedName("current_smallest_screen")

    /* renamed from: a  reason: collision with root package name */
    public int f14322a = -1;
    @SerializedName("font_scale")
    public float c = -1.0f;
    @SerializedName("smallest_screen_width_dp")
    public int d = -1;
    @SerializedName("screen_width_dp")
    public int e = -1;
    @SerializedName("screen_height_dp")
    public int f = -1;
    @SerializedName("density_dpi")
    public int g = -1;
    @SerializedName("android_ui_mode")
    public int h = -1;

    public String i(f fVar) {
        String str;
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        if (fVar.f14322a != this.f14322a) {
            stringBuffer.append("current_smallest_screen");
        }
        if (Build.VERSION.SDK_INT >= 24 && (str = fVar.b) != null && (str2 = this.b) != null && !l.R(str, str2)) {
            j(stringBuffer, "locale_list");
        }
        if (fVar.c != this.c) {
            j(stringBuffer, "font_scale");
        }
        if (fVar.d != this.d) {
            j(stringBuffer, "smallest_screen_width_dp");
        }
        if (fVar.e != this.e) {
            j(stringBuffer, "screen_width_dp");
        }
        if (fVar.f != this.f) {
            j(stringBuffer, "screen_height_dp");
        }
        if (Build.VERSION.SDK_INT >= 17 && fVar.g != this.g) {
            j(stringBuffer, "density_dpi");
        }
        if (fVar.h != this.h) {
            j(stringBuffer, "android_ui_mode");
        }
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("UserSetting { currentSmallestScreen:" + this.f14322a + ", fontScale:" + this.c + ", smallestScreenWidthDp:" + this.d + ", screenWidthDp:" + this.e + ", screenHeightDp:" + this.f + ", densityDpi:" + this.g + ", androidUiMode:" + this.h);
        if (this.b != null) {
            stringBuffer.append(", mLocaleList:");
            stringBuffer.append(this.b);
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    private void j(StringBuffer stringBuffer, String str) {
        if (!TextUtils.isEmpty(stringBuffer.toString())) {
            stringBuffer.append(",");
            stringBuffer.append(str);
            return;
        }
        stringBuffer.append(str);
    }
}
