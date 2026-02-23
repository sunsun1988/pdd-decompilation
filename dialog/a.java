package com.xunmeng.pinduoduo.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends o implements View.OnClickListener, View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public View f14323a;
    public boolean b;
    public boolean c;
    TextView d;
    RelativeLayout e;
    LinearLayout f;
    LinearLayout g;
    private int j;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(String str, Object obj);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.dialog.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    private static class C0613a {

        /* renamed from: a  reason: collision with root package name */
        public String f14326a;
        public Object b;
        public b c;

        C0613a(String str, Object obj, b bVar) {
            this.f14326a = str;
            this.b = obj;
            this.c = bVar;
        }
    }

    private void k(Context context) {
        LayoutInflater layoutInflater;
        if (context == null || (layoutInflater = (LayoutInflater) l.P(context, "layout_inflater")) == null) {
            return;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c072a, (ViewGroup) null);
        this.f14323a = inflate;
        setContentView(inflate);
        this.d = (TextView) this.f14323a.findViewById(R.id.pdd_res_0x7f090382);
        this.e = (RelativeLayout) this.f14323a.findViewById(R.id.pdd_res_0x7f0913ff);
        this.f = (LinearLayout) this.f14323a.findViewById(R.id.pdd_res_0x7f090f14);
        this.g = (LinearLayout) this.f14323a.findViewById(R.id.pdd_res_0x7f091237);
        this.e.setOnTouchListener(this);
        this.f.setOnTouchListener(this);
        this.d.setOnClickListener(this);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.c) {
            return;
        }
        this.c = true;
        com.xunmeng.pinduoduo.app_base_ui.c.a.b(this.f14323a, new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.dialog.a.1
            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                a.super.dismiss();
                a.this.b = false;
            }
        });
    }

    public void h(String str, Object obj, boolean z, b bVar) {
        TextView textView = new TextView(getContext());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, ScreenUtil.dip2px(48.0f)));
        textView.setGravity(17);
        l.O(textView, str);
        textView.setTextColor(getContext().getResources().getColor(R.color.pdd_res_0x7f060361));
        textView.setTextSize(1, 17.0f);
        if (z) {
            textView.setBackgroundColor(h.a("#EBEBEB"));
        } else {
            textView.setBackgroundResource(R.drawable.pdd_res_0x7f0700ce);
        }
        textView.setOnClickListener(this);
        textView.setTag(new C0613a(str, obj, bVar));
        if (this.j != 0) {
            View view = new View(getContext());
            view.setBackgroundColor(h.a("#f2f2f2"));
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, ScreenUtil.dip2px(0.5f)));
            this.g.addView(view);
        }
        this.g.addView(textView);
        this.j++;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f == view) {
            return true;
        }
        if (view == this.e && motionEvent.getAction() == 0) {
            dismiss();
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (this.b) {
            return;
        }
        this.b = true;
        super.show();
        com.xunmeng.pinduoduo.app_base_ui.c.a.a(this.f14323a, new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.dialog.a.2
            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                a.this.c = false;
            }
        });
        BarUtils.n(getWindow(), 0);
    }

    public a(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.j = 0;
        this.b = false;
        this.c = false;
        k(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f090382) {
            dismiss();
        }
        if (view.getTag() != null && (view.getTag() instanceof C0613a)) {
            C0613a c0613a = (C0613a) view.getTag();
            if (c0613a.c != null) {
                c0613a.c.a(c0613a.f14326a, c0613a.b);
            }
            dismiss();
        }
    }
}
