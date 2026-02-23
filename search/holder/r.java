package com.xunmeng.pinduoduo.search.holder;

import android.view.View;
import com.xunmeng.pinduoduo.app_base_ui.widget.SingleLineTextView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class r extends com.xunmeng.android_ui.j {
    public void a(int i) {
        this.x = i;
        if (this.H != null) {
            this.H.setTagWidth(i);
        }
        if (this.I != null) {
            this.I.setTagWidth(i);
        }
    }

    @Override // com.xunmeng.android_ui.j, com.xunmeng.android_ui.b.e
    public String getDisplayTitle() {
        CharSequence displayText;
        if (!(this.y instanceof SingleLineTextView) || (displayText = ((SingleLineTextView) this.y).getDisplayText()) == null) {
            return com.pushsdk.a.d;
        }
        return displayText.toString();
    }

    public r(View view, int i) {
        super(view, i);
    }

    public int b() {
        return this.x;
    }
}
