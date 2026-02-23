package com.xunmeng.pinduoduo.mall.holder.b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.android_ui.RecRatioImageView;
import com.xunmeng.android_ui.o;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.p;
import com.xunmeng.pinduoduo.mall.view.MallGoodFavView;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends o {
    private MallGoodFavView L;
    private String M;
    private p N;
    private ImageView O;

    private long P(MallGoods mallGoods) {
        CombinedOrderModel i = CombinedOrderModel.i(this.itemView.getContext(), this.M);
        if (i == null) {
            return 0L;
        }
        return i.e.e(this.N, mallGoods.goods_id, 0L);
    }

    public void K(MallGoods mallGoods, boolean z) {
        if (z) {
            this.L.setVisibility(0);
            long P = P(mallGoods);
            if (mallGoods.getSelectedSkuList() != null) {
                if (P > 0) {
                    this.i.setVisibility(8);
                } else if (P == 0 && mallGoods.isFav()) {
                    this.i.setVisibility(8);
                } else {
                    this.i.setVisibility(0);
                }
            } else {
                this.i.setVisibility(0);
            }
            this.L.l(mallGoods, this.N);
            if (this.L.i == 3) {
                ViewGroup.LayoutParams layoutParams = this.L.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.rightMargin = ScreenUtil.dip2px(2.0f);
                    marginLayoutParams.bottomMargin = 0;
                    return;
                }
                return;
            }
            return;
        }
        this.L.setVisibility(8);
    }

    public a(View view, int i, String str, p pVar, WeakReference<BaseFragment> weakReference) {
        super(view, i);
        this.L = (MallGoodFavView) view.findViewById(R.id.pdd_res_0x7f09154c);
        this.M = str;
        this.N = pVar;
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        this.O = imageView;
        if (imageView instanceof RecRatioImageView) {
            ((RecRatioImageView) imageView).setImageViewWidth(ScreenUtil.dip2px(138.0f));
        }
        if (weakReference != null) {
            this.L.k((PDDFragment) weakReference.get(), str, "TYPE_PRODUCT_BIG");
        }
    }

    public TextView J() {
        return this.n;
    }
}
