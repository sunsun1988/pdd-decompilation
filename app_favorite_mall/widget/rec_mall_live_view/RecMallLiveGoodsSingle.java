package com.xunmeng.pinduoduo.app_favorite_mall.widget.rec_mall_live_view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.s;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecMallLiveGoodsSingle extends FrameLayout {
    private ImageView b;
    private TextView c;
    private TextView d;

    public void a(FavoriteMallInfo.f fVar) {
        if (fVar != null) {
            setVisibility(0);
            String c = fVar.c();
            if (c != null) {
                GlideUtils.with(getContext()).load(c).into(this.b);
            }
            l.O(this.c, fVar.a());
            s b = fVar.b();
            if (b != null) {
                l.O(this.d, SourceReFormat.regularFormatPrice(b.b()));
                return;
            }
            return;
        }
        setVisibility(8);
    }

    public RecMallLiveGoodsSingle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context);
    }

    public RecMallLiveGoodsSingle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e(context);
    }

    private void e(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c024b, this);
        this.b = (ImageView) findViewById(R.id.pdd_res_0x7f091644);
        this.c = (TextView) findViewById(R.id.title);
        this.d = (TextView) findViewById(R.id.pdd_res_0x7f09124c);
    }
}
