package com.xunmeng.pinduoduo.timeline.view.a;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private final ViewStub d;
    private View e;
    private ImageView f;
    private boolean g;
    private String h;

    public void a(String str) {
        this.h = str;
        if (!this.g) {
            this.d.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: com.xunmeng.pinduoduo.timeline.view.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a f24971a;

                @Override // android.view.ViewStub.OnInflateListener
                public void onInflate(ViewStub viewStub, View view) {
                    this.f24971a.c(viewStub, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24971a = this;
                }
            });
            this.d.inflate();
            return;
        }
        View view = this.e;
        if (view != null) {
            i(view);
        }
    }

    public void b() {
        ImageView imageView;
        View view = this.e;
        if (view != null && view.getVisibility() == 0 && (imageView = this.f) != null) {
            Animation animation = imageView.getAnimation();
            if (animation != null) {
                animation.cancel();
            }
            l.T(this.e, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(ViewStub viewStub, View view) {
        this.e = view;
        this.g = true;
        if (view != null) {
            i(view);
        }
    }

    public a(ViewStub viewStub) {
        this.d = viewStub;
    }

    private void i(View view) {
        Animation animation;
        ImageView imageView;
        Context context;
        this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f09094d);
        l.O((TextView) view.findViewById(R.id.pdd_res_0x7f09195d), this.h);
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            animation = imageView2.getAnimation();
        } else {
            animation = null;
        }
        if (animation == null && (context = view.getContext()) != null) {
            try {
                animation = AnimationUtils.loadAnimation(context, R.anim.pdd_res_0x7f01002c);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        if (animation != null && (imageView = this.f) != null) {
            imageView.startAnimation(animation);
        }
    }
}
