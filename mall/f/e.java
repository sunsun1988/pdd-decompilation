package com.xunmeng.pinduoduo.mall.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.android_ui.PriceTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.bg;
import com.xunmeng.pinduoduo.mall.c.am;
import com.xunmeng.pinduoduo.mall.c.n;
import com.xunmeng.pinduoduo.mall.entity.MallPosterInfo;
import com.xunmeng.pinduoduo.qrcode.api.QRCodeService;
import com.xunmeng.pinduoduo.qrcode.api.c;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.widget.OfflineDrawingCacheView;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends o {
    private Context d;
    private View e;
    private ImageView f;
    private ImageView g;
    private ImageView h;
    private ImageView i;
    private ImageView j;
    private ImageView k;
    private ImageView l;
    private ViewGroup m;
    private TextView n;
    private TextView o;
    private TextView p;
    private TextView q;
    private MallPosterInfo r;
    private ai s;
    private v t;
    private OfflineDrawingCacheView u;
    private boolean v;

    private void w() {
        this.e = LayoutInflater.from(this.d).inflate(R.layout.pdd_res_0x7f0c0317, (ViewGroup) null);
        OfflineDrawingCacheView offlineDrawingCacheView = new OfflineDrawingCacheView(this.d, (ViewGroup) this.e);
        this.u = offlineDrawingCacheView;
        setContentView(offlineDrawingCacheView);
        this.k = (ImageView) findViewById(R.id.pdd_res_0x7f090032);
        this.q = (TextView) findViewById(R.id.pdd_res_0x7f091b4a);
        this.m = (ViewGroup) findViewById(R.id.pdd_res_0x7f090f75);
        this.f = (ImageView) findViewById(R.id.pdd_res_0x7f090c52);
        this.g = (ImageView) findViewById(R.id.pdd_res_0x7f090aff);
        this.h = (ImageView) findViewById(R.id.pdd_res_0x7f090bd9);
        this.i = (ImageView) findViewById(R.id.pdd_res_0x7f090b32);
        this.p = (TextView) findViewById(R.id.pdd_res_0x7f09197f);
        this.n = (TextView) findViewById(R.id.pdd_res_0x7f091933);
        this.o = (TextView) findViewById(R.id.pdd_res_0x7f091af5);
        this.j = (ImageView) findViewById(R.id.pdd_res_0x7f090b34);
        this.l = (ImageView) findViewById(R.id.pdd_res_0x7f090b36);
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.f.f

            /* renamed from: a  reason: collision with root package name */
            private final e f17625a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17625a.c(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17625a = this;
            }
        });
        this.q.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.f.g

            /* renamed from: a  reason: collision with root package name */
            private final e f17626a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17626a.b(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17626a = this;
            }
        });
    }

    private boolean x() {
        boolean z;
        int i;
        TextView textView;
        List<MallPosterInfo.MallShareGood> y = y(this.r.getMallShareGoodsList());
        if (y != null && l.u(y) != 0) {
            int u = l.u(y);
            if (2 == u) {
                y.remove(1);
                u--;
            }
            if (u == 3) {
                z = true;
            } else {
                z = false;
            }
            this.v = z;
            ViewGroup viewGroup = this.m;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
            List<String> mallCouponList = this.r.getMallCouponList();
            if (mallCouponList != null) {
                int u2 = l.u(mallCouponList);
                if (u2 >= 1 && !TextUtils.isEmpty((CharSequence) l.y(mallCouponList, 0))) {
                    this.n.setVisibility(0);
                    l.O(this.n, (CharSequence) l.y(mallCouponList, 0));
                } else {
                    this.n.setVisibility(8);
                }
                if (u2 >= 2 && !TextUtils.isEmpty((CharSequence) l.y(mallCouponList, 1))) {
                    this.o.setVisibility(0);
                    l.O(this.o, (CharSequence) l.y(mallCouponList, 1));
                } else {
                    this.o.setVisibility(8);
                }
            }
            Bitmap encodeQRImage = ((QRCodeService) Router.build("router_qrcode_service").getGlobalService(QRCodeService.class)).encodeQRImage(new c.a().a(ShareService.getInstance().getShareDomain() + "/" + this.r.getPddRoute()).c(ScreenUtil.dip2px(51.0f)).b(ScreenUtil.dip2px(51.0f)).e());
            if (encodeQRImage != null && !encodeQRImage.isRecycled()) {
                this.j.setImageBitmap(encodeQRImage);
            }
            for (int i2 = 0; i2 <= u - 1; i2++) {
                MallPosterInfo.MallShareGood mallShareGood = (MallPosterInfo.MallShareGood) l.y(y, i2);
                String a2 = n.a(mallShareGood.getPrice());
                String headUrl = mallShareGood.getHeadUrl();
                if (i2 == 0) {
                    textView = (TextView) findViewById(R.id.pdd_res_0x7f091bfc);
                    GlideUtils.with(this.d).load(headUrl).into(this.f);
                } else if (1 == i2) {
                    textView = (TextView) findViewById(R.id.pdd_res_0x7f091936);
                    GlideUtils.with(this.d).load(headUrl).into(this.g);
                } else {
                    textView = (TextView) findViewById(R.id.pdd_res_0x7f091afd);
                    GlideUtils.with(this.d).load(headUrl).into(this.h);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) PriceTextView.e);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(12.0f)), 0, 1, 17);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(8.0f)), 1, 2, 17);
                spannableStringBuilder.append((CharSequence) a2);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(12.0f)), 2, spannableStringBuilder.length(), 17);
                l.O(textView, spannableStringBuilder);
            }
            GlideUtils.with(this.d).load(this.r.getMallLogo()).into(this.i);
            MallPosterInfo.MallTagInfo mallTagInfo = this.r.getMallTagInfo();
            if (mallTagInfo != null && !TextUtils.isEmpty(mallTagInfo.getTagUrl())) {
                l.U(this.l, 0);
                GlideUtils.with(this.d).load(mallTagInfo.getTagUrl()).into(this.l);
                this.p.setMaxWidth(ScreenUtil.dip2px(104.0f));
            } else {
                l.U(this.l, 8);
                this.p.setMaxWidth(Integer.MAX_VALUE);
            }
            l.O(this.p, this.r.getMallName());
            return true;
        }
        am.b();
        return false;
    }

    private List<MallPosterInfo.MallShareGood> y(List<MallPosterInfo.MallShareGood> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int u = l.u(list);
        for (int i = 0; i <= u - 1; i++) {
            MallPosterInfo.MallShareGood mallShareGood = (MallPosterInfo.MallShareGood) l.y(list, i);
            if (mallShareGood != null && !TextUtils.isEmpty(mallShareGood.getHeadUrl())) {
                arrayList.add(mallShareGood);
            }
        }
        return arrayList;
    }

    private void z() {
        final Bitmap b = this.u.b(R.id.pdd_res_0x7f090ed0);
        bg.a().e("mall_MallBigImageShareDialog_drawBitmap", new Runnable(this, b) { // from class: com.xunmeng.pinduoduo.mall.f.h

            /* renamed from: a  reason: collision with root package name */
            private final e f17627a;
            private final Bitmap b;

            @Override // java.lang.Runnable
            public void run() {
                this.f17627a.a(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17627a = this;
                this.b = b;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(Bitmap bitmap) {
        try {
            this.s.s = bitmap;
            v vVar = this.t;
            if (vVar != null) {
                vVar.f();
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public e(Context context, MallPosterInfo mallPosterInfo, ai aiVar, v vVar) {
        super(context, R.style.pdd_res_0x7f11020f);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.d = context;
        this.r = mallPosterInfo;
        this.t = vVar;
        this.s = aiVar;
        w();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        v vVar = this.t;
        if (vVar != null) {
            vVar.h();
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (x()) {
            super.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(View view) {
        z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        dismiss();
    }
}
