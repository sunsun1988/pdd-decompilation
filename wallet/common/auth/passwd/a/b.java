package com.xunmeng.pinduoduo.wallet.common.auth.passwd.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    @SerializedName("process_id")

    /* renamed from: a  reason: collision with root package name */
    public int f25425a;
    @SerializedName("reset_way_icon")
    public String b;
    @SerializedName("reset_way_title")
    public String c;
    @SerializedName("reset_way_subtitle")
    public String d;

    public boolean e() {
        int i = this.f25425a;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public String f() {
        int i = this.f25425a;
        if (i == 1) {
            return c.i(this.b, DynamicImageRegistry.DynamicImage.FACE_DETECT_ICON.imageUrl);
        }
        if (i == 2) {
            return c.i(this.b, DynamicImageRegistry.DynamicImage.RESET_PASSWORD_METHOD_ID_CARD_NEW.imageUrl);
        }
        return null;
    }

    public String g() {
        int i = this.f25425a;
        if (i == 1) {
            return c.h(this.c, R.string.wallet_common_forget_password_method_face);
        }
        if (i == 2) {
            return c.h(this.c, R.string.wallet_common_forget_password_method_info);
        }
        return null;
    }

    public String h() {
        int i = this.f25425a;
        if (i == 1) {
            return c.h(this.d, R.string.wallet_common_forget_password_method_face_desc);
        }
        if (i == 2) {
            return c.h(this.d, R.string.wallet_common_forget_password_method_info_desc);
        }
        return null;
    }
}
