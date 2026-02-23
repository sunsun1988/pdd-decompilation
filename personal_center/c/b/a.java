package com.xunmeng.pinduoduo.personal_center.c.b;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.JsonElement;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.skin.SkinUtil;
import com.xunmeng.pinduoduo.personal_center.entity.IntroInfo;
import com.xunmeng.pinduoduo.personal_center.entity.k;
import com.xunmeng.pinduoduo.personal_center.util.PersonalConstant;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a extends RecyclerView.ViewHolder implements View.OnClickListener, com.xunmeng.pinduoduo.personal_center.widget.a {
    private TextView C;
    private IconSVGView D;
    private boolean E;
    private ViewGroup F;
    private TextView G;
    private View H;
    private ImageView I;
    private ImageView J;
    private ImageView K;
    private ViewGroup L;
    private TextView M;
    private IconSVGView N;
    private IconSVGView O;

    /* renamed from: a  reason: collision with root package name */
    protected View f19127a;
    protected ProductListView b;
    protected ViewGroup c;
    public FlexibleImageView d;
    protected View g;
    protected IntroInfo h;
    protected View i;
    public ImageView j;
    protected ViewStub k;
    protected boolean l;
    String m;

    private void P() {
        if (this.D != null && com.aimi.android.common.auth.b.K()) {
            int l = com.xunmeng.pinduoduo.api_login.b.a.a().b().l();
            if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.personal_center.util.e.c(l))) {
                this.D.setVisibility(0);
                this.D.setFocusable(true);
                this.D.setContentDescription(this.C.getText());
                if (l != 4) {
                    if (l != 5) {
                        if (l != 11) {
                            if (l == 12) {
                                this.D.setTextAndColor(ImString.getString((int) R.string.app_personal_login_icon_qq), IconSVGView.toHexEncodingString(-15550475));
                                return;
                            }
                            return;
                        }
                        this.D.setTextAndColor(ImString.getString((int) R.string.app_personal_login_icon_microblog), IconSVGView.toHexEncodingString(-2415332));
                        return;
                    }
                    this.D.setTextAndColor(ImString.getString((int) R.string.app_personal_login_icon_phone), IconSVGView.toHexEncodingString(-15550475));
                    return;
                }
                this.D.setTextAndColor(ImString.getString((int) R.string.app_personal_login_icon_wechat), IconSVGView.toHexEncodingString(-14569216));
                return;
            }
            this.D.setVisibility(8);
        }
    }

    private void R(String str) {
        this.C.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.C.setSingleLine();
        this.C.setEllipsize(TextUtils.TruncateAt.END);
        l.O(this.C, str);
    }

    private void U() {
        IntroInfo introInfo = this.h;
        if (introInfo != null) {
            RouterService.getInstance().go(q(), introInfo.getLinkUrl(), EventTrackSafetyUtils.with(q()).pageElSn(this.h.getPageElSn()).click().track());
        }
    }

    private void X(int i, int i2) {
        IntroInfo introInfo = this.h;
        if (introInfo != null && TextUtils.isEmpty(introInfo.getSkinTextcolor())) {
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{16842919}}, new int[]{i, i2});
            this.M.setTextColor(colorStateList);
            this.N.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int r(boolean z) {
        if (z) {
            return 107;
        }
        return 149;
    }

    static int s(boolean z) {
        if (z) {
            return 183;
        }
        return 225;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void A() {
        if (this.l) {
            l.T(this.i, 8);
            View view = this.H;
            if (view != null) {
                l.T(view, 8);
            }
        }
    }

    public void B(Drawable drawable, Drawable drawable2) {
        final StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842919}, drawable);
        stateListDrawable.addState(new int[]{16842919}, drawable2);
        ThreadPool.getInstance().uiTask(ThreadBiz.Personal, "HeaderViewHolder#setImageSelector", new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.c.b.a.4
            @Override // java.lang.Runnable
            public void run() {
                a.this.j.setImageDrawable(stateListDrawable);
            }
        });
    }

    public int o() {
        if (this.E) {
            return 227433;
        }
        return 227434;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context q() {
        return this.itemView.getContext();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074lY", "0");
        u();
        P();
    }

    public void y(HomeTabList homeTabList) {
        if (this.c == null) {
            return;
        }
        if (homeTabList != null && homeTabList.top_skin != null && homeTabList.top_skin.other_page != null) {
            SkinUtil.applyBackground(this.c, null, 0);
            TextView textView = this.C;
            if (textView != null) {
                SkinUtil.applyTextColor(textView, homeTabList.top_skin.other_page.user_name_color);
            }
            IconSVGView iconSVGView = this.D;
            if (iconSVGView != null) {
                V(iconSVGView, homeTabList.top_skin.other_page.login_icon_color, r.b(this.D.getNormalColor(), -1));
            }
            int b = r.b(homeTabList.top_skin.other_page.medal_wall_color, -10987173);
            IntroInfo introInfo = this.h;
            if (introInfo != null) {
                introInfo.setSkinTextcolor(homeTabList.top_skin.other_page.medal_wall_color);
                TextView textView2 = this.M;
                if (textView2 != null) {
                    SkinUtil.applyTextColor(textView2, homeTabList.top_skin.other_page.medal_wall_color);
                }
                if (this.L != null) {
                    for (int i = 0; i < this.L.getChildCount(); i++) {
                        View childAt = this.L.getChildAt(i);
                        if (childAt instanceof TextView) {
                            ((TextView) childAt).setTextColor(b);
                        }
                    }
                }
                IconSVGView iconSVGView2 = this.N;
                if (iconSVGView2 != null) {
                    iconSVGView2.edit().d(b).e(b).g();
                }
                IconSVGView iconSVGView3 = this.O;
                if (iconSVGView3 != null) {
                    iconSVGView3.edit().d(b).e(b).g();
                }
            }
            this.m = homeTabList.top_skin.other_page.medal_wall_color;
            return;
        }
        SkinUtil.applyBackground(this.c, null, -1);
        TextView textView3 = this.C;
        if (textView3 != null) {
            textView3.setTextColor(h.a("#212122"));
        }
        P();
        IntroInfo introInfo2 = this.h;
        if (introInfo2 != null) {
            introInfo2.setSkinTextcolor(null);
            z();
        }
        this.m = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        IntroInfo introInfo;
        final IntroInfo.a aVar;
        float f;
        String str;
        float f2;
        String str2;
        if (this.h != null && this.j != null && this.M != null && this.N != null) {
            if (com.xunmeng.pinduoduo.personal_center.util.e.n() && (aVar = this.h.entrances) != null) {
                l.T(this.H, 0);
                l.T(this.i, 8);
                l.U(this.I, 8);
                l.U(this.J, 8);
                l.U(this.K, 8);
                if (aVar.b != null && l.u(aVar.b) > 0 && (str = (String) l.y(aVar.b, 0)) != null) {
                    float f3 = 22.0f;
                    if (aVar.e > 0) {
                        f2 = aVar.e;
                    } else {
                        f2 = 22.0f;
                    }
                    int dip2px = ScreenUtil.dip2px(f2);
                    if (aVar.f > 0) {
                        f3 = aVar.f;
                    }
                    int dip2px2 = ScreenUtil.dip2px(f3);
                    int dip2px3 = ScreenUtil.dip2px(2.0f);
                    if (aVar.d == 0) {
                        l.U(this.I, 0);
                        GlideUtils.with(q()).load(str).centerCrop().decodeDesiredSize(dip2px, dip2px2).into(this.I);
                        com.xunmeng.pinduoduo.personal_center.util.e.f(this.I, dip2px + dip2px3, dip2px2 + dip2px3);
                    } else if (aVar.d == 1) {
                        l.U(this.I, 0);
                        GlideUtils.with(q()).load(str).centerCrop().decodeDesiredSize(dip2px, dip2px2).transform(new CircleAvatarTransform(q(), ScreenUtil.dip2px(0.5f), 167772160, ScreenUtil.dip2px(1.0f), -1)).into(this.I);
                        int i = dip2px + dip2px3;
                        int i2 = dip2px3 + dip2px2;
                        com.xunmeng.pinduoduo.personal_center.util.e.f(this.I, i, i2);
                        if (l.u(aVar.b) > 1 && (str2 = (String) l.y(aVar.b, 1)) != null) {
                            l.U(this.J, 0);
                            GlideUtils.with(q()).load(str2).centerCrop().decodeDesiredSize(dip2px, dip2px2).transform(new CircleAvatarTransform(q(), ScreenUtil.dip2px(0.5f), 167772160, ScreenUtil.dip2px(1.0f), -1)).into(this.J);
                            com.xunmeng.pinduoduo.personal_center.util.e.f(this.J, i, i2);
                        }
                    }
                }
                if (aVar.f19174a != null) {
                    this.L.removeAllViews();
                    Iterator V = l.V(aVar.f19174a);
                    while (V.hasNext()) {
                        com.xunmeng.pinduoduo.personal_center.entity.c cVar = (com.xunmeng.pinduoduo.personal_center.entity.c) V.next();
                        if (cVar != null) {
                            if (cVar.f19178a == 1) {
                                TextView textView = new TextView(q());
                                textView.setIncludeFontPadding(false);
                                l.O(textView, cVar.b);
                                textView.setTextColor(r.b(cVar.d, -10987173));
                                if (cVar.c != 0) {
                                    f = cVar.c;
                                } else {
                                    f = 13.0f;
                                }
                                textView.setTextSize(1, f);
                                textView.setSingleLine();
                                textView.setMaxLines(1);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                this.L.addView(textView);
                            } else if (cVar.f19178a == 2 && !TextUtils.isEmpty(cVar.e)) {
                                ImageView imageView = new ImageView(this.itemView.getContext());
                                GlideUtils.with(this.itemView.getContext()).load(cVar.e).decodeDesiredSize(ScreenUtil.dip2px(cVar.f), ScreenUtil.dip2px(cVar.g)).into(imageView);
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                                int dip2px4 = ScreenUtil.dip2px(1.0f);
                                layoutParams.rightMargin = dip2px4;
                                layoutParams.leftMargin = dip2px4;
                                this.L.addView(imageView, layoutParams);
                            }
                        }
                    }
                }
                final IEventTrack.Builder with = ITracker.event().with(q());
                try {
                    if (aVar.c != null && aVar.c.isJsonObject()) {
                        for (Map.Entry<String, JsonElement> entry : aVar.c.getAsJsonObject().entrySet()) {
                            with.append(entry.getKey(), entry.getValue().getAsString());
                        }
                    }
                } catch (Throwable th) {
                    Logger.logI("HeaderViewHolder", "updateIntroView tracker error: " + th, "0");
                }
                with.impr().track();
                this.H.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.personal_center.c.b.a.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        RouterService.getInstance().go(a.this.q(), aVar.g, with.click().track());
                    }
                });
                return;
            }
            View view = this.H;
            if (view != null) {
                l.T(view, 8);
            }
            if (!this.l || ((introInfo = this.h) != null && !TextUtils.isEmpty(introInfo.getTitle()) && !TextUtils.isEmpty(this.h.getLinkUrl()))) {
                l.T(this.i, 0);
                if (TextUtils.isEmpty(this.h.getImageUrl()) && TextUtils.isEmpty(this.h.getSelectedImageUrl())) {
                    l.U(this.j, 8);
                } else {
                    l.U(this.j, 0);
                    this.j.getLayoutParams().height = ScreenUtil.dip2px(this.h.getHeight());
                    this.j.getLayoutParams().width = ScreenUtil.dip2px(this.h.getWidth());
                    W(this.h.getImageUrl(), this.h.getSelectedImageUrl(), ScreenUtil.dip2px(this.h.getWidth()), ScreenUtil.dip2px(this.h.getHeight()));
                }
                EventTrackSafetyUtils.with(q()).pageElSn(this.h.getPageElSn()).impr().track();
                X(this.h.getTitleColor(), this.h.getSelectedTitleColor());
                l.O(this.M, this.h.getTitle());
                return;
            }
            return;
        }
        A();
    }

    public a(View view) {
        super(view);
        this.E = false;
        this.l = com.xunmeng.pinduoduo.personal_center.util.a.d();
        this.c = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090f0d);
        this.f19127a = view.findViewById(R.id.pdd_res_0x7f091598);
        this.d = (FlexibleImageView) view.findViewById(R.id.pdd_res_0x7f090b83);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091a41);
        this.C = textView;
        if (textView != null && Build.VERSION.SDK_INT >= 28 && AbTest.isTrue("ab_personal_fix_big_height_user_name_6970", true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lS", "0");
            this.C.setFallbackLineSpacing(false);
        }
        this.D = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090b1d);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090b1c);
        if (findViewById != null && AbTest.isTrue("ab_personal_no_nickname_arrow_6820", false)) {
            l.T(findViewById, 8);
            IconSVGView iconSVGView = this.D;
            if (iconSVGView != null) {
                ((ViewGroup.MarginLayoutParams) iconSVGView.getLayoutParams()).rightMargin = ScreenUtil.dip2px(6.0f);
            }
        }
        this.F = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090fc4);
        this.g = view.findViewById(R.id.pdd_res_0x7f091cb0);
        this.G = (TextView) view.findViewById(R.id.pdd_res_0x7f090392);
        this.i = view.findViewById(R.id.pdd_res_0x7f090ea3);
        this.H = view.findViewById(R.id.pdd_res_0x7f090ea4);
        this.j = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ae8);
        this.M = (TextView) view.findViewById(R.id.pdd_res_0x7f09191e);
        this.I = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909cf);
        this.J = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909d0);
        this.K = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909d1);
        this.L = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d69);
        this.O = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090aea);
        this.N = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090ae9);
        this.k = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091eb5);
        FlexibleImageView flexibleImageView = this.d;
        if (flexibleImageView != null) {
            flexibleImageView.setOnClickListener(this);
        }
        TextView textView2 = this.C;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        ViewGroup viewGroup = this.F;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        TextView textView3 = this.G;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
            l.O(this.G, ImString.get(R.string.app_personal_click_login));
        }
    }

    private String Q() {
        String p = com.aimi.android.common.auth.b.p();
        if (!TextUtils.isEmpty(p)) {
            Logger.logI("HeaderViewHolder", "getAvatarUrl getAvatar url:" + p, "0");
            return p;
        }
        Iterator V = l.V(com.xunmeng.pinduoduo.api_login.b.a.a().b().s());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.api_login.entity.b bVar = (com.xunmeng.pinduoduo.api_login.entity.b) V.next();
            if (bVar != null) {
                String e = bVar.e();
                String h = bVar.h();
                if (!TextUtils.isEmpty(e) && TextUtils.equals(e, com.aimi.android.common.auth.b.g()) && !TextUtils.isEmpty(h)) {
                    Logger.logI("HeaderViewHolder", "getAvatarUrl loginSavedAccountItems url:" + h, "0");
                    return h;
                }
            }
        }
        return com.pushsdk.a.d;
    }

    private void S() {
        if (!com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().a(q());
            return;
        }
        RouterService.getInstance().go(q(), "personal_profile.html", null);
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_section", "header");
        l.I(hashMap, "page_element", "edit");
        l.I(hashMap, "page_el_sn", "99970");
        EventTrackSafetyUtils.trackEvent(q(), EventStat.Event.PERSONAL_CLICK, hashMap);
    }

    private void T() {
        RouterService.getInstance().go(q(), PersonalConstant.getUrlMedalWall(), EventTrackSafetyUtils.with(q()).pageElSn(327399).click().track());
    }

    private static void V(IconSVGView iconSVGView, String str, int i) {
        if (r.d(str)) {
            iconSVGView.edit().d(r.b(str, i)).g();
        }
    }

    private void W(final String str, final String str2, final int i, final int i2) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "HeaderViewHolder#loadImageDrawable", new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.c.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        Object fetch = GlideUtils.with(a.this.q()).load(str).override(i, i2).fetch(i, i2);
                        Object fetch2 = GlideUtils.with(a.this.q()).load(str2).override(i, i2).fetch(i, i2);
                        if (fetch != null && fetch2 != null) {
                            if ((fetch instanceof Drawable) && (fetch2 instanceof Drawable)) {
                                a.this.B((Drawable) fetch, (Drawable) fetch2);
                            } else {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074lQ", "0");
                            }
                        } else {
                            Logger.logI("HeaderViewHolder", "loadImageDrawable image:" + fetch + " selectedImage" + fetch2, "0");
                        }
                    } else {
                        Logger.logI("HeaderViewHolder", "loadImageDrawable URL is null, imageUrl:" + str + " selectedImageUrl" + str2, "0");
                    }
                } catch (InterruptedException e) {
                    Logger.logI("HeaderViewHolder", "loadImageDrawable InterruptedException:" + e, "0");
                } catch (ExecutionException e2) {
                    Logger.logI("HeaderViewHolder", "loadImageDrawable ExecutionException:" + e2, "0");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int t(boolean z) {
        return s(z) + 30;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        if (id != R.id.pdd_res_0x7f090b83 && id != R.id.pdd_res_0x7f091a41 && id != R.id.pdd_res_0x7f090392) {
            if (id == R.id.pdd_res_0x7f090ea3) {
                IntroInfo introInfo = this.h;
                if (introInfo != null && !TextUtils.isEmpty(introInfo.getLinkUrl())) {
                    U();
                    return;
                } else {
                    T();
                    return;
                }
            }
            return;
        }
        S();
    }

    protected void u() {
        String v = com.aimi.android.common.auth.b.v();
        R(v);
        this.C.setVisibility(0);
        String Q = Q();
        Logger.logI("HeaderViewHolder", "refreshAvatarAndNickName abDefendDefaultAvatarPerf login = " + v + ", avatar:" + Q, "0");
        if (TextUtils.isEmpty(Q)) {
            this.d.setImageResource(R.drawable.pdd_res_0x7f0704a5);
        } else {
            GlideUtils.with(this.itemView.getContext()).asBitmap().load(Q).signature(com.aimi.android.common.auth.b.I()).diskCacheStrategy(DiskCacheStrategy.RESULT).transform(new com.xunmeng.pinduoduo.glide.a(this.itemView.getContext())).into(new EmptyTarget<Bitmap>() { // from class: com.xunmeng.pinduoduo.personal_center.c.b.a.1
                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                /* renamed from: b */
                public void onResourceReady(Bitmap bitmap) {
                    if (bitmap != null) {
                        a.this.d.setImageBitmap(bitmap);
                    }
                }
            });
        }
    }

    public void x(k kVar, JSONObject jSONObject, com.xunmeng.pinduoduo.personal_center.entity.f fVar) {
    }

    @Override // com.xunmeng.pinduoduo.personal_center.widget.a
    public View e() {
        return this.itemView;
    }

    @Override // com.xunmeng.pinduoduo.personal_center.widget.a
    public boolean f() {
        return true;
    }

    public void n() {
    }

    public int p() {
        return 0;
    }

    public void w() {
        u();
    }
}
