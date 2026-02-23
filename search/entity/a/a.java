package com.xunmeng.pinduoduo.search.entity.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.search.entity.m;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("title")
    private m c;
    @SerializedName("sub_titles")
    private List<C0826a> d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.entity.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0826a {
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
        private IconTag c;
        @SerializedName("title")
        private m d;

        public IconTag a() {
            return this.c;
        }

        public m b() {
            return this.d;
        }
    }

    public m a() {
        return this.c;
    }

    public List<C0826a> b() {
        return this.d;
    }
}
