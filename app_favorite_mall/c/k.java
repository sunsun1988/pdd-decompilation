package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_favorite_mall.apm.ArrivalApmViewModel;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallsResponse;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.page_time.f;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public View f7364a;
    public ArrivalApmViewModel b;
    private TextView e;
    private TextView f;
    private View g;
    private View h;

    private k(View view, ArrivalApmViewModel arrivalApmViewModel) {
        super(view);
        this.b = arrivalApmViewModel;
        this.g = view.findViewById(R.id.pdd_res_0x7f090f05);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091723);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091bf4);
        this.h = view.findViewById(R.id.pdd_res_0x7f090f06);
        this.f7364a = view.findViewById(R.id.pdd_res_0x7f090a6a);
    }

    public static k c(LayoutInflater layoutInflater, ViewGroup viewGroup, ArrivalApmViewModel arrivalApmViewModel) {
        return new k(layoutInflater.inflate(R.layout.pdd_res_0x7f0c020b, viewGroup, false), arrivalApmViewModel);
    }

    public void d(FavoriteMallsResponse favoriteMallsResponse, boolean z) {
        String str;
        String str2 = ImString.get(R.string.app_favorite_mall_no_malls);
        if (favoriteMallsResponse != null) {
            str2 = favoriteMallsResponse.getSectionNoDataContent();
            str = favoriteMallsResponse.getSectionNoDataSubContent();
        } else {
            str = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, str2);
        if (!TextUtils.isEmpty(str)) {
            this.f.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, str);
        } else {
            this.f.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f7364a.getLayoutParams();
        if (com.xunmeng.pinduoduo.app_favorite_mall.f.p.n()) {
            com.xunmeng.pinduoduo.util.page_time.f.a(this.itemView, new f.a() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.k.1
                @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                public void b() {
                    if (com.xunmeng.pinduoduo.app_apm_page.apm.a.d(com.xunmeng.pinduoduo.aop_defensor.l.q(k.this.itemView.getContext()))) {
                        k.this.b.j();
                        k.this.b.o();
                    }
                }
            });
        }
        this.f7364a.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.k.2
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (com.xunmeng.pinduoduo.app_apm_page.apm.a.d(com.xunmeng.pinduoduo.aop_defensor.l.q(k.this.itemView.getContext()))) {
                    k.this.b.i();
                    k.this.b.k();
                }
                k.this.f7364a.removeOnLayoutChangeListener(this);
            }
        });
        layoutParams2.topMargin = ScreenUtil.dip2px(60.0f);
        if (!z) {
            layoutParams2.topMargin = 0;
            this.f.setVisibility(8);
            this.g.setBackgroundColor(-1);
            layoutParams.height = -1;
            return;
        }
        this.g.setBackgroundColor(-723724);
    }
}
