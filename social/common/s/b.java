package com.xunmeng.pinduoduo.social.common.s;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.social.common.entity.User;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    private User f22094a;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        if (this.f22094a != null) {
            RouterService.getInstance().builder(view.getContext(), this.f22094a.getLinkUrl()).r();
        }
    }

    public b(User user) {
        this.f22094a = user;
    }
}
