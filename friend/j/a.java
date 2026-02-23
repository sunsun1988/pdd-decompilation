package com.xunmeng.pinduoduo.friend.j;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.social.common.view.GenderTextView;
import com.xunmeng.pinduoduo.ui.widget.helper.IExtendHolder;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.ViewHolder implements IExtendHolder {
    private ImageView i;
    private TextView j;
    private TextView k;
    private View l;
    private FriendInfo m;
    private TextView n;
    private GenderTextView o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(Pair pair) {
        if (pair != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) pair.first)) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_friend_remind_success_text_v3));
        }
    }

    private void q(final FriendInfo friendInfo) {
        AlertDialogHelper.build(this.itemView.getContext()).title(ImString.getString((int) R.string.app_friend_recall_request_dialog_content)).showCloseBtn(true).cancel().confirm(ImString.getString((int) R.string.app_friend_recall_request_dialog_confirm)).onConfirm(new View.OnClickListener(this, friendInfo) { // from class: com.xunmeng.pinduoduo.friend.j.e

            /* renamed from: a  reason: collision with root package name */
            private final a f15485a;
            private final FriendInfo b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15485a.d(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15485a = this;
                this.b = friendInfo;
            }
        }).show();
    }

    public void c(FriendInfo friendInfo, boolean z) {
        String r;
        int i;
        if (friendInfo != null) {
            this.m = friendInfo;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, friendInfo.getDisplayName());
            if (friendInfo.getGender() != 1 && friendInfo.getGender() != 2) {
                this.o.setVisibility(8);
            } else {
                this.o.setVisibility(0);
            }
            this.o.c(friendInfo.getGender(), friendInfo.getBirthDay());
            com.xunmeng.pinduoduo.friend.i.c.a(this.itemView.getContext(), friendInfo.getAvatar(), this.i);
            if (a(friendInfo)) {
                if (com.xunmeng.pinduoduo.friend.i.g.c()) {
                    r = ImString.get(R.string.app_friend_application_info_status_text_v3);
                    this.k.setEnabled(true);
                } else {
                    r = ImString.get(R.string.app_friend_application_info_status_text_v1);
                    this.k.setEnabled(false);
                }
                this.n.setVisibility(0);
                TextView textView = this.n;
                Object[] objArr = new Object[1];
                if (this.m.getGender() == 1) {
                    i = R.string.app_friend_male;
                } else {
                    i = R.string.app_friend_female;
                }
                objArr[0] = ImString.get(i);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.format(R.string.app_friend_alert, objArr));
            } else {
                r = r(friendInfo);
                this.n.setVisibility(8);
                this.k.setEnabled(false);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, r);
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.l, 8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.l, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        FriendInfo friendInfo = this.m;
        if (friendInfo != null && a(friendInfo)) {
            SocialFriendOperatorRecord.a().b(this.m.getScid(), "recall", "request_list");
            q(this.m);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view, View view2) {
        if (this.m != null) {
            Context context = view.getContext();
            FriendInfo friendInfo = this.m;
            com.xunmeng.pinduoduo.social.common.b.f(context, com.xunmeng.pinduoduo.friend.i.f.f(friendInfo, p(friendInfo)));
        }
    }

    private a(final View view) {
        super(view);
        this.i = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f090c44);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f090c1e);
        this.l = view.findViewById(R.id.pdd_res_0x7f091cd2);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f0916ce);
        this.o = (GenderTextView) view.findViewById(R.id.pdd_res_0x7f090a9c);
        view.findViewById(R.id.pdd_res_0x7f090f92).setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.friend.j.b

            /* renamed from: a  reason: collision with root package name */
            private final a f15482a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15482a.h(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15482a = this;
                this.b = view;
            }
        });
        this.n.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.friend.j.c

            /* renamed from: a  reason: collision with root package name */
            private final a f15483a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15483a.f(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15483a = this;
                this.b = view;
            }
        });
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.friend.j.d

            /* renamed from: a  reason: collision with root package name */
            private final a f15484a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15484a.e(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15484a = this;
            }
        });
    }

    public static a b(ViewGroup viewGroup) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0270, viewGroup, false));
    }

    private boolean p(FriendInfo friendInfo) {
        if (friendInfo.getFriendShipStatus() == 1) {
            return true;
        }
        return false;
    }

    private String r(FriendInfo friendInfo) {
        return friendInfo.getFriendShipStatusDesc();
    }

    public boolean a(FriendInfo friendInfo) {
        if (friendInfo.getFriendShipStatus() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(FriendInfo friendInfo, View view) {
        com.xunmeng.pinduoduo.friend.d.a.b().y(this.itemView.getContext(), friendInfo, "SEND_REQUEST_LIST");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view, View view2) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.m != null) {
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(1364942).click().track();
            SocialFriendOperatorRecord.a().b(this.m.getScid(), "add", "request_list");
            com.xunmeng.pinduoduo.friend.d.a.b().c(null, this.m, com.pushsdk.a.d, "SEND_REQUEST_LIST", f.f15486a);
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.Extension
    public float getActionWidth() {
        return 0.0f;
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.IExtendHolder
    public View getNormalView() {
        return null;
    }
}
