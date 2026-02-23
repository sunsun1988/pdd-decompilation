package com.xunmeng.pinduoduo.rich.span;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k extends CharacterStyle {
    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setFakeBoldText(true);
    }
}
