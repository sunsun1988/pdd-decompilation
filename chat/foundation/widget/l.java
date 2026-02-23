package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.biz.emotion.entity.GifItem;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l extends PopupWindow {
    public static final int d = ScreenUtil.dip2px(160.0f);

    /* renamed from: a  reason: collision with root package name */
    public ImageView f11407a;
    public TextView b;
    public View c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        private l d;
        private Context e;

        public void b(View view) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            this.d.c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int height = view.getHeight() + this.d.c.getMeasuredHeight();
            int width = (view.getWidth() - l.d) / 2;
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + width;
            if (b < 15) {
                width += 15 - b;
            } else {
                int displayWidth = (ScreenUtil.getDisplayWidth(view.getContext()) - 15) - (b + l.d);
                if (displayWidth < 0) {
                    width += displayWidth;
                }
            }
            this.d.showAsDropDown(view, width, -height);
        }

        public a a(GifItem gifItem) {
            if (gifItem != null) {
                if (!TextUtils.isEmpty(gifItem.getImageDescription())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.d.b, gifItem.getImageDescription());
                    this.d.b.setVisibility(0);
                } else {
                    this.d.b.setVisibility(8);
                }
                GlideUtils.with(this.e).load(gifItem.getImageModel()).priority(Priority.IMMEDIATE).cacheConfig(new com.xunmeng.pinduoduo.glide.diskcache.d("chat_gif_glide_cache_key")).diskCacheStrategy(DiskCacheStrategy.SOURCE).into(this.d.f11407a);
            }
            return this;
        }

        public void c() {
            l lVar = this.d;
            if (lVar != null) {
                lVar.dismiss();
            }
        }

        public a(Context context) {
            this.e = context;
            l lVar = new l(context);
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.chat.foundation.widget.PopGifView");
            this.d = lVar;
        }
    }

    public static a e(Context context) {
        return new a(context);
    }

    l(Context context) {
        super(context);
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        setBackgroundDrawable(new ColorDrawable(0));
        setOutsideTouchable(true);
        setFocusable(false);
        setWidth(-2);
        setHeight(-2);
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0143, null);
        this.c = N;
        this.f11407a = (ImageView) N.findViewById(R.id.pdd_res_0x7f090803);
        this.b = (TextView) this.c.findViewById(R.id.pdd_res_0x7f0918a9);
        setContentView(this.c);
    }
}
