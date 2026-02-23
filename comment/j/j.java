package com.xunmeng.pinduoduo.comment.j;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.comment.camera_video.t;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.comment.utils.c f13608a;
    public final FlexibleLinearLayout b;
    public final Context c;
    private final LinearLayout i;
    private final LinearLayout j;
    private final LinearLayout k;
    private final i l;
    private final ImageView m;
    private boolean n = false;

    public void g() {
        this.n = false;
        com.xunmeng.pinduoduo.comment.utils.o.a(this.c, R.drawable.pdd_res_0x7f0701ad, 179, this.m);
        this.f13608a.n();
    }

    private void o(boolean z) {
        float f;
        int i;
        float f2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.j.getLayoutParams();
        if (layoutParams != null) {
            if (z) {
                f2 = 148.0f;
            } else {
                f2 = 86.0f;
            }
            layoutParams.topMargin = ScreenUtil.dip2px(f2);
            this.j.setLayoutParams(layoutParams);
        }
        i iVar = this.l;
        if (iVar != null) {
            if (z) {
                i = 211;
            } else {
                i = 152;
            }
            iVar.e(i);
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.k.getLayoutParams();
        if (layoutParams2 != null) {
            if (z) {
                f = 213.0f;
            } else {
                f = 154.0f;
            }
            layoutParams2.topMargin = ScreenUtil.dip2px(f);
            this.k.setLayoutParams(layoutParams2);
        }
    }

    public void d() {
        if (!this.f13608a.p()) {
            g();
            e(false);
            o(false);
            return;
        }
        e(true);
        o(true);
    }

    public void e(boolean z) {
        int i;
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
    }

    public void f() {
        if (!this.f13608a.l()) {
            ActivityToastUtil.showActivityToast((Activity) this.c, ImString.get(R.string.app_comment_camera_flash_die));
            return;
        }
        this.f13608a.m();
        this.n = true;
        com.xunmeng.pinduoduo.comment.utils.o.a(this.c, R.drawable.pdd_res_0x7f0701ae, 179, this.m);
    }

    public void h() {
        if (this.b != null && !this.f13608a.k) {
            com.xunmeng.pinduoduo.comment.k.a.B(TimeStamp.getRealLocalTimeV2());
            if (com.xunmeng.pinduoduo.comment.utils.a.U()) {
                com.xunmeng.pinduoduo.comment.k.a.D(com.xunmeng.pinduoduo.comment.k.a.E() + 1);
            }
            this.f13608a.k = true;
            this.b.setVisibility(0);
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Comment, "FlashHolder#showFlashTips", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.j.j.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!x.a(j.this.c)) {
                        return;
                    }
                    j.this.b.setVisibility(8);
                    j.this.f13608a.k = false;
                }
            }, 3000L);
        }
    }

    public j(View view, com.xunmeng.pinduoduo.comment.utils.c cVar, i iVar) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e0b);
        this.i = linearLayout;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
            linearLayout.setVisibility(0);
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a20);
        this.m = imageView;
        Context context = view.getContext();
        this.c = context;
        com.xunmeng.pinduoduo.comment.utils.o.a(context, R.drawable.pdd_res_0x7f0701ad, 179, imageView);
        t.z(context, false, false);
        this.f13608a = cVar;
        FlexibleLinearLayout flexibleLinearLayout = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f090e0c);
        this.b = flexibleLinearLayout;
        flexibleLinearLayout.setOnClickListener(this);
        this.j = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e08);
        this.k = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e09);
        this.l = iVar;
        e(true);
        o(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FlexibleLinearLayout flexibleLinearLayout;
        if (view.getId() == R.id.pdd_res_0x7f090e0b) {
            t.z(this.c, true, this.n);
            if (!this.n) {
                f();
            } else {
                g();
            }
            FlexibleLinearLayout flexibleLinearLayout2 = this.b;
            if (flexibleLinearLayout2 != null && flexibleLinearLayout2.getVisibility() == 0) {
                this.b.setVisibility(8);
            }
        } else if (view.getId() == R.id.pdd_res_0x7f090e0c && (flexibleLinearLayout = this.b) != null) {
            flexibleLinearLayout.setVisibility(8);
        }
    }
}
