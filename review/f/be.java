package com.xunmeng.pinduoduo.review.f;

import android.support.constraint.ConstraintLayout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.review.b.a;
import com.xunmeng.pinduoduo.review.fragment.CommentPgcBrowseFragmentV2;
import com.xunmeng.pinduoduo.review.widget.BrowserPriceView;
import com.xunmeng.pinduoduo.review.widget.ShaderTextView;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class be {
    private ImageView d;
    private View e;
    private TextView f;
    private TextView g;
    private TextView h;
    private ShaderTextView i;
    private int j = ScreenUtil.dip2px(20.0f);
    private int k = ScreenUtil.dip2px(6.0f);
    private com.xunmeng.pinduoduo.review.entity.h l;
    private a.InterfaceC0804a m;
    private BrowserPriceView n;
    private boolean o;

    private void p(boolean z) {
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (z) {
                layoutParams2.bottomToTop = this.n.getId();
            } else {
                layoutParams2.bottomToTop = this.g.getId();
            }
            this.h.setLayoutParams(layoutParams2);
        }
    }

    private void q(com.xunmeng.pinduoduo.review.d.k kVar) {
        int i;
        ImageView imageView = this.d;
        if (kVar.c != null && com.xunmeng.pinduoduo.review.video.a.b()) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
    }

    private void r(String str) {
        if (!this.m.l()) {
            this.g.setVisibility(4);
        } else if (TextUtils.isEmpty(str)) {
            this.g.setVisibility(4);
        } else {
            this.g.setVisibility(0);
            SpannableString spannableString = new SpannableString(ImString.get(R.string.rmb) + str);
            spannableString.setSpan(new AbsoluteSizeSpan(15, true), 0, 1, 33);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, spannableString);
        }
    }

    private void s(com.xunmeng.pinduoduo.review.entity.h hVar, boolean z) {
        if (hVar.equals(this.l) && !z) {
            return;
        }
        this.l = hVar;
        StringBuilder sb = new StringBuilder(" ");
        sb.append(com.xunmeng.pinduoduo.review.utils.f.d(hVar.d, 6));
        sb.append(com.xunmeng.pinduoduo.review.constants.b.b());
        int length = sb.length();
        sb.append(hVar.h);
        SpannableString spannableString = new SpannableString(sb.toString());
        spannableString.setSpan(new GlideCenterImageSpan(this.i, new GlideCenterImageSpan.a().k(this.j).l(this.j).n(hVar.c).m(true).r(this.k).s(-11711155), null), 0, 1, 33);
        spannableString.setSpan(new ForegroundColorSpan(-2960686), 1, length, 33);
        com.xunmeng.pinduoduo.rich.g.c(spannableString).c().q(this.i);
        this.i.scrollTo(0, 0);
        this.i.a();
        if (!TextUtils.isEmpty(hVar.z)) {
            this.h.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, hVar.z);
            return;
        }
        this.h.setVisibility(8);
    }

    public void a(boolean z) {
        if (z) {
            this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070394);
            com.xunmeng.pinduoduo.review.utils.t.j(this.d, ImString.getString((int) R.string.app_review_close_mute_icon_desc));
            return;
        }
        this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070397);
        com.xunmeng.pinduoduo.review.utils.t.j(this.d, ImString.getString((int) R.string.app_review_mute_icon_desc));
    }

    public void b(com.xunmeng.pinduoduo.review.d.k kVar, String str, boolean z) {
        com.xunmeng.pinduoduo.review.entity.h hVar;
        int i;
        if (kVar == null || (hVar = kVar.f19768a) == null) {
            return;
        }
        EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(this.g.getContext()).pageElSn(5139608).appendSafely("pgc_id", hVar.f19782a);
        if (kVar.c != null) {
            i = 1;
        } else {
            i = 0;
        }
        appendSafely.appendSafely("pgc_type", (Object) Integer.valueOf(i)).impr().track();
        s(hVar, z);
        if (this.o) {
            r(str);
        }
        q(kVar);
    }

    public void c(int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.e, i);
    }

    public be(View view, final a.InterfaceC0804a interfaceC0804a, final CommentPgcBrowseFragmentV2 commentPgcBrowseFragmentV2) {
        this.e = view.findViewById(R.id.pdd_res_0x7f09034e);
        ShaderTextView shaderTextView = (ShaderTextView) view.findViewById(R.id.pdd_res_0x7f0917a9);
        this.i = shaderTextView;
        shaderTextView.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091b7d);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091a7a);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c70);
        this.m = interfaceC0804a;
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f09177d);
        this.n = (BrowserPriceView) view.findViewById(R.id.pdd_res_0x7f090525);
        com.xunmeng.pinduoduo.review.utils.g.c(this.f, -1, -1275068417);
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.review.f.be.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                commentPgcBrowseFragmentV2.s();
            }
        });
        if (!interfaceC0804a.l()) {
            this.g.setVisibility(8);
            this.f.setVisibility(8);
            this.n.setVisibility(8);
        } else {
            com.xunmeng.pinduoduo.goods.share.a o = interfaceC0804a.o();
            if (o == null) {
                this.o = true;
                p(false);
                this.n.setVisibility(8);
                this.f.setVisibility(0);
            } else {
                p(true);
                this.n.a(commentPgcBrowseFragmentV2).b(o);
                this.f.setVisibility(8);
                this.g.setVisibility(8);
            }
        }
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.review.f.be.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                boolean z = !interfaceC0804a.i();
                interfaceC0804a.j(z);
                be.this.a(z);
                commentPgcBrowseFragmentV2.t();
            }
        });
    }
}
