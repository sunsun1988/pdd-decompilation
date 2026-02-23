package com.xunmeng.pinduoduo.social.common.view.switchpanel;

import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.PanelState;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.r;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends a {
    private final Window x;

    private void y() {
        if (this.e == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007528", "0");
        } else {
            this.e.addKeyboardListener(new com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b(this) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.f
                private final e b;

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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.a
    public void g(View view) {
        if (this.f22195a != PanelState.EMOTION_SHOW) {
            ((IconView) view).setText(ImString.getString((int) R.string.app_social_common_icon_emoji));
            j(false);
            o();
            return;
        }
        ((IconView) view).setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
        h();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.a, com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public void h() {
        Window window = this.x;
        if (window != null) {
            window.setSoftInputMode(53);
        }
        super.h();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.a, com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public void j(boolean z) {
        Window window = this.x;
        if (window != null) {
            window.setSoftInputMode(50);
        }
        super.j(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(boolean z, int i) {
        PLog.logI("BaseSwitchPanel", "visible is " + z + ", panelContainer.panelShow() is " + this.d.d(), "0");
        if (z) {
            this.d.b();
        } else if (!this.d.d()) {
            q();
        }
    }

    public e(r.a aVar) {
        super(aVar);
        this.x = aVar.b;
        y();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.a, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            h();
        }
        return super.onTouch(view, motionEvent);
    }
}
