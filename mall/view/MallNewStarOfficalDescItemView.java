package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.aa;
import com.xunmeng.pinduoduo.mall.entity.ai;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallNewStarOfficalDescItemView extends FrameLayout implements View.OnClickListener {
    private Context c;
    private ImageView d;
    private TextView e;
    private View f;
    private View g;
    private ai.a h;

    public MallNewStarOfficalDescItemView(Context context) {
        this(context, null);
    }

    public MallNewStarOfficalDescItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int j(Paint paint, String str, boolean z, boolean z2) {
        int i;
        int i2;
        if (paint == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        int b = (int) com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str);
        if (z) {
            i = ScreenUtil.dip2px(20.0f);
        } else {
            i = 0;
        }
        int i3 = b + i;
        if (z2) {
            i2 = ScreenUtil.dip2px(20.0f);
        } else {
            i2 = 0;
        }
        return i3 + i2 + (this.d.getVisibility() == 0 ? ScreenUtil.dip2px(14.0f) : 0);
    }

    public int a(boolean z, boolean z2, aa.a aVar) {
        int i;
        if (aVar == null) {
            return 0;
        }
        if (!z) {
            this.g.setPadding(0, 0, 0, 0);
        }
        View view = this.f;
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        ai.b a2 = aVar.a();
        if (a2 != null && !TextUtils.isEmpty(a2.b)) {
            GlideUtils.with(this.c).load(a2.b).into(this.d);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 8);
        }
        ai.a b = aVar.b();
        this.h = b;
        if (b != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, b.j());
            try {
                this.e.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(this.h.l()));
            } catch (Exception unused) {
            }
            return j(this.e.getPaint(), this.h.j(), z, z2);
        }
        return 0;
    }

    public void b(boolean z) {
        if (!z) {
            return;
        }
        this.g.setPadding(ScreenUtil.dip2px(8.0f), 0, 0, 0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams.leftMargin = ScreenUtil.dip2px(8.0f);
        this.f.setLayoutParams(layoutParams);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ai.a aVar = this.h;
        if (aVar != null && !TextUtils.isEmpty(aVar.b)) {
            RouterService.getInstance().go(getContext(), this.h.b, null);
            NewEventTrackerUtils.with(this.c).pageElSn(5275708).click().track();
        }
    }

    public MallNewStarOfficalDescItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = context;
        i(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c032b, (ViewGroup) this, true));
    }

    private void i(View view) {
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090af0);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091923);
        this.f = view.findViewById(R.id.pdd_res_0x7f090983);
        this.g = view.findViewById(R.id.pdd_res_0x7f091d82);
        view.setOnClickListener(this);
    }
}
