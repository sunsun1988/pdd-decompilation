package com.xunmeng.pinduoduo.timeline.media_browser;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.timeline.view.compose.ThumbUpLayout;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqMallThumbUpLayout extends ThumbUpLayout {
    @Override // com.xunmeng.pinduoduo.timeline.view.compose.ThumbUpLayout
    public void a(boolean z) {
        if (this.d == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075g6", "0");
            return;
        }
        if (z) {
            this.d.setText(ImString.get(R.string.app_timeline_thumb_up_enable_icon));
            this.d.getRender().aN().a(-2085340).c();
            this.d.getRender().as().f(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f06026d)).j(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f06026d)).o();
            this.e.setText(R.string.app_timeline_video_already_add_like);
        } else {
            this.d.setText(ImString.get(R.string.app_timeline_thumb_up_enable_icon));
            this.d.getRender().aN().a(-1).c();
            this.d.getRender().as().f(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f06026d)).j(android.support.v4.app.a.getColor(getContext(), R.color.pdd_res_0x7f06026f)).o();
            this.e.setText(R.string.app_timeline_video_add_like);
        }
        this.f = z;
    }

    public PxqMallThumbUpLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PxqMallThumbUpLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
