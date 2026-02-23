package com.xunmeng.pinduoduo.review.f;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.review.entity.PgcGoods;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class at extends ax implements View.OnClickListener {
    private TextView d;
    private TextView i;
    private TextView j;
    private TextView n;
    private TextView o;
    private ImageView p;
    private View q;
    private String r;

    @Override // com.xunmeng.pinduoduo.review.f.ax
    public void c(com.xunmeng.pinduoduo.review.h.c cVar, PDDFragment pDDFragment, int i) {
        if (cVar == null) {
            k();
        } else if (!a(cVar)) {
            k();
        } else {
            PgcGoods.PgcGoodsData pgcGoodsData = cVar.j;
            if (pgcGoodsData == null) {
                k();
                return;
            }
            l();
            this.r = pgcGoodsData.getJumpUrl();
            GlideUtils.with(this.itemView.getContext()).load(pgcGoodsData.getHdUrl()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.p);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, pgcGoodsData.getGoodsName());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, ImString.get(R.string.app_review_pgc_price_symbol) + pgcGoodsData.getPrice());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, pgcGoodsData.getSalesTip());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, ImString.getString(R.string.app_review_pgc_goods_num, Integer.valueOf(cVar.n)));
        }
    }

    public at(View view) {
        super(view);
        this.p = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aad);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c5);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f0918be);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091a43);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f09189b);
        this.q = view.findViewById(R.id.pdd_res_0x7f090332);
        this.o.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.p.setColorFilter(new PorterDuffColorFilter(134217728, PorterDuff.Mode.SRC_OVER));
    }

    public static boolean a(com.xunmeng.pinduoduo.review.h.c cVar) {
        if (cVar.z() > 1 && cVar.c == 2) {
            return true;
        }
        return false;
    }

    public static at b(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new at(layoutInflater.inflate(R.layout.pdd_res_0x7f0c044a, viewGroup, false));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a() || TextUtils.isEmpty(this.r)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ei", "0", this.r);
        RouterService.getInstance().go(this.itemView.getContext(), this.r, null);
    }
}
