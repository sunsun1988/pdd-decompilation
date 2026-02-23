package com.xunmeng.pinduoduo.social.common.side;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class IndexLineLayout extends FrameLayout {
    private Context c;
    private View d;
    private TextView e;
    private View f;
    private ImageView g;
    private TextView h;

    public void a(SideBarIndex.IBarIndex iBarIndex) {
        b(iBarIndex, false);
    }

    private void i(Context context) {
        this.c = context;
        j(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c055d, this));
    }

    public IndexLineLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        i(context);
    }

    public IndexLineLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i(context);
    }

    private void j(View view) {
        this.d = view.findViewById(R.id.pdd_res_0x7f090072);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091884);
        this.f = view.findViewById(R.id.pdd_res_0x7f090e94);
        this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a88);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f2);
    }

    public void b(SideBarIndex.IBarIndex iBarIndex, boolean z) {
        int color = getResources().getColor(R.color.pdd_res_0x7f060351);
        if (iBarIndex instanceof SideBarIndex.CharBarIndex) {
            this.e.setVisibility(0);
            l.T(this.f, 8);
            l.O(this.e, ((SideBarIndex.CharBarIndex) iBarIndex).getWord());
            if (z) {
                this.e.setTextColor(color);
            }
        } else if (iBarIndex instanceof SideBarIndex.DrawableBarIndex) {
            this.e.setVisibility(8);
            l.T(this.f, 0);
            SideBarIndex.DrawableBarIndex drawableBarIndex = (SideBarIndex.DrawableBarIndex) iBarIndex;
            this.g.setImageDrawable(a.a(getResources().getDrawable(drawableBarIndex.getSelected()), getResources().getColor(R.color.pdd_res_0x7f060363)));
            l.O(this.h, drawableBarIndex.getHints());
            if (z) {
                ImageView imageView = this.g;
                imageView.setImageDrawable(a.a(imageView.getDrawable(), color));
                this.h.setTextColor(color);
            }
        }
    }
}
