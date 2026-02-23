package com.xunmeng.pinduoduo.social.common.s;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.social.common.entity.LinkTag;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    private String f22097a;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }

    public g(LinkTag linkTag) {
        this.f22097a = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(linkTag).h(h.f22098a).j(com.pushsdk.a.d);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        RouterService.getInstance().go(view.getContext(), this.f22097a, null);
    }
}
