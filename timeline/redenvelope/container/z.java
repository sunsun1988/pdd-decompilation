package com.xunmeng.pinduoduo.timeline.redenvelope.container;

import android.os.Looper;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.redenvelope.entity.RedEnvelopePageParams;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    public final RedEnvelopePageParams f24472a;
    public w b;
    private final Fragment f;

    public boolean c() {
        if (this.f24472a.isJustOpened()) {
            return false;
        }
        if (this.f24472a.getMaskType() != 1 && this.f24472a.getInfo().getReceiveResult() != 1) {
            return false;
        }
        return true;
    }

    public void d(FrameLayout frameLayout, y yVar) {
        if (!com.xunmeng.pinduoduo.util.x.a(this.f.getContext())) {
            return;
        }
        frameLayout.removeAllViews();
        if (this.f24472a.getMaskType() == 1) {
            this.b = new RedPacketBatchAcceptFriendsOpenView(this.f.getContext());
        } else {
            this.b = new RedPacketNormalOpenView(this.f.getContext());
        }
        frameLayout.addView((View) this.b);
        this.b.d(this.f24472a, yVar);
    }

    public z(Fragment fragment, JSONObject jSONObject) {
        this.f = fragment;
        RedEnvelopePageParams redEnvelopePageParams = (RedEnvelopePageParams) JSONFormatUtils.fromJson(jSONObject, RedEnvelopePageParams.class);
        if (redEnvelopePageParams == null) {
            this.f24472a = new RedEnvelopePageParams();
        } else {
            this.f24472a = redEnvelopePageParams;
        }
        this.f24472a.setOriginPagePrams(jSONObject);
    }

    public void e(Map<String, String> map) {
        String str;
        String str2;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "red_envelope_owner_scid", this.f24472a.getOwnerScid());
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "broadcast_sn", this.f24472a.getBroadcastSn());
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "tl_timestamp", String.valueOf(this.f24472a.getTlTimestamp()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "red_envelope_type", String.valueOf(this.f24472a.getInfo().getRedEnvelopeType()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "opened_amount", String.valueOf(this.f24472a.getInfo().getAmount()));
            if (this.f24472a.isJustOpened()) {
                str = "open_result";
            } else {
                str = "receive_result";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, String.valueOf(this.f24472a.getInfo().getReceiveResult()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "pxq_algos", this.f24472a.getInfo().getPxqAlgos());
            if (!TextUtils.isEmpty(this.f24472a.getMsgId()) && !TextUtils.isEmpty(this.f24472a.getConvScid())) {
                str2 = "pinxiaoquan_chat";
            } else {
                str2 = "pinxiaoquan_broadcast";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, BaseFragment.EXTRA_KEY_SCENE, str2);
        }
    }
}
