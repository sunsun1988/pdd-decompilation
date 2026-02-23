package com.xunmeng.pinduoduo.goods.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.SpecsEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MergeChildHistoryViewSelectedStyle extends MergeChildHistoryView {
    public static com.android.efix.a efixTag;
    private Context context;

    public void bindSkuData(GoodsDynamicSection goodsDynamicSection, final com.xunmeng.pinduoduo.goods.model.m mVar) {
        JsonObject data;
        SkuEntity skuEntity;
        com.xunmeng.pinduoduo.goods.model.ad adVar;
        final CombineGroup s;
        if (com.android.efix.d.c(new Object[]{goodsDynamicSection, mVar}, this, efixTag, false, 7598).f1422a || this.itemView == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        if (goodsDynamicSection == null || (data = goodsDynamicSection.getData()) == null) {
            return;
        }
        JsonElement jsonElement = data.get("sku_entity");
        if (jsonElement != null) {
            skuEntity = (SkuEntity) JSONFormatUtils.fromJson(jsonElement, SkuEntity.class);
        } else {
            skuEntity = null;
        }
        if (skuEntity == null || (adVar = mVar.M) == null || (s = adVar.s()) == null) {
            return;
        }
        final String groupOrderId = s.getGroupOrderId();
        if (TextUtils.isEmpty(groupOrderId)) {
            return;
        }
        this.itemView.setBackgroundColor(-1);
        this.itemView.setPadding(ScreenUtil.dip2px(12.0f), 0, ScreenUtil.dip2px(12.0f), 0);
        ay.l(this.itemView, ScreenUtil.dip2px(64.0f));
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        String buttonDesc = s.getButtonDesc();
        if (this.tvJoinGroup != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvJoinGroup, buttonDesc);
        }
        if (this.ivButtonIcon != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.ivButtonIcon, 0);
        }
        ay.m(this.ivButtonIcon, ScreenUtil.dip2px(45.0f));
        ay.l(this.ivButtonIcon, ScreenUtil.dip2px(14.0f));
        com.xunmeng.pinduoduo.goods.entity.l enhanceButtonTagIcon = s.getEnhanceButtonTagIcon();
        if (enhanceButtonTagIcon != null && !TextUtils.isEmpty(enhanceButtonTagIcon.n)) {
            GlideUtils.with(this.ivButtonIcon.getContext()).load(enhanceButtonTagIcon.n).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).memoryCache(true).into(this.ivButtonIcon);
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) sb);
        this.tvGroupTagRight.setVisibility(8);
        this.tvGroupTagBottom.setVisibility(8);
        int displayWidth = ScreenUtil.getDisplayWidth(this.itemView.getContext());
        StringBuilder sb3 = new StringBuilder();
        List<SpecsEntity> specs = skuEntity.getSpecs();
        if (specs != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(specs);
            while (V.hasNext()) {
                sb3.append(((SpecsEntity) V.next()).getValue());
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvGroupTagBottom, sb3);
        this.tvGroupTagBottom.setMaxLines(1);
        this.tvGroupTagBottom.setTextColor(-10987173);
        this.tvGroupTagBottom.setVisibility(0);
        this.tvGroupTagBottom.setGravity(3);
        this.tvGroupTagBottom.setEllipsize(TextUtils.TruncateAt.END);
        this.tvGroupTagRight.setVisibility(8);
        if (this.avatarContainer != null) {
            this.avatarContainer.q(this.avatarSize, 0, 0, false);
        }
        this.avatarContainerWidth = ScreenUtil.dip2px(this.avatarSize + (this.avatarSize / 2.0f)) + ScreenUtil.dip2px(2.5f);
        List<String> singletonList = Collections.singletonList(skuEntity.getThumb_url());
        this.avatarContainerWidth = ScreenUtil.dip2px(this.avatarSize) + ScreenUtil.dip2px(2.5f);
        this.avatarContainer.o(singletonList, null);
        ImageView imageView = (ImageView) this.avatarContainer.findViewById(R.id.pdd_res_0x7f09011e);
        ay.m(imageView, ScreenUtil.dip2px(40.0f));
        ay.l(imageView, ScreenUtil.dip2px(40.0f));
        GlideUtils.with(this.avatarContainer.getContext()).load(skuEntity.getThumb_url()).placeHolder(R.drawable.pdd_res_0x7f070091).error(R.drawable.pdd_res_0x7f070091).diskCacheStrategy(DiskCacheStrategy.RESULT).transform(new com.xunmeng.pinduoduo.glide.d(this.context, ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(0.5f), 335544320)).into(imageView);
        this.avatarContainer.setVisibility(0);
        String j = com.xunmeng.pinduoduo.basekit.util.l.j(data, "group_tip");
        if (!TextUtils.isEmpty(j)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvNicknames, j);
        }
        this.tvNicknames.setTextColor(-2085340);
        if (this.tvCombineTip != null && this.tvCombineTip.getVisibility() == 0) {
            this.tvCombineTip.setTextColor(this.tvTextColor);
        }
        if (this.itemView != null) {
            handleExactGroupView(displayWidth);
        }
        this.tvJoinGroup.setOnClickListener(this);
        this.itemView.setOnClickListener(this);
        if (!TextUtils.isEmpty(buttonDesc)) {
            sb2.append(buttonDesc);
        }
        ay.j(this.itemView, sb2);
        final String u = mVar.u();
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.context).h("goods_id", u).b(8635092).o().p();
        setOnclickListener(new m() { // from class: com.xunmeng.pinduoduo.goods.holder.MergeChildHistoryViewSelectedStyle.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15890a;

            @Override // com.xunmeng.pinduoduo.goods.holder.m
            public void onItemClick(CombineGroup combineGroup) {
                if (com.android.efix.d.c(new Object[]{combineGroup}, this, f15890a, false, 7586).f1422a || com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                if (MergeChildHistoryViewSelectedStyle.this.context != null) {
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(MergeChildHistoryViewSelectedStyle.this.context).h("goods_id", u).b(8635092).n().p();
                    com.xunmeng.pinduoduo.goods.util.am.c(null, MergeChildHistoryViewSelectedStyle.this.context, mVar, groupOrderId, 0, com.pushsdk.a.d, s);
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073BJ", "0");
            }

            @Override // com.xunmeng.pinduoduo.goods.holder.m
            public void imprGroupTag(int i, List<com.xunmeng.pinduoduo.goods.entity.h> list) {
            }
        });
    }

    public MergeChildHistoryViewSelectedStyle(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        this.itemView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c075d, viewGroup, false);
        initViews();
        if (this.itemView != null) {
            this.context = this.itemView.getContext();
        }
    }

    public View getItemView() {
        return this.itemView;
    }
}
