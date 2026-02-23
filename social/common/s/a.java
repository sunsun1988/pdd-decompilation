package com.xunmeng.pinduoduo.social.common.s;

import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    private String f22093a;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        if (!TextUtils.isEmpty(this.f22093a)) {
            RouterService.getInstance().go(view.getContext(), this.f22093a, null);
        }
    }

    public a(String str) {
        this.f22093a = str;
    }
}
