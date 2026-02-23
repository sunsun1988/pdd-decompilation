package com.xunmeng.pinduoduo.timeline.view.c;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.au;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.timeline.a.ax;
import com.xunmeng.pinduoduo.timeline.b.ai;
import com.xunmeng.pinduoduo.timeline.b.ar;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.b.bo;
import com.xunmeng.pinduoduo.timeline.entity.UserNameResponse;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i extends com.xunmeng.pinduoduo.amui.popupwindow.a implements View.OnTouchListener, q {
    public String D;
    public Activity E;
    private Moment I;
    private int J;
    private User K;
    private Moment.Goods L;
    private Boolean M;
    private View N;
    private TextView O;
    private FlexibleView P;
    private View Q;
    private View R;
    private TextView S;
    private FlexibleView T;
    private View U;
    private View V;
    private TextView W;
    private FlexibleView X;
    private View Y;
    private TextView Z;
    private FlexibleView aa;
    private TimelineInternalService ab;

    private void ac() {
        String str;
        String str2;
        boolean z;
        int i;
        int i2;
        TextView textView = this.O;
        boolean z2 = true;
        Object[] objArr = new Object[1];
        if (this.J == 1) {
            str = ImString.get(R.string.app_timeline_male);
        } else {
            str = ImString.get(R.string.app_timeline_female);
        }
        objArr[0] = str;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString(R.string.app_timeline_user_chat_title, objArr));
        TextView textView2 = this.W;
        Object[] objArr2 = new Object[1];
        if (this.J == 1) {
            str2 = ImString.get(R.string.app_timeline_male);
        } else {
            str2 = ImString.get(R.string.app_timeline_female);
        }
        objArr2[0] = str2;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString(R.string.app_timeline_popup_ignore_moments, objArr2));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.S, ImString.get(R.string.app_timeline_remark_setting));
        if (this.I.getSubscribeFriendInfo() != null) {
            z = true;
        } else {
            z = false;
        }
        View view = this.Y;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        if (z) {
            Boolean valueOf = Boolean.valueOf((this.I.getSubscribeFriendInfo() == null || !this.I.getSubscribeFriendInfo().isSubscribeFriend()) ? false : false);
            this.M = valueOf;
            TextView textView3 = this.Z;
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(valueOf)) {
                i2 = R.string.app_timeline_moment_star_friend_remove_label;
            } else {
                i2 = R.string.app_timeline_moment_star_friend_add_label;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.getString(i2));
        }
    }

    private void ad(boolean z) {
        com.xunmeng.pinduoduo.amui.popupwindow.c cVar = this.c;
        if (cVar != null) {
            if (z) {
                cVar.i = -1;
            } else {
                cVar.i = com.xunmeng.pinduoduo.aop_defensor.h.a("#15000000");
            }
        }
    }

    private void ae(User user, final boolean z) {
        Object obj;
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(user.getScid());
        friendInfo.setDisplayName(user.getDisplayName());
        friendInfo.setGender(user.getGender());
        friendInfo.setAvatar(user.getAvatar());
        Activity activity = this.E;
        if (activity instanceof BaseActivity) {
            obj = ((BaseActivity) activity).requestTag();
        } else {
            obj = null;
        }
        com.xunmeng.pinduoduo.social.common.star_friend.d.e(obj, !z, friendInfo, new com.xunmeng.pinduoduo.social.common.service.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.view.c.i.1
            @Override // com.xunmeng.pinduoduo.social.common.service.a
            public void a(int i, JSONObject jSONObject) {
                int i2;
                if (!x.a(i.this.E)) {
                    return;
                }
                Activity activity2 = i.this.E;
                if (z) {
                    i2 = R.string.app_timeline_star_friends_close_and_setting_closed;
                } else {
                    i2 = R.string.app_timeline_star_friends_add_friends_setting_closed;
                }
                ActivityToastUtil.showActivityToast(activity2, i2);
            }

            @Override // com.xunmeng.pinduoduo.social.common.service.a
            public void b(String str) {
                if (!x.a(i.this.E)) {
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    bo.b();
                } else {
                    ActivityToastUtil.showActivityToast(i.this.E, str);
                }
            }
        });
    }

    public void F() {
        User user = this.K;
        if (user == null) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qF\u0005\u0007%s", "0", user.getDisplayName());
        ai.h(this.E, this.K, new ax.a() { // from class: com.xunmeng.pinduoduo.timeline.view.c.i.2
            @Override // com.xunmeng.pinduoduo.timeline.a.ax.a
            public void b(UserNameResponse userNameResponse) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_setting_succeed));
                aw.g(i.this.D, userNameResponse);
            }

            @Override // com.xunmeng.pinduoduo.timeline.a.ax.a
            public void d() {
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_settings_remark_name_failed));
            }

            @Override // com.xunmeng.pinduoduo.timeline.a.ax.a
            public void c() {
            }
        });
    }

    public void G(final String str) {
        Object obj;
        Activity activity = this.E;
        if (activity instanceof BaseActivity) {
            obj = ((BaseActivity) activity).requestTag();
        } else {
            obj = null;
        }
        this.ab.setTimeLineSettingStatus(obj, str, 1, 2, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.view.c.i.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                Message0 message0 = new Message0("im_change_profile_setting");
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("scid", str);
                    jSONObject2.put("type", jSONObject.optInt("type"));
                    jSONObject2.put("status", jSONObject.optInt("status"));
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                message0.payload = jSONObject2;
                MessageCenter.getInstance().send(message0);
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_setting_succeed));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_settings_failed));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_settings_failed));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.amui.popupwindow.a
    public void x(View view) {
        this.ab = new TimelineInternalServiceImpl();
        this.N = view.findViewById(R.id.pdd_res_0x7f0906ac);
        this.O = (TextView) view.findViewById(R.id.pdd_res_0x7f091796);
        this.P = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ede);
        this.Q = view.findViewById(R.id.pdd_res_0x7f09041f);
        this.R = view.findViewById(R.id.pdd_res_0x7f09075a);
        this.S = (TextView) view.findViewById(R.id.pdd_res_0x7f091adf);
        this.T = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ee9);
        this.U = view.findViewById(R.id.pdd_res_0x7f091358);
        this.V = view.findViewById(R.id.pdd_res_0x7f09071f);
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f091909);
        this.X = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ee0);
        this.Y = view.findViewById(R.id.pdd_res_0x7f090772);
        this.Z = (TextView) view.findViewById(R.id.pdd_res_0x7f091ba9);
        this.aa = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091eeb);
        this.N.setOnClickListener(this);
        this.N.setOnTouchListener(this);
        this.R.setOnClickListener(this);
        this.R.setOnTouchListener(this);
        this.V.setOnClickListener(this);
        this.V.setOnTouchListener(this);
        this.Y.setOnClickListener(this);
        this.Y.setOnTouchListener(this);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.N, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.Q, 0);
    }

    public i(View view, Moment moment) {
        super(view, (int) R.layout.pdd_res_0x7f0c06a7);
        int i;
        String str;
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.amui.popupwindow.AdaptivePopupWindow");
        this.I = moment;
        User user = moment.getUser();
        this.K = user;
        if (user != null) {
            i = user.getGender();
        } else {
            i = 0;
        }
        this.J = i;
        User user2 = this.K;
        if (user2 != null) {
            str = user2.getScid();
        } else {
            str = com.pushsdk.a.d;
        }
        this.D = str;
        this.L = moment.getGoods();
        this.E = au.a(view.getContext());
        ac();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(View view, View view2) {
        if (!com.xunmeng.pinduoduo.util.a.c(view.getContext())) {
            G(this.D);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(final View view) {
        String str;
        int id = view.getId();
        dismiss();
        if (id == R.id.pdd_res_0x7f0906ac) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075q5\u0005\u0007%s\u0005\u0007%s", "0", this.D, this.K.getAvatar());
            String str2 = null;
            Moment.Goods goods = this.L;
            if (goods != null) {
                str2 = goods.getGoodsId();
            }
            ar.k(this.E, this.D, this.K.getAvatar(), this.K.getDisplayName(), false, str2);
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(2299968).click().track();
        } else if (id == R.id.pdd_res_0x7f09075a) {
            F();
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(2299969).click().track();
        } else if (id == R.id.pdd_res_0x7f09071f) {
            if (com.xunmeng.pinduoduo.util.a.c(view.getContext())) {
                return;
            }
            AlertDialogHelper.Builder build = AlertDialogHelper.build(view.getContext());
            Object[] objArr = new Object[1];
            if (this.J == 1) {
                str = ImString.get(R.string.app_timeline_male);
            } else {
                str = ImString.get(R.string.app_timeline_female);
            }
            objArr[0] = str;
            build.content(ImString.getString(R.string.app_timeline_user_chat_delete_confirm, objArr)).showCloseBtn(true).cancel().confirm().onConfirm(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.timeline.view.c.j

                /* renamed from: a  reason: collision with root package name */
                private final i f25013a;
                private final View b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f25013a.H(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25013a = this;
                    this.b = view;
                }
            }).show();
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(2299970).click().track();
        } else if (id == R.id.pdd_res_0x7f090772) {
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(4628955).append("button_status", (Object) this.M).click().track();
            ae(this.K, com.xunmeng.pinduoduo.aop_defensor.p.g(this.M));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return r.b(this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int id = view.getId();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.P.setVisibility(8);
                this.T.setVisibility(8);
                this.X.setVisibility(8);
                this.aa.setVisibility(8);
                ad(true);
            }
        } else if (id == R.id.pdd_res_0x7f0906ac) {
            this.P.setVisibility(0);
            this.T.setVisibility(8);
            this.X.setVisibility(8);
            this.aa.setVisibility(8);
            ad(false);
        } else if (id == R.id.pdd_res_0x7f09075a) {
            this.P.setVisibility(8);
            this.T.setVisibility(0);
            this.X.setVisibility(8);
            this.aa.setVisibility(8);
        } else if (id == R.id.pdd_res_0x7f09071f) {
            this.P.setVisibility(8);
            this.T.setVisibility(8);
            this.X.setVisibility(0);
            this.aa.setVisibility(8);
        } else if (id == R.id.pdd_res_0x7f090772) {
            this.P.setVisibility(8);
            this.T.setVisibility(8);
            this.X.setVisibility(8);
            this.aa.setVisibility(0);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        r.a(this, view);
    }
}
