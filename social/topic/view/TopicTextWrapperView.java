package com.xunmeng.pinduoduo.social.topic.view;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicTextWrapperView extends TextWrapperView {
    public TopicTextWrapperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setMaxCollapsedLines(int i) {
        if (this.f22212a != null) {
            this.f22212a.setMaxCollapsedLines(i);
        }
    }

    public TopicTextWrapperView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
