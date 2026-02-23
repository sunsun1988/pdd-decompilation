package com.xunmeng.pinduoduo.app_favorite_mall.widget.rec_mall_live_view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecMallLiveView extends FrameLayout {
    private ArrayList<RecMallLiveGoodsSimple> b;
    private RecMallLiveGoodsSingle c;
    private RecMallLiveGoodsMore d;
    private View e;
    private ImageView f;
    private ImageView g;
    private TextView h;
    private ImageView i;
    private TextView j;
    private TextView k;

    public void a(FavoriteMallInfo.e eVar, JsonElement jsonElement) {
        if (eVar == null) {
            return;
        }
        o(eVar, jsonElement);
        n(eVar, jsonElement);
        p(eVar);
        m(eVar.d());
        l.O(this.k, eVar.g());
        String f = eVar.f();
        if (f != null) {
            GlideUtils.with(getContext()).load(f).into(this.f);
        }
    }

    public RecMallLiveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList<>();
        l(context);
    }

    public RecMallLiveView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new ArrayList<>();
        l(context);
    }

    private void l(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0248, this);
        this.e = findViewById(R.id.pdd_res_0x7f09083a);
        this.b.add((RecMallLiveGoodsSimple) findViewById(R.id.pdd_res_0x7f09081c));
        this.b.add((RecMallLiveGoodsSimple) findViewById(R.id.pdd_res_0x7f09081d));
        this.b.add((RecMallLiveGoodsSimple) findViewById(R.id.pdd_res_0x7f09081e));
        this.d = (RecMallLiveGoodsMore) findViewById(R.id.pdd_res_0x7f09083b);
        this.c = (RecMallLiveGoodsSingle) findViewById(R.id.pdd_res_0x7f09084c);
        this.f = (ImageView) findViewById(R.id.cover);
        this.g = (ImageView) findViewById(R.id.pdd_res_0x7f091624);
        this.h = (TextView) findViewById(R.id.pdd_res_0x7f0910fc);
        this.i = (ImageView) findViewById(R.id.pdd_res_0x7f091333);
        this.j = (TextView) findViewById(R.id.pdd_res_0x7f091334);
        this.k = (TextView) findViewById(R.id.title);
    }

    private void m(String str) {
        if (TextUtils.isEmpty(str)) {
            this.h.setVisibility(8);
            return;
        }
        this.h.setVisibility(0);
        l.O(this.h, str);
    }

    private void n(FavoriteMallInfo.e eVar, JsonElement jsonElement) {
        FavoriteMallInfo.d imageEntityFromConfig = FavoriteMallInfo.getImageEntityFromConfig(eVar.j(), jsonElement);
        int b = eVar.b();
        if (imageEntityFromConfig != null && b > 0) {
            l.U(this.i, 0);
            this.j.setVisibility(0);
            l.O(this.j, String.valueOf((int) Math.ceil(b / 100.0f)));
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            layoutParams.width = ScreenUtil.dip2px(imageEntityFromConfig.b());
            layoutParams.height = ScreenUtil.dip2px(imageEntityFromConfig.a());
            this.i.setLayoutParams(layoutParams);
            GlideUtils.with(getContext()).load(imageEntityFromConfig.c()).into(this.i);
            return;
        }
        l.U(this.i, 8);
        this.j.setVisibility(8);
    }

    private void o(FavoriteMallInfo.e eVar, JsonElement jsonElement) {
        FavoriteMallInfo.d imageEntityFromConfig = FavoriteMallInfo.getImageEntityFromConfig(eVar.i(), jsonElement);
        if (imageEntityFromConfig != null) {
            l.U(this.g, 0);
            ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
            layoutParams.width = ScreenUtil.dip2px(imageEntityFromConfig.b());
            layoutParams.height = ScreenUtil.dip2px(imageEntityFromConfig.a());
            this.g.setLayoutParams(layoutParams);
            GlideUtils.Builder with = GlideUtils.with(getContext());
            if (TextUtils.isEmpty(eVar.d())) {
                with.transform(new RoundedCornersTransformation(getContext(), ScreenUtil.dip2px(2.0f), 0));
            } else {
                with.transform(new RoundedCornersTransformation(getContext(), 0, 0));
            }
            with.load(imageEntityFromConfig.c()).into(this.g);
            return;
        }
        l.U(this.g, 8);
    }

    private void p(FavoriteMallInfo.e eVar) {
        List<FavoriteMallInfo.f> c = eVar.c();
        if (c != null && l.u(c) != 0) {
            if (l.u(c) == 1) {
                l.T(this.e, 8);
                this.c.setVisibility(0);
                this.c.a((FavoriteMallInfo.f) l.y(c, 0));
                return;
            }
            this.d.setVisibility(8);
            for (int i = 0; i < 3; i++) {
                if (l.u(c) > i) {
                    if (i == 2) {
                        String e = eVar.e();
                        String a2 = eVar.a();
                        if (e != null && l.m(e) > 0) {
                            this.d.setVisibility(0);
                            this.d.a((FavoriteMallInfo.f) l.y(c, i), e, a2);
                            ((RecMallLiveGoodsSimple) l.z(this.b, i)).setVisibility(8);
                        } else {
                            ((RecMallLiveGoodsSimple) l.z(this.b, i)).setVisibility(0);
                            ((RecMallLiveGoodsSimple) l.z(this.b, i)).a((FavoriteMallInfo.f) l.y(c, i));
                        }
                    } else {
                        ((RecMallLiveGoodsSimple) l.z(this.b, i)).setVisibility(0);
                        ((RecMallLiveGoodsSimple) l.z(this.b, i)).a((FavoriteMallInfo.f) l.y(c, i));
                    }
                } else {
                    ((RecMallLiveGoodsSimple) l.z(this.b, i)).setVisibility(4);
                }
            }
            return;
        }
        l.T(this.e, 8);
        this.c.setVisibility(8);
    }
}
