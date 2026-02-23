package com.xunmeng.pinduoduo.goods.bottom.section;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.GroupTag;
import com.xunmeng.pinduoduo.goods.entity.MemberInfo;
import com.xunmeng.pinduoduo.goods.entity.group.YellowBarGroup;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.goods.util.am;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.CountDownView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n extends a implements View.OnClickListener, CountDownView.a {
    protected TextView C;
    protected TextView D;
    protected NearbyViewWithText E;
    protected ImageView F;
    protected TextView G;
    protected View H;
    protected YellowBarGroup I;
    protected boolean J;
    protected int K;
    protected ViewStub L;
    protected BottomCarouselSpecialTitle M;
    private View Q;
    protected CountDownView w;

    private void R(CombineGroup combineGroup) {
        com.xunmeng.pinduoduo.goods.utils.b.j(this.F, 8);
        List<MemberInfo> memberInfoList = combineGroup.getMemberInfoList();
        List<String> linkedList = new LinkedList<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(memberInfoList);
        while (V.hasNext()) {
            String avatar = ((MemberInfo) V.next()).getAvatar();
            if (!TextUtils.isEmpty(avatar)) {
                linkedList.add(avatar);
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 2) {
            linkedList = linkedList.subList(0, 2);
        }
        if (linkedList.isEmpty()) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.E, 8);
        } else {
            NearbyViewWithText nearbyViewWithText = this.E;
            if (nearbyViewWithText != null) {
                nearbyViewWithText.setVisibility(0);
                this.E.o(linkedList, null);
            }
        }
        GroupTag groupTag = (GroupTag) com.xunmeng.pinduoduo.goods.util.d.b(combineGroup.getTagList(), 0);
        if (com.xunmeng.pinduoduo.goods.util.j.h() && groupTag != null) {
            com.xunmeng.pinduoduo.goods.utils.b.q(this.G, groupTag.getDesc());
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.G, 8);
    }

    private boolean T(String str) {
        if ((this.K - ay.g(this.H)) - com.xunmeng.pinduoduo.goods.utils.a.aH > ay.z(this.C, str) + com.xunmeng.pinduoduo.goods.utils.a.aw) {
            return true;
        }
        return false;
    }

    private static CharSequence U(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        return sb;
    }

    protected void O() {
        YellowBarGroup.GroupTitleInfo groupTitleInfo;
        if (!this.J) {
            this.J = true;
            YellowBarGroup yellowBarGroup = this.I;
            if (yellowBarGroup == null) {
                groupTitleInfo = null;
            } else {
                groupTitleInfo = yellowBarGroup.getGroupTitleInfo();
            }
            if (com.xunmeng.pinduoduo.goods.util.j.be() && groupTitleInfo != null && groupTitleInfo.isBillionSubsidies()) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(8383961).o().p();
            } else {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(3256951).f("onshow", 1).o().p();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.widget.CountDownView.a
    public void b() {
        if (com.xunmeng.pinduoduo.util.x.b(this.f15692a)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073A9", "0");
            s();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        YellowBarGroup yellowBarGroup = (YellowBarGroup) bVar.getSectionData(YellowBarGroup.class);
        YellowBarGroup y = com.xunmeng.pinduoduo.goods.model.n.y(mVar);
        if (yellowBarGroup == null) {
            yellowBarGroup = y;
        } else if (yellowBarGroup.getGroupInfo() == null && y != null) {
            yellowBarGroup.setGroupInfo(y.getGroupInfo());
        }
        if (yellowBarGroup == null) {
            r(8);
            return;
        }
        this.I = yellowBarGroup;
        N(yellowBarGroup);
    }

    public n(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
        this.Q = null;
    }

    private void S(CombineGroup combineGroup, YellowBarGroup.GroupTitleInfo groupTitleInfo) {
        List<com.xunmeng.pinduoduo.goods.entity.l> groupRichShortTitleInfo;
        String str;
        String groupTitleDesc = groupTitleInfo.getGroupTitleDesc();
        if (groupTitleDesc == null) {
            groupTitleDesc = ImString.getString((int) R.string.goods_detail_text_participate_group);
        }
        if (ScreenUtil.getDisplayWidth() >= ScreenUtil.dip2px(375.0f)) {
            groupRichShortTitleInfo = groupTitleInfo.getGroupRichTitleInfo();
        } else {
            groupRichShortTitleInfo = groupTitleInfo.getGroupRichShortTitleInfo();
        }
        if (groupTitleInfo.needJoinCountdown() && T(groupTitleDesc) && groupRichShortTitleInfo == null) {
            long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(combineGroup.getExpireTime());
            if (DateUtil.getMills(b) <= com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime())) {
                r(8);
                return;
            }
            CountDownView countDownView = this.w;
            if (countDownView != null) {
                countDownView.g();
                this.w.setVisibility(0);
                CountDownView countDownView2 = this.w;
                countDownView2.b(groupTitleDesc + com.xunmeng.pinduoduo.goods.d.b.a()).d(this).e(b);
            }
            com.xunmeng.pinduoduo.goods.utils.b.j(this.C, 8);
        } else {
            CountDownView countDownView3 = this.w;
            if (countDownView3 != null) {
                countDownView3.g();
                this.w.setVisibility(8);
            }
            if (groupRichShortTitleInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.u(groupRichShortTitleInfo) > 0) {
                com.xunmeng.pinduoduo.goods.utils.b.q(this.C, ae.e(groupRichShortTitleInfo));
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.q(this.C, groupTitleDesc);
            }
        }
        if (com.xunmeng.pinduoduo.goods.util.j.bR() && !TextUtils.isEmpty(combineGroup.getButtonDesc())) {
            str = combineGroup.getButtonDesc();
        } else {
            str = ImString.get(R.string.goods_detail_group_btn_text);
        }
        com.xunmeng.pinduoduo.goods.utils.b.r(this.D, str);
        ay.j(this.c, U(groupTitleDesc, str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void N(YellowBarGroup yellowBarGroup) {
        boolean z;
        CombineGroup groupInfo = yellowBarGroup.getGroupInfo();
        YellowBarGroup.GroupTitleInfo groupTitleInfo = yellowBarGroup.getGroupTitleInfo();
        List<com.xunmeng.pinduoduo.goods.entity.bubble.a> carouselElementList = yellowBarGroup.getCarouselElementList();
        if (com.xunmeng.pinduoduo.goods.util.j.bh() && carouselElementList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(carouselElementList) > 0) {
            if (this.M != null) {
                return;
            }
            BottomCarouselSpecialTitle bottomCarouselSpecialTitle = new BottomCarouselSpecialTitle(carouselElementList);
            this.M = bottomCarouselSpecialTitle;
            bottomCarouselSpecialTitle.inflateGalleryCarouselViewStub(this.f15692a, this.L);
            if (com.xunmeng.pinduoduo.goods.util.j.bR() && groupInfo != null && !TextUtils.isEmpty(groupInfo.getButtonDesc())) {
                com.xunmeng.pinduoduo.goods.utils.b.r(this.D, groupInfo.getButtonDesc());
            }
        } else if (groupInfo != null && groupTitleInfo != null) {
            com.xunmeng.pinduoduo.goods.entity.q iconVo = groupTitleInfo.getIconVo();
            if (iconVo != null && !TextUtils.isEmpty(iconVo.f15826a) && iconVo.e > 0 && iconVo.d > 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.F != null && z && com.xunmeng.pinduoduo.goods.util.j.be()) {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.E, 8);
                com.xunmeng.pinduoduo.goods.utils.b.j(this.F, 0);
                ViewGroup.LayoutParams layoutParams = this.F.getLayoutParams();
                layoutParams.width = ScreenUtil.dip2px(iconVo.d);
                layoutParams.height = ScreenUtil.dip2px(iconVo.e);
                GlideUtils.with(this.f15692a).load(iconVo.f15826a).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).decodeDesiredSize(ScreenUtil.dip2px(iconVo.d), ScreenUtil.dip2px(iconVo.e)).diskCacheStrategy(DiskCacheStrategy.RESULT).into(this.F);
            } else {
                com.xunmeng.pinduoduo.goods.utils.b.j(this.F, 8);
                R(groupInfo);
            }
            S(groupInfo, groupTitleInfo);
            O();
        } else {
            r(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    protected View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c076a, viewGroup, false);
        if (inflate == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073zD", "0");
            return viewGroup;
        }
        this.Q = inflate;
        this.w = (CountDownView) inflate.findViewById(R.id.pdd_res_0x7f09055b);
        this.C = (TextView) inflate.findViewById(R.id.tv_content);
        this.D = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091925);
        this.G = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0918e0);
        this.H = inflate.findViewById(R.id.pdd_res_0x7f090faa);
        this.E = (NearbyViewWithText) inflate.findViewById(R.id.pdd_res_0x7f090539);
        this.F = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f091273);
        NearbyViewWithText nearbyViewWithText = this.E;
        if (nearbyViewWithText != null) {
            nearbyViewWithText.q(28, 0, 0, false);
        }
        this.L = (ViewStub) inflate.findViewById(R.id.pdd_res_0x7f091e6d);
        inflate.setOnClickListener(this);
        return inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        YellowBarGroup yellowBarGroup;
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.d != null && (yellowBarGroup = this.I) != null) {
            CombineGroup groupInfo = yellowBarGroup.getGroupInfo();
            YellowBarGroup.GroupTitleInfo groupTitleInfo = this.I.getGroupTitleInfo();
            List<com.xunmeng.pinduoduo.goods.entity.bubble.a> carouselElementList = this.I.getCarouselElementList();
            if (groupInfo != null) {
                if (groupTitleInfo != null || carouselElementList != null) {
                    int groupType = groupInfo.getGroupType();
                    if (com.xunmeng.pinduoduo.goods.util.j.be() && groupTitleInfo != null && groupTitleInfo.isBillionSubsidies()) {
                        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(8383961).n().p();
                    } else {
                        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).b(3256951).f("tips_type", groupType + 1).n().p();
                    }
                    if (groupType != 0) {
                        if (groupType != 1) {
                            if (groupType == 2) {
                                am.d(this.f15692a, this.d, 0, groupInfo);
                                return;
                            }
                            return;
                        }
                        am.c(groupInfo.getLinkUrl(), this.f15692a, this.d, groupInfo.getGroupOrderId(), 0, com.pushsdk.a.d, groupInfo);
                        return;
                    }
                    am.b(this.f15692a, this.d, groupInfo, null);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a, com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void q() {
        super.q();
        BottomCarouselSpecialTitle bottomCarouselSpecialTitle = this.M;
        if (bottomCarouselSpecialTitle != null) {
            bottomCarouselSpecialTitle.onDestroy();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a, com.xunmeng.pinduoduo.goods.bottom.a.c.a
    public void u(boolean z) {
        View view;
        if (com.xunmeng.pinduoduo.goods.util.j.cp() && ((view = this.Q) == null || view.getParent() == null)) {
            super.u(z);
            return;
        }
        BottomCarouselSpecialTitle bottomCarouselSpecialTitle = this.M;
        if (bottomCarouselSpecialTitle != null && bottomCarouselSpecialTitle.getCanShowViewSize() > 1 && this.g != z) {
            if (z) {
                this.M.stopScroll();
                this.M.removeLifecycleObserver();
            } else {
                this.M.initLifecycleObserver();
            }
        }
        super.u(z);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public int x() {
        return com.xunmeng.pinduoduo.goods.utils.a.S;
    }

    @Override // com.xunmeng.pinduoduo.goods.widget.CountDownView.a
    public void P(long j, long j2) {
    }
}
