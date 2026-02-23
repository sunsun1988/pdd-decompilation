package com.xunmeng.pinduoduo.chat.base.lego;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bn {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9025a;
    public final boolean b;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final bn f9026a = new bn();
    }

    private bn() {
        this.f9025a = AbTest.isTrue("ab_faq_mall_attach_lego_to_m2_6840", true);
        this.b = AbTest.isTrue("ab_msg_box_dynamic_lego_card_to_m2_6870", true);
    }

    public static bn c() {
        return a.f9026a;
    }
}
