package com.xunmeng.pinduoduo.search.search_mall.a.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.common_mall.ui_tag.MallHeaderTagManager;
import com.xunmeng.pinduoduo.search.s.j;
import com.xunmeng.pinduoduo.search.search_mall.a.a.a;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends SimpleHolder<a> implements View.OnClickListener {
    private ImageView e;
    private ImageView f;
    private TextView g;
    private TextView h;
    private LinearLayout i;
    private LinearLayout j;
    private LinearLayout k;
    private ViewGroup l;
    private ViewGroup m;
    private View n;
    private a o;
    private a.C0832a p;
    private a.C0832a q;
    private MallHeaderTagManager r;
    private final int s;
    private final Context t;
    private final WeakReference<PDDFragment> u;

    public void b(a.C0832a c0832a, ImageView imageView, TextView textView, ViewGroup viewGroup) {
        String formatPrice;
        if (c0832a == null) {
            l.U(imageView, 4);
            viewGroup.setVisibility(4);
            return;
        }
        l.U(imageView, 0);
        viewGroup.setVisibility(0);
        GlideUtils.with(this.t).load(c0832a.b()).diskCacheStrategy(DiskCacheStrategy.SOURCE).placeHolder(R.drawable.pdd_res_0x7f0703ac).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(imageView);
        if (c0832a.g() != 0 && !TextUtils.isEmpty(c0832a.e())) {
            formatPrice = c0832a.e();
        } else {
            formatPrice = SourceReFormat.formatPrice(c0832a.c(), false, false);
        }
        if (TextUtils.isEmpty(formatPrice)) {
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        l.O(textView, formatPrice);
    }

    public void c(a.C0832a c0832a, int i) {
        if (c0832a != null && this.o != null) {
            String d = c0832a.d();
            String b = c0832a.b();
            if (!TextUtils.isEmpty(d) && !TextUtils.isEmpty(b)) {
                String str = "?";
                if (d.contains("?")) {
                    str = "&";
                }
                d = d.concat(str).concat("thumb_url=").concat(Uri.encode(b)).concat("&page_from=").concat("23");
            }
            j.g(this.t, d, e.b(this.u.get(), this.o.b(), getAdapterPosition(), c0832a, i));
        }
    }

    public void d(int i) {
        View view = this.n;
        if (view != null) {
            l.T(view, i);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.e) {
            c(this.p, 0);
        } else if (view == this.f) {
            c(this.q, 1);
        }
    }

    public f(ViewGroup viewGroup, View view, WeakReference<PDDFragment> weakReference, MallHeaderTagManager mallHeaderTagManager, String str) {
        super(view);
        Context context = view.getContext();
        this.t = context;
        this.u = weakReference;
        this.e = (ImageView) findById(R.id.pdd_res_0x7f090a87);
        this.f = (ImageView) findById(R.id.pdd_res_0x7f090bed);
        this.g = (TextView) findById(R.id.pdd_res_0x7f09187e);
        this.h = (TextView) findById(R.id.pdd_res_0x7f091b26);
        this.i = (LinearLayout) findById(R.id.pdd_res_0x7f090e51);
        this.j = (LinearLayout) findById(R.id.pdd_res_0x7f090f53);
        this.k = (LinearLayout) findById(R.id.pdd_res_0x7f090f8c);
        this.l = (ViewGroup) findById(R.id.pdd_res_0x7f090a89);
        this.m = (ViewGroup) findById(R.id.pdd_res_0x7f090bee);
        this.n = findById(R.id.pdd_res_0x7f090353);
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this);
        }
        this.r = mallHeaderTagManager;
        this.s = ScreenUtil.getDisplayWidth(context) - ((((com.xunmeng.pinduoduo.search.d.b.q * 2) + (com.xunmeng.pinduoduo.search.d.b.aq * 2)) + com.xunmeng.pinduoduo.search.d.b.m) + com.xunmeng.pinduoduo.search.d.b.p);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: a */
    public void bindData(a aVar) {
        ImageView imageView;
        TextView textView;
        ViewGroup viewGroup;
        super.bindData(aVar);
        this.o = aVar;
        if (aVar == null) {
            return;
        }
        this.p = aVar.d(0);
        a.C0832a d = aVar.d(1);
        this.q = d;
        a.C0832a c0832a = this.p;
        if (c0832a != null && (imageView = this.e) != null && (textView = this.g) != null && (viewGroup = this.l) != null && d != null && this.f != null && this.h != null && this.m != null) {
            b(c0832a, imageView, textView, viewGroup);
            b(this.q, this.f, this.h, this.m);
        }
        this.r.b(this.i);
        this.r.b(this.j);
        this.r.b(this.k);
        this.r.d(this.k, this.s, aVar.g(), com.xunmeng.pinduoduo.app_search_common.b.a.g);
        this.r.d(this.i, this.s, aVar.e(), com.xunmeng.pinduoduo.app_search_common.b.a.g);
        this.r.d(this.j, this.s, aVar.f(), com.xunmeng.pinduoduo.app_search_common.b.a.g);
    }
}
