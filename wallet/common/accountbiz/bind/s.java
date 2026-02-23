package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class s extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public boolean f25376a;
    final float b = ScreenUtil.getDisplayDensity();
    private final RecyclerView.Adapter<?> e;
    private boolean f;

    private int g(float f) {
        return (int) ((f * this.b) + 0.5f);
    }

    public void c(Rect rect, View view, int i) {
        float f;
        int g;
        int g2;
        int i2;
        int i3 = 0;
        switch (i) {
            case 1:
                if (this.f) {
                    f = 19.0f;
                } else {
                    f = 6.0f;
                }
                g = g(f);
                i2 = 0;
                g2 = 0;
                break;
            case 2:
                g = g(24.0f);
                g2 = g(10.0f);
                i2 = 0;
                break;
            case 3:
                i2 = g(20.0f);
                i3 = i2;
                g = 0;
                g2 = 0;
                break;
            case 4:
            case 8:
                i2 = g(20.0f);
                g2 = g(this.f25376a ? 8.0f : 3.0f);
                i3 = i2;
                g = 0;
                break;
            case 5:
                g = g(24.0f);
                i2 = 0;
                g2 = 0;
                break;
            case 6:
                g = g(this.f25376a ? 8.0f : 24.0f);
                i2 = 0;
                g2 = 0;
                break;
            case 7:
            default:
                g = 0;
                i2 = 0;
                g2 = 0;
                break;
        }
        rect.set(i3, g, i2, g2);
    }

    public s(RecyclerView.Adapter<?> adapter) {
        this.e = adapter;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        c(rect, view, this.e.getItemViewType(((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition()));
    }

    public void d(boolean z) {
        this.f = z;
    }
}
