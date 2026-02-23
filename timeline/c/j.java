package com.xunmeng.pinduoduo.timeline.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.MallFeedVideo;
import com.xunmeng.pinduoduo.social.common.entity.MallForwardReview;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Medal;
import com.xunmeng.pinduoduo.social.common.entity.MediaBrief;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.QuickCommentConfig;
import com.xunmeng.pinduoduo.social.common.entity.QuickReplyInfo;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.entity.MallMomentTrackable;
import com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class j extends com.xunmeng.pinduoduo.social.common.g.a implements com.xunmeng.pinduoduo.social.common.g.b {
    public static com.android.efix.a l;
    protected final com.xunmeng.pinduoduo.social.common.util.cf m;
    protected final boolean n;
    protected final List<com.xunmeng.pinduoduo.social.new_moments.b.a> o;
    protected final Map<com.xunmeng.pinduoduo.social.new_moments.b.a, AbstractSection<?>> p;
    protected final Map<com.xunmeng.pinduoduo.social.new_moments.b.a, com.xunmeng.pinduoduo.timeline.new_moments.base.o> q;
    protected final List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> r;
    protected String s;
    protected RecyclerView t;

    private List<com.xunmeng.pinduoduo.social.new_moments.b.a> ar() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 23457);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.n) {
            return com.xunmeng.pinduoduo.social.common.c.e.t(new ArrayList(0));
        }
        return new ArrayList(0);
    }

    public void E(WorkSpec workSpec) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (com.android.efix.d.c(new Object[]{workSpec}, this, l, false, 23471).f1422a || workSpec == null) {
            return;
        }
        JSONObject jSONObject3 = null;
        try {
            jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(workSpec.output);
            try {
                jSONObject2 = com.xunmeng.pinduoduo.aop_defensor.k.a(workSpec.input);
            } catch (JSONException e) {
                e = e;
                jSONObject2 = null;
            }
            try {
                jSONObject3 = com.xunmeng.pinduoduo.aop_defensor.k.a(jSONObject2.optString("params"));
            } catch (JSONException e2) {
                e = e2;
                ThrowableExtension.printStackTrace(e);
                G(workSpec, jSONObject2, jSONObject, jSONObject3);
            }
        } catch (JSONException e3) {
            e = e3;
            jSONObject = null;
            jSONObject2 = null;
        }
        G(workSpec, jSONObject2, jSONObject, jSONObject3);
    }

    public void L(Context context, List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{context, list}, this, l, false, 23472).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof MallMomentTrackable) {
                MallMomentTrackable mallMomentTrackable = (MallMomentTrackable) trackable;
                Moment moment = (Moment) mallMomentTrackable.t;
                int i = mallMomentTrackable.idx;
                if (moment != null) {
                    moment.setIdx(i);
                    ad(context, moment, trackable.elaspedTime);
                }
            }
        }
    }

    public void M(Context context, Moment moment) {
        if (!com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23473).f1422a && moment.getAvatarGoods() != null) {
            com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(4159569).append("number_follow_buy", com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getExtraInfo()).h(k.f23070a).j(0)).append("number_friend_ever_buy", com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getExtraInfo()).h(l.f23071a).j(0)).append("module_type", com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getExtraInfo()).h(m.f23072a).j(-1)).impr().track();
        }
    }

    public void N(Context context, Moment moment) {
        if (!com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23474).f1422a && moment.getType() == 129 && moment.getMedal() != null) {
            Medal medal = moment.getMedal();
            com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).append("medal_level", medal.getMedalLevel()).append("medal_type", medal.getMedalType()).pageElSn(8261672).impr().track();
        }
    }

    public void O(Context context, Moment moment) {
        List<Moment.Goods> goodsList;
        if (!com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23476).f1422a && moment.getType() == 403) {
            QuickCommentConfig quickCommentConfig = moment.getQuickCommentConfig();
            if (quickCommentConfig != null && !com.xunmeng.pinduoduo.social.common.util.a.c(quickCommentConfig.getQuickComment())) {
                com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(5680340).impr().track();
            }
            if (!moment.isHasListDataMore()) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(moment.getGoodsList()) > moment.getShowLimitCount()) {
                    goodsList = moment.getGoodsList().subList(0, moment.getShowLimitCount());
                } else {
                    goodsList = moment.getGoodsList();
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) > moment.getFoldLimitCount()) {
                    for (int i = 0; i < moment.getFoldLimitCount(); i++) {
                        Moment.Goods goods = (Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(moment.getGoodsList(), i);
                        if (goods != null) {
                            com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(4022638).append("goods_id", goods.getGoodsId()).append("goods_position", goods.getPosition()).impr().track();
                        }
                    }
                    com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(4022655).impr().track();
                    return;
                }
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(moment.getGoodsList());
                while (V.hasNext()) {
                    Moment.Goods goods2 = (Moment.Goods) V.next();
                    if (goods2 != null) {
                        com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(4022638).append("goods_id", goods2.getGoodsId()).append("goods_position", goods2.getPosition()).impr().track();
                    }
                }
            }
        }
    }

    public void P(Context context, Moment moment) {
        String goodsId;
        if (com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23482).f1422a) {
            return;
        }
        QuickReplyInfo quickReplyInfo = moment.getQuickReplyInfo();
        Moment.Goods goods = moment.getGoods();
        if (quickReplyInfo != null && quickReplyInfo.getReplyPhrase() != null) {
            EventTrackSafetyUtils.Builder pageElSn = com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(6169972);
            if (goods == null) {
                goodsId = com.pushsdk.a.d;
            } else {
                goodsId = goods.getGoodsId();
            }
            pageElSn.appendSafely("goods_id", goodsId).appendSafely("question_id", quickReplyInfo.getQuestionId()).appendSafely("business_type", (Object) Integer.valueOf(quickReplyInfo.getBusinessType())).impr().track();
        }
    }

    public void Q(Context context, Moment moment) {
        if (com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23483).f1422a || moment.getOrderStyle() != 0) {
            return;
        }
        Moment.Goods goods = moment.getGoods();
        Moment.LiveOrder liveOrder = moment.getLiveOrder();
        if (goods != null && liveOrder != null) {
            com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(6080439).append("goods_id", goods.getGoodsId()).append("live_status", liveOrder.getLiveStatus()).append("room_id", liveOrder.getRoomId()).impr().track();
        }
    }

    public void R(Context context, Moment moment) {
        Moment.LiveOrder liveOrder;
        if (com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23484).f1422a || moment.getOrderStyle() != 1 || (liveOrder = moment.getLiveOrder()) == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(8672178).append("live_status", liveOrder.getLiveStatus()).impr().track();
    }

    public void S(Context context, Moment moment) {
        if (com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23485).f1422a || moment.getOrderStyle() != 2 || moment.getVideoOrder() == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(8672179).impr().track();
    }

    public void T(Context context, Moment moment, long j) {
        MallUpdateInfo mallUpdateInfo;
        List<MediaBrief> multiMediaList;
        if (!com.android.efix.d.c(new Object[]{context, moment, new Long(j)}, this, l, false, 23486).f1422a && moment.getType() == 503 && j > 0 && (mallUpdateInfo = moment.getMallUpdateInfo()) != null && (multiMediaList = mallUpdateInfo.getMultiMediaList()) != null && !multiMediaList.isEmpty()) {
            List<Moment.Goods> goodsList = mallUpdateInfo.getGoodsList();
            String str = null;
            if (goodsList != null && !goodsList.isEmpty()) {
                str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(goodsList, 0)).h(n.f23073a).j(null);
            }
            int i = 8074942;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(multiMediaList);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                MediaBrief mediaBrief = (MediaBrief) V.next();
                if (mediaBrief != null && TextUtils.equals(mediaBrief.getType(), "video")) {
                    i = 8211391;
                    break;
                }
            }
            com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(i).appendSafely("goods_id", str).append("exposure_duration", (Object) Long.valueOf(j)).impr().track();
        }
    }

    public void U(Context context, Moment moment, long j) {
        if (com.android.efix.d.c(new Object[]{context, moment, new Long(j)}, this, l, false, 23487).f1422a || moment.getType() != 504 || moment.getRedEnvelopeInfo() == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(2543030).append("exposure_duration", (Object) Long.valueOf(j)).impr().track();
    }

    public void V(Context context, Moment moment, long j) {
        if (com.android.efix.d.c(new Object[]{context, moment, new Long(j)}, this, l, false, 23488).f1422a || moment.getType() != 505 || moment.getGoods() == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(8258365).append("exposure_duration", (Object) Long.valueOf(j)).impr().track();
    }

    public void W(Context context, Moment moment, long j) {
        if (com.android.efix.d.c(new Object[]{context, moment, new Long(j)}, this, l, false, 23489).f1422a || moment.getType() != 506) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(8350540).append("exposure_duration", (Object) Long.valueOf(j)).impr().track();
    }

    public void X(Context context, Moment moment, long j) {
        List list;
        Moment.Goods goods;
        if (!com.android.efix.d.c(new Object[]{context, moment, new Long(j)}, this, l, false, 23490).f1422a && moment.getType() == 507 && (list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(o.f23074a).j(null)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1 && (goods = (Moment.Goods) com.xunmeng.pinduoduo.social.common.util.a.h(list, 0)) != null) {
            com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(8452077).appendSafely("goods_id", goods.getGoodsId()).append("exposure_duration", (Object) Long.valueOf(j)).impr().track();
        }
    }

    public void Y(Context context, Moment moment, long j) {
        String str;
        if (com.android.efix.d.c(new Object[]{context, moment, new Long(j)}, this, l, false, 23491).f1422a || moment.getType() != 508) {
            return;
        }
        MallFeedVideo mallFeedVideo = moment.getMallFeedVideo();
        if (mallFeedVideo != null) {
            str = mallFeedVideo.getFeedId();
        } else {
            str = com.pushsdk.a.d;
        }
        MallUpdateInfo mallUpdateInfo = moment.getMallUpdateInfo();
        StringBuilder sb = new StringBuilder();
        if (mallUpdateInfo != null && !mallUpdateInfo.getGoodsList().isEmpty()) {
            List<Moment.Goods> goodsList = mallUpdateInfo.getGoodsList();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList); i++) {
                Moment.Goods goods = (Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(goodsList, i);
                if (i != 0) {
                    sb.append(",");
                }
                sb.append(goods.getGoodsId());
            }
        }
        com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(8591744).append("exposure_duration", (Object) Long.valueOf(j)).append("feed_id", str).append("goods_list", sb.toString()).impr().track();
    }

    public void Z(Context context, Moment moment, long j) {
        MallForwardReview mallForwardReview;
        if (!com.android.efix.d.c(new Object[]{context, moment, new Long(j)}, this, l, false, 23492).f1422a && moment.getType() == 509 && (mallForwardReview = moment.getMallForwardReview()) != null && !TextUtils.isEmpty(mallForwardReview.getReviewId())) {
            com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(8637959).append("exposure_duration", (Object) Long.valueOf(j)).appendSafely("review_id", mallForwardReview.getReviewId()).impr().track();
        }
    }

    public void aa(Context context, Moment moment) {
        MallUpdateInfo mallUpdateInfo;
        List<Moment.Goods> goodsList;
        if (!com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23493).f1422a && (mallUpdateInfo = moment.getMallUpdateInfo()) != null && (goodsList = mallUpdateInfo.getGoodsList()) != null && !goodsList.isEmpty()) {
            com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(8074943).appendSafely("goods_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(goodsList, 0)).h(p.f23075a).j(null)).impr().track();
        }
    }

    public void ab(Context context, Moment moment) {
        if (com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23494).f1422a) {
            return;
        }
        if (moment.getType() == 138 || moment.getType() == 139) {
            com.xunmeng.pinduoduo.social.common.util.h.a(context, moment).pageElSn(8258365).impr().track();
        }
    }

    public void ac(Context context, Moment moment) {
        if (com.android.efix.d.c(new Object[]{context, moment}, this, l, false, 23495).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.ae.f(context, moment);
        com.xunmeng.pinduoduo.social.common.util.ae.a(context, moment);
        N(context, moment);
        O(context, moment);
        P(context, moment);
        M(context, moment);
        Q(context, moment);
        R(context, moment);
        S(context, moment);
        com.xunmeng.pinduoduo.social.common.star_friend.f.e((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(q.f23076a).h(r.f23077a).j(com.pushsdk.a.d), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(s.f23078a).j(com.pushsdk.a.d));
        aa(context, moment);
        ab(context, moment);
    }

    public void ad(Context context, Moment moment, long j) {
        if (com.android.efix.d.c(new Object[]{context, moment, new Long(j)}, this, l, false, 23496).f1422a) {
            return;
        }
        T(context, moment, j);
        U(context, moment, j);
        V(context, moment, j);
        W(context, moment, j);
        X(context, moment, j);
        Y(context, moment, j);
        Z(context, moment, j);
    }

    public com.xunmeng.pinduoduo.social.new_moments.b.a ah(String str) {
        Moment moment;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, l, false, 23497);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.social.new_moments.b.a) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) && (moment = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar).u) != null && TextUtils.equals(moment.getBroadcastSn(), str)) {
                return aVar;
            }
        }
        return null;
    }

    public void aj() {
        if (com.android.efix.d.c(new Object[0], this, l, false, 23498).f1422a) {
            return;
        }
        this.q.clear();
        this.p.clear();
    }

    public com.xunmeng.pinduoduo.social.new_moments.a.ab ak(int i) {
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 23499);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.social.new_moments.a.ab) c.b;
        }
        int w = this.m.w(i);
        if (w < 0 || w >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) || (aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w)) == null) {
            return null;
        }
        int y = this.m.y(i);
        List<com.xunmeng.pinduoduo.social.new_moments.a.ab> f = aVar.f();
        if (y >= 0 && y < com.xunmeng.pinduoduo.aop_defensor.l.u(f)) {
            return (com.xunmeng.pinduoduo.social.new_moments.a.ab) com.xunmeng.pinduoduo.aop_defensor.l.y(f, y);
        }
        return null;
    }

    public int al() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 23501);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.m.u(8);
    }

    public void am(com.xunmeng.pinduoduo.social.new_moments.b.a aVar) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar;
        if (!com.android.efix.d.c(new Object[]{aVar}, this, l, false, 23505).f1422a && (oVar = (com.xunmeng.pinduoduo.timeline.new_moments.base.o) com.xunmeng.pinduoduo.aop_defensor.l.h(this.q, aVar)) != null) {
            oVar.e();
        }
    }

    public void an(com.xunmeng.pinduoduo.social.new_moments.b.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, l, false, 23506).f1422a || aVar == null) {
            return;
        }
        aVar.b();
        com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar = (com.xunmeng.pinduoduo.timeline.new_moments.base.o) com.xunmeng.pinduoduo.aop_defensor.l.h(this.q, aVar);
        if (oVar != null) {
            oVar.f();
        }
    }

    public void ao(SectionEvent sectionEvent) {
        int w;
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar;
        AbstractSection abstractSection;
        if (com.android.efix.d.c(new Object[]{sectionEvent}, this, l, false, 23507).f1422a || sectionEvent == null || TextUtils.isEmpty(sectionEvent.name) || (w = this.m.w(sectionEvent.itemPos)) < 0 || w >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) || (aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w)) == null || (abstractSection = (AbstractSection) com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, aVar)) == null) {
            return;
        }
        abstractSection.handleEvent(sectionEvent);
    }

    public void ap(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, l, false, 23511).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unique_key", str);
            jSONObject.put("use_activity_id", z);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        h(SectionEvent.obtain("cell_action_close_from_lego", jSONObject));
    }

    public com.xunmeng.pinduoduo.social.new_moments.b.a aq(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 23513);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.social.new_moments.b.a) c.b;
        }
        int w = this.m.w(i);
        if (w >= 0 && w < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
            return (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void e(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, l, false, 23514).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.g.c.a(this, moment);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 23503);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.m.w(i);
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.a, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, l, false, 23502);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.m.r();
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void h(SectionEvent sectionEvent) {
        AbstractSection abstractSection;
        if (com.android.efix.d.c(new Object[]{sectionEvent}, this, l, false, 23509).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(ai());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if (aVar != null && sectionEvent != null && (abstractSection = (AbstractSection) com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, aVar)) != null) {
                abstractSection.handleEvent(sectionEvent);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void i(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 23510).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("module_type", i);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        h(SectionEvent.obtain("cell_action_close", jSONObject));
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public int k(com.xunmeng.pinduoduo.social.new_moments.b.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, l, false, 23512);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.o.indexOf(aVar);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (com.android.efix.d.c(new Object[]{recyclerView}, this, l, false, 23459).f1422a) {
            return;
        }
        super.onAttachedToRecyclerView(recyclerView);
        this.t = recyclerView;
    }

    public int u(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 23460);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int w = this.m.w(i);
        if (w < 0 || w >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
            return 14;
        }
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w);
        if (aVar != null) {
            int y = this.m.y(i);
            List<com.xunmeng.pinduoduo.social.new_moments.a.ab> f = aVar.f();
            if (com.xunmeng.pinduoduo.social.common.util.a.c(f) || y < 0 || y >= com.xunmeng.pinduoduo.aop_defensor.l.u(f)) {
                return 14;
            }
            return ((com.xunmeng.pinduoduo.social.new_moments.a.ab) com.xunmeng.pinduoduo.aop_defensor.l.y(f, y)).h();
        }
        return -1;
    }

    public int v(int i) {
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 23461);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int w = this.m.w(i);
        if (w < 0 || w >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) || (aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w)) == null) {
            return 9997;
        }
        int y = this.m.y(i);
        List<com.xunmeng.pinduoduo.social.new_moments.a.ab> f = aVar.f();
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(f) && y >= 0 && y < com.xunmeng.pinduoduo.aop_defensor.l.u(f)) {
            return ((com.xunmeng.pinduoduo.social.new_moments.a.ab) com.xunmeng.pinduoduo.aop_defensor.l.y(f, y)).h();
        }
        return 9997;
    }

    public int w(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, l, false, 23470);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int w = this.m.w(i);
        if (w < 0 || w >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.o)) {
            return 9997;
        }
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, w);
        if (!(aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai)) {
            return -1;
        }
        int y = this.m.y(i);
        List<com.xunmeng.pinduoduo.social.new_moments.a.ab> f = aVar.f();
        if (y >= 0 && y < com.xunmeng.pinduoduo.aop_defensor.l.u(f)) {
            return ((com.xunmeng.pinduoduo.social.new_moments.a.ab) com.xunmeng.pinduoduo.aop_defensor.l.y(f, y)).h();
        }
        return 9997;
    }

    public j(com.xunmeng.pinduoduo.social.common.g.d dVar) {
        super(dVar);
        this.m = new com.xunmeng.pinduoduo.social.common.util.cf();
        this.n = com.xunmeng.pinduoduo.timeline.b.ap.bb();
        this.o = ar();
        this.p = new HashMap();
        this.q = new HashMap();
        this.r = new ArrayList(0);
    }

    public void G(WorkSpec workSpec, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
    }

    public void ae(String str, List<StarFriendEntity> list) {
    }

    public void A(JSONObject jSONObject) {
    }

    public void B(JSONObject jSONObject) {
    }

    public void C(JSONObject jSONObject) {
    }

    public void F(JSONObject jSONObject) {
    }

    public void H(JSONObject jSONObject) {
    }

    public void I(JSONObject jSONObject) {
    }

    public void J(Moment moment) {
    }

    public void K(Moment moment) {
    }

    public void af(JSONObject jSONObject) {
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void f(String str) {
        this.s = str;
    }

    public void x(JSONObject jSONObject) {
    }

    public void y(JSONObject jSONObject) {
    }

    public void z(JSONObject jSONObject) {
    }

    public void D() {
    }

    public List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> ag() {
        return this.r;
    }

    public List<com.xunmeng.pinduoduo.social.new_moments.b.a> ai() {
        return this.o;
    }
}
