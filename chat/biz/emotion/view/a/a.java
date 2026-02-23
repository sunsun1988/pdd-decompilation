package com.xunmeng.pinduoduo.chat.biz.emotion.view.a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.widget.a;
import com.xunmeng.pinduoduo.chat.biz.emotion.entity.AssociateGif;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends RecyclerView.ViewHolder {
    private static Drawable m = new a.b().f(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("fcfcfc")).h(ScreenUtil.dip2px(2.0f)).i().f9055a;
    private static Drawable n = new a.b().f(0).h(ScreenUtil.dip2px(2.0f)).i().f9055a;

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.chat.biz.emotion.a.b f9140a;
    private Context i;
    private FrameLayout j;
    private ImageView k;
    private ImageView l;

    public static a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c00cf, viewGroup, false));
    }

    private void o(ImageView imageView, String str, boolean z, final com.xunmeng.pinduoduo.chat.foundation.b.a aVar) {
        GlideUtils.Builder build = GlideUtils.with(this.i).load(str).override(this.j.getLayoutParams().width, this.j.getLayoutParams().height).transform(new RoundedCornersTransformation(this.i, ScreenUtil.dip2px(2.0f), 0)).placeholder(m).priority(Priority.IMMEDIATE).cacheConfig(new com.xunmeng.pinduoduo.glide.diskcache.d("chat_gif_glide_cache_key")).diskCacheStrategy(DiskCacheStrategy.SOURCE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.a.a.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                com.xunmeng.pinduoduo.chat.foundation.b.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                    return false;
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                com.xunmeng.pinduoduo.chat.foundation.b.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a();
                    return false;
                }
                return false;
            }
        }).build();
        if (z) {
            build = build.asDynamicWebp();
        }
        build.into(imageView);
    }

    private String p(String str) {
        return str + "?imageMogr2/format/webp/thumbnail/64x";
    }

    public void c() {
        GlideUtils.clear(this.k);
        GlideUtils.clear(this.l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(String str) {
        o(this.l, str, false, new com.xunmeng.pinduoduo.chat.foundation.b.a(this) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.a.f
            private final a b;

            @Override // com.xunmeng.pinduoduo.chat.foundation.b.a
            public void a() {
                this.b.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.l, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.k, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(final AssociateGif associateGif, com.xunmeng.pinduoduo.chat.biz.emotion.a.b bVar) {
        this.j.setOnClickListener(new View.OnClickListener(this, associateGif) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.a.g

            /* renamed from: a  reason: collision with root package name */
            private final a f9145a;
            private final AssociateGif b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f9145a.h(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9145a = this;
                this.b = associateGif;
            }
        });
    }

    a(View view) {
        super(view);
        this.i = view.getContext();
        this.j = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090583);
        this.k = (ImageView) view.findViewById(R.id.pdd_res_0x7f090fcf);
        this.l = (ImageView) view.findViewById(R.id.pdd_res_0x7f090803);
    }

    public void d(final AssociateGif associateGif) {
        final String str = (String) m.a.a(associateGif).g(b.f9142a).g(c.f9143a).b();
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f9140a, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, associateGif) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.a.d

            /* renamed from: a  reason: collision with root package name */
            private final a f9144a;
            private final AssociateGif b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f9144a.g(this.b, (com.xunmeng.pinduoduo.chat.biz.emotion.a.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9144a = this;
                this.b = associateGif;
            }
        });
        this.k.setBackgroundDrawable(n);
        this.l.setBackgroundDrawable(n);
        o(this.k, p(str), true, new com.xunmeng.pinduoduo.chat.foundation.b.a(this, str) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.a.e
            private final a b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.chat.foundation.b.a
            public void a() {
                this.b.e(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(AssociateGif associateGif, View view) {
        String description = associateGif.getDescription();
        PLog.logI("CustomGifViewHolder", "bubble customer gif click" + description, "0");
        NewEventTrackerUtils.with(this.i).pageElSn(4261631).append("associate_word_id", description).click().track();
        this.f9140a.a(view, AssociateGif.convertToEmoticon(associateGif));
    }
}
