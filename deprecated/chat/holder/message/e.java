package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CustomerServiceEntranceInfo;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.Arrays;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q {
    private TextView d;
    private RoundedImageView e;
    private ConstraintLayout f;

    private void g(CustomerServiceEntranceInfo customerServiceEntranceInfo) {
        if (customerServiceEntranceInfo != null) {
            String titleIcon = customerServiceEntranceInfo.getTitleIcon();
            if (!TextUtils.isEmpty(titleIcon)) {
                GlideUtils.with(this.context).load(titleIcon).build().into(this.e);
            } else {
                this.e.setImageResource(R.drawable.pdd_res_0x7f07057c);
            }
            String title = customerServiceEntranceInfo.getTitle();
            if (!TextUtils.isEmpty(title)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, title);
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(customerServiceEntranceInfo.getBtnList()) >= 3) {
                this.f.removeAllViews();
                h(customerServiceEntranceInfo.getBtnList());
            }
        }
    }

    private void h(List<CustomerServiceEntranceInfo.BtnInfo> list) {
        int b;
        int b2;
        List asList = Arrays.asList(Integer.valueOf((int) R.id.pdd_res_0x7f090e46), Integer.valueOf((int) R.id.pdd_res_0x7f090e47), Integer.valueOf((int) R.id.pdd_res_0x7f090e48));
        List<CustomerServiceEntranceInfo.BtnInfo> subList = list.subList(0, Math.min(3, com.xunmeng.pinduoduo.aop_defensor.l.u(list)));
        android.support.constraint.a aVar = new android.support.constraint.a();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(subList); i++) {
            final CustomerServiceEntranceInfo.BtnInfo btnInfo = (CustomerServiceEntranceInfo.BtnInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(subList, i);
            if (btnInfo != null) {
                View N = com.xunmeng.pinduoduo.aop_defensor.l.N(this.context, R.layout.pdd_res_0x7f0c00e6, null);
                ImageView imageView = (ImageView) N.findViewById(R.id.pdd_res_0x7f09268c);
                TextView textView = (TextView) N.findViewById(R.id.pdd_res_0x7f091bdc);
                TextView textView2 = (TextView) N.findViewById(R.id.pdd_res_0x7f091bbc);
                String icon = btnInfo.getIcon();
                if (!TextUtils.isEmpty(icon)) {
                    GlideUtils.with(this.context).load(icon).build().into(imageView);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, btnInfo.getText());
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, btnInfo.getSubText());
                N.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.e.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        e.this.eventListener.b(e.this.messageListItem, btnInfo.getClickAction());
                        NewEventTrackerUtils.with(e.this.context).pageElSn(5584092).append("button_id", (String) m.b.a(btnInfo).g(f.f14020a).g(g.f14021a).c(com.pushsdk.a.d)).append("action_id", m.b.a(btnInfo).g(h.f14022a).g(i.f14023a).c(0)).append("params", (String) m.b.a(btnInfo).g(j.f14024a).g(k.f14025a).g(l.f14026a).c(com.pushsdk.a.d)).append("type", btnInfo.getType()).click().track();
                        if (btnInfo.getType() == 0 || btnInfo.getType() == 1) {
                            e.this.eventListener.aG();
                        }
                    }
                });
                N.setId(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(asList, i)));
                this.f.addView(N);
                aVar.f(N.getId(), 3, 0, 3);
                aVar.k(N.getId(), ScreenUtil.dip2px(105.0f));
                aVar.j(N.getId(), -2);
                int i2 = i - 1;
                if (i2 < 0) {
                    b = 0;
                } else {
                    b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(asList, i2));
                }
                int i3 = i + 1;
                if (i3 >= com.xunmeng.pinduoduo.aop_defensor.l.u(subList)) {
                    b2 = 0;
                } else {
                    b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(asList, i3));
                }
                aVar.m(N.getId(), b, b2);
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(subList) > 2) {
            aVar.l(R.id.pdd_res_0x7f090e46, 1);
        }
        aVar.c(this.f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onBind(Message message) {
        g((CustomerServiceEntranceInfo) this.messageListItem.getInfoFromContent(CustomerServiceEntranceInfo.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onCreate() {
        this.d = (TextView) this.mMsgContentContainer.findViewById(R.id.tv_title);
        this.e = (RoundedImageView) this.view.findViewById(R.id.pdd_res_0x7f091397);
        NewEventTrackerUtils.with(this.context).pageElSn(5584092).impr().track();
        this.f = (ConstraintLayout) this.mMsgContentContainer.findViewById(R.id.pdd_res_0x7f090481);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public int getContentResId() {
        return R.layout.pdd_res_0x7f0c00e5;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public TViewHolder.Direction getDirection() {
        return TViewHolder.Direction.MIDDLE;
    }
}
