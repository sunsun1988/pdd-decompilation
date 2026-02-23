package com.xunmeng.pinduoduo.goods.z;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class s extends n.a<String> implements l {
    private ICommentTrack e;
    private com.xunmeng.pinduoduo.goods.model.m f;

    public s(ICommentTrack iCommentTrack, String str, com.xunmeng.pinduoduo.goods.model.m mVar) {
        super("mall_comment", str);
        this.e = iCommentTrack;
        this.f = mVar;
    }

    public static s c(ICommentTrack iCommentTrack) {
        return new s(iCommentTrack);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    /* renamed from: a */
    public n.a<String> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new s(this.e, str, mVar);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        String extraParams;
        GoodsViewModel from;
        List<String> a2;
        ICommentTrack iCommentTrack = this.e;
        if (iCommentTrack == null) {
            extraParams = null;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).h("exps", extraParams).b(1274367).o().p();
        if ((context instanceof LifecycleOwner) && (from = GoodsViewModel.from((LifecycleOwner) context)) != null && this.f != null && (a2 = from.getMallCommentLabelList().a(this.f)) != null && !a2.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).h("exps", extraParams).h("tag_id", (String) V.next()).b(1274369).o().p();
            }
        }
    }

    private s(ICommentTrack iCommentTrack) {
        this.e = iCommentTrack;
    }
}
