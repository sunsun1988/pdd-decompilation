package com.xunmeng.pinduoduo.timeline.moment_detail.a;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.ai;
import com.xunmeng.pinduoduo.social.common.util.ap;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.social.new_moments.a.bj;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.entity.AddFriendsRowEntity;
import com.xunmeng.pinduoduo.timeline.entity.AddFriendsRowTrackable;
import com.xunmeng.pinduoduo.timeline.entity.BottomRecModel;
import com.xunmeng.pinduoduo.timeline.entity.BroadcastSeparateInfo;
import com.xunmeng.pinduoduo.timeline.entity.LegoTemplateData;
import com.xunmeng.pinduoduo.timeline.entity.MallMomentTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentDetailMidModule;
import com.xunmeng.pinduoduo.timeline.entity.MomentEntranceTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentInteractionActionTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentTemplateInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentTrackable;
import com.xunmeng.pinduoduo.timeline.entity.PxqDynamicViewTrackableV8;
import com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager;
import com.xunmeng.pinduoduo.timeline.manager.n;
import com.xunmeng.pinduoduo.timeline.moment_detail.MomentsDetailFragmentV2;
import com.xunmeng.pinduoduo.timeline.moment_detail.c.j;
import com.xunmeng.pinduoduo.timeline.moment_detail.c.k;
import com.xunmeng.pinduoduo.timeline.moment_detail.section.ModuleBottomAddFriendsSection;
import com.xunmeng.pinduoduo.timeline.moment_detail.section.MomentDetailLegoTemplateSection;
import com.xunmeng.pinduoduo.timeline.new_moments.a.az;
import com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection;
import com.xunmeng.pinduoduo.timeline.new_moments.base.o;
import com.xunmeng.pinduoduo.timeline.new_moments.d.u;
import com.xunmeng.pinduoduo.timeline.new_moments.section.MomentDetailSection;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends az implements ITrack {
    public static com.android.efix.a ar;
    private final MomentsDetailFragmentV2 aH;
    private BottomRecModel aI;
    private boolean aJ;
    private final boolean aK;
    private int aL;
    private com.xunmeng.pinduoduo.timeline.moment_detail.c.i aM;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aN */
    public boolean aG() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16499);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return BottomRecModel.hasFooter(this.aI);
    }

    private void aO() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16507).f1422a) {
            return;
        }
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            o oVar = (o) l.h(this.q, aVar);
            if (oVar == null) {
                oVar = new o(this, aVar);
                l.I(this.q, aVar, oVar);
            }
            if (((AbstractSection) l.h(this.p, aVar)) == null) {
                if (aVar instanceof u) {
                    l.I(this.p, aVar, new MomentDetailLegoTemplateSection((u) aVar, oVar));
                } else if (aVar instanceof com.xunmeng.pinduoduo.timeline.moment_detail.c.e) {
                    l.I(this.p, aVar, new ModuleBottomAddFriendsSection((com.xunmeng.pinduoduo.timeline.moment_detail.c.e) aVar, oVar));
                }
            }
        }
    }

    private void aP(MomentDetailMidModule momentDetailMidModule, Set<String> set) {
        if (!com.android.efix.d.c(new Object[]{momentDetailMidModule, set}, this, ar, false, 16520).f1422a && momentDetailMidModule != null && momentDetailMidModule.getTemplateInfo() != null && momentDetailMidModule.getData() != null) {
            LegoTemplateData templateInfo = momentDetailMidModule.getTemplateInfo();
            JsonElement data = momentDetailMidModule.getData();
            com.xunmeng.pinduoduo.timeline.moment_detail.c.l lVar = new com.xunmeng.pinduoduo.timeline.moment_detail.c.l(templateInfo, data);
            DynamicViewEntity f = n.f(templateInfo.getTemplateName(), templateInfo.getTemplateHash(), data, "10190");
            if (f != null) {
                lVar.C = f;
            } else if (!TextUtils.isEmpty(templateInfo.getTemplateName())) {
                set.add(templateInfo.getTemplateName());
            }
            cH(lVar);
        }
    }

    private void aQ(BottomRecModel bottomRecModel, Set<String> set) {
        if (!com.android.efix.d.c(new Object[]{bottomRecModel, set}, this, ar, false, 16521).f1422a && bottomRecModel.getTemplateInfo() != null && bottomRecModel.getData() != null) {
            LegoTemplateData templateInfo = bottomRecModel.getTemplateInfo();
            JsonElement data = bottomRecModel.getData();
            k kVar = new k(templateInfo, data);
            DynamicViewEntity f = n.f(templateInfo.getTemplateName(), templateInfo.getTemplateHash(), data, "10190");
            if (f != null) {
                kVar.C = f;
            } else if (!TextUtils.isEmpty(templateInfo.getTemplateName())) {
                set.add(templateInfo.getTemplateName());
            }
            cH(kVar);
        }
    }

    private void aR(Set<String> set) {
        MomentsDetailFragmentV2 momentsDetailFragmentV2;
        if (!com.android.efix.d.c(new Object[]{set}, this, ar, false, 16522).f1422a && set.size() > 0 && (momentsDetailFragmentV2 = this.aH) != null) {
            momentsDetailFragmentV2.W(set);
        }
    }

    private void aS() {
        com.xunmeng.pinduoduo.timeline.moment_detail.c.i iVar;
        if (!com.android.efix.d.c(new Object[0], this, ar, false, 16525).f1422a && (iVar = this.aM) != null) {
            iVar.b();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.a.az, com.xunmeng.pinduoduo.timeline.c.j
    public void G(WorkSpec workSpec, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (com.android.efix.d.c(new Object[]{workSpec, jSONObject, jSONObject2, jSONObject3}, this, ar, false, 16518).f1422a) {
            return;
        }
        super.G(workSpec, jSONObject, jSONObject2, jSONObject3);
        aB(-1, null);
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 16508).f1422a) {
            return;
        }
        notifyDataSetChanged();
    }

    public void aA(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, ar, false, 16516).f1422a) {
            return;
        }
        an(ah(str));
    }

    public void aB(int i, String str) {
        com.xunmeng.pinduoduo.timeline.moment_detail.c.g gVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), str}, this, ar, false, 16517).f1422a && (gVar = (com.xunmeng.pinduoduo.timeline.moment_detail.c.g) cG(1, com.xunmeng.pinduoduo.timeline.moment_detail.c.g.class)) != null && i != gVar.p) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gJ", "0");
            gVar.p = i;
            gVar.q = str;
            gVar.b();
            a();
        }
    }

    public void aC(List<MomentTemplateInfo> list) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16519).f1422a) {
            return;
        }
        Iterator V = l.V(this.o);
        while (true) {
            boolean hasNext = V.hasNext();
            String str = com.pushsdk.a.d;
            if (!hasNext) {
                break;
            }
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if (aVar instanceof j) {
                j jVar = (j) aVar;
                if (jVar.p != null) {
                    LegoTemplateData legoTemplateData = jVar.p;
                    if (!TextUtils.isEmpty(legoTemplateData.getTemplateName())) {
                        String templateName = legoTemplateData.getTemplateName();
                        Iterator V2 = l.V(list);
                        while (true) {
                            if (!V2.hasNext()) {
                                break;
                            }
                            MomentTemplateInfo momentTemplateInfo = (MomentTemplateInfo) V2.next();
                            if (TextUtils.equals(momentTemplateInfo.getTemplateName(), templateName)) {
                                str = momentTemplateInfo.getTemplate();
                                break;
                            }
                        }
                        DynamicViewEntity h = n.h(templateName, str, jVar.q, "10190");
                        if (h != null) {
                            jVar.C = h;
                            jVar.b();
                            z = true;
                        }
                    }
                }
            }
        }
        if (z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hf", "0");
            aS();
            a();
        }
    }

    public int aD() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16523);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return cO(cG(29, com.xunmeng.pinduoduo.timeline.moment_detail.c.e.class));
    }

    public void as(boolean z) {
        BottomRecModel bottomRecModel;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16500).f1422a && (bottomRecModel = this.aI) != null) {
            bottomRecModel.setShowAllGoodsStyle(z);
        }
    }

    public void at(BottomRecModel.RecTitle recTitle) {
        if (com.android.efix.d.c(new Object[]{recTitle}, this, ar, false, 16501).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gF", "0");
        BottomRecModel bottomRecModel = this.aI;
        if (bottomRecModel != null) {
            bottomRecModel.setBottomRecommendTitle(recTitle);
            cH(new com.xunmeng.pinduoduo.timeline.moment_detail.c.f(this.aI, this.aJ));
        }
    }

    public void au(List<CommonGoodsEntity> list, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 16502).f1422a) {
            return;
        }
        PLog.logI("MomentsDetailAdapterV4", "addBottomRecGoodsList size = " + l.u(list), "0");
        if (!list.isEmpty()) {
            BottomRecModel bottomRecModel = this.aI;
            if (bottomRecModel != null) {
                bottomRecModel.getRecommendGoodsList().addAll(list);
            }
            for (int i = 0; i < l.u(list); i++) {
                CommonGoodsEntity commonGoodsEntity = (CommonGoodsEntity) l.y(list, i);
                if (commonGoodsEntity != null) {
                    commonGoodsEntity.setIndex(this.aL + i);
                    cH(new com.xunmeng.pinduoduo.timeline.moment_detail.c.h(this.aI, commonGoodsEntity));
                }
            }
            if (z) {
                aS();
                a();
            } else {
                notifyItemRangeChanged(ax() + this.aL, l.u(list));
            }
            this.aL += l.u(list);
        }
    }

    public void av(Moment moment, BottomRecModel bottomRecModel, MomentDetailMidModule momentDetailMidModule, BroadcastSeparateInfo broadcastSeparateInfo) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{moment, bottomRecModel, momentDetailMidModule, broadcastSeparateInfo}, this, ar, false, 16503).f1422a) {
            return;
        }
        ai.a(Collections.singletonList(moment), 1);
        this.aI = bottomRecModel;
        if (broadcastSeparateInfo != null && !TextUtils.isEmpty(broadcastSeparateInfo.getText())) {
            z = true;
        }
        this.aJ = z;
        cK();
        cH(new com.xunmeng.pinduoduo.timeline.moment_detail.c.g());
        moment.setHideGap(true);
        cJ(new com.xunmeng.pinduoduo.timeline.moment_detail.c.a(moment), MomentDetailSection.class);
        com.xunmeng.pinduoduo.timeline.moment_detail.c.i iVar = new com.xunmeng.pinduoduo.timeline.moment_detail.c.i(bottomRecModel, momentDetailMidModule, broadcastSeparateInfo);
        this.aM = iVar;
        cH(iVar);
        Set<String> hashSet = new HashSet<>();
        aP(momentDetailMidModule, hashSet);
        if (bottomRecModel != null) {
            PLog.logI("MomentsDetailAdapterV4", "setMoments bottomRecModel = " + bottomRecModel.getBottomRecommendType(), "0");
            if (bottomRecModel.getBottomRecommendType() == 5) {
                MomentsDetailFragmentV2 momentsDetailFragmentV2 = this.aH;
                if (momentsDetailFragmentV2 != null) {
                    momentsDetailFragmentV2.X(true);
                }
            } else if (bottomRecModel.hasAddFriends()) {
                cH(new com.xunmeng.pinduoduo.timeline.moment_detail.c.e(bottomRecModel, this.aJ));
            } else if (bottomRecModel.hasLegoModule()) {
                aQ(bottomRecModel, hashSet);
            }
        }
        aR(hashSet);
        aO();
        notifyDataSetChanged();
    }

    public int aw() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16504);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return cO(cG(33, com.xunmeng.pinduoduo.timeline.moment_detail.c.f.class));
    }

    public int ax() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 16505);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        com.xunmeng.pinduoduo.timeline.moment_detail.c.f fVar = (com.xunmeng.pinduoduo.timeline.moment_detail.c.f) cG(33, com.xunmeng.pinduoduo.timeline.moment_detail.c.f.class);
        if (fVar == null) {
            return -1;
        }
        return cO(fVar) + l.u(fVar.f());
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.a.az
    public com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> ay(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, ar, false, 16514);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.app_dynamic_view.f.b) c.b;
        }
        return LegoDynamicHolderManager.a(viewGroup, new LegoDynamicHolderManager.a() { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.a.a.1
            public static com.android.efix.a e;

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public Activity a() {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, e, false, 16483);
                if (!c2.f1422a) {
                    return a.this.cE();
                }
                return (Activity) c2.b;
            }

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public void b(String str, boolean z) {
                if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, e, false, 16486).f1422a) {
                    return;
                }
                a.this.ap(str, z);
            }

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public String c(String str) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, e, false, 16488);
                if (c2.f1422a) {
                    return (String) c2.b;
                }
                return com.xunmeng.pinduoduo.timeline.manager.c.a(this, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public JSONObject d(String str) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, e, false, 16489);
                if (c2.f1422a) {
                    return (JSONObject) c2.b;
                }
                return com.xunmeng.pinduoduo.timeline.manager.c.b(this, str);
            }
        });
    }

    public int az(String str, String str2) {
        Comment comment;
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, ar, false, 16515);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.timeline.moment_detail.c.a aVar = null;
            Iterator V = l.V(this.o);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                com.xunmeng.pinduoduo.social.new_moments.b.a aVar2 = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
                if (aVar2 instanceof com.xunmeng.pinduoduo.timeline.moment_detail.c.a) {
                    com.xunmeng.pinduoduo.timeline.moment_detail.c.a aVar3 = (com.xunmeng.pinduoduo.timeline.moment_detail.c.a) aVar2;
                    if (TextUtils.equals(str, (CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar3.u).h(i.f23639a).j(com.pushsdk.a.d))) {
                        aVar = aVar3;
                        break;
                    }
                }
            }
            if (aVar == null) {
                return -1;
            }
            List<ab> f = aVar.f();
            int i2 = 0;
            while (true) {
                if (i2 >= l.u(f)) {
                    break;
                }
                ab abVar = (ab) l.y(f, i2);
                if ((abVar instanceof bj) && (comment = ((bj) abVar).f) != null && TextUtils.equals(str2, comment.getCommentSn())) {
                    i = i2;
                    break;
                }
                i2++;
            }
            o oVar = (o) l.h(this.q, aVar);
            if (oVar != null) {
                return oVar.d(i);
            }
        }
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j, com.xunmeng.pinduoduo.social.common.g.b
    public void e(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, ar, false, 16509).f1422a) {
            return;
        }
        super.e(moment);
        if (moment != null) {
            aw.f(moment.getBroadcastSn());
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aH).g(d.f23635a).h(e.f23636a).f(f.b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00eb A[SYNTHETIC] */
    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.xunmeng.pinduoduo.util.impr.Trackable> findTrackables(java.util.List<java.lang.Integer> r14) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.moment_detail.a.a.findTrackables(java.util.List):java.util.List");
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 16506);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int s = this.m.s(i);
        if (s != 952787) {
            return s;
        }
        return v(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, ar, false, 16510).f1422a) {
            return;
        }
        if (viewHolder instanceof LoadingFooterHolder) {
            BottomRecModel bottomRecModel = this.aI;
            if (bottomRecModel != null && bottomRecModel.getBottomRecommendType() == 5) {
                ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.getString((int) R.string.app_timeline_rank_footer_tip));
            } else {
                ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.moment_footer_text));
            }
        }
        super.onBindLoadingFooter(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, ar, false, 16524).f1422a) {
            return;
        }
        super.onViewAttachedToWindow(viewHolder);
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            StaggeredGridLayoutManager.b bVar = (StaggeredGridLayoutManager.b) layoutParams;
            bVar.c(viewHolder.getItemViewType() != 32);
            viewHolder.itemView.setLayoutParams(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16513).f1422a) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof MallMomentTrackable) {
                MallMomentTrackable mallMomentTrackable = (MallMomentTrackable) trackable;
                Moment moment = (Moment) mallMomentTrackable.t;
                int i = mallMomentTrackable.idx;
                if (moment != null) {
                    moment.setIdx(i);
                    MomentsDetailFragmentV2 momentsDetailFragmentV2 = this.aH;
                    if (momentsDetailFragmentV2 != null) {
                        ad(momentsDetailFragmentV2.getContext(), moment, trackable.elaspedTime);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int aE(int i) {
        if (i >= 0 && i < l.u(this.o)) {
            return ((com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, i)).d();
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        MomentsDetailFragmentV2 momentsDetailFragmentV2;
        Context context;
        MomentsDetailFragmentV2 momentsDetailFragmentV22;
        AddFriendsRowEntity addFriendsRowEntity;
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 16512).f1422a || list.isEmpty()) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof com.xunmeng.pinduoduo.social.common.entity.l) {
                CommonGoodsEntity commonGoodsEntity = (CommonGoodsEntity) trackable.t;
                if (commonGoodsEntity != null && commonGoodsEntity.getGoodsInfo() != null) {
                    String goodsId = commonGoodsEntity.getGoodsInfo().getGoodsId();
                    if (!TextUtils.isEmpty(goodsId)) {
                        String str = commonGoodsEntity.getpRec();
                        String ad = commonGoodsEntity.getAd();
                        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.aH).pageElSn(8057827).append("goods_id", goodsId).append("idx", commonGoodsEntity.getIndex());
                        if (!TextUtils.isEmpty(str)) {
                            append.append("p_rec", str);
                        }
                        if (!TextUtils.isEmpty(ad)) {
                            append.append("ad", ad);
                        }
                        append.impr().track();
                    }
                }
            } else if (trackable instanceof MomentEntranceTrackable) {
                Integer num = (Integer) trackable.t;
                if (num != null && p.b(num) == 113006) {
                    EventTrackSafetyUtils.with(this.aH).pageElSn(7542815).impr().track();
                }
            } else if (trackable instanceof MomentInteractionActionTrackable) {
                Moment moment = ((MomentInteractionActionTrackable) trackable).getMoment();
                if (moment != null && (momentsDetailFragmentV2 = this.aH) != null) {
                    com.xunmeng.pinduoduo.social.common.util.h.a(momentsDetailFragmentV2.getContext(), moment).pageElSn(7162525).impr().track();
                }
            } else if (trackable instanceof MomentTrackable) {
                MomentTrackable momentTrackable = (MomentTrackable) trackable;
                Moment moment2 = (Moment) momentTrackable.t;
                int i = momentTrackable.idx;
                if (moment2 != null) {
                    moment2.setIdx(i);
                    if (ap.b(moment2)) {
                        if (502 == moment2.getType() && (momentsDetailFragmentV22 = this.aH) != null) {
                            EventTrackSafetyUtils.Builder e = com.xunmeng.pinduoduo.social.common.util.h.e(momentsDetailFragmentV22.getContext(), moment2);
                            if (!TextUtils.isEmpty(moment2.getIRec())) {
                                e.append("i_rec", moment2.getIRec());
                            }
                            e.append("ad", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment2.getAdsConfig()).h(g.f23637a).j(com.pushsdk.a.d)).pageElSn(3717227).impr().track();
                            ap.a(this.aH.getContext(), moment2);
                        }
                    } else {
                        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment2).h(h.f23638a).j(com.pushsdk.a.d);
                        if (!TextUtils.isEmpty(str2) && !this.cB.contains(str2)) {
                            this.cB.add(str2);
                        }
                        MomentsDetailFragmentV2 momentsDetailFragmentV23 = this.aH;
                        if (momentsDetailFragmentV23 != null) {
                            context = momentsDetailFragmentV23.getContext();
                        } else {
                            context = null;
                        }
                        EventTrackSafetyUtils.Builder a2 = com.xunmeng.pinduoduo.social.common.util.h.a(context, moment2);
                        if (!TextUtils.isEmpty(moment2.getIRec())) {
                            a2.append("i_rec", moment2.getIRec());
                        }
                        a2.pageElSn(97522).impr().track();
                    }
                    MomentsDetailFragmentV2 momentsDetailFragmentV24 = this.aH;
                    if (momentsDetailFragmentV24 != null) {
                        ac(momentsDetailFragmentV24.getContext(), moment2);
                    }
                }
            } else if (trackable instanceof PxqDynamicViewTrackableV8) {
                PxqDynamicViewTrackableV8 pxqDynamicViewTrackableV8 = (PxqDynamicViewTrackableV8) trackable;
                pxqDynamicViewTrackableV8.track();
                int moduleType = pxqDynamicViewTrackableV8.getModuleType();
                String k = n.k(((com.xunmeng.pinduoduo.app_dynamic_view.d.a) trackable).getDynamicViewEntity(), "identifier");
                if (!TextUtils.isEmpty(k)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("identifier", k);
                    } catch (Exception e2) {
                        PLog.e("MomentsDetailAdapterV4", "track: PxqDynamicViewTrackableV8", e2);
                    }
                    PLog.logI("MomentsDetailAdapterV4", "send PDD_TIMELINE_EVENT_EXTRA_REPORT_TO_LEGO, moduleType = " + moduleType + ", identifier = " + k, "0");
                    AMNotification.get().broadcast("PDDMomentsLegoCellImpr", jSONObject);
                }
            } else if ((trackable instanceof AddFriendsRowTrackable) && (addFriendsRowEntity = (AddFriendsRowEntity) ((AddFriendsRowTrackable) trackable).t) != null && !addFriendsRowEntity.getFriendInfoList().isEmpty()) {
                Iterator V2 = l.V(addFriendsRowEntity.getFriendInfoList());
                while (V2.hasNext()) {
                    FriendInfo friendInfo = (FriendInfo) V2.next();
                    if (friendInfo != null) {
                        EventTrackSafetyUtils.with(this.aH).append("scid", friendInfo.getScid()).pageElSn(7547803).impr().track();
                    }
                }
            }
        }
    }

    public a(MomentsDetailFragmentV2 momentsDetailFragmentV2) {
        super(momentsDetailFragmentV2);
        boolean q = ci.q();
        this.aK = q;
        this.aL = 0;
        this.m.g(8, this.o).l(8, 952787, new cf.d(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.a.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.aE(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_detail.a.c

            /* renamed from: a  reason: collision with root package name */
            private final a f23634a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23634a.aG();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23634a = this;
            }
        }).e(q, this).q();
        this.aH = momentsDetailFragmentV2;
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.b(this.cD);
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.f(this.cD);
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public String g() {
        return "10190";
    }
}
