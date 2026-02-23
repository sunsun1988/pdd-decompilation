package com.xunmeng.pinduoduo.social.new_moments.a;

import android.text.TextPaint;
import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.social.common.entity.FriendAssistInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c extends a {
    @Expose
    public float f;
    @Expose
    public float g;

    private void j() {
        FriendAssistInfo friendAssistInfo;
        boolean z;
        Moment moment = this.f22316a;
        if (moment == null || (friendAssistInfo = moment.getFriendAssistInfo()) == null || d(moment.isDescriptionAdapted())) {
            return;
        }
        if (friendAssistInfo.getReceiveStatus() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return;
        }
        int dip2px = ScreenUtil.dip2px(96.0f);
        int dip2px2 = ScreenUtil.dip2px(84.0f);
        int displayWidth = ((ScreenUtil.getDisplayWidth() - dip2px2) - dip2px) - ScreenUtil.dip2px(84.0f);
        float f = 15.0f;
        if (Math.max(0.0f, k(friendAssistInfo.getTicketText(), 15.0f)) > displayWidth) {
            f = 13.0f;
        }
        this.f = f;
        float f2 = 32.0f;
        if (Math.max(0.0f, k(SourceReFormat.regularFormatPrice(friendAssistInfo.getMaxTicketPrice()), 32.0f)) > (dip2px2 - ScreenUtil.dip2px(21.0f)) - k(ImString.getString((int) R.string.app_social_common_trends_friends_coupon_max_ticket_price_tip), 9.0f)) {
            f2 = 22.0f;
        }
        this.g = f2;
        moment.setDescriptionAdapted(true);
    }

    private float k(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ScreenUtil.dip2px(f));
        return textPaint.measureText(str);
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public int h() {
        return 110024;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.a.ab
    public void i() {
        j();
    }
}
