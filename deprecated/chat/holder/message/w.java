package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommonCardButton;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommonCardGoods;
import com.xunmeng.pinduoduo.deprecated.chat.entity.OrderConsultConfirmEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class w extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q {
    private View h;
    private ImageView i;
    private TextView j;
    private TextView k;
    private TextView l;
    private TextView m;

    private void n(OrderConsultConfirmEntity orderConsultConfirmEntity) {
        CommonCardButton commonCardButton;
        if (orderConsultConfirmEntity == null) {
            return;
        }
        CommonCardGoods goodsInfo = orderConsultConfirmEntity.getGoodsInfo();
        if (goodsInfo != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
            GlideUtils.with(this.context).load(goodsInfo.getGoodsThumbUrl()).build().into(this.i);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, goodsInfo.getGoodsName());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, SourceReFormat.normalReFormatPrice(goodsInfo.getTotalAmount()));
            final String linkUrl = goodsInfo.getLinkUrl();
            if (!TextUtils.isEmpty(linkUrl)) {
                this.h.setOnClickListener(new View.OnClickListener(linkUrl) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.x

                    /* renamed from: a  reason: collision with root package name */
                    private final String f14035a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        com.xunmeng.pinduoduo.chat.foundation.utils.d.k(view.getContext(), this.f14035a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14035a = linkUrl;
                    }
                });
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
        }
        List<CommonCardButton> btnList = orderConsultConfirmEntity.getBtnList();
        if (btnList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(btnList) == 2) {
            CommonCardButton commonCardButton2 = (CommonCardButton) com.xunmeng.pinduoduo.aop_defensor.l.y(btnList, 0);
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("find_order", commonCardButton2.getClickAction().getName())) {
                commonCardButton2 = (CommonCardButton) com.xunmeng.pinduoduo.aop_defensor.l.y(btnList, 1);
                commonCardButton = commonCardButton2;
            } else {
                commonCardButton = (CommonCardButton) com.xunmeng.pinduoduo.aop_defensor.l.y(btnList, 1);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, commonCardButton2.getText());
            final ClickAction clickAction = commonCardButton2.getClickAction();
            if (clickAction != null) {
                this.l.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.w.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        w.this.eventListener.b(w.this.messageListItem, clickAction);
                        w.this.eventListener.handleEvent(Event.obtain("mall_chat_msg_card_remove_message_item", w.this.messageListItem));
                        NewEventTrackerUtils.with(w.this.context).pageElSn(206178).append("type", 1).click().track();
                    }
                });
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, commonCardButton.getText());
            final ClickAction clickAction2 = commonCardButton.getClickAction();
            if (clickAction2 != null) {
                this.m.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.message.w.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        w.this.eventListener.b(w.this.messageListItem, clickAction2);
                        NewEventTrackerUtils.with(w.this.context).pageElSn(206178).append("type", 0).click().track();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onBind(Message message) {
        if (this.messageListItem == null) {
            return;
        }
        n((OrderConsultConfirmEntity) this.messageListItem.getInfo(OrderConsultConfirmEntity.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public void onCreate() {
        this.h = this.mMsgContentContainer.findViewById(R.id.pdd_res_0x7f0913d5);
        this.i = (ImageView) this.mMsgContentContainer.findViewById(R.id.pdd_res_0x7f090aad);
        this.j = (TextView) this.mMsgContentContainer.findViewById(R.id.pdd_res_0x7f0918c2);
        this.k = (TextView) this.mMsgContentContainer.findViewById(R.id.pdd_res_0x7f0918c5);
        this.l = (TextView) this.mMsgContentContainer.findViewById(R.id.pdd_res_0x7f091778);
        this.m = (TextView) this.mMsgContentContainer.findViewById(R.id.pdd_res_0x7f091777);
        NewEventTrackerUtils.with(this.context).pageElSn(206177).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.q
    public int getContentResId() {
        return R.layout.pdd_res_0x7f0c0142;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.TViewHolder
    public TViewHolder.Direction getDirection() {
        return TViewHolder.Direction.MIDDLE;
    }
}
