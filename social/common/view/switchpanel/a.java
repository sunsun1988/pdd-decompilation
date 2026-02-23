package com.xunmeng.pinduoduo.social.common.view.switchpanel;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.social.common.util.y;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.PanelState;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.KeyboardMonitor;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.r;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements View.OnTouchListener, k {
    private static final int x = ScreenUtil.dip2px(380.0f);
    private static final int y = ScreenUtil.dip2px(280.0f);
    private boolean A;
    protected com.xunmeng.pinduoduo.social.common.view.switchpanel.input.e b;
    protected Context c;
    protected com.xunmeng.pinduoduo.social.common.view.switchpanel.a.b d;
    protected KeyboardMonitor e;
    protected com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b f;
    private boolean z;

    /* renamed from: a  reason: collision with root package name */
    public PanelState f22195a = PanelState.IDLE;
    private final boolean w = AbTest.instance().isFlowControl("app_timeline_clear_edit_focus_6240", true);

    public void i() {
        j(false);
    }

    private BottomBoardContainer.a B() {
        return new BottomBoardContainer.a() { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.a.1
            @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
            public void F(String str) {
                EditText l = a.this.l();
                if (l != null && l.getText() != null && !TextUtils.isEmpty(str)) {
                    l.getText().insert(l.getSelectionStart(), str);
                }
            }

            @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
            public void G() {
                EditText l = a.this.l();
                if (l != null) {
                    l.dispatchKeyEvent(new KeyEvent(0, 67));
                }
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public void h() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007524", "0");
        EditText etInput = this.b.getEtInput();
        if (etInput == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007525", "0");
            return;
        }
        etInput.setFocusable(true);
        etInput.setFocusableInTouchMode(true);
        etInput.requestFocus();
        etInput.setCursorVisible(true);
        v.b(this.c, etInput);
        this.b.d();
        this.f22195a = PanelState.KEYBOARD_SHOW;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public void j(boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007526", "0");
        EditText etInput = this.b.getEtInput();
        if (etInput == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007527", "0");
            return;
        }
        this.f22195a = PanelState.IDLE;
        v.a(this.c, etInput);
        if (z) {
            this.b.e();
            if (this.w) {
                etInput.clearFocus();
            }
            q();
            if (this.b.getEmotionIcon() != null) {
                this.b.getEmotionIcon().setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
            }
            m(16);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public void k(boolean z, boolean z2) {
        EditText etInput = this.b.getEtInput();
        if (etInput == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007527", "0");
            return;
        }
        this.f22195a = PanelState.IDLE;
        v.a(this.c, etInput);
        if (z) {
            this.b.e();
        }
        if (z2) {
            q();
            if (this.b.getEmotionIcon() != null) {
                this.b.getEmotionIcon().setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
            }
            if (this.w) {
                etInput.clearFocus();
            }
            m(16);
        }
    }

    public EditText l() {
        return this.b.getEtInput();
    }

    public void m(int i) {
        Activity d = x.d(this.c);
        if (d == null || d.getWindow() == null) {
            return;
        }
        d.getWindow().setSoftInputMode(i);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public void n(String str) {
        EditText etInput = this.b.getEtInput();
        if (etInput != null) {
            etInput.setHint(str);
        }
    }

    public void o() {
        this.d.a();
        this.f22195a = PanelState.EMOTION_SHOW;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public void p(int i) {
        this.b.g(i);
    }

    public void q() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752z", "0");
        this.d.c();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public boolean r() {
        if (!this.d.d() && !this.z) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public int t() {
        int i;
        int height = this.b.getContentLayout().getHeight();
        if (this.d.d()) {
            i = y;
        } else {
            i = 0;
        }
        return height + i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(boolean z, int i) {
        if (!z && !this.d.d()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752F", "0");
            j(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(boolean z, int i) {
        PLog.logI("BaseSwitchPanel", "visible is " + z + ", height is " + i, "0");
        this.z = z;
        if (z && i < x) {
            PLog.logI("BaseSwitchPanel", "visible height is " + i, "0");
            y.k(i);
            this.d.e(i);
        }
        if (z) {
            this.b.h();
        } else {
            this.b.i();
        }
    }

    public a(r.a aVar) {
        if (aVar.c != null && aVar.e != null) {
            this.b = aVar.c;
            this.d = aVar.e;
            this.c = aVar.f22208a;
            this.e = aVar.d;
            this.f = aVar.i;
            this.A = aVar.k;
            int j = y.j();
            if (j > 0) {
                PLog.logI("BaseSwitchPanel", "initHeight is " + j, "0");
                this.d.e(j);
            }
            this.d.f(B());
            com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b bVar = this.f;
            if (bVar != null) {
                this.b.o(bVar, this);
            }
            KeyboardMonitor keyboardMonitor = this.e;
            if (keyboardMonitor != null) {
                keyboardMonitor.addKeyboardListener(new com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b(this) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.b
                    private final a b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b
                    public void a(boolean z, int i) {
                        this.b.v(z, i);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
            if (this.A) {
                this.e.addKeyboardListener(new com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b(this) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.c
                    private final a b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b
                    public void a(boolean z, int i) {
                        this.b.u(z, i);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
            EditText etInput = this.b.getEtInput();
            IconView emotionIcon = this.b.getEmotionIcon();
            if (etInput != null) {
                etInput.setOnTouchListener(this);
            }
            if (emotionIcon != null) {
                emotionIcon.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.d
                    private final a b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.q
                    public void a(View view) {
                        this.b.g(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.view.q
                    public long getFastClickInterval() {
                        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                    public void onClick(View view) {
                        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                    }
                });
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751A", "0");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && this.b.getEmotionIcon() != null) {
            this.b.getEmotionIcon().setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g(View view) {
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.k
    public boolean s() {
        return this.z;
    }
}
