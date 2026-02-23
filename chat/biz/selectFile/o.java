package com.xunmeng.pinduoduo.chat.biz.selectFile;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    @SerializedName("type_icon_list")

    /* renamed from: a  reason: collision with root package name */
    public List<a> f9703a;
    @SerializedName("support_send_type")
    public List<String> b;
    @SerializedName("image_suffix_list")
    public List<String> c;
    @SerializedName("unknown")
    public String d;
    @SerializedName("directory")
    public String e;
    @SerializedName("file_size_limit")
    public long f = 25;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class a {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public List<String> f9704a;
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
        public String b;
    }
}
