package com.xunmeng.pinduoduo.app_album.album.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.aop_defensor.o;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends o {
    private ImageView c;

    public void a() {
        ImageView imageView = this.c;
        if (imageView != null) {
            Animation animation = null;
            if (imageView != null) {
                animation = imageView.getAnimation();
            }
            if (animation == null) {
                animation = AnimationUtils.loadAnimation(getContext(), R.anim.pdd_res_0x7f01002c);
            }
            if (animation != null) {
                this.c.startAnimation(animation);
            }
        }
    }

    public void b() {
        Animation animation;
        ImageView imageView = this.c;
        if (imageView != null && (animation = imageView.getAnimation()) != null) {
            animation.cancel();
        }
    }

    public f(Context context) {
        super(context);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.pdd_res_0x7f0c009d);
        this.c = (ImageView) findViewById(R.id.pdd_res_0x7f09094d);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        b();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(17170445);
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
        a();
    }
}
