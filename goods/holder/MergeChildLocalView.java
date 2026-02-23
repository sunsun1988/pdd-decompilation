package com.xunmeng.pinduoduo.goods.holder;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.android_ui.NearbyViewWithText;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.GroupTag;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.widget.CountDownView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MergeChildLocalView extends MergeChildGroupView {
    public static com.android.efix.a efixTag;
    private final int DP26;
    private final int DP330;
    private final int DP360;
    private final int DP5;
    private int avatarContainerWidth;
    private TextView emptyCount;
    private CountDownView mCountDownView;
    private TextView member;
    private TextView tvGroupTagBottom;
    private TextView tvGroupTagRight;

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void handleExactGroupView(int r7) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.holder.MergeChildLocalView.handleExactGroupView(int):void");
    }

    private void initViews() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7622).f1422a) {
            return;
        }
        this.tvGroupTagBottom = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0918e1);
        this.tvGroupTagRight = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0918e2);
        this.avatarContainer = (NearbyViewWithText) this.itemView.findViewById(R.id.pdd_res_0x7f090539);
        this.nickContainer = this.itemView.findViewById(R.id.pdd_res_0x7f090eb2);
        this.llLocalGroup = (LinearLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090ebc);
        this.tvNicknames = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091963);
        this.member = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091ae9);
        this.emptyCount = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f09183b);
        this.mCountDownView = (CountDownView) this.itemView.findViewById(R.id.pdd_res_0x7f09055b);
        this.tvJoinGroup = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091925);
        this.tvJoinGroupNew = this.itemView.findViewById(R.id.pdd_res_0x7f090c8d);
        this.ivButtonIcon = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090b1a);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.tvNicknames);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.member);
        com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, 79.0f, 32.0f, this.tvJoinGroup);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void bindData(final CombineGroup combineGroup, com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.model.ad adVar, boolean z, boolean z2) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{combineGroup, mVar, adVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, efixTag, false, 7624).f1422a || this.itemView == null) {
            return;
        }
        if (adVar != null && mVar != null && combineGroup != null && combineGroup.getGroupType() == 0) {
            if (this.tvJoinGroup != null && this.llLocalGroup != null) {
                this.group = combineGroup;
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
                this.avatarContainer.q(this.avatarSize, 0, 0, false);
                this.avatarContainerWidth = ScreenUtil.dip2px(this.avatarSize) + ScreenUtil.dip2px(3.0f);
                SpannableString spannableString = null;
                this.avatarContainer.o(Collections.singletonList(combineGroup.getAvatar(0)), null);
                String opt = StringUtil.opt(combineGroup.getNickname(0), ImString.get(R.string.goods_detail_nickname_empty));
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvNicknames, opt);
                StringBuilder sb = new StringBuilder();
                sb.append(opt);
                int displayWidth = ScreenUtil.getDisplayWidth(this.itemView.getContext());
                this.tvGroupTagBottom.setVisibility(8);
                this.tvGroupTagRight.setVisibility(8);
                List<GroupTag> tagList = combineGroup.getTagList();
                CollectionUtils.removeNull(tagList);
                if (combineGroup.enableShowTag() && !tagList.isEmpty()) {
                    GroupTag groupTag = (GroupTag) com.xunmeng.pinduoduo.aop_defensor.l.y(tagList, 0);
                    String desc = groupTag.getDesc();
                    if (!TextUtils.isEmpty(desc)) {
                        int type = groupTag.getType();
                        sb.append(desc);
                        SpannableString spannableString2 = new SpannableString(desc);
                        spannableString2.setSpan(getGroupTagSpan(), 0, spannableString2.length(), 33);
                        i = type;
                        spannableString = spannableString2;
                    } else {
                        i = 0;
                    }
                    if (displayWidth >= this.DP360) {
                        ay.t(this.tvGroupTagRight, spannableString);
                        this.tvGroupTagBottom.setVisibility(8);
                    } else if (displayWidth >= this.DP330) {
                        ay.t(this.tvGroupTagBottom, spannableString);
                        this.tvGroupTagRight.setVisibility(8);
                    } else {
                        this.tvGroupTagBottom.setVisibility(8);
                        this.tvGroupTagRight.setVisibility(8);
                    }
                } else {
                    i = 0;
                }
                if (this.callback != null && !combineGroup.getHasImpr()) {
                    this.callback.imprGroupTag(i, combineGroup.getImprTrackList());
                    combineGroup.setHasImpr(true);
                }
                View view = this.nickContainer;
                if (z2) {
                    i2 = this.DP26;
                } else {
                    i2 = this.DP5;
                }
                ay.o(view, i2);
                if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
                    com.xunmeng.pinduoduo.goods.utils.b.j(this.mCountDownView, 8);
                } else {
                    CountDownView countDownView = this.mCountDownView;
                    if (countDownView != null) {
                        countDownView.setVisibility(0);
                        if (com.xunmeng.pinduoduo.goods.util.j.bP()) {
                            this.mCountDownView.b(com.pushsdk.a.d);
                            if (adVar.k()) {
                                this.mCountDownView.setTimeTextColor(-2085340);
                            }
                        }
                        this.mCountDownView.d(new CountDownView.b() { // from class: com.xunmeng.pinduoduo.goods.holder.MergeChildLocalView.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f15891a;

                            @Override // com.xunmeng.pinduoduo.goods.widget.CountDownView.b, com.xunmeng.pinduoduo.goods.widget.CountDownView.a
                            public void b() {
                                if (com.android.efix.d.c(new Object[0], this, f15891a, false, 7596).f1422a) {
                                    return;
                                }
                                super.b();
                                com.xunmeng.pinduoduo.goods.utils.b.j(MergeChildLocalView.this.mCountDownView, 8);
                                com.xunmeng.pinduoduo.goods.utils.b.j(MergeChildLocalView.this.emptyCount, 8);
                            }
                        }).e(com.xunmeng.pinduoduo.basekit.commonutil.b.b(combineGroup.getExpireTime()));
                    }
                }
                String h = com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getString((int) R.string.goods_detail_need_group_count_new), 1);
                List<com.xunmeng.pinduoduo.goods.entity.l> groupDesc = this.group.getGroupDesc();
                if (com.xunmeng.pinduoduo.goods.util.j.bP() && groupDesc != null && com.xunmeng.pinduoduo.aop_defensor.l.u(groupDesc) > 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.member, com.xunmeng.pinduoduo.goods.util.ae.e(groupDesc));
                } else {
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#e02e24"));
                    SpannableString spannableString3 = new SpannableString(h);
                    spannableString3.setSpan(foregroundColorSpan, 2, com.xunmeng.pinduoduo.aop_defensor.l.m(h) - 2, 33);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.member, spannableString3);
                    this.member.setTextColor(this.tvTextColor);
                }
                this.emptyCount.setVisibility(8);
                View.OnClickListener onClickListener = new View.OnClickListener(this, combineGroup) { // from class: com.xunmeng.pinduoduo.goods.holder.t

                    /* renamed from: a  reason: collision with root package name */
                    private final MergeChildLocalView f15961a;
                    private final CombineGroup b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f15961a.lambda$bindData$0$MergeChildLocalView(this.b, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15961a = this;
                        this.b = combineGroup;
                    }
                };
                this.itemView.setOnClickListener(onClickListener);
                this.tvJoinGroup.setOnClickListener(onClickListener);
                String buttonDesc = combineGroup.getButtonDesc();
                String buttonDynamicUrl = this.group.getButtonDynamicUrl();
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
                this.llLocalGroup.setVisibility(0);
                if (this.itemView != null) {
                    handleExactGroupView(displayWidth);
                }
                sb.append(h);
                if (!TextUtils.isEmpty(buttonDesc)) {
                    sb.append(buttonDesc);
                }
                ay.j(this.itemView, sb);
                return;
            }
            hideView();
            return;
        }
        hideView();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void hideView() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7632).f1422a) {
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
        if (!com.android.efix.d.c(new Object[]{viewStub}, this, efixTag, false, 7619).f1422a && viewStub.getParent() != null) {
            if (com.xunmeng.pinduoduo.goods.util.j.cE() && this.parentContainer != null) {
                this.parentContainer.removeAllViews();
                this.inflater = LayoutInflater.from(this.parentContainer.getContext());
                View b = com.xunmeng.pinduoduo.goods.f.b.a.b(this.inflater, this.parentContainer, "goods_detail_section_child_local", R.layout.pdd_res_0x7f0c07b7);
                this.parentContainer.addView(b, new FrameLayout.LayoutParams(-1, -2));
                this.itemView = b;
            } else {
                viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c07b7);
                this.itemView = viewStub.inflate();
            }
            if (this.itemView == null) {
                return;
            }
            initViews();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.MergeChildGroupView
    public void stopView() {
        CountDownView countDownView;
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 7634).f1422a && (countDownView = this.mCountDownView) != null) {
            countDownView.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$bindData$0$MergeChildLocalView(CombineGroup combineGroup, View view) {
        if (this.callback != null) {
            this.callback.onItemClick(combineGroup);
        }
    }

    public MergeChildLocalView(ViewStub viewStub) {
        super(viewStub);
        this.DP5 = com.xunmeng.android_ui.a.a.d + com.xunmeng.android_ui.a.a.f;
        this.DP26 = com.xunmeng.android_ui.a.a.u + com.xunmeng.android_ui.a.a.d;
        int dip2px = ScreenUtil.dip2px(330.0f);
        this.DP330 = dip2px;
        this.DP360 = dip2px + this.DP30;
    }
}
