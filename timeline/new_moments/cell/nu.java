package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.app.Activity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ActivityToastUtil;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleRelativeLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.timeline.entity.AddFriendUnlockMomentListData;
import com.xunmeng.pinduoduo.timeline.entity.AddFriendUnlockMomentsData;
import com.xunmeng.pinduoduo.timeline.new_moments.cell.nu;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class nu extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.b.f> implements com.xunmeng.pinduoduo.social.common.view.q {
    private final com.xunmeng.pinduoduo.timeline.f.c P;
    public final FlexibleRelativeLayout f;
    public final FlexibleLinearLayout g;
    public com.xunmeng.pinduoduo.timeline.c.bs h;
    public List<AddFriendUnlockMomentsData> l;
    public List<AddFriendUnlockMomentsData> m;
    public List<AddFriendUnlockMomentsData> n;
    private final TimelineInternalService q;
    private final TextView r;
    private final TextView s;
    private final RecyclerView t;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a extends RecyclerView.ViewHolder {
        private final RoundedImageView g;
        private final TextView h;
        private final TextView i;
        private final TextView j;
        private final ImageView k;
        private final FlexibleView l;
        private final FlexibleView m;
        private final ImageView n;
        private final FlexibleLinearLayout o;
        private final IconSVGView p;
        private final FlexibleView q;
        private boolean r;
        private int s;

        public void b(AddFriendUnlockMomentsData addFriendUnlockMomentsData) {
            int i;
            if (addFriendUnlockMomentsData == null) {
                return;
            }
            this.itemView.setTag(addFriendUnlockMomentsData);
            this.r = addFriendUnlockMomentsData.getIsSelected();
            User user = addFriendUnlockMomentsData.getUser();
            if (user != null) {
                if (TextUtils.isEmpty(user.getDisplayName())) {
                    user.setDisplayName(ImString.get(R.string.im_default_nickname));
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, user.getDisplayName());
                com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(addFriendUnlockMomentsData.getUser().getAvatar()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).centerCrop().into(this.g);
            }
            if (!TextUtils.isEmpty(addFriendUnlockMomentsData.getRecReason())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, addFriendUnlockMomentsData.getRecReason());
            }
            int userStatus = addFriendUnlockMomentsData.getUserStatus();
            this.s = userStatus;
            if (userStatus != -1 && userStatus != 2) {
                if (userStatus == 0 || userStatus == 1) {
                    int i2 = 8;
                    this.o.setVisibility(8);
                    this.q.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.n, 0);
                    this.p.setVisibility(0);
                    com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).centerCrop().load(ImString.getString((int) R.string.app_timeline_moment_add_friend_unlock_icon_url)).diskCacheStrategy(DiskCacheStrategy.SOURCE).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.n);
                    FlexibleView flexibleView = this.m;
                    if (addFriendUnlockMomentsData.getIsSelected()) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    flexibleView.setVisibility(i);
                    FlexibleView flexibleView2 = this.l;
                    if (!addFriendUnlockMomentsData.getIsSelected()) {
                        i2 = 0;
                    }
                    flexibleView2.setVisibility(i2);
                    if (addFriendUnlockMomentsData.getGoods() != null) {
                        com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(addFriendUnlockMomentsData.getGoods().getHdThumbUrl()).gaussRadius(49).gaussSigma(10000).into(this.k);
                        return;
                    }
                    return;
                }
                return;
            }
            c();
            d(addFriendUnlockMomentsData);
        }

        public void c() {
            this.m.setVisibility(8);
            this.l.setVisibility(8);
            this.p.setVisibility(8);
            this.o.setVisibility(0);
        }

        public a(final View view) {
            super(view);
            RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
            this.g = roundedImageView;
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
            this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091bcb);
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a95);
            this.k = imageView;
            this.n = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a96);
            this.m = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091eea);
            this.l = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091eed);
            this.o = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f090e38);
            this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f09181b);
            this.p = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090bf7);
            this.q = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f0906c5);
            if (roundedImageView != null) {
                roundedImageView.setOnClickListener(new View.OnClickListener(view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.nv

                    /* renamed from: a  reason: collision with root package name */
                    private final View f24184a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        nu.a.f(this.f24184a, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24184a = view;
                    }
                });
            }
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.nw

                    /* renamed from: a  reason: collision with root package name */
                    private final nu.a f24185a;
                    private final View b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f24185a.e(this.b, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24185a = this;
                        this.b = view;
                    }
                });
            }
        }

        public static a a(ViewGroup viewGroup) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05d9, viewGroup, false));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(View view, View view2) {
            User user;
            if (!com.xunmeng.pinduoduo.util.aa.a() && (view.getTag() instanceof AddFriendUnlockMomentsData) && (user = ((AddFriendUnlockMomentsData) view.getTag()).getUser()) != null && !TextUtils.isEmpty(user.getScid())) {
                com.xunmeng.pinduoduo.timeline.b.ar.g(view.getContext(), user.getScid(), user.getDisplayName(), user.getAvatar());
            }
        }

        public void d(AddFriendUnlockMomentsData addFriendUnlockMomentsData) {
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(addFriendUnlockMomentsData.getGoods()).h(nx.f24186a).j(null);
            int userStatus = addFriendUnlockMomentsData.getUserStatus();
            if (userStatus == -1) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, ImString.get(R.string.app_timeline_moment_add_friend_unlock_pass_accept_friend_text));
                com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(str).diskCacheStrategy(DiskCacheStrategy.SOURCE).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.k);
                this.q.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.n, 8);
            } else if (userStatus == 2) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, ImString.get(R.string.app_timeline_moment_add_friend_unlock_pass_add_friend_text));
                com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).centerCrop().load(ImString.getString((int) R.string.app_timeline_moment_add_friend_unlock_icon_url)).diskCacheStrategy(DiskCacheStrategy.SOURCE).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.n);
                com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(str).gaussRadius(49).gaussSigma(10000).into(this.k);
                this.q.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.n, 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(View view, View view2) {
            int i;
            if (com.xunmeng.pinduoduo.util.aa.a()) {
                return;
            }
            boolean z = true;
            this.r = !this.r;
            int i2 = 0;
            if (this.p.getVisibility() != 8) {
                z = false;
            }
            EventTrackSafetyUtils.with(view.getContext()).appendSafely("is_ticked", (Object) Integer.valueOf(this.r ? 1 : 0)).pageElSn(6757312).click().track();
            if (!z) {
                FlexibleView flexibleView = this.l;
                if (this.r) {
                    i = 8;
                } else {
                    i = 0;
                }
                flexibleView.setVisibility(i);
                FlexibleView flexibleView2 = this.m;
                if (!this.r) {
                    i2 = 8;
                }
                flexibleView2.setVisibility(i2);
            }
            if (view.getTag() instanceof AddFriendUnlockMomentsData) {
                ((AddFriendUnlockMomentsData) view.getTag()).setSelected(this.r);
            }
        }
    }

    private void Q(Activity activity, CMTCallback<JSONObject> cMTCallback) {
        this.m = new ArrayList();
        this.n = new ArrayList();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            for (AddFriendUnlockMomentsData addFriendUnlockMomentsData : this.l) {
                int userStatus = addFriendUnlockMomentsData.getUserStatus();
                if (userStatus != 0) {
                    if (userStatus == 1 && addFriendUnlockMomentsData.getIsSelected()) {
                        this.m.add(addFriendUnlockMomentsData);
                    }
                } else if (addFriendUnlockMomentsData.getIsSelected()) {
                    this.n.add(addFriendUnlockMomentsData);
                }
            }
            for (AddFriendUnlockMomentsData addFriendUnlockMomentsData2 : this.m) {
                jSONArray2.put(addFriendUnlockMomentsData2.getUser().getScid());
            }
            for (AddFriendUnlockMomentsData addFriendUnlockMomentsData3 : this.n) {
                jSONArray.put(addFriendUnlockMomentsData3.getUser().getScid());
            }
            jSONObject.put("add_scid_list", jSONArray);
            jSONObject.put("accept_scid_list", jSONArray2);
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, "UNLOCK_REC_FRIEND_TIMELINE");
        } catch (Exception e) {
            PLog.logE("ModuleFriendUnlockMomentV2Cell", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.m) == 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(this.n) == 0) {
            ActivityToastUtil.showActivityToast(activity, ImString.get(R.string.app_timeline_moment_add_empty_friend_unlock_text));
        } else {
            this.q.requestFriendApplicationBatchOperate(null, jSONObject.toString(), cMTCallback);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        final BaseActivity baseActivity;
        if (this.l != null && view.getId() == R.id.pdd_res_0x7f0913b4) {
            EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(6757342).click().track();
            if (this.itemView.getContext() instanceof BaseActivity) {
                baseActivity = (BaseActivity) this.itemView.getContext();
            } else {
                baseActivity = null;
            }
            Q(baseActivity, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.nu.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return;
                    }
                    if (jSONObject.optBoolean("success")) {
                        PLog.logI("ModuleFriendUnlockMomentV2Cell", "成功", "0");
                        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(nu.this.m);
                        int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(nu.this.n);
                        boolean z = true;
                        if (u > 0 && u2 > 0) {
                            ActivityToastUtil.showActivityToast(baseActivity, ImString.format(R.string.app_timeline_moment_add_friend_unlock_text_mixed_text, Integer.valueOf(u)));
                        } else if (u == 0 && u2 > 0) {
                            ActivityToastUtil.showActivityToast(baseActivity, ImString.get(R.string.app_timeline_moment_add_friend_unlock_text_add_success_v2));
                        } else if (u > 0 && u2 == 0) {
                            ActivityToastUtil.showActivityToast(baseActivity, ImString.format(R.string.app_timeline_moment_add_friend_unlock_text_accept_friends_only_text, Integer.valueOf(u)));
                        }
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(nu.this.m);
                        while (V.hasNext()) {
                            ((AddFriendUnlockMomentsData) V.next()).setUserStatus(-1);
                        }
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(nu.this.n);
                        while (V2.hasNext()) {
                            ((AddFriendUnlockMomentsData) V2.next()).setUserStatus(2);
                        }
                        nu.this.h.notifyDataSetChanged();
                        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(nu.this.l);
                        while (true) {
                            if (!V3.hasNext()) {
                                break;
                            } else if (!((AddFriendUnlockMomentsData) V3.next()).getIsSelected()) {
                                z = false;
                                break;
                            }
                        }
                        if (z) {
                            nu.this.f.setVisibility(8);
                            nu.this.g.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    PLog.logI("ModuleFriendUnlockMomentV2Cell", "失败", "0");
                    ActivityToastUtil.showActivityToast(baseActivity, ImString.get(R.string.app_timeline_guide_at_friends_fail_toast));
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075kr", "0");
                    ActivityToastUtil.showActivityToast(baseActivity, ImString.get(R.string.app_timeline_guide_at_friends_fail_toast));
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ks", "0");
                    ActivityToastUtil.showActivityToast(baseActivity, ImString.get(R.string.app_timeline_guide_at_friends_fail_toast));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: o */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.b.f fVar) {
        AddFriendUnlockMomentListData addFriendUnlockMomentListData = fVar.f23868a;
        if (addFriendUnlockMomentListData != null && com.xunmeng.pinduoduo.aop_defensor.l.u(addFriendUnlockMomentListData.getAddFriendUnlockMomentsData()) != 0) {
            PLog.logI("ModuleFriendUnlockMomentV2Cell", "AddFriendUnlockMoments:bindData:newData=" + addFriendUnlockMomentListData, "0");
            z(true);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.s, ImString.get(R.string.app_timeline_moment_add_friend_unlock_button_sent_text));
            this.l = addFriendUnlockMomentListData.getAddFriendUnlockMomentsData();
            this.h.a(addFriendUnlockMomentListData.getAddFriendUnlockMomentsData());
            p(addFriendUnlockMomentListData.getAddFriendUnlockMomentsData());
            if (this.h.getItemCount() > 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jo", "0");
                z(true);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jp", "0");
                z(false);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, ImString.get(R.string.app_timeline_moment_add_friend_unlock_label_desc));
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075jn", "0");
        z(false);
    }

    public nu(View view) {
        super(view);
        com.xunmeng.pinduoduo.timeline.f.c cVar = new com.xunmeng.pinduoduo.timeline.f.c();
        this.P = cVar;
        this.q = new TimelineInternalServiceImpl();
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09146a);
        this.t = recyclerView;
        FlexibleRelativeLayout flexibleRelativeLayout = (FlexibleRelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913b4);
        this.f = flexibleRelativeLayout;
        this.g = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f090dea);
        this.s = (TextView) view.findViewById(R.id.pdd_res_0x7f09177c);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f09192a);
        if (flexibleRelativeLayout != null) {
            flexibleRelativeLayout.setOnClickListener(this);
        }
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(true);
            com.xunmeng.pinduoduo.timeline.c.bs bsVar = new com.xunmeng.pinduoduo.timeline.c.bs(view.getContext(), recyclerView);
            this.h = bsVar;
            recyclerView.setAdapter(bsVar);
            recyclerView.addItemDecoration(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    public void p(List<AddFriendUnlockMomentsData> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        int i = 0;
        while (V.hasNext()) {
            int userStatus = ((AddFriendUnlockMomentsData) V.next()).getUserStatus();
            if (userStatus == -1 || userStatus == 2) {
                i++;
            }
        }
        if (i == this.h.getItemCount()) {
            this.g.setVisibility(0);
            this.f.setVisibility(8);
            return;
        }
        this.g.setVisibility(8);
        this.f.setVisibility(0);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }
}
