package com.xunmeng.pinduoduo.social.topic.media_browser;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.timeline.view.compose.ThumbUpLayout;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicThumbUpLayout extends ThumbUpLayout {
    private int i;
    private String j;

    private String k(boolean z) {
        int i;
        if (!TextUtils.isEmpty(this.j)) {
            return this.j;
        }
        int i2 = this.i;
        if (i2 > 0) {
            return String.valueOf(i2);
        }
        if (z) {
            i = R.string.app_social_topic_comment_quoter_text;
        } else {
            i = R.string.app_social_topic_comment_default_quoter_text;
        }
        return ImString.getString(i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.view.compose.ThumbUpLayout
    public void a(boolean z) {
        if (this.d != null && this.e != null) {
            if (z) {
                this.d.setText(ImString.get(R.string.app_timeline_thumb_up_enable_icon));
                this.d.getRender().aN().a(-2085340).c();
                this.d.getRender().as().f(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f06024a)).j(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f06024a)).o();
            } else {
                this.d.setText(ImString.get(R.string.app_timeline_thumb_up_enable_icon));
                this.d.getRender().aN().a(-1).c();
                this.d.getRender().as().f(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f06024a)).j(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f06024e)).o();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, k(z));
            this.f = z;
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000755b", "0");
    }

    public void b(int i, String str) {
        this.i = i;
        this.j = str;
        a(this.f);
    }

    public void c(boolean z) {
        int i;
        if (z) {
            i = this.i + 1;
        } else {
            i = this.i - 1;
        }
        this.i = i;
        this.i = Math.max(0, i);
    }

    public TopicThumbUpLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TopicThumbUpLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
