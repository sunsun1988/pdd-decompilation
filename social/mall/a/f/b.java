package com.xunmeng.pinduoduo.social.mall.a.f;

import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.mall.a.h.c;
import com.xunmeng.pinduoduo.social.mall.entity.LikeInfo;
import com.xunmeng.pinduoduo.social.mall.entity.MallMoment;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends a<c> {
    private void f(JSONObject jSONObject) {
        boolean z;
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("broadcast_sn");
        MallMoment mallMoment = ((c) this.f22288a).g;
        if (!TextUtils.equals(mallMoment.getBroadcastSn(), optString)) {
            return;
        }
        boolean optBoolean = jSONObject.optBoolean("is_like");
        LikeInfo likeInfo = mallMoment.getLikeInfo();
        if (likeInfo != null && likeInfo.isLikeMember()) {
            z = true;
        } else {
            z = false;
        }
        if (z == optBoolean) {
            return;
        }
        PLog.logI("Mall.MallMomentSection", "handleLikeChange broadcastSn = " + optString + ", isLike = " + optBoolean, "0");
        if (z) {
            likeInfo.setLikeCount(Math.max(likeInfo.getLikeCount() - 1, 0));
            likeInfo.setLikeMember(false);
        } else {
            if (likeInfo == null) {
                likeInfo = new LikeInfo();
            }
            likeInfo.setLikeCount(likeInfo.getLikeCount() + 1);
            likeInfo.setLikeMember(true);
        }
        mallMoment.setLikeInfo(likeInfo);
        d();
    }

    private void g(JSONObject jSONObject) {
        MallMoment mallMoment;
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("broadcast_sn");
        MallMoment mallMoment2 = ((c) this.f22288a).g;
        if (!TextUtils.equals(mallMoment2.getBroadcastSn(), optString) || (mallMoment = (MallMoment) jSONObject.opt("new_mall_moment")) == null) {
            return;
        }
        boolean z = false;
        boolean z2 = true;
        if (!j$$ExternalSynthetic0.m0(mallMoment2.getLikeInfo(), mallMoment.getLikeInfo())) {
            mallMoment2.setLikeInfo(mallMoment.getLikeInfo());
            z = true;
        }
        if (!j$$ExternalSynthetic0.m0(mallMoment2.getCommentInfo(), mallMoment.getCommentInfo())) {
            mallMoment2.setCommentInfo(mallMoment.getCommentInfo());
        } else {
            z2 = z;
        }
        PLog.logI("Mall.MallMomentSection", "handleMomentChange broadcastSn = " + optString + ", needRefresh = " + z2, "0");
        if (z2) {
            e();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.mall.a.f.a
    public void c(SectionEvent sectionEvent) {
        String str;
        if (sectionEvent.name != null && !TextUtils.isEmpty(sectionEvent.name)) {
            str = sectionEvent.name;
        } else {
            str = com.pushsdk.a.d;
        }
        char c = 65535;
        int i = l.i(str);
        if (i != 282650387) {
            if (i == 1440497098 && l.R(str, "EVENT_MOMENT_CHANGE")) {
                c = 1;
            }
        } else if (l.R(str, "EVENT_LIKE_CHANGE")) {
            c = 0;
        }
        if (c != 0) {
            if (c == 1) {
                g((JSONObject) sectionEvent.object);
                return;
            }
            return;
        }
        f((JSONObject) sectionEvent.object);
    }

    public b(c cVar, com.xunmeng.pinduoduo.social.mall.a.g.a aVar) {
        super(cVar, aVar);
    }
}
