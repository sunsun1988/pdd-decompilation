package com.xunmeng.pinduoduo.timeline.view;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.RelativeLayout;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bo {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25001a;
    public final BaseSocialFragment<?, ?, ?, ?> b;
    private String h;
    private final RelativeLayout i;
    private List<? extends FriendInfo> j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void g(View view) {
        int m;
        if (com.android.efix.d.c(new Object[]{view}, this, f25001a, false, 17924).f1422a) {
            return;
        }
        if (this.j == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075q6", "0");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.j);
        while (V.hasNext()) {
            FriendInfo friendInfo = (FriendInfo) V.next();
            if (friendInfo != null) {
                if (friendInfo.isSelected()) {
                    if (friendInfo.getFriendShipStatus() == 5) {
                        jSONArray.put(friendInfo.getScid());
                    } else {
                        jSONArray2.put(friendInfo.getScid());
                    }
                    jSONArray4.put(friendInfo.getScid());
                } else if (friendInfo.getFriendShipStatus() == 5) {
                    jSONArray3.put(friendInfo.getScid());
                }
            }
        }
        if (jSONArray.length() == 0 && jSONArray2.length() == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075q7", "0");
            e(ImString.get(R.string.app_timeline_remind_add_friends_select_none));
            return;
        }
        if (view != null && view.getContext() != null && (m = m()) != 0) {
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(m).append("scid_list", (Object) jSONArray4).append("scid_num", jSONArray4.length()).click().track();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, l());
            if (jSONArray2.length() != 0) {
                jSONObject.put("add_scid_list", jSONArray2);
            }
            if (jSONArray3.length() != 0) {
                jSONObject.put("mark_read_scid_list", jSONArray3);
            }
            if (jSONArray.length() != 0) {
                jSONObject.put("accept_scid_list", jSONArray);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        PLog.logI("AddFriendButtonContainer", "requestAddFriend param = " + jSONObject, "0");
        com.xunmeng.pinduoduo.social.common.util.ab.a("AddFriendButtonContainer", jSONObject.toString(), new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.view.bo.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25002a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                int f;
                if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject2}, this, f25002a, false, 17921).f1422a) {
                    return;
                }
                bo.this.e(ImString.get(R.string.app_timeline_moment_add_friend_unlock_pass_add_friend_text));
                if (bo.this.b != null && bo.this.b.i() && bo.this.b.al() != null) {
                    RecyclerView.Adapter adapter = bo.this.b.al().getAdapter();
                    if ((adapter instanceof com.xunmeng.pinduoduo.social.common.g.b) && (f = bo.this.f()) != 0) {
                        ((com.xunmeng.pinduoduo.social.common.g.b) adapter).i(f);
                    }
                }
            }
        });
    }

    private String l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25001a, false, 17927);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("29446", this.h)) {
            return "HOME_PAGE_LOW_FRIEND_MODULE";
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("10190", this.h)) {
            return "BROADCAST_DETAIL";
        }
        return com.pushsdk.a.d;
    }

    private int m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25001a, false, 17928);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("29446", this.h)) {
            return 7542765;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("10190", this.h) ? 7542247 : 0;
    }

    public void d(boolean z) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f25001a, false, 17923).f1422a) {
            return;
        }
        RelativeLayout relativeLayout = this.i;
        if (!z) {
            i = 8;
        }
        relativeLayout.setVisibility(i);
    }

    public void e(String str) {
        BaseSocialFragment<?, ?, ?, ?> baseSocialFragment;
        if (!com.android.efix.d.c(new Object[]{str}, this, f25001a, false, 17925).f1422a && (baseSocialFragment = this.b) != null && baseSocialFragment.i()) {
            ActivityToastUtil.showActivityToast(this.b.getActivity(), str);
        }
    }

    public int f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25001a, false, 17926);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("29446", this.h)) {
            return 300002;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("10190", this.h) ? 29 : 0;
    }

    public bo(View view, BaseSocialFragment<?, ?, ?, ?> baseSocialFragment, String str) {
        this.b = baseSocialFragment;
        this.h = str;
        this.i = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f09139d);
        ((FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0907d6)).setText(ImString.getString((int) R.string.app_timeline_add_friend_button_new));
        ((FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f0907a0)).setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.view.bp
            private final bo b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.g(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
    }

    public void c(List<? extends FriendInfo> list) {
        this.j = list;
    }
}
