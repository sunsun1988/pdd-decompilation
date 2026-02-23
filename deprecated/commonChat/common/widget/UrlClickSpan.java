package com.xunmeng.pinduoduo.deprecated.commonChat.common.widget;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class UrlClickSpan extends ClickableSpan implements View.OnClickListener, View.OnLongClickListener {
    private int color;
    private OnClickUrlListener listener;
    private String url;

    @Override // android.text.style.ClickableSpan, android.view.View.OnClickListener
    public void onClick(View view) {
        OnClickUrlListener onClickUrlListener = this.listener;
        if (onClickUrlListener != null) {
            onClickUrlListener.onClick(this.url);
        }
    }

    public UrlClickSpan(int i, String str, OnClickUrlListener onClickUrlListener) {
        this.color = i;
        this.url = str;
        this.listener = onClickUrlListener;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.color);
        textPaint.setUnderlineText(false);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }
}
