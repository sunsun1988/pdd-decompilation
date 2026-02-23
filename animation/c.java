package com.xunmeng.pinduoduo.animation;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.animation.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.interfaces.AnimationResourceService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.animation.c$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FrameLayout f6430a;
        final /* synthetic */ ImageView b;

        AnonymousClass1(FrameLayout frameLayout, ImageView imageView) {
            this.f6430a = frameLayout;
            this.b = imageView;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void c(FrameLayout frameLayout, ImageView imageView) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071UG", "0");
            frameLayout.removeView(imageView);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ud", "0");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Popup;
            final FrameLayout frameLayout = this.f6430a;
            final ImageView imageView = this.b;
            threadPool.uiTask(threadBiz, "AnimationHelper#onAnimationEnd", new Runnable(frameLayout, imageView) { // from class: com.xunmeng.pinduoduo.animation.e

                /* renamed from: a  reason: collision with root package name */
                private final FrameLayout f6432a;
                private final ImageView b;

                @Override // java.lang.Runnable
                public void run() {
                    c.AnonymousClass1.c(this.f6432a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6432a = frameLayout;
                    this.b = imageView;
                }
            });
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    public static void a(Activity activity, String str) {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("uni_popup_land_page_animation_5730", true)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ue", "0");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("animation_resource_id", -1);
            if (optInt == -1) {
                return;
            }
            Bitmap bitmap = ((AnimationResourceService) Router.build("AnimationResourceService").getGlobalService(AnimationResourceService.class)).getBitmap(optInt);
            if (bitmap == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071UT\u0005\u0007%s", "0", Integer.valueOf(optInt));
                return;
            }
            Animation b = b.a().b(jSONObject.optString("animation_type"));
            if (b == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071UU", "0");
                return;
            }
            FrameLayout frameLayout = (FrameLayout) activity.getWindow().getDecorView();
            ImageView imageView = new ImageView(activity);
            imageView.setOnClickListener(d.f6431a);
            imageView.setImageBitmap(bitmap);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071UV", "0");
            imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            frameLayout.addView(imageView);
            b.setAnimationListener(new AnonymousClass1(frameLayout, imageView));
            imageView.startAnimation(b);
        } catch (Exception e) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071UF\u0005\u0007%s", "0", l.s(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(View view) {
    }
}
