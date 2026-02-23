package com.xunmeng.pinduoduo.timeline.jsapi.window;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.google.android.flexbox.FlexboxLayout;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.util.g;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.social.common.util.y;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SocialKeyboardTopView extends LinearLayout implements BottomBoardContainer.a {
    private JSONObject A;
    private ICommonCallBack<JSONObject> B;
    private int C;
    private final View.OnClickListener D;

    /* renamed from: a  reason: collision with root package name */
    public int f23447a;
    private Context s;
    private FlexboxLayout t;
    private IconView u;
    private BottomBoardContainer v;
    private View w;
    private View x;
    private com.xunmeng.android_ui.util.g y;
    private boolean z;

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        this.f23447a = 0;
        this.u.setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
        setVisibility(0);
        J();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(final View view) {
        this.z = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075eL\u0005\u0007%s", "0", Integer.valueOf(this.f23447a));
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.D).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(view) { // from class: com.xunmeng.pinduoduo.timeline.jsapi.window.f
            private final View b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((View.OnClickListener) obj).onClick(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = view;
            }
        });
        if (this.f23447a != 1) {
            this.f23447a = 1;
            this.u.setText(ImString.getString((int) R.string.app_social_common_icon_emoji));
            c();
            this.v.setVisibility(0);
            return;
        }
        this.f23447a = 0;
        this.u.setText(ImString.getString((int) R.string.app_social_common_icon_softinput));
        d();
    }

    private void H(List<String> list) {
        this.t.removeAllViews();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str)) {
                TextView textView = new TextView(this.s);
                textView.setPadding(0, 0, 0, 0);
                textView.setGravity(17);
                this.t.addView(textView, new ViewGroup.LayoutParams(-2, -1));
                com.xunmeng.pinduoduo.rich.g.a(str).a(com.xunmeng.pinduoduo.rich.d.l().q(26)).q(textView);
                textView.setTag(str);
                textView.setOnClickListener(this.D);
            }
        }
    }

    private void J() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.x, "translationY", this.C, 0.0f)).with(ObjectAnimator.ofFloat(this.w, AnimationItem.TYPE_ALPHA, 0.0f, 1.0f));
        animatorSet.setDuration(200L);
        animatorSet.start();
    }

    @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
    public void F(String str) {
        if (this.B != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", 1);
                jSONObject.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            this.B.invoke(0, jSONObject);
        }
    }

    @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
    public void G() {
        if (this.B != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", 0);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            this.B.invoke(0, jSONObject);
        }
    }

    public void b(Context context) {
        this.s = context;
        this.w = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0688, this);
        setBackgroundDrawable(null);
        FlexboxLayout flexboxLayout = (FlexboxLayout) this.w.findViewById(R.id.pdd_res_0x7f0906cf);
        this.t = flexboxLayout;
        flexboxLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.timeline.jsapi.window.SocialKeyboardTopView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.u = (IconView) this.w.findViewById(R.id.pdd_res_0x7f090a64);
        BottomBoardContainer bottomBoardContainer = (BottomBoardContainer) this.w.findViewById(R.id.pdd_res_0x7f09034e);
        this.v = bottomBoardContainer;
        bottomBoardContainer.setEmojiIconClickListener(this);
        if (y.j() > 0) {
            this.v.setBordContainerHeight(y.j());
        }
        this.x = this.w.findViewById(R.id.pdd_res_0x7f090ea0);
        this.u.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.jsapi.window.d

            /* renamed from: a  reason: collision with root package name */
            private final SocialKeyboardTopView f23454a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23454a.i(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23454a = this;
            }
        });
        setVisibility(8);
    }

    public void c() {
        InputMethodManager inputMethodManager = (InputMethodManager) com.xunmeng.pinduoduo.aop_defensor.l.P(this.s, "input_method");
        Activity d = x.d(this.s);
        if (d != null && d.getCurrentFocus() != null) {
            inputMethodManager.hideSoftInputFromWindow(d.getCurrentFocus().getWindowToken(), 2);
        }
    }

    public void d() {
        InputMethodManager inputMethodManager = (InputMethodManager) com.xunmeng.pinduoduo.aop_defensor.l.P(this.s, "input_method");
        Activity d = x.d(this.s);
        if (d != null) {
            if (d.getCurrentFocus() == null) {
                inputMethodManager.toggleSoftInput(2, 0);
            } else {
                inputMethodManager.showSoftInput(d.getCurrentFocus(), 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075eJ", "0");
        if (keyEvent.getKeyCode() == 4) {
            e();
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    public SocialKeyboardTopView f(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.A = jSONObject;
            H(JSONFormatUtils.fromJson2List(jSONObject.optString("emojiWidgetContent"), String.class));
            this.x.getLayoutParams().height = ScreenUtil.dip2px(jSONObject.optInt("emojiWidgetHeight", 50));
        }
        return this;
    }

    public SocialKeyboardTopView(Context context) {
        super(context);
        this.f23447a = -1;
        this.D = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.jsapi.window.a

            /* renamed from: a  reason: collision with root package name */
            private final SocialKeyboardTopView f23450a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23450a.h(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23450a = this;
            }
        };
        b(context);
    }

    public SocialKeyboardTopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23447a = -1;
        this.D = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.jsapi.window.b

            /* renamed from: a  reason: collision with root package name */
            private final SocialKeyboardTopView f23452a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23452a.h(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23452a = this;
            }
        };
        b(context);
    }

    public SocialKeyboardTopView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23447a = -1;
        this.D = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.jsapi.window.c

            /* renamed from: a  reason: collision with root package name */
            private final SocialKeyboardTopView f23453a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23453a.h(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23453a = this;
            }
        };
        b(context);
    }

    private void E() {
        Activity d = x.d(getContext());
        if (d != null) {
            com.xunmeng.android_ui.util.g gVar = new com.xunmeng.android_ui.util.g(d);
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.android_ui.util.KeyboardMonitor");
            this.y = gVar;
            b.C0342b.a(e.b(gVar)).c("Pdd.SocialKeyBoardTopPopup");
            this.y.f2281a = new g.a() { // from class: com.xunmeng.pinduoduo.timeline.jsapi.window.SocialKeyboardTopView.2
                @Override // com.xunmeng.android_ui.util.g.a
                public void onKeyboardShowingStatusChanged(boolean z) {
                    if (com.xunmeng.pinduoduo.util.a.c(SocialKeyboardTopView.this.getContext())) {
                        return;
                    }
                    if (z) {
                        SocialKeyboardTopView socialKeyboardTopView = SocialKeyboardTopView.this;
                        socialKeyboardTopView.C = socialKeyboardTopView.y.b;
                        y.k(SocialKeyboardTopView.this.C);
                        if (SocialKeyboardTopView.this.getVisibility() == 8) {
                            SocialKeyboardTopView.this.I();
                            if (SocialKeyboardTopView.this.B != null) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("type", 2);
                                    jSONObject.put("keyboard_height", SocialKeyboardTopView.this.C);
                                } catch (Exception e) {
                                    ThrowableExtension.printStackTrace(e);
                                }
                                SocialKeyboardTopView.this.B.invoke(0, jSONObject);
                            }
                        }
                        SocialKeyboardTopView.this.v.setBordContainerHeight(SocialKeyboardTopView.this.C);
                    } else if (!SocialKeyboardTopView.this.z) {
                        SocialKeyboardTopView.this.e();
                        if (SocialKeyboardTopView.this.B != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("type", 2);
                            } catch (Exception e2) {
                                ThrowableExtension.printStackTrace(e2);
                            }
                            SocialKeyboardTopView.this.B.invoke(0, jSONObject2);
                        }
                    }
                    SocialKeyboardTopView.this.z = false;
                }
            };
        }
    }

    public void e() {
        c();
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        if (view.getTag() instanceof String) {
            F((String) view.getTag());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        E();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.xunmeng.android_ui.util.g gVar = this.y;
        if (gVar != null) {
            gVar.dismiss();
        }
        this.B = null;
    }

    public SocialKeyboardTopView g(ICommonCallBack<JSONObject> iCommonCallBack) {
        this.B = iCommonCallBack;
        return this;
    }
}
