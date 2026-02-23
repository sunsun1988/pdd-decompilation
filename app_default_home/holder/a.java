package com.xunmeng.pinduoduo.app_default_home.holder;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods;
import com.xunmeng.pinduoduo.app_default_home.i;
import com.xunmeng.pinduoduo.app_default_home.util.n;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements View.OnClickListener {
    private View b;
    private ImageView c;
    private TextView d;
    private HomeGoods e;
    private i f;
    private String g;
    private boolean h;

    private void i() {
        if (this.e == null || this.h || TextUtils.equals(this.f.D(), this.g)) {
            return;
        }
        this.g = this.f.D();
        NewEventTrackerUtils.with(this.b.getContext()).append(n.c(this.e.getTrackInfo())).impr().track();
    }

    public void a(HomeGoods homeGoods, boolean z, int i) {
        this.h = z;
        this.e = homeGoods;
        if (homeGoods == null) {
            l.T(this.b, 4);
            return;
        }
        l.T(this.b, 0);
        this.c.setLayoutParams(new LinearLayout.LayoutParams(i, i));
        GlideUtils.with(this.b.getContext()).load(homeGoods.image_url).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).placeHolder(R.drawable.pdd_res_0x7f0706b3).error(R.drawable.pdd_res_0x7f0706b3).build().into(this.c);
        if (homeGoods.getPriceStyle() == 1 && homeGoods.getPriceWords() != null && l.u(homeGoods.getPriceWords()) > 2) {
            List<String> priceWords = homeGoods.getPriceWords();
            l.O(this.d, ((String) l.y(priceWords, 0)) + ((String) l.y(priceWords, 1)) + ((String) l.y(priceWords, 2)));
        } else {
            String format = ImString.format(R.string.app_default_home_activity_price, SourceReFormat.regularReFormatPrice(homeGoods.price));
            g.a(format).h(0, 1, 11).h(1, 2, 5).h(2, l.m(format), 14).q(this.d);
        }
        i();
    }

    public a(View view, i iVar) {
        this.f = iVar;
        this.b = view;
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa4);
        this.d = (TextView) this.b.findViewById(R.id.pdd_res_0x7f0918b5);
        this.b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!aa.a() && this.e != null) {
            RouterService.getInstance().go(this.b.getContext(), this.e.link_url, NewEventTrackerUtils.with(this.b.getContext()).append(n.c(this.e.getTrackInfo())).click().track());
        }
    }
}
