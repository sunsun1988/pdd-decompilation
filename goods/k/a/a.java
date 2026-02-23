package com.xunmeng.pinduoduo.goods.k.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("title")

    /* renamed from: a  reason: collision with root package name */
    public String f15997a;
    @SerializedName("sub_title")
    public String b;
    @SerializedName("type")
    public String c;
    @SerializedName("show_rec")
    public String d;
    @SerializedName("rec_link")
    public String e;
    public transient boolean f;
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
    private List<b> h;

    public List<b> g() {
        if (this.h == null) {
            this.h = Collections.emptyList();
        }
        return this.h;
    }

    public String toString() {
        return "LimitDialogData{title='" + this.f15997a + "', subTitle='" + this.b + "', type='" + this.c + "', showRec='" + this.d + "', recLink='" + this.e + "', goodsContentList=" + this.h + ", isOpenAllOrder=" + this.f + '}';
    }
}
