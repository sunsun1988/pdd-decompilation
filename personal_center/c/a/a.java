package com.xunmeng.pinduoduo.personal_center.c.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.JsonElement;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.personal_center.entity.MonthCardInfo;
import com.xunmeng.pinduoduo.personal_center.entity.f;
import com.xunmeng.pinduoduo.personal_center.entity.k;
import com.xunmeng.pinduoduo.personal_center.util.e;
import com.xunmeng.pinduoduo.personal_center.widget.SpringListView;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.ViewHolder implements View.OnClickListener, com.xunmeng.pinduoduo.personal_center.widget.a {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f19121a;
    private TextView h;
    private IconSVGView i;
    private TextView j;
    private View k;
    private View l;
    private Context m;
    private MonthCardInfo n;
    private ProductListView o;
    private SpringListView.a p;
    private final BorderTextView q;

    private void s(MonthCardInfo monthCardInfo) {
        String str;
        boolean z;
        int i;
        this.n = monthCardInfo;
        int i2 = 0;
        l.T(this.l, 0);
        TextView textView = this.j;
        MonthCardInfo monthCardInfo2 = this.n;
        if (monthCardInfo2 != null) {
            str = monthCardInfo2.getTitleDesc();
        } else {
            str = com.pushsdk.a.d;
        }
        l.O(textView, str);
        MonthCardInfo monthCardInfo3 = this.n;
        if (monthCardInfo3 != null && !TextUtils.isEmpty(monthCardInfo3.getTitleDesc())) {
            z = true;
        } else {
            z = false;
        }
        TextView textView2 = this.j;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView2.setVisibility(i);
        View view = this.k;
        if (!z) {
            i2 = 8;
        }
        l.T(view, i2);
        if (this.n != null) {
            ITracker.event().with(this.m).pageElSn(600204).append("user_type", this.n.getButtonSn()).impr().track();
        }
    }

    private void t(String str) {
        this.h.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.h.setSingleLine();
        this.h.setIncludeFontPadding(false);
        this.h.setEllipsize(TextUtils.TruncateAt.END);
        l.O(this.h, str);
    }

    public void b(k kVar) {
        if ((this.o instanceof SpringListView) && this.p == null) {
            SpringListView.a aVar = new SpringListView.a() { // from class: com.xunmeng.pinduoduo.personal_center.c.a.a.1
                @Override // com.xunmeng.pinduoduo.personal_center.widget.SpringListView.a
                public void b(Context context) {
                    this.i = new Scroller(context, new DecelerateInterpolator());
                    this.h = 100;
                    this.f = ScreenUtil.dip2px(151.0f);
                    this.g = ScreenUtil.dip2px(215.0f);
                    this.j = 0.53125d;
                    this.k = true;
                }
            };
            this.p = aVar;
            ((SpringListView) this.o).a(aVar);
        }
        d();
        s(kVar.f19191a);
    }

    public void c(f fVar) {
        final IconConfig iconConfig;
        BorderTextView borderTextView;
        if (AbTest.isTrue("ab_personal_elder_top_icon_6930", false) && fVar != null && fVar.n() != null && l.u(fVar.n()) > 0 && (iconConfig = (IconConfig) l.y(fVar.n(), 0)) != null && !TextUtils.isEmpty(iconConfig.name) && !TextUtils.isEmpty(iconConfig.url) && !TextUtils.isEmpty(iconConfig.text) && (borderTextView = this.q) != null) {
            borderTextView.setText(iconConfig.text);
            this.q.setOnClickListener(new View.OnClickListener(this, iconConfig) { // from class: com.xunmeng.pinduoduo.personal_center.c.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a f19124a;
                private final IconConfig b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19124a.g(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19124a = this;
                    this.b = iconConfig;
                }
            });
            this.q.setVisibility(0);
            if (!TextUtils.isEmpty(iconConfig.page_el_sn)) {
                r(iconConfig).impr().track();
                return;
            }
            return;
        }
        BorderTextView borderTextView2 = this.q;
        if (borderTextView2 != null) {
            borderTextView2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(IconConfig iconConfig, View view) {
        Map<String, String> map;
        if (!TextUtils.isEmpty(iconConfig.page_el_sn)) {
            map = r(iconConfig).click().track();
        } else {
            map = null;
        }
        RouterService.getInstance().go(this.m, iconConfig.url, map);
    }

    public a(View view, ProductListView productListView) {
        super(view);
        this.m = view.getContext();
        this.o = productListView;
        this.f19121a = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b83);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091a41);
        this.q = (BorderTextView) view.findViewById(R.id.pdd_res_0x7f09137c);
        this.f19121a.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.i = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090b1d);
        this.l = view.findViewById(R.id.pdd_res_0x7f0913d8);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f0919a8);
        this.k = view.findViewById(R.id.pdd_res_0x7f0905be);
        this.l.setOnClickListener(this);
        com.xunmeng.pinduoduo.amui.flexibleview.a.a render = ((FlexibleView) view.findViewById(R.id.pdd_res_0x7f091cb0)).getRender();
        render.ap(0);
        render.aq(GradientDrawable.Orientation.TOP_BOTTOM);
        render.U(new int[]{654305244, 652259761});
    }

    private IEventTrack.Builder r(IconConfig iconConfig) {
        IEventTrack.Builder with = ITracker.event().with(this.m);
        String pageElSn = iconConfig.getPageElSn();
        if (!TextUtils.isEmpty(pageElSn)) {
            with.append("page_el_sn", pageElSn);
        }
        if (iconConfig.trackInfo != null) {
            for (Map.Entry<String, JsonElement> entry : iconConfig.trackInfo.entrySet()) {
                with.append(entry.getKey(), com.xunmeng.pinduoduo.basekit.util.l.b(entry.getValue()));
            }
        }
        return with;
    }

    private void u() {
        if (com.aimi.android.common.auth.b.K()) {
            int l = com.xunmeng.pinduoduo.api_login.b.a.a().b().l();
            Logger.logI("Personal.ElderHeaderViewHolder", "updateLoginTypeColor login type:" + l, "0");
            if (!TextUtils.isEmpty(e.c(l))) {
                this.i.setVisibility(0);
                this.i.setFocusable(true);
                this.i.setContentDescription(this.h.getText());
                if (l != 4) {
                    if (l != 5) {
                        if (l != 11) {
                            if (l == 12) {
                                this.i.setTextAndColor(ImString.getString((int) R.string.app_personal_login_icon_qq), IconSVGView.toHexEncodingString(-15550475));
                                return;
                            }
                            return;
                        }
                        this.i.setTextAndColor(ImString.getString((int) R.string.app_personal_login_icon_microblog), IconSVGView.toHexEncodingString(-2415332));
                        return;
                    }
                    this.i.setTextAndColor(ImString.getString((int) R.string.app_personal_login_icon_phone), IconSVGView.toHexEncodingString(-15550475));
                    return;
                }
                this.i.setTextAndColor(ImString.getString((int) R.string.app_personal_login_icon_wechat), IconSVGView.toHexEncodingString(-14569216));
                return;
            }
            this.i.setVisibility(8);
            return;
        }
        this.i.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Integer] */
    public void d() {
        String p = com.aimi.android.common.auth.b.p();
        String v = com.aimi.android.common.auth.b.v();
        Logger.logI("Personal.ElderHeaderViewHolder", "bindProfileData login = " + v + ", mAvatarUrl = " + p, "0");
        t(v);
        this.h.setVisibility(0);
        GlideUtils.Builder asBitmap = GlideUtils.with(this.m).isWebp(true).asBitmap();
        boolean isEmpty = TextUtils.isEmpty(p);
        String str = p;
        if (isEmpty) {
            str = Integer.valueOf((int) R.drawable.pdd_res_0x7f0704a5);
        }
        asBitmap.load(str).signature(com.aimi.android.common.auth.b.I()).diskCache(DiskCacheStrategy.RESULT).transform(new com.xunmeng.pinduoduo.glide.a(this.m)).build().into(new EmptyTarget<Bitmap>() { // from class: com.xunmeng.pinduoduo.personal_center.c.a.a.2
            @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
            /* renamed from: b */
            public void onResourceReady(Bitmap bitmap) {
                if (bitmap != null) {
                    a.this.f19121a.setImageBitmap(bitmap);
                }
            }
        });
        u();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        String str2 = com.pushsdk.a.d;
        if (id != R.id.pdd_res_0x7f090b83 && id != R.id.pdd_res_0x7f091a41) {
            if (id == R.id.pdd_res_0x7f0913d8) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074lO", "0");
                IEventTrack.Builder pageElSn = ITracker.event().with(this.m).pageElSn(600205);
                MonthCardInfo monthCardInfo = this.n;
                if (monthCardInfo != null) {
                    str2 = monthCardInfo.getButtonSn();
                }
                Map<String, String> track = pageElSn.append("user_type", str2).click().track();
                MonthCardInfo monthCardInfo2 = this.n;
                if (monthCardInfo2 != null && !TextUtils.isEmpty(monthCardInfo2.getUrl())) {
                    str = this.n.getUrl();
                } else {
                    str = ImString.get(R.string.app_personal_url_month_card);
                }
                RouterService.getInstance().builder(this.m, str).t(track).E().r();
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ly", "0");
        RouterService.getInstance().builder(this.m, "personal_profile.html").E().r();
        ITracker.event().with(this.m).pageElSn(99970).append("page_section", "header").append("page_element", "edit").click().track();
    }

    @Override // com.xunmeng.pinduoduo.personal_center.widget.a
    public View e() {
        return this.itemView;
    }

    @Override // com.xunmeng.pinduoduo.personal_center.widget.a
    public boolean f() {
        return true;
    }
}
