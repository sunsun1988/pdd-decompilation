package com.xunmeng.pinduoduo.rich.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.c.a;
import com.xunmeng.pinduoduo.rich.d.c;
import com.xunmeng.pinduoduo.rich.entity.Content;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RichTextView extends TextView {
    public CharSequence b(Content content, int i) {
        return c(content, i, null, i, null);
    }

    public CharSequence c(Content content, int i, String str, int i2, a aVar) {
        return c.h("RichTextView", this, content, str, i, i2, aVar);
    }

    public CharSequence a(Content content) {
        return b(content, ScreenUtil.getDisplayWidthV2(getContext()));
    }

    public RichTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public RichTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
