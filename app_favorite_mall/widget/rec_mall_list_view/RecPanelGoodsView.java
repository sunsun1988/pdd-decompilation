package com.xunmeng.pinduoduo.app_favorite_mall.widget.rec_mall_list_view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.f.r;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecPanelGoodsView extends LinearLayout {
    private static final int b = ScreenUtil.dip2px(3.0f);
    private LinearLayout c;

    public void a(FavoriteMallInfo favoriteMallInfo) {
        if (favoriteMallInfo == null) {
            setVisibility(8);
            return;
        }
        List<FavoriteMallInfo.Goods> goodsList = favoriteMallInfo.getGoodsList();
        if (goodsList.isEmpty()) {
            setVisibility(8);
            return;
        }
        int displayWidth = (ScreenUtil.getDisplayWidth(getContext()) - ScreenUtil.dip2px(32.0f)) / 3;
        PLog.logI("RecPanelGoodsView", "mall == " + favoriteMallInfo.getMallName() + ", list.size() == " + l.u(goodsList), "0");
        this.c.removeAllViews();
        for (int i = 0; i < l.u(goodsList) && i < 3; i++) {
            FavoriteMallInfo.Goods goods = (FavoriteMallInfo.Goods) l.y(goodsList, i);
            if (goods != null) {
                RecPanelItemView recPanelItemView = new RecPanelItemView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(displayWidth, displayWidth);
                int i2 = 1;
                if (i < l.u(goodsList) - 1) {
                    layoutParams.rightMargin = r.c;
                }
                if (i == 0) {
                    i2 = 0;
                } else if (i != l.u(goodsList) - 1) {
                    i2 = -1;
                }
                recPanelItemView.n(favoriteMallInfo, goods, i2, i);
                this.c.addView(recPanelItemView, layoutParams);
            }
        }
    }

    public RecPanelGoodsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d(context);
    }

    public RecPanelGoodsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d(context);
    }

    private void d(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0238, (ViewGroup) this, true);
        this.c = (LinearLayout) findViewById(R.id.pdd_res_0x7f090534);
    }
}
