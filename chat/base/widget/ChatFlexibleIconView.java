package com.xunmeng.pinduoduo.chat.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatFlexibleIconView extends FlexibleIconView {
    public ChatFlexibleIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ChatFlexibleIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView
    public String getIconFontPath() {
        return "chat.ttf";
    }
}
