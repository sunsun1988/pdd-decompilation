package com.xunmeng.pinduoduo.timeline.moment_feed.a;

import android.support.v7.widget.RecyclerView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.moment_feed.fragment.MomentsRecFeedsFragment;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.timeline.new_moments.section.MomentDetailSection;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends b {
    public static com.android.efix.a ar;
    private int aG;
    private int aH;

    public void at(boolean z, List<CommonGoodsEntity> list, boolean z2) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), list, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, ar, false, 16527).f1422a && list != null && !com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            if (z) {
                this.o.clear();
            }
            PLog.logI("MomentsGoodsSoldOutAdapter", "addRecGoodsList: star recGoodsListSize = " + this.aG, "0");
            int i = 0;
            for (int i2 = 0; i2 < l.u(list); i2++) {
                CommonGoodsEntity commonGoodsEntity = (CommonGoodsEntity) l.y(list, i2);
                if (commonGoodsEntity != null) {
                    i++;
                    cI(new com.xunmeng.pinduoduo.timeline.moment_feed.h.b(commonGoodsEntity), null, this.aG + i2);
                }
            }
            if (z) {
                cH(new com.xunmeng.pinduoduo.timeline.moment_feed.h.a(z2));
            }
            this.aG += i;
            PLog.logI("MomentsGoodsSoldOutAdapter", "addRecGoodsList: end size = " + i + ", recGoodsListSize = " + this.aG, "0");
            a();
        }
    }

    public void au(boolean z, List<Moment> list) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), list}, this, ar, false, 16528).f1422a) {
            return;
        }
        if (list != null && !com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            if (z && this.aG > 0) {
                cH(new com.xunmeng.pinduoduo.timeline.moment_feed.h.c());
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gE", "0");
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Moment moment = (Moment) V.next();
                if (moment != null) {
                    this.aH++;
                    ai aiVar = new ai();
                    aiVar.r(moment);
                    cJ(aiVar, MomentDetailSection.class);
                }
            }
        }
        a();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, ar, false, 16526).f1422a) {
            return;
        }
        if (viewHolder instanceof LoadingFooterHolder) {
            ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.app_timeline_sold_out_footer_text));
        }
        super.onBindLoadingFooter(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_feed.a.b
    public boolean as() {
        if (this.aH > 0) {
            return true;
        }
        return false;
    }

    public a(MomentsRecFeedsFragment momentsRecFeedsFragment) {
        super(momentsRecFeedsFragment);
        this.aG = 0;
        this.aH = 0;
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public String g() {
        return "131564";
    }
}
