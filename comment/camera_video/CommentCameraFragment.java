package com.xunmeng.pinduoduo.comment.camera_video;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.comment.album.CommentCameraAlbumFragment;
import com.xunmeng.pinduoduo.comment.j.p;
import com.xunmeng.pinduoduo.comment.manager.c;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import com.xunmeng.pinduoduo.comment.model.c;
import com.xunmeng.pinduoduo.comment.model.h;
import com.xunmeng.pinduoduo.comment.utils.f;
import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.comment_base.d.b.a;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentCameraFragment extends BaseCommentCameraFragment implements c.a, f.a {
    @EventTrackInfo(key = "page_sn", value = "53494")
    private static final String TAG = "Comment.CommentCameraFragment";
    private LinearLayout bW;
    private boolean bX;
    private com.xunmeng.pinduoduo.comment.j.m bY;
    private com.xunmeng.pinduoduo.comment.l.a ca;
    private com.xunmeng.pinduoduo.comment.l.b cb;

    /* renamed from: cc  reason: collision with root package name */
    private TextView f13473cc;
    private CommentCameraViewModel cd;
    private boolean ce;
    @EventTrackInfo(key = "page_name", value = "comments_camera")
    private String pageName;
    protected boolean bJ = com.xunmeng.pinduoduo.comment.utils.a.c();
    private boolean bZ = com.xunmeng.pinduoduo.comment.utils.a.l();

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aR(View view, View view2) {
        int i;
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 4);
        if (view2 != this.h && view2 != this.i) {
            if (view2 == this.c) {
                i = this.u;
            } else if (this.j != null && view2 == this.j.C()) {
                i = this.j.D();
            } else {
                i = 0;
            }
        } else {
            i = this.v;
        }
        aO(view2, i);
    }

    private void cf() {
        if (this.B) {
            return;
        }
        if (com.xunmeng.pinduoduo.comment.k.a.c()) {
            this.f13473cc.setVisibility(8);
            cg();
            return;
        }
        this.f13473cc.setVisibility(0);
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Comment, "CommentCameraFragment#showCameraTips", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.camera_video.o

            /* renamed from: a  reason: collision with root package name */
            private final CommentCameraFragment f13519a;

            @Override // java.lang.Runnable
            public void run() {
                this.f13519a.bT();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13519a = this;
            }
        }, com.xunmeng.pinduoduo.comment.model.b.d().f13659a);
        com.xunmeng.pinduoduo.comment.k.a.d();
        NewEventTrackerUtils.with(this).pageElSn(2993561).impr().track();
    }

    private void ch() {
        int i = this.cd.b().i();
        Logger.logI(TAG, "onCameraTipsGone tabType:" + i, "0");
        if (i != 2) {
            bK();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ci() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ad", "0");
        if (this.R == 2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ae", "0");
            aI(false);
            return;
        }
        View ai = ai(this.R);
        if (ai == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073at", "0");
        } else if (this.V) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073au", "0");
        } else {
            this.V = true;
            this.R = 2;
            this.u = this.c.getMeasuredHeight();
            if (this.j != null) {
                this.j.U();
                aQ(ai, this.j.C(), this.u);
            }
            ao();
            ITracker.event().with(this).pageElSn(3260032).append("motion_id", aG()).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aB(boolean z) {
        int i;
        if (this.w == null) {
            this.w = new com.xunmeng.pinduoduo.comment.j.a();
        }
        if (z) {
            this.w.e(this.rootView, 1, this.cd.b().e().tipsIconUrl, this.cd.b().e().tipsText, null);
            return;
        }
        c.a a2 = this.cd.b().f().a();
        if (this.w != null) {
            this.w.e(this.rootView, a2.h(), a2.e, a2.d, a2.f);
            Context context = getContext();
            if (this.cd.b().f13623a) {
                i = 7841636;
            } else {
                i = 7841667;
            }
            t.A(context, i, a2.g);
            this.Z = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public String aG() {
        if (this.j != null) {
            return this.j.N();
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public String aH() {
        if (this.j != null) {
            return this.j.M();
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aN() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000738R", "0");
        super.aN();
        if (this.bX && this.j != null) {
            aQ(this.j.C(), this.c, this.j.D());
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aS(String str, String str2, String str3, boolean z) {
        JSONObject jSONObject;
        com.xunmeng.pinduoduo.comment.manager.v bg = bg();
        WorksTrackData a2 = bg.a(str);
        a2.setMakeupValue(aZ());
        a2.setMotionId(aG());
        a2.setMotionType(aH());
        a2.setPsType(ba());
        a2.setPsCategory(aM());
        a2.setVideoDuration(str3);
        a2.setSourceType(str2);
        com.xunmeng.pinduoduo.comment.j.e bh = bh();
        if (bh != null) {
            a2.setPsCategory(bh.w());
        }
        a2.setAiType(!bi());
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("works_track_list", bg.e(str));
        try {
            jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.comment.utils.a.b());
        } catch (JSONException e) {
            JSONObject jSONObject2 = new JSONObject();
            Logger.e(TAG, e);
            jSONObject = jSONObject2;
        }
        bundle.putString("path", str);
        bundle.putString("business_type", CommentInfo.CARD_COMMENT);
        bundle.putString("path_type", aV());
        bundle.putBoolean("has_scene", !TextUtils.isEmpty(this.cd.b().e().scene));
        bundle.putString("goods_id", this.cd.b().e().goodsId);
        bundle.putInt("video_min_seconds", jSONObject.optInt("video_min_seconds"));
        bundle.putInt("video_max_seconds", jSONObject.optInt("video_max_seconds"));
        bundle.putString("intent_track_map", com.xunmeng.pinduoduo.comment.utils.m.a(this.cd.b().e().orderSn, true).toString());
        if (com.xunmeng.pinduoduo.comment.utils.a.m() && com.xunmeng.pinduoduo.aop_defensor.l.R("2", str2)) {
            bundle.putBoolean("is_need_delete", true);
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (this.W) {
                String aG = aG();
                if (aG == null) {
                    aG = com.pushsdk.a.d;
                }
                jSONObject3.put("effect_id", aG);
            }
        } catch (JSONException e2) {
            Logger.e(TAG, e2);
        }
        bundle.putString("extend_info", jSONObject3.toString());
        bundle.putBoolean("from_album", z);
        if (com.xunmeng.pinduoduo.comment.utils.a.t()) {
            bundle.putBoolean("enable_text_sticker", this.cd.b().e().enableTextSticker);
        }
        com.xunmeng.pinduoduo.api_router.interfaces.d A = RouterService.getInstance().builder(getContext(), "comment_video_edit.html").A(bundle);
        if (!this.N) {
            A = A.C(R.anim.pdd_res_0x7f01002d, R.anim.pdd_res_0x7f01000b);
        }
        A.x(10001, this).r();
        Logger.logI(TAG, "forwardVideoEditor.forward video edit:" + str, "0");
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aT() {
        if (this.M != null) {
            this.M.w(null);
        }
        ActivityToastUtil.showActivityToast(getActivity(), ImString.get(R.string.app_comment_camera_sdk_error));
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aW(ArrayList<String> arrayList, ArrayList<String> arrayList2, SelectVideoEntity selectVideoEntity, String str, int i) {
        String str2;
        String builder;
        this.K = i;
        FragmentActivity activity = getActivity();
        boolean d = com.xunmeng.pinduoduo.util.a.d(activity);
        String str3 = com.pushsdk.a.d;
        if (d) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000739Z", "0");
            return;
        }
        this.cd.g().c();
        if (this.cd.b().e().isAdditional) {
            str2 = "additional_comments.html";
        } else {
            str2 = "comments.html";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            ArrayList arrayList3 = new ArrayList();
            if (arrayList != null && com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList) > 0 && arrayList2 != null && com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList2) > 0) {
                jSONObject.put("selected_pic", JSONFormatUtils.toJson(arrayList2));
                jSONObject.put("origin_path_list", JSONFormatUtils.toJson(arrayList));
                arrayList3.addAll(this.y.d(arrayList2));
            }
            if (selectVideoEntity != null) {
                jSONObject.put("selected_video", JSONFormatUtils.toJson(selectVideoEntity));
                jSONObject.put("video_edit_song_id", str);
                arrayList3.add(this.y.a(selectVideoEntity.getPath()));
            }
            if (!arrayList3.isEmpty()) {
                jSONObject.put("works_track_list", JSONFormatUtils.toJson(arrayList3));
            }
            if (this.cd.b().e().mVideoed != -1 && this.cd.b().e().mTemplateVal != -1) {
                jSONObject.put("videoed", this.cd.b().e().mVideoed);
                jSONObject.put("templateVal", this.cd.b().e().mTemplateVal);
            }
            if (!this.cd.b().e().mFromComment) {
                jSONObject.put("enter_type", this.cd.b().e().enterType);
            }
            if (this.cd.b().e().reviewSource == 25) {
                jSONObject.put("no_forward_landing", true);
            }
            if (com.xunmeng.pinduoduo.comment.utils.a.P() && !TextUtils.isEmpty(this.cd.b().e().payAfterUse)) {
                jSONObject.put("pay_after_use", this.cd.b().e().payAfterUse);
            }
            if (com.xunmeng.pinduoduo.comment.utils.a.W() && !TextUtils.isEmpty(this.cd.b().e().commentPageBackUrl)) {
                jSONObject.put("comment_page_back_url", this.cd.b().e().commentPageBackUrl);
            }
            Logger.logI(TAG, "forwardComments with params = " + jSONObject.toString(), "0");
        } catch (JSONException e) {
            Logger.e(TAG, e);
        }
        if (this.cd.b().e().mFromComment) {
            Intent intent = new Intent();
            intent.putExtra(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject.toString());
            activity.setResult(-1, intent);
        } else {
            ForwardProps forwardProps = getForwardProps();
            if (forwardProps != null) {
                str3 = forwardProps.getUrl();
            }
            if (com.xunmeng.pinduoduo.comment.utils.a.C()) {
                Uri c = com.xunmeng.pinduoduo.api_router.interfaces.c.c(str2, str3);
                if (c == null) {
                    builder = com.xunmeng.pinduoduo.aop_defensor.r.a(str3).buildUpon().path(str2).toString();
                } else {
                    builder = c.toString();
                }
            } else {
                builder = com.xunmeng.pinduoduo.aop_defensor.r.a(str3).buildUpon().path(str2).toString();
            }
            Logger.logI(TAG, "forwardComments.uri = " + builder, "0");
            RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(activity, builder).s(jSONObject));
        }
        at();
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void al() {
        com.xunmeng.pinduoduo.comment.j.p pVar = this.L;
        FragmentActivity activity = getActivity();
        View view = this.rootView;
        p.a aVar = this.cb;
        if (aVar == null) {
            aVar = this;
        }
        pVar.f(activity, view, aVar);
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void am() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007399", "0");
        if (!this.cd.b().e().mFromComment) {
            this.L.i(new com.xunmeng.pinduoduo.arch.foundation.a.a<Boolean>() { // from class: com.xunmeng.pinduoduo.comment.camera_video.CommentCameraFragment.3
                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                /* renamed from: c */
                public void a(Boolean bool) {
                    if (!com.xunmeng.pinduoduo.util.a.d(CommentCameraFragment.this.A)) {
                        CommentCameraFragment.this.L.h();
                    }
                }
            });
        } else {
            this.L.h();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.comment.camera_video.u.a
    public void az() {
        this.f13473cc.setVisibility(8);
        if (this.j != null) {
            this.j.S();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.c.a
    public void bL() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073aH", "0");
        aI(false);
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.c.a
    public void bM(boolean z) {
        Logger.logI(TAG, "onEffectStatusChanged.open:" + z, "0");
        if (!z && this.M != null && this.M.q() != null) {
            this.M.w(null);
            this.M.s();
            this.M.q().stopEffect();
            this.M.q().releaseEffect();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.c.a
    public void bN(final com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073aZ", "0");
        ThreadPool.getInstance().uiTask(ThreadBiz.Comment, "CommentCameraFragment#onEffectReady", new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.comment.camera_video.p

            /* renamed from: a  reason: collision with root package name */
            private final CommentCameraFragment f13520a;
            private final com.xunmeng.pinduoduo.comment_base.d.b.b b;

            @Override // java.lang.Runnable
            public void run() {
                this.f13520a.bS(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13520a = this;
                this.b = bVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.c.a
    public void bO() {
        if (this.X != null) {
            this.X.h(com.xunmeng.pinduoduo.comment_base.d.b.b.b);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.c.a
    public void bP() {
        if (this.M != null && !this.M.p()) {
            this.M.x();
        }
        if (this.Y != null) {
            this.Y.d();
        }
        if (this.E.e()) {
            this.E.g();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.c.a
    public void bQ(List<a.C0594a> list, List<h.b> list2, int i) {
        if (this.X != null) {
            this.X.k(list, this.j, list2, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.manager.c.a
    public void bR() {
        if (this.X != null) {
            this.X.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bT() {
        this.f13473cc.setVisibility(8);
        cg();
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void bc(ArrayList<String> arrayList) {
        if (this.ab) {
            super.bc(arrayList);
        } else {
            aU(arrayList, "0", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.H) {
            return null;
        }
        this.z.a(getContext(), "CommentCameraFragment.initView.before:");
        boolean z4 = false;
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c018f, viewGroup, false);
        TextView textView = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091882);
        this.f13473cc = textView;
        textView.setOnClickListener(this);
        this.bW = (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090e09);
        if (Build.VERSION.SDK_INT >= 23) {
            z = true;
        } else {
            z = false;
        }
        if (this.W && this.M != null) {
            this.j = new com.xunmeng.pinduoduo.comment.manager.c(this.rootView, this.M.q(), this.M, this);
            this.j.z(this.rootView, this.cd.b().e().goodsId, true);
            if (com.xunmeng.pinduoduo.comment.utils.a.s() && this.W && !this.cd.b().e().isAdditional) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!com.xunmeng.pinduoduo.comment.utils.a.v()) {
                if (z2 && !this.cd.b().e().mFromComment) {
                    z4 = true;
                }
                z3 = z4;
            } else {
                z3 = z2;
            }
            this.X = new com.xunmeng.pinduoduo.comment.j.i(this.rootView, true, z3, new com.xunmeng.pinduoduo.comment.l.c() { // from class: com.xunmeng.pinduoduo.comment.camera_video.CommentCameraFragment.1
                @Override // com.xunmeng.pinduoduo.comment.l.c
                public void b() {
                    CommentCameraFragment.this.ci();
                }

                @Override // com.xunmeng.pinduoduo.comment.l.c
                public void c() {
                    if (CommentCameraFragment.this.M != null && CommentCameraFragment.this.M.q() != null) {
                        CommentCameraFragment.this.M.q().enableBackgroundVideo(false);
                    }
                }

                @Override // com.xunmeng.pinduoduo.comment.l.c
                public boolean d() {
                    if (CommentCameraFragment.this.M != null && CommentCameraFragment.this.M.k) {
                        return false;
                    }
                    return true;
                }
            }, this.j);
            this.bW.setVisibility(8);
        } else if (this.bJ && com.xunmeng.pinduoduo.comment.utils.a.k()) {
            this.bW.setVisibility(0);
            this.bW.setOnClickListener(this);
            t.h(this, false);
        } else {
            this.bW.setVisibility(8);
        }
        super.initView(layoutInflater, viewGroup, bundle);
        if (this.ca != null) {
            this.bY = new com.xunmeng.pinduoduo.comment.j.m(this.rootView, this.ca, this);
            this.n.setOnClickListener(this.ca);
            if (this.X != null) {
                this.ca.b(this.X);
                this.X.f(this.ca);
            } else {
                this.bW.setOnClickListener(this.ca);
            }
            addFVCListener(this.bY);
        }
        this.G.b(this);
        if (this.M != null) {
            this.Y = new com.xunmeng.pinduoduo.comment.j.j(this.rootView, this.M, this.X);
        }
        if (z) {
            this.E.d(this.rootView, this.ca, new com.xunmeng.pinduoduo.comment.h.c() { // from class: com.xunmeng.pinduoduo.comment.camera_video.CommentCameraFragment.2
                @Override // com.xunmeng.pinduoduo.comment.h.c
                public void b() {
                    CommentCameraFragment.this.ag();
                    CommentCameraFragment.this.E.k(CommentCameraFragment.this, null);
                }
            });
        }
        this.z.a(getContext(), "CommentCameraFragment.initView.after:");
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        this.z.a(getContext(), "CommentCameraFragment.onDestroy.before:");
        super.onDestroy();
        if (this.H) {
            return;
        }
        if (this.j != null) {
            this.j.L();
        }
        if (this.Y != null) {
            this.Y.g();
        }
        this.z.a(getContext(), "CommentCameraFragment.onDestroy.after:");
    }

    private void cg() {
        ch();
        ap();
    }

    @Override // com.xunmeng.pinduoduo.comment.utils.f.a
    public void a(boolean z) {
        if (com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            return;
        }
        boolean z2 = this.cd.b().d;
        Logger.logI(TAG, "onPermissionResult permissionSuccess:" + z + ", hasOpenCamera:" + z2, "0");
        if (z && com.xunmeng.pinduoduo.app_status.c.a() && !z2 && this.M != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000739q", "0");
            if (this.cd.b().i() != 2) {
                this.M.U();
            }
        }
        boolean z3 = this.cd.b().f13623a;
        com.xunmeng.pinduoduo.comment.j.m mVar = this.bY;
        if (mVar != null) {
            mVar.a(z3);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aC() {
        int i;
        super.aC();
        boolean z = this.cd.b().e().mFromComment;
        com.xunmeng.pinduoduo.comment.j.k kVar = this.G;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        kVar.a(0, i);
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aD(c.d dVar) {
        int i;
        super.aD(dVar);
        if (dVar == null) {
            return;
        }
        if (this.w == null) {
            this.w = new com.xunmeng.pinduoduo.comment.j.a();
        }
        if (!this.G.c()) {
            if (!this.ce) {
                this.w.f(this.rootView, dVar);
            }
            Context context = getContext();
            if (this.cd.b().f13623a) {
                i = 7841636;
            } else {
                i = 7841667;
            }
            t.A(context, i, dVar.e);
            this.Z = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aE() {
        super.aE();
        int i = 4;
        int i2 = 0;
        if (this.O) {
            this.ce = false;
            com.xunmeng.pinduoduo.comment.j.k kVar = this.G;
            if (!this.cd.b().e().mFromComment) {
                i = 0;
            }
            kVar.a(0, i);
        } else {
            com.xunmeng.pinduoduo.comment.j.k kVar2 = this.G;
            if (!this.cd.b().e().mFromComment) {
                i = 0;
            }
            kVar2.a(0, i);
        }
        if (this.X != null) {
            this.X.g(0);
        } else {
            LinearLayout linearLayout = this.bW;
            if (!this.bJ) {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
        }
        if (this.Y != null && this.M != null) {
            this.Y.e(!this.M.p());
        }
        if (this.E.e()) {
            this.E.f(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aF() {
        super.aF();
        this.ce = true;
        this.G.a(0, 4);
        if (this.X != null) {
            this.X.g(4);
        } else {
            this.bW.setVisibility(4);
        }
        if (this.Y != null) {
            this.Y.e(false);
        }
        if (this.E.e()) {
            this.E.f(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.comment.j.p.a
    public void aJ(int i, boolean z, int i2) {
        super.aJ(i, z, i2);
        com.xunmeng.pinduoduo.comment.j.m mVar = this.bY;
        if (mVar != null) {
            mVar.a(this.cd.b().f13623a);
        }
        if (i == 2 && this.Y != null) {
            this.Y.g();
        }
        if (this.j != null && this.M != null && this.M.q() != null) {
            this.M.q().supportPreviewInteract(this.cd.b().f13623a);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aP(View view) {
        boolean z;
        super.aP(view);
        if (this.j != null && view == this.j.C()) {
            z = true;
        } else {
            z = false;
        }
        this.bX = z;
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void ar() {
        super.ar();
        bM(false);
        if (this.j != null) {
            this.j.R();
            this.j.Q();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void as() {
        super.as();
        if (this.M != null && this.M.q() != null) {
            this.M.q().enableSticker(true);
        }
        if (this.j != null) {
            this.j.I();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aw(com.xunmeng.pinduoduo.comment.model.d dVar) {
        super.aw(dVar);
        if (this.j != null) {
            this.j.R();
        }
    }

    protected void bK() {
        if (com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            return;
        }
        if (this.cd.b().f13623a) {
            ae();
        } else {
            af();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bS(com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
        if ((!com.xunmeng.pinduoduo.comment.utils.a.F() || !com.xunmeng.pinduoduo.util.a.c(getContext())) && this.M != null && this.M.q() != null) {
            this.M.q().enableSticker(true);
            if (this.X != null) {
                this.X.h(bVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean bU() {
        cf();
        return false;
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.comment.h.b
    public void be() {
        super.be();
        if (this.Y != null) {
            this.Y.h();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10001) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000738y", "0");
            if (intent != null && i2 == -1) {
                String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_path");
                String f2 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_music_id");
                String f3 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_song_id");
                String f4 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_track_data");
                if (!TextUtils.isEmpty(this.cd.b().e().scene)) {
                    String f5 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_cover_path");
                    Logger.logI(TAG, "onActivityResult.set result and return scene:" + this.cd.b().e().scene, "0");
                    bk(f, f2, f3, f5, null, f4);
                    return;
                }
                long b = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "video_edit_duration", 0);
                String f6 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_original_path");
                WorksTrackData worksTrackData = (WorksTrackData) JSONFormatUtils.fromJson(f4, WorksTrackData.class);
                SelectVideoEntity selectVideoEntity = null;
                if (!TextUtils.isEmpty(f)) {
                    selectVideoEntity = new SelectVideoEntity(f, b, f2);
                    selectVideoEntity.setVideoOriginalPath(f6);
                    if (worksTrackData != null) {
                        this.y.b(f, worksTrackData);
                    }
                }
                aW(null, null, selectVideoEntity, f3, 0);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.cd = CommentCameraViewModel.a(getActivity());
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        super.onBackPressed();
        this.cd.g().b(ITracker.event().with(this).pageElSn(5809160).click(), 2);
        if (!TextUtils.isEmpty(this.cd.b().e().scene)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000739I", "0");
            bl();
            return true;
        }
        if (com.xunmeng.pinduoduo.comment.utils.a.q() && this.cd.b().i() == 1 && this.ce) {
            this.x.n();
        }
        if (com.xunmeng.pinduoduo.comment.utils.a.W() && !TextUtils.isEmpty(this.cd.b().e().commentShotBackUrl)) {
            RouterService.getInstance().go(getContext(), this.cd.b().e().commentShotBackUrl, null);
            at();
            return true;
        }
        aW(null, null, null, null, 3);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        super.onBecomeVisible(z, visibleType);
        if (!z) {
            this.J.s(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090e09) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737X", "0");
            if (this.j == null && this.M != null) {
                this.j = new com.xunmeng.pinduoduo.comment.manager.c(this.rootView, this.M.q(), this.M, this);
            }
            this.j.z(this.rootView, this.cd.b().e().goodsId, false);
            ci();
        } else if (id == R.id.pdd_res_0x7f091882) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000738h", "0");
            NewEventTrackerUtils.with(this).pageElSn(2993562).click().track();
            this.f13473cc.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        FragmentManager childFragmentManager;
        Fragment findFragmentByTag;
        super.onCreate(bundle);
        if (this.H) {
            return;
        }
        if (!TextUtils.isEmpty(this.cd.b().e().scene)) {
            if (!com.xunmeng.pinduoduo.comment_base.c.f.a()) {
                this.cd.b().e().takeVideo = false;
            }
        } else if (!this.cd.b().e().mFromComment && (!com.xunmeng.pinduoduo.comment_base.c.f.a())) {
            aW(null, null, null, null, 6);
            return;
        }
        FragmentActivity activity = getActivity();
        if (this.bZ && activity != null) {
            this.ca = new com.xunmeng.pinduoduo.comment.l.a(this, this);
            this.cb = new com.xunmeng.pinduoduo.comment.l.b(activity, this, this);
        }
        an();
        if (bundle != null && (findFragmentByTag = (childFragmentManager = getChildFragmentManager()).findFragmentByTag(CommentCameraAlbumFragment.class.getName())) != null) {
            childFragmentManager.beginTransaction().remove(findFragmentByTag).commit();
        }
        com.xunmeng.pinduoduo.comment.manager.t.t();
        this.cd.g().d();
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pdd_av_foundation.androidcamera.k.b.a
    public void onFaceAppear() {
        super.onFaceAppear();
        if (this.j != null) {
            this.j.onFaceAppear();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pdd_av_foundation.androidcamera.k.b.a
    public void onFaceDisappear() {
        super.onFaceDisappear();
        if (this.j != null) {
            this.j.onFaceDisappear();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.Y != null) {
            this.Y.g();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.H) {
            return;
        }
        bM(false);
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.H) {
            return;
        }
        if (!TextUtils.isEmpty(this.cd.b().e().scene)) {
            aB(true);
            this.G.a(0, 8);
        }
        if (this.bY != null) {
            ch();
        } else {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: com.xunmeng.pinduoduo.comment.camera_video.n

                /* renamed from: a  reason: collision with root package name */
                private final CommentCameraFragment f13518a;

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    return this.f13518a.bU();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13518a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.camera_video.BaseCommentCameraFragment
    public void aq() {
        super.aq();
    }
}
