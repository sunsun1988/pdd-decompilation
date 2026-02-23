package com.xunmeng.pinduoduo.goods.holder;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.GroupTag;
import com.xunmeng.pinduoduo.goods.entity.MemberInfo;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.CountDownView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MergeChildHistoryView extends MergeChildGroupView implements View.OnClickListener {
    public static com.android.efix.a efixTag;
    private final int DP330;
    private final int DP360;
    protected int avatarContainerWidth;
    private TextView countDownTitle;
    private CountDownView mCountDownView;
    protected TextView tvGroupTagBottom;
    protected TextView tvGroupTagRight;

    private boolean tryBindCountdown(boolean z, long j, List<com.xunmeng.pinduoduo.goods.entity.l> list) {
        boolean z2;
        TextView textView;
        boolean z3 = true;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Long(j), list}, this, efixTag, false, 7627);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.goods.util.j.bP()) {
            return false;
        }
        if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.countDownContainer, 8);
            return false;
        }
        CountDownView countDownView = this.mCountDownView;
        if (countDownView != null && j > 0) {
            countDownView.setVisibility(0);
            this.mCountDownView.b(com.pushsdk.a.d);
            if (z) {
                this.mCountDownView.setTimeTextColor(-2085340);
            }
            this.mCountDownView.d(new CountDownView.b() { // from class: com.xunmeng.pinduoduo.goods.holder.MergeChildHistoryView.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15889a;

                @Override // com.xunmeng.pinduoduo.goods.widget.CountDownView.b, com.xunmeng.pinduoduo.goods.widget.CountDownView.a
                public void b() {
                    if (com.android.efix.d.c(new Object[0], this, f15889a, false, 7580).f1422a) {
                        return;
                    }
                    super.b();
                    com.xunmeng.pinduoduo.goods.utils.b.j(MergeChildHistoryView.this.mCountDownView, 8);
                }
            }).e(j);
            z2 = true;
        } else {
            z2 = false;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0 && (textView = this.countDownTitle) != null) {
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.countDownTitle, com.xunmeng.pinduoduo.goods.util.ae.e(list));
        } else {
            z3 = z2;
        }
        if (z3) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.countDownContainer, 0);
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.countDownContainer, 8);
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleExactGroupView(int r8) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.holder.MergeChildHistoryView.handleExactGroupView(int):void");
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void hideView() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7631).f1422a) {
            return;
        }
        if (this.itemView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        }
        CountDownView countDownView = this.mCountDownView;
        if (countDownView != null) {
            countDownView.g();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void inflateStub(ViewStub viewStub) {
        if (!com.android.efix.d.c(new Object[]{viewStub}, this, efixTag, false, 7617).f1422a && viewStub.getParent() != null) {
            if (com.xunmeng.pinduoduo.goods.util.j.cE() && this.parentContainer != null) {
                this.parentContainer.removeAllViews();
                this.inflater = LayoutInflater.from(this.parentContainer.getContext());
                View b = com.xunmeng.pinduoduo.goods.f.b.a.b(this.inflater, this.parentContainer, "goods_detail_section_child_history", R.layout.pdd_res_0x7f0c075d);
                this.parentContainer.addView(b, new FrameLayout.LayoutParams(-1, -2));
                this.itemView = b;
            } else {
                viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c075d);
                this.itemView = viewStub.inflate();
            }
            initViews();
        }
    }

    public void initViews() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7620).f1422a || this.itemView == null) {
            return;
        }
        this.tvGroupTagBottom = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0918e1);
        this.tvGroupTagRight = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0918e2);
        this.avatarContainer = (NearbyViewWithText) this.itemView.findViewById(R.id.pdd_res_0x7f090539);
        this.tvNicknames = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0919bc);
        this.nickContainer = this.itemView.findViewById(R.id.pdd_res_0x7f090531);
        this.tvJoinGroup = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091925);
        this.tvJoinGroupNew = this.itemView.findViewById(R.id.pdd_res_0x7f090c8d);
        this.tvCombineTip = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0917a8);
        this.ivButtonIcon = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090ad3);
        this.countDownContainer = this.itemView.findViewById(R.id.pdd_res_0x7f09055a);
        this.countDownTitle = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091ae9);
        this.mCountDownView = (CountDownView) this.itemView.findViewById(R.id.pdd_res_0x7f09055b);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.tvNicknames);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.tvCombineTip);
        com.xunmeng.pinduoduo.goods.service.a.a.i(null, ImString.getString((int) R.string.goods_detail_combine_history_tip_elder), this.tvCombineTip);
        com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, 79.0f, 32.0f, this.tvJoinGroup);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, efixTag, false, 7635).f1422a && this.callback != null) {
            this.callback.onItemClick(this.group);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void stopView() {
        CountDownView countDownView;
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 7633).f1422a && (countDownView = this.mCountDownView) != null) {
            countDownView.g();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void bindData(CombineGroup combineGroup, com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.model.ad adVar, boolean z, boolean z2) {
        MemberInfo memberInfo;
        MemberInfo memberInfo2;
        int i;
        int i2;
        SpannableString spannableString;
        int i3 = 0;
        if (com.android.efix.d.c(new Object[]{combineGroup, mVar, adVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, efixTag, false, 7621).f1422a || this.itemView == null) {
            return;
        }
        if (adVar != null && mVar != null && combineGroup != null && combineGroup.getGroupType() == 1) {
            List<MemberInfo> memberInfoList = combineGroup.getMemberInfoList();
            CollectionUtils.removeNull(memberInfoList);
            if (memberInfoList.isEmpty()) {
                hideView();
                return;
            } else if (this.tvJoinGroup != null && this.tvCombineTip != null) {
                this.group = combineGroup;
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
                String buttonDesc = combineGroup.getButtonDesc();
                String buttonDynamicUrl = combineGroup.getButtonDynamicUrl();
                if (!TextUtils.isEmpty(buttonDynamicUrl) && com.xunmeng.pinduoduo.goods.util.j.cg()) {
                    bindGroupBtn(buttonDynamicUrl, buttonDesc);
                } else {
                    if (this.tvJoinGroupNew != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.tvJoinGroupNew, 8);
                    }
                    this.tvJoinGroup.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvJoinGroup, buttonDesc);
                }
                if (com.xunmeng.pinduoduo.goods.util.j.bD() && combineGroup.getEnhanceButtonTagIcon() != null && this.ivButtonIcon != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.ivButtonIcon, 0);
                    initIvButtonIcon(this.ivButtonIcon, combineGroup.getEnhanceButtonTagIcon());
                } else {
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.ivButtonIcon, 8);
                }
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                sb2.append((CharSequence) sb);
                MemberInfo memberInfo3 = (MemberInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(memberInfoList, 0);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(memberInfoList) > 1) {
                    memberInfo = (MemberInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(memberInfoList, 1);
                } else {
                    memberInfo = null;
                }
                this.tvGroupTagRight.setVisibility(8);
                this.tvGroupTagBottom.setVisibility(8);
                int displayWidth = ScreenUtil.getDisplayWidth(this.itemView.getContext());
                if (memberInfo3.isFriend()) {
                    memberInfo = null;
                }
                List<GroupTag> tagList = combineGroup.getTagList();
                CollectionUtils.removeNull(tagList);
                if (combineGroup.enableShowTag() && !tagList.isEmpty()) {
                    GroupTag groupTag = (GroupTag) com.xunmeng.pinduoduo.aop_defensor.l.y(tagList, 0);
                    String desc = groupTag.getDesc();
                    if (!TextUtils.isEmpty(desc)) {
                        i = groupTag.getType();
                        sb2.append(desc);
                        spannableString = new SpannableString(desc);
                        spannableString.setSpan(getGroupTagSpan(), 0, spannableString.length(), 33);
                    } else {
                        i = 0;
                        spannableString = null;
                    }
                    if (displayWidth >= this.DP360) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvGroupTagRight, spannableString);
                        this.tvGroupTagRight.setVisibility(0);
                        this.tvGroupTagBottom.setVisibility(8);
                    } else if (displayWidth >= this.DP330) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvGroupTagBottom, spannableString);
                        this.tvGroupTagBottom.setVisibility(0);
                        this.tvGroupTagRight.setVisibility(8);
                    } else {
                        this.tvGroupTagBottom.setVisibility(8);
                        this.tvGroupTagRight.setVisibility(8);
                    }
                    memberInfo2 = null;
                } else {
                    memberInfo2 = memberInfo;
                    i = 0;
                }
                if (this.callback != null && !combineGroup.getHasImpr()) {
                    this.callback.imprGroupTag(i, combineGroup.getImprTrackList());
                    combineGroup.setHasImpr(true);
                }
                if (this.avatarContainer != null) {
                    this.avatarContainer.q(this.avatarSize, 0, 0, false);
                }
                this.avatarContainerWidth = ScreenUtil.dip2px(this.avatarSize + (this.avatarSize / 2.0f)) + ScreenUtil.dip2px(2.5f);
                ArrayList arrayList = new ArrayList();
                arrayList.add(memberInfo3.getAvatar());
                String nickname = memberInfo3.getNickname();
                if (memberInfo2 == null) {
                    i2 = Integer.MAX_VALUE;
                } else {
                    i2 = 4;
                }
                sb.append(getShortName(nickname, i2));
                if (memberInfo2 != null) {
                    arrayList.add(memberInfo2.getAvatar());
                    sb.append((char) 12289);
                    sb.append(getShortName(memberInfo2.getNickname(), 4));
                } else if (z2) {
                    this.avatarContainer.q(this.avatarSize, 0, this.avatarSize / 2, false);
                } else {
                    this.avatarContainerWidth = ScreenUtil.dip2px(this.avatarSize) + ScreenUtil.dip2px(2.5f);
                }
                if (!arrayList.isEmpty()) {
                    this.avatarContainer.o(arrayList, null);
                    this.avatarContainer.setVisibility(0);
                } else {
                    this.avatarContainer.setVisibility(8);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvNicknames, sb);
                this.tvCombineTip.setVisibility((z || tryBindCountdown(adVar.k(), com.xunmeng.pinduoduo.basekit.commonutil.b.b(combineGroup.getHistoryGroupExpireTime()), combineGroup.getGroupDesc())) ? 8 : 8);
                if (this.tvCombineTip.getVisibility() == 0) {
                    this.tvCombineTip.setTextColor(this.tvTextColor);
                }
                if (this.itemView != null) {
                    handleExactGroupView(displayWidth);
                }
                this.tvJoinGroup.setOnClickListener(this);
                this.itemView.setOnClickListener(this);
                if (!z) {
                    sb2.append(this.tvCombineTip.getText());
                }
                if (!TextUtils.isEmpty(buttonDesc)) {
                    sb2.append(buttonDesc);
                }
                ay.j(this.itemView, sb2);
                return;
            } else {
                hideView();
                return;
            }
        }
        hideView();
    }

    public MergeChildHistoryView() {
        int i = com.xunmeng.android_ui.a.a.D + com.xunmeng.android_ui.a.a.D + this.DP30;
        this.DP330 = i;
        this.DP360 = i + this.DP30;
    }

    public MergeChildHistoryView(ViewStub viewStub) {
        super(viewStub);
        int i = com.xunmeng.android_ui.a.a.D + com.xunmeng.android_ui.a.a.D + this.DP30;
        this.DP330 = i;
        this.DP360 = i + this.DP30;
    }
}
