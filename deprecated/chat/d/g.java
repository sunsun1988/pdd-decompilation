package com.xunmeng.pinduoduo.deprecated.chat.d;

import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.foundation.widget.ChatPureLegoView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    ChatPureLegoView f13952a;

    public static g b(ViewGroup viewGroup) {
        return new g(new FrameLayout(viewGroup.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject j(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    public g(FrameLayout frameLayout) {
        super(frameLayout);
        ChatPureLegoView b = ChatPureLegoView.b("rich_text_lego_style", this.itemView.getContext(), com.pushsdk.a.d);
        this.f13952a = b;
        frameLayout.addView(b, new FrameLayout.LayoutParams(-1, -2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0108, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.p.c((java.lang.Long) com.xunmeng.pinduoduo.chat.api.foundation.m.b.a(r10).g(com.xunmeng.pinduoduo.deprecated.chat.d.o.f13960a).g(com.xunmeng.pinduoduo.deprecated.chat.d.p.f13961a).g(com.xunmeng.pinduoduo.deprecated.chat.d.q.f13962a).g(com.xunmeng.pinduoduo.deprecated.chat.d.r.f13963a).g(com.xunmeng.pinduoduo.deprecated.chat.d.s.f13964a).c(0L)) > com.xunmeng.pinduoduo.aop_defensor.p.c((java.lang.Long) com.xunmeng.pinduoduo.chat.api.foundation.m.b.a(r4).g(com.xunmeng.pinduoduo.deprecated.chat.d.u.f13966a).g(com.xunmeng.pinduoduo.deprecated.chat.d.v.f13967a).g(com.xunmeng.pinduoduo.deprecated.chat.d.w.f13968a).c(0L))) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0117, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0119, code lost:
        r0 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.google.gson.JsonObject r10, com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem r11, int r12) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.deprecated.chat.d.g.c(com.google.gson.JsonObject, com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem, int):void");
    }
}
