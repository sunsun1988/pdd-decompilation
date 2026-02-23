package com.xunmeng.pinduoduo.wallet.common.card.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.NoSecretNewStyleVO;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextData;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    @SerializedName("sign_seq")

    /* renamed from: a  reason: collision with root package name */
    public String f25486a;
    @SerializedName("verify_code_length")
    public int b;
    @SerializedName("sub_title")
    public RichTextData c;
    @SerializedName("main_title")
    public RichTextData d;
    @SerializedName("button_title")
    public String e;
    @SerializedName("no_secret_new_style")
    public NoSecretNewStyleVO f;
}
