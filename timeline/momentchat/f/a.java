package com.xunmeng.pinduoduo.timeline.momentchat.f;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.timeline.momentchat.entity.ChatReceiveInfo;
import com.xunmeng.pinduoduo.timeline.redenvelope.c.i;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends RecyclerView.ViewHolder {
    private TextView c;
    private StringBuilder d;

    public void b(ChatReceiveInfo chatReceiveInfo) {
        if (chatReceiveInfo == null) {
            return;
        }
        this.d.setLength(0);
        if (TimeStamp.getRealLocalTimeV2() / 1000 >= chatReceiveInfo.getInvalidTime() && !chatReceiveInfo.isAllOpened()) {
            this.d.append(ImString.getString((int) R.string.app_timeline_momentchat_red_detail_packet_invalid));
            this.d.append(ImString.getString(R.string.app_timeline_momentchat_red_detail_packet_acquire_status, Integer.valueOf(chatReceiveInfo.getTotalOpenedCount()), Integer.valueOf(chatReceiveInfo.getTotalCount())));
            if (chatReceiveInfo.isOwner()) {
                this.d.append("，");
                this.d.append(ImString.getString(R.string.app_timeline_momentchat_red_detail_packet_acquire_money, i.b(chatReceiveInfo.getTotalOpenedAmount()), i.b(chatReceiveInfo.getTotalAmount())));
            } else {
                this.d.append("。");
            }
        } else if (chatReceiveInfo.isAllOpened()) {
            this.d.append(ImString.getString(R.string.app_timeline_momentchat_red_detail_packet_acquire_money_v2, Integer.valueOf(chatReceiveInfo.getTotalCount())));
            if (chatReceiveInfo.isOwner()) {
                this.d.append(ImString.getString(R.string.app_timeline_momentchat_red_detail_packet_acquire_money_v3, i.b(chatReceiveInfo.getTotalAmount())));
            }
            if (chatReceiveInfo.isGroupRedEnvelope() && chatReceiveInfo.getAllOpenedDuration() > 0) {
                this.d.append("，");
                this.d.append(i.d(chatReceiveInfo.getAllOpenedDuration()));
                this.d.append("被抢光");
            }
        } else if (chatReceiveInfo.isGroupRedEnvelope()) {
            this.d.append(ImString.getString(R.string.app_timeline_momentchat_red_detail_packet_acquire_status, Integer.valueOf(chatReceiveInfo.getTotalOpenedCount()), Integer.valueOf(chatReceiveInfo.getTotalCount())));
            if (chatReceiveInfo.isOwner()) {
                this.d.append("，");
                this.d.append(ImString.getString(R.string.app_timeline_momentchat_red_detail_packet_acquire_money, i.b(chatReceiveInfo.getTotalOpenedAmount()), i.b(chatReceiveInfo.getTotalAmount())));
            }
        } else {
            this.d.append(ImString.getString(R.string.app_timeline_momentchat_red_detail_packet_acquire_money_v4, i.b(chatReceiveInfo.getTotalAmount())));
        }
        l.O(this.c, this.d.toString());
    }

    public a(View view) {
        super(view);
        this.d = new StringBuilder();
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091a1f);
    }

    public static a a(ViewGroup viewGroup) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c06a1, viewGroup, false));
    }
}
