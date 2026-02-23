package com.xunmeng.pinduoduo.goods.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.MemberInfo;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MergeChildVisitedView extends MergeChildGroupView implements View.OnClickListener {
    public static com.android.efix.a efixTag;
    private TextView tvGroupTagBottom;
    private TextView tvGroupTagRight;

    private void initViews() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7605).f1422a) {
            return;
        }
        this.tvGroupTagBottom = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0918e1);
        this.tvGroupTagRight = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0918e2);
        this.avatarContainer = (NearbyViewWithText) this.itemView.findViewById(R.id.pdd_res_0x7f090539);
        this.avatarContainer.q(this.avatarSize, 0, 0, false);
        this.tvNicknames = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0919bc);
        this.nickContainer = this.itemView.findViewById(R.id.pdd_res_0x7f090531);
        this.tvJoinGroup = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091925);
        this.tvJoinGroupNew = this.itemView.findViewById(R.id.pdd_res_0x7f090c8d);
        this.ivButtonIcon = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090ad3);
        this.tvCombineTip = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0917a8);
        this.tvGroupTagRight.setVisibility(8);
        this.tvGroupTagBottom.setVisibility(8);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.tvNicknames);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.tvCombineTip);
        com.xunmeng.pinduoduo.goods.service.a.a.i(null, ImString.getString((int) R.string.goods_detail_combine_history_tip_elder), this.tvCombineTip);
        com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, 79.0f, 32.0f, this.tvJoinGroup);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void bindData(CombineGroup combineGroup, com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.model.ad adVar, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{combineGroup, mVar, adVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, efixTag, false, 7607).f1422a || this.itemView == null) {
            return;
        }
        if (mVar != null && adVar != null && combineGroup != null && combineGroup.getGroupType() == 2) {
            if (this.tvJoinGroup != null && this.tvCombineTip != null) {
                this.tvCombineTip.setVisibility(8);
                List<MemberInfo> memberInfoList = combineGroup.getMemberInfoList();
                CollectionUtils.removeNull(memberInfoList);
                if (memberInfoList.isEmpty()) {
                    hideView();
                    return;
                }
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
                MemberInfo memberInfo = (MemberInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(memberInfoList, 0);
                this.avatarContainer.q(this.avatarSize, 0, 0, false);
                ArrayList arrayList = new ArrayList();
                int displayWidth = ScreenUtil.getDisplayWidth(this.itemView.getContext());
                if (memberInfo != null) {
                    arrayList.add(memberInfo.getAvatar());
                    sb.append(getShortName(memberInfo.getNickname(), Integer.MAX_VALUE));
                }
                if (z2) {
                    this.avatarContainer.q(this.avatarSize, 0, this.avatarSize / 2, false);
                }
                if (!arrayList.isEmpty()) {
                    this.avatarContainer.o(arrayList, null);
                    this.avatarContainer.setVisibility(0);
                } else {
                    this.avatarContainer.setVisibility(8);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvNicknames, sb);
                if (this.itemView != null) {
                    this.itemView.measure(View.MeasureSpec.makeMeasureSpec(displayWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.DP60, 1073741824));
                    com.xunmeng.pinduoduo.goods.util.q.k(this.tvNicknames, this.tvNicknames.getMeasuredWidth());
                }
                this.tvJoinGroup.setOnClickListener(this);
                this.itemView.setOnClickListener(this);
                StringBuilder sb2 = new StringBuilder();
                sb2.append((CharSequence) sb);
                if (!TextUtils.isEmpty(buttonDesc)) {
                    sb2.append(buttonDesc);
                }
                ay.j(this.itemView, sb2);
                return;
            }
            hideView();
            return;
        }
        hideView();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void hideView() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 7610).f1422a && this.itemView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void inflateStub(ViewStub viewStub) {
        if (com.android.efix.d.c(new Object[]{viewStub}, this, efixTag, false, 7602).f1422a) {
            return;
        }
        if (viewStub.getParent() != null) {
            if (com.xunmeng.pinduoduo.goods.util.j.cE() && this.parentContainer != null) {
                this.parentContainer.removeAllViews();
                this.inflater = LayoutInflater.from(this.parentContainer.getContext());
                View b = com.xunmeng.pinduoduo.goods.f.b.a.b(this.inflater, this.parentContainer, "goods_detail_section_child_history", R.layout.pdd_res_0x7f0c075d);
                this.parentContainer.addView(b);
                this.itemView = b;
            } else {
                viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c075d);
                this.itemView = viewStub.inflate();
            }
        }
        if (this.itemView == null) {
            return;
        }
        initViews();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, efixTag, false, 7612).f1422a && this.callback != null) {
            this.callback.onItemClick(this.group);
        }
    }

    public MergeChildVisitedView(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void stopView() {
    }
}
