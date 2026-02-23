package com.xunmeng.pinduoduo.chat.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.widget.IconSVGView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatIconSVGView extends IconSVGView {
    public ChatIconSVGView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ChatIconSVGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.IconSVGView
    public String getIconFontPath() {
        return "chat.ttf";
    }
}
