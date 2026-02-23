package com.xunmeng.pinduoduo.timeline.manager.auto_play;

import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;
import com.xunmeng.pdd_av_foundation.playcontrol.data.BitStream;
import com.xunmeng.pdd_av_foundation.playcontrol.data.PlayConstant;
import com.xunmeng.pdd_av_foundation.playcontrol.data.b;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.mv;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c implements b<Moment.VideoOrder> {
    public static final boolean f = ap.as();

    @Override // com.xunmeng.pinduoduo.timeline.manager.auto_play.b
    public IPlayController b(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof mv) {
            return ((mv) viewHolder).p;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.timeline.manager.auto_play.b
    public Pair<String, Moment.VideoOrder> c(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof mv) {
            return ((mv) viewHolder).t();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.timeline.manager.auto_play.b
    public void e(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof mv) {
            ((mv) viewHolder).Q();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.manager.auto_play.b
    public boolean a(int i) {
        if (i == 110046) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.manager.auto_play.b
    /* renamed from: g */
    public void d(IPlayController iPlayController, Moment.VideoOrder videoOrder) {
        String nativeAutoPlayUrl = videoOrder.getNativeAutoPlayUrl();
        BitStream build = new BitStream.Builder().setPlayUrl(nativeAutoPlayUrl).setWidth(videoOrder.getWidth()).setHeight(videoOrder.getHeight()).setDefaultStream(true).build();
        ArrayList arrayList = new ArrayList();
        arrayList.add(build);
        com.xunmeng.pdd_av_foundation.playcontrol.data.b ak = new b.a().K(1).O(PlayConstant.BUSINESS_ID.APP_TIMELINE_JOIN_ORDER_VIDEO.value).Q(true).R(arrayList).ak();
        PLog.logI("VideoAutoPlay", "start playController = " + iPlayController + ", playUrl = " + nativeAutoPlayUrl, "0");
        iPlayController.k(ak);
        iPlayController.l();
    }
}
