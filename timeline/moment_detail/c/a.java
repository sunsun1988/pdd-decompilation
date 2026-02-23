package com.xunmeng.pinduoduo.timeline.moment_detail.c;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.social.common.entity.AdsConfig;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.social.new_moments.a.ap;
import com.xunmeng.pinduoduo.social.new_moments.a.ay;
import com.xunmeng.pinduoduo.social.new_moments.a.bj;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends ai {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ai
    public List<ab> p() {
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList(2);
        ay ayVar = new ay();
        ayVar.c(this.u);
        arrayList.add(ayVar);
        AdsConfig adsConfig = (AdsConfig) a.C0881a.a(this.u).g(b.f23648a).b();
        if (adsConfig != null && !adsConfig.isShowLikes()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            com.xunmeng.pinduoduo.social.new_moments.a.k kVar = new com.xunmeng.pinduoduo.social.new_moments.a.k();
            kVar.c(this.u);
            arrayList.add(kVar);
        }
        if (adsConfig != null && !adsConfig.isShowComments()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            List<Comment> list = (List) a.C0881a.a(this.u).g(c.f23649a).c(new ArrayList(0));
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            for (int i = 0; i < u; i++) {
                bj bjVar = new bj();
                bjVar.c(this.u);
                Comment comment = (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                comment.setFirstItem(false);
                comment.setLastItem(false);
                comment.setHasMoreComment(false);
                if (i == 0) {
                    comment.setFirstItem(true);
                    if (u == 1) {
                        comment.setLastItem(true);
                    }
                } else if (i == u - 1) {
                    comment.setLastItem(true);
                }
                bjVar.f = comment;
                bjVar.j(list);
                arrayList.add(bjVar);
            }
        }
        boolean g = p.g((Boolean) a.C0881a.a(this.u).g(d.f23650a).c(false));
        ap apVar = new ap();
        apVar.f22319a = g;
        arrayList.add(apVar);
        return arrayList;
    }

    public a(Moment moment) {
        this.u = moment;
    }
}
