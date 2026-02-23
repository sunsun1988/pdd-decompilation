package com.xunmeng.pinduoduo.wallet.common.auth.passwd.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    @SerializedName("error_icon")

    /* renamed from: a  reason: collision with root package name */
    public String f25424a;
    @SerializedName("error_title")
    public String b;
    @SerializedName("error_subtitle")
    public String c;
    @SerializedName("error_bottom_title")
    public String d;
    @SerializedName("error_btn_title")
    public String e;

    public String f() {
        return c.i(this.f25424a, DynamicImageRegistry.DynamicImage.RESET_PASSWORD_METHOD_ERROR.imageUrl);
    }

    public String g() {
        return c.h(this.b, R.string.wallet_common_forget_password_method_error_title);
    }

    public String h() {
        return c.h(this.c, R.string.wallet_common_forget_password_method_error_desc);
    }

    public String i() {
        return c.h(this.d, R.string.wallet_common_forget_password_method_error_bottom_desc);
    }

    public String j() {
        return c.h(this.e, R.string.wallet_common_err_known);
    }
}
