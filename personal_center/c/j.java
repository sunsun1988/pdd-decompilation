package com.xunmeng.pinduoduo.personal_center.c;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public IconSVGView f19148a;
    private com.xunmeng.pinduoduo.personal_center.entity.l i;
    private TextView j;
    private Map<String, String> k;
    private com.xunmeng.pinduoduo.personal_center.a l;
    private Runnable m;
    private boolean n;

    public void b(final Context context, final IconConfig iconConfig, final Runnable runnable) {
        boolean z;
        if (iconConfig == null) {
            return;
        }
        this.itemView.setTag(R.id.pdd_res_0x7f091126, iconConfig.getPageElSn());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, iconConfig.getText());
        if (iconConfig.isDefault() && iconConfig.iconFontTxt != null) {
            this.f19148a.edit().b(iconConfig.iconFontTxt).g();
        } else if (context == null) {
            return;
        } else {
            Drawable drawable = context.getResources().getDrawable(R.drawable.pdd_res_0x7f070579);
            String imgUrl = iconConfig.getImgUrl();
            if (imgUrl != null) {
                GlideUtils.Builder centerCrop = GlideUtils.with(context).load(imgUrl).placeholder(drawable).error(drawable).centerCrop();
                if (!TextUtils.isEmpty(imgUrl) && imgUrl.endsWith(".gif")) {
                    z = true;
                } else {
                    z = false;
                }
                centerCrop.isWebp(z).build().into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(this.f19148a) { // from class: com.xunmeng.pinduoduo.personal_center.c.j.1
                    @Override // com.xunmeng.pinduoduo.glide.target.b
                    /* renamed from: e */
                    public void k(Drawable drawable2) {
                        if (drawable2 != null) {
                            j.this.f19148a.setImageDrawable(drawable2);
                            iconConfig.picLoaded = true;
                            if (drawable2 instanceof com.bumptech.glide.load.resource.c.c) {
                                j.this.d();
                                ((com.bumptech.glide.load.resource.c.c) drawable2).start();
                            }
                            Runnable runnable2 = runnable;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                        }
                    }
                });
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.k, "page_el_sn", iconConfig.getPageElSn());
        if (com.xunmeng.pinduoduo.personal_center.util.a.c()) {
            com.xunmeng.pinduoduo.personal_center.util.p.a(this.k, iconConfig.trackInfo);
        }
        this.itemView.setOnClickListener(new View.OnClickListener(this, context, iconConfig) { // from class: com.xunmeng.pinduoduo.personal_center.c.k

            /* renamed from: a  reason: collision with root package name */
            private final j f19149a;
            private final Context b;
            private final IconConfig c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19149a.h(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19149a = this;
                this.b = context;
                this.c = iconConfig;
            }
        });
    }

    public void c() {
        com.xunmeng.pinduoduo.personal_center.util.r.b(this.itemView, this.j, this.i);
    }

    public void d() {
        float f;
        if (this.n) {
            f = 27.0f;
        } else {
            f = 37.0f;
        }
        this.f19148a.getLayoutParams().height = ScreenUtil.dip2px(f);
        this.f19148a.getLayoutParams().width = ScreenUtil.dip2px(f);
    }

    public void f(com.xunmeng.pinduoduo.personal_center.entity.l lVar) {
        int i;
        this.i = lVar;
        Map<String, String> map = this.k;
        StringBuilder sb = new StringBuilder();
        if (lVar.h() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append(com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "has_reddot", sb.toString());
    }

    public void g(JSONObject jSONObject) {
        int i;
        int optInt = jSONObject.optInt("type");
        Map<String, String> map = this.k;
        if (optInt > 0) {
            i = 1;
        } else {
            i = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "has_reddot", String.valueOf(i));
    }

    public j(View view, com.xunmeng.pinduoduo.personal_center.a aVar, Runnable runnable, boolean z) {
        super(view);
        this.k = new HashMap();
        setIsRecyclable(false);
        this.n = z;
        this.l = aVar;
        this.m = runnable;
        this.f19148a = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f09268c);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f0918fc);
        com.xunmeng.pinduoduo.personal_center.entity.l lVar = new com.xunmeng.pinduoduo.personal_center.entity.l(0);
        this.i = lVar;
        lVar.g((ViewStub) view.findViewById(R.id.pdd_res_0x7f091eaf));
        this.i.k((ViewStub) view.findViewById(R.id.pdd_res_0x7f091eb2));
        this.i.d((ViewStub) view.findViewById(R.id.pdd_res_0x7f091eb0));
        this.i.l();
        if (z) {
            ViewStub viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091eb2);
            IconSVGView iconSVGView = this.f19148a;
            if (iconSVGView != null) {
                ((ViewGroup.MarginLayoutParams) iconSVGView.getLayoutParams()).topMargin = ScreenUtil.dip2px(12.0f);
            }
            TextView textView = this.j;
            if (textView != null) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).topMargin = ScreenUtil.dip2px(8.0f);
            }
            if (viewStub != null) {
                ((ViewGroup.MarginLayoutParams) viewStub.getLayoutParams()).topMargin = ScreenUtil.dip2px(-8.0f);
                ((ViewGroup.MarginLayoutParams) viewStub.getLayoutParams()).rightMargin = ScreenUtil.dip2px(-14.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Context context, IconConfig iconConfig, View view) {
        if (aa.a()) {
            return;
        }
        EventTrackSafetyUtils.trackEvent(context, new EventWrapper(EventStat.Op.CLICK), this.k);
        ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(iconConfig.getUrl());
        if (url2ForwardProps != null) {
            Logger.logE("IconViewHolder", "type " + url2ForwardProps.getType(), "0");
        }
        Runnable runnable = this.m;
        if (runnable != null) {
            runnable.run();
        }
        if (iconConfig.extra != null && this.l != null && !com.aimi.android.common.auth.b.K()) {
            this.l.w(iconConfig.url);
            RouterService.getInstance().builder(context, "login.html?login_scene=" + iconConfig.extra.f19173a).x(1000, this.l.x()).r();
            return;
        }
        com.xunmeng.pinduoduo.api_login.b.a.a().b().i(context, url2ForwardProps);
    }

    public com.xunmeng.pinduoduo.personal_center.entity.l e() {
        return this.i;
    }
}
