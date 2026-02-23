package com.xunmeng.pinduoduo.social.common.view.switchpanel;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.PanelState;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.r;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends a {
    private static final boolean x = AbTest.instance().isFlowControl("ab_timeline_enable_change_softmode_visible_6390", false);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.a
    public void g(View view) {
        if (this.f22195a != PanelState.EMOTION_SHOW) {
            ((IconView) view).setText(ImString.getString((int) R.string.app_social_common_icon_emoji));
            o();
            v.a(this.c, this.b.getEtInput());
            return;
        }
        ((IconView) view).setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
        h();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.a, com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public void h() {
        m(48);
        super.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(boolean z, int i) {
        PLog.logI("BaseSwitchPanel", "visible is " + z + ", panelContainer.panelShow() is " + this.d.d(), "0");
        if (z) {
            if (x) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007522", "0");
                m(48);
            }
            this.d.b();
        } else if (!this.d.d()) {
            q();
        }
    }

    public i(r.a aVar) {
        super(aVar);
        if (this.e != null) {
            this.e.addKeyboardListener(new com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b(this) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.j
                private final i b;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b
                public void a(boolean z, int i) {
                    this.b.w(z, i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.a, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            h();
        }
        return super.onTouch(view, motionEvent);
    }
}
