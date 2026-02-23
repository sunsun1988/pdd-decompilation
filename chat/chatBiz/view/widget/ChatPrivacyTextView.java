package com.xunmeng.pinduoduo.chat.chatBiz.view.widget;

import android.content.Context;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatPrivacyTextView extends AppCompatTextView {
    private int b;

    public ChatPrivacyTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
    }

    public ChatPrivacyTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 0;
    }

    public CharSequence a(String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            CharSequence text = super.getText();
            this.b = com.xunmeng.pinduoduo.aop_defensor.l.t(text);
            if (i == com.xunmeng.pinduoduo.aop_defensor.l.i(text.toString())) {
                return text;
            }
            return com.pushsdk.a.d;
        }
        return com.pushsdk.a.d;
    }

    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView
    public CharSequence getText() {
        if (AbTest.instance().isFlowControl("ab_chat_privacy_text_view_4910", true)) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < this.b; i++) {
                sb.append(' ');
            }
            return sb.toString();
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        int t;
        super.setText(charSequence, bufferType);
        if (charSequence == null) {
            t = 0;
        } else {
            t = com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence);
        }
        this.b = t;
    }
}
