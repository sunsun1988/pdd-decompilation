package com.xunmeng.pinduoduo.pisces;

import android.app.Activity;
import android.arch.lifecycle.Observer;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import com.xunmeng.pinduoduo.pisces.config.TitleConfig;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import com.xunmeng.pinduoduo.pisces.entity.Selection;
import com.xunmeng.pinduoduo.pisces.model.PiscesViewModel;
import com.xunmeng.pinduoduo.pisces.widget.PreviewFrameLayout;
import com.xunmeng.pinduoduo.pisces.widget.SelectBottomContainer;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MediaSelectorFragment extends PDDFragment implements View.OnClickListener, com.xunmeng.pinduoduo.pisces.c.d {
    private View U;
    private TextView V;
    private LinearLayout W;
    private TextView X;
    private IconSVGView Y;
    private TextView Z;
    private RecyclerView aa;
    private com.xunmeng.pinduoduo.pisces.a.e ab;
    private com.xunmeng.pinduoduo.pisces.ui.a ac;
    private PiscesViewModel ad;
    private View ae;
    private IconSVGView af;
    private LinearLayout ag;
    private TextView ah;
    private boolean ai;
    private boolean aj;
    private String ak;
    private PreviewFrameLayout al;
    private TitleConfig am;
    private RelativeLayout an;
    private TextView ao;
    private boolean ap;
    @EventTrackInfo(key = "business_type")
    private String businessType;
    Selection c;
    SelectBottomContainer d;
    RelativeLayout e;
    @EventTrackInfo(key = "original_photo_amount")
    private int originPhotoNum;
    @EventTrackInfo(key = "page_sn", value = "74178")
    private String pageSn;
    @EventTrackInfo(key = Consts.PAGE_SOURCE)
    private int source;

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f19247a = AbTest.instance().isFlowControl("app_pisces_enable_parse_url_6280", true);
    public static final boolean b = AbTest.instance().isFlowControl("app_pisces_enable_create_default_6280", true);
    private static final boolean T = AbTest.instance().isFlowControl("app_pisces_enable_send_message_6260", true);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(final List list) {
        int u;
        Object[] objArr = new Object[1];
        if (list == null) {
            u = 0;
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        }
        objArr[0] = Integer.valueOf(u);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074qe\u0005\u0007%s", "0", objArr);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(list) { // from class: com.xunmeng.pinduoduo.pisces.ag
            private final List b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.pisces.a.e) obj).b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = list;
            }
        });
        com.xunmeng.pinduoduo.pisces.ui.a aVar = this.ac;
        if (aVar != null && aVar.isShowing()) {
            this.ac.dismiss();
        }
        if (list != null && !list.isEmpty()) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.U, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.U, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(final List list) {
        int u;
        Object[] objArr = new Object[1];
        if (list == null) {
            u = 0;
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        }
        objArr[0] = Integer.valueOf(u);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074qe\u0005\u0007%s", "0", objArr);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(list) { // from class: com.xunmeng.pinduoduo.pisces.ah
            private final List b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.pisces.a.e) obj).b(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = list;
            }
        });
        com.xunmeng.pinduoduo.pisces.ui.a aVar = this.ac;
        if (aVar != null && aVar.isShowing()) {
            this.ac.dismiss();
        }
        if (list != null && !list.isEmpty()) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.U, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.U, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(final String str) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074pU\u0005\u0007%s", "0", str);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.X).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str) { // from class: com.xunmeng.pinduoduo.pisces.ad
            private final String b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) obj, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
            }
        });
    }

    private void aB(String str) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074oZ", "0");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, str);
            AMNotification.get().broadcast("moment_image_picker_update_media_entity", jSONObject);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            PLog.logI("MediaSelectorFragment", "sendCommunityMessage error is " + e.getMessage(), "0");
        }
    }

    private void aC(List<MediaEntity> list, String str) {
        String str2;
        JSONObject jSONObject;
        try {
            String json = JSONFormatUtils.toJson(list);
            Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(str).buildUpon();
            if (TextUtils.isEmpty(this.c.forwardParamKey)) {
                str2 = "media_info";
            } else {
                str2 = this.c.forwardParamKey;
            }
            Uri build = buildUpon.appendQueryParameter(str2, json).build();
            PLog.logI("MediaSelectorFragment", "media_info is " + json + ",source is " + this.c.source, "0");
            if (this.c.forwardUrlProps != null) {
                jSONObject = this.c.forwardUrlProps;
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put("select_result", JSONFormatUtils.toJson(com.xunmeng.pinduoduo.pisces.d.g.b(list)));
            if (this.c.source != 0) {
                jSONObject.put(Consts.PAGE_SOURCE, this.c.source);
            }
            RouterService.getInstance().builder(getContext(), build.toString()).s(jSONObject).r();
            finish();
        } catch (JSONException e) {
            PLog.e("MediaSelectorFragment", "forwardPage", e);
        }
    }

    private void aD(List<MediaEntity> list) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("has_video", this.ad.s(list));
            jSONObject.put("record_video", this.c.recordVideo);
            jSONObject.put("finish_all", this.c.finishAll);
            if (this.c.videoDuration / 1000 > 0) {
                jSONObject.put("video_duration", this.c.videoDuration / 1000);
            }
            jSONObject.put("activity_style_", 2);
            jSONObject.put("media_info", JSONFormatUtils.toJson(list));
            RouterService.getInstance().builder(getContext(), "pdd_moments_social_capture.html").s(jSONObject).r();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aE() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ae).f(s.b);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).f(u.b);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).f(v.b);
    }

    private void aF() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).f(w.b);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ae).f(x.b);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).f(y.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aG() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ae).f(z.b);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).f(aa.b);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.pisces.ab
            private final MediaSelectorFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.m((SelectBottomContainer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private Message0 au(List<String> list, List<MediaEntity> list2) {
        Message0 message0 = new Message0("timeline_sign_in_select_photo");
        JSONArray jSONArray = new JSONArray();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                jSONArray.put((String) V.next());
            }
        }
        message0.put("media_info", JSONFormatUtils.toJson(list2));
        message0.put("select_result", jSONArray);
        return message0;
    }

    private void aw() {
        List<MediaEntity> value = this.ad.e().getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(value) >= this.ad.q()) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_pisces_camera_over_count));
        } else {
            aD(value);
        }
    }

    private void ax() {
        this.Y.setText(ImString.get(R.string.app_pisces_filter_icon_up));
        com.xunmeng.pinduoduo.pisces.ui.a D = com.xunmeng.pinduoduo.pisces.ui.a.D(this.e);
        this.ac = D;
        D.setOnDismissListener(new PopupWindow.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.pisces.o

            /* renamed from: a  reason: collision with root package name */
            private final MediaSelectorFragment f19308a;

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                this.f19308a.y();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19308a = this;
            }
        });
        this.ac.showAsDropDown(this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(List list) {
        PLog.logI("MediaSelectorFragment", "getSelectedData onChanged mediaEntities is " + list, "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).f(af.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(PiscesViewModel piscesViewModel) {
        this.ad.h().setValue(this.c);
    }

    public void g() {
        PiscesViewModel piscesViewModel = this.ad;
        if (piscesViewModel == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074nV", "0");
        } else if (this.aj) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074nW", "0");
        } else {
            this.aj = true;
            piscesViewModel.a().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.pisces.j

                /* renamed from: a  reason: collision with root package name */
                private final MediaSelectorFragment f19298a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f19298a.F((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19298a = this;
                }
            });
            this.ad.c().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.pisces.k

                /* renamed from: a  reason: collision with root package name */
                private final MediaSelectorFragment f19299a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f19299a.D((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19299a = this;
                }
            });
            this.ad.d().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.pisces.l

                /* renamed from: a  reason: collision with root package name */
                private final MediaSelectorFragment f19300a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f19300a.C((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19300a = this;
                }
            });
            this.ad.e().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.pisces.m

                /* renamed from: a  reason: collision with root package name */
                private final MediaSelectorFragment f19301a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f19301a.B((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19301a = this;
                }
            });
            this.ad.g().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.pisces.n

                /* renamed from: a  reason: collision with root package name */
                private final MediaSelectorFragment f19307a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f19307a.z((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19307a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.pisces.c.d
    public void i(final int i) {
        PLog.logI("MediaSelectorFragment", "goPreview index is " + i, "0");
        if (i >= 0) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ad).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(i) { // from class: com.xunmeng.pinduoduo.pisces.p
                private final int b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((PiscesViewModel) obj).f().setValue(Integer.valueOf(this.b));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = i;
                }
            });
            if (this.al.getVisibility() == 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074od", "0");
                return;
            }
            EventTrackSafetyUtils.with(getContext()).pageElSn(3786440).impr().track();
            if (getActivity() != null) {
                ForwardProps forwardProps = new ForwardProps("pdd_pisces_preview.html");
                forwardProps.setType("pdd_pisces_preview");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("immersive", this.ap);
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                forwardProps.setProps(jSONObject.toString());
                this.al.a(RouterService.getInstance().createFragment(getContext(), forwardProps));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.pisces.c.d
    public void j(List<MediaEntity> list) {
        if (list != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074ou\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list)));
            EventTrackSafetyUtils.with(getContext()).pageElSn(3786437).appendSafely("photo_amount", (Object) Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list))).click().track();
            showLoading(com.pushsdk.a.d, LoadingType.MESSAGE_OVERLAP);
            l(list);
        }
    }

    public void k(List<MediaEntity> list) {
        if (!TextUtils.isEmpty(this.c.forwardUrl)) {
            aC(list, this.c.forwardUrl);
        } else if (this.ad.k()) {
            az(list);
        } else {
            aA(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(SelectBottomContainer selectBottomContainer) {
        int i;
        if (this.ad.j()) {
            i = 8;
        } else {
            i = 0;
        }
        selectBottomContainer.setVisibility(i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        if (this.al.getVisibility() == 0) {
            this.al.b();
            return true;
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("image_edit_finish", message0.name)) {
            unRegisterEvent("image_edit_finish");
            finish();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("video_edit_finish", message0.name)) {
            unRegisterEvent("video_edit_finish");
            finish();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("album_page_finish", message0.name)) {
            unRegisterEvent("album_page_finish");
            finish();
        } else if (TextUtils.equals("media_preview_finish", message0.name)) {
            List<MediaEntity> fromJson2List = JSONFormatUtils.fromJson2List(message0.payload.optString("select_entities"), MediaEntity.class);
            PLog.logI("MediaSelectorFragment", "receive media_preview_finish data is " + fromJson2List, "0");
            k(fromJson2List);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportSlideBack() {
        PreviewFrameLayout previewFrameLayout = this.al;
        if (previewFrameLayout != null && previewFrameLayout.getVisibility() == 0) {
            return false;
        }
        return super.supportSlideBack();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y() {
        this.Y.setText(ImString.get(R.string.app_pisces_filter_icon_down));
    }

    private void aA(List<MediaEntity> list) {
        String json = JSONFormatUtils.toJson(list);
        if (T) {
            aB(json);
        } else if (TextUtils.equals(Selection.BUSINESS_TOPIC, this.c.business)) {
            aB(json);
        }
        ArrayList<String> b2 = com.xunmeng.pinduoduo.pisces.d.g.b(list);
        final Intent intent = new Intent();
        intent.putStringArrayListExtra("select_result", b2);
        intent.putExtra("media_info", json);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(intent) { // from class: com.xunmeng.pinduoduo.pisces.q
            private final Intent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((FragmentActivity) obj).setResult(-1, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = intent;
            }
        });
        finish();
    }

    private void aq(View view) {
        ar(view);
        this.al = (PreviewFrameLayout) view.findViewById(R.id.pdd_res_0x7f09074b);
        this.e = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091424);
        FragmentActivity activity = getActivity();
        boolean z = false;
        if (activity != null) {
            boolean n = BarUtils.n(activity.getWindow(), 0);
            this.ap = n;
            if (n) {
                ((ViewGroup.MarginLayoutParams) this.e.getLayoutParams()).topMargin = ScreenUtil.getStatusBarHeight(getContext());
            }
        }
        at(view);
        as(view);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091470);
        this.aa = recyclerView;
        recyclerView.addItemDecoration(new com.xunmeng.pinduoduo.widget.f(ScreenUtil.dip2px(1.0f), ScreenUtil.dip2px(1.0f)));
        this.aa.setLayoutManager(new GridLayoutManager(getContext(), 3));
        if (this.c.captureStyle == 1) {
            z = true;
        }
        com.xunmeng.pinduoduo.pisces.a.e eVar = new com.xunmeng.pinduoduo.pisces.a.e(this, z, this.c.recordVideo);
        this.ab = eVar;
        this.aa.setAdapter(eVar);
        SelectBottomContainer selectBottomContainer = (SelectBottomContainer) view.findViewById(R.id.pdd_res_0x7f09057b);
        this.d = selectBottomContainer;
        selectBottomContainer.n(this);
    }

    private void ar(View view) {
        int i;
        int i2;
        int i3;
        this.ag = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ded);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091781);
        this.ah = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_pisces_capture_picture));
        this.af = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a03);
        this.ag.setOnClickListener(this);
        LinearLayout linearLayout = this.ag;
        boolean z = false;
        if (this.c.captureStyle == 2) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        this.an = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913da);
        this.ao = (TextView) view.findViewById(R.id.pdd_res_0x7f0918ec);
        if (this.am == null) {
            this.an.setVisibility(8);
            return;
        }
        this.an.setVisibility(0);
        String str = this.am.title;
        int[] iArr = this.am.highLightSection;
        if (!TextUtils.isEmpty(str) && iArr != null && iArr.length >= 2) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1);
            if (i2 >= i3 && i3 >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                z = true;
            }
        } else {
            i2 = 0;
            i3 = 0;
        }
        if (z) {
            com.xunmeng.pinduoduo.rich.g.a(str).f(i3, i2, -2085340).q(this.ao);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ao, str);
        }
        PLog.logI("MediaSelectorFragment", "showTitleConfig text is " + this.am.title, "0");
    }

    private void as(View view) {
        this.U = view.findViewById(R.id.pdd_res_0x7f090603);
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        this.V = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_pisces_empty_title));
        this.ae = view.findViewById(R.id.pdd_res_0x7f0910dc);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0919da), ImString.get(R.string.app_pisces_no_permission_description));
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0919d9);
        flexibleTextView.setText(ImString.get(R.string.app_pisces_no_permission_go_settings));
        flexibleTextView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.pisces.an

            /* renamed from: a  reason: collision with root package name */
            private final MediaSelectorFragment f19272a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f19272a.I(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19272a = this;
            }
        });
    }

    private void at(View view) {
        this.W = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090df4);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091790);
        this.X = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_pisces_category_title));
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090968);
        this.Y = iconSVGView;
        iconSVGView.setVisibility(8);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091783);
        this.Z = textView2;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_pisces_cancel));
        this.Z.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.pisces.ao

            /* renamed from: a  reason: collision with root package name */
            private final MediaSelectorFragment f19273a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f19273a.H(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19273a = this;
            }
        });
    }

    private void av() {
        com.xunmeng.pinduoduo.api_router.interfaces.d builder = RouterService.getInstance().builder(getContext(), this.c.customCapturePageUrl);
        if (this.c.capturePageEnterFromBottom) {
            builder.C(R.anim.pdd_res_0x7f010055, R.anim.pdd_res_0x7f010056);
        }
        builder.r();
    }

    private void az(List<MediaEntity> list) {
        ArrayList<String> b2 = com.xunmeng.pinduoduo.pisces.d.g.b(list);
        registerEvent("image_edit_finish");
        registerEvent("album_page_finish");
        list.clear();
        this.ad.e().setValue(list);
        MessageCenter.getInstance().send(au(b2, list));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(List list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u((List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).j(new ArrayList(0))) > 0) {
            this.Y.setVisibility(0);
            this.W.setOnClickListener(this);
            return;
        }
        this.Y.setVisibility(8);
        this.W.setOnClickListener(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(View view) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(ai.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(View view) {
        PermissionManager.goPermissionSettings(getContext());
    }

    @Override // com.xunmeng.pinduoduo.pisces.c.d
    public void h() {
        EventTrackSafetyUtils.with(getContext()).pageElSn(4805845).click().track();
        if (!TextUtils.isEmpty(this.c.customCapturePageUrl)) {
            av();
        } else {
            aw();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        PiscesViewModel p = PiscesViewModel.p(getActivity());
        this.ad = p;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074nC\u0005\u0007%s\u0005\u0007%s", "0", p, this.c);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ad).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.pisces.am
            private final MediaSelectorFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.J((PiscesViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        View inflate = layoutInflater.inflate(f(), viewGroup, false);
        aq(inflate);
        registerEvent("media_preview_finish");
        return inflate;
    }

    public void l(final List<MediaEntity> list) {
        if (list.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074oI", "0");
            k(list);
        } else if (com.xunmeng.pinduoduo.pisces.d.f.c() && !TextUtils.isEmpty(this.c.interceptorPath)) {
            final String str = this.c.interceptorPath;
            ((com.xunmeng.pinduoduo.pisces.c.a) Router.build(str).getModuleService(com.xunmeng.pinduoduo.pisces.c.a.class)).a(this, list, new com.xunmeng.pinduoduo.arch.foundation.a.a<Boolean>() { // from class: com.xunmeng.pinduoduo.pisces.MediaSelectorFragment.1
                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                /* renamed from: e */
                public void a(Boolean bool) {
                    if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                        PLog.logI("MediaSelectorFragment", "checkPhotoBeforeFinish: intercepted by " + str, "0");
                        MediaSelectorFragment.this.ay();
                        return;
                    }
                    PLog.logI("MediaSelectorFragment", "checkPhotoBeforeFinish: pass interceptor " + str, "0");
                    MediaSelectorFragment.this.k(list);
                }
            });
        } else {
            k(list);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090df4) {
            ax();
        }
        if (id == R.id.pdd_res_0x7f090ded) {
            h();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                String optString = jSONObject.optString("key");
                this.ak = optString;
                if (f19247a) {
                    if (!TextUtils.isEmpty(jSONObject.optString("selection"))) {
                        this.c = (Selection) JSONFormatUtils.fromJson(jSONObject.optString("selection"), Selection.class);
                    } else {
                        this.c = Selection.createSelection(jSONObject);
                    }
                } else if (TextUtils.equals(optString, Selection.KEY_TOPIC)) {
                    this.c = Selection.createTopicSelection(jSONObject);
                } else {
                    this.c = (Selection) JSONFormatUtils.fromJson(jSONObject.optString("selection"), Selection.class);
                }
                this.originPhotoNum = ((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.c).h(h.f19296a).h(i.f19297a).h(t.f19309a).j(0)).intValue();
                this.source = ((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.c).h(ae.f19268a).j(0)).intValue();
                this.businessType = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.c).h(aj.f19269a).j(null);
                this.am = (TitleConfig) com.xunmeng.pinduoduo.arch.foundation.b.f.b(this.c).h(ak.f19270a).j(null);
                this.ai = ((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.b(this.c).h(al.f19271a).j(false)).booleanValue();
                if (this.c == null && b) {
                    this.c = Selection.createDefaultSelection();
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074nf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.c, Integer.valueOf(this.originPhotoNum), this.ak, Integer.valueOf(this.source), this.am);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unRegisterEvent("media_preview_finish");
        unRegisterEvent("album_page_finish");
        unRegisterEvent("image_edit_finish");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (com.xunmeng.pinduoduo.pisces.d.f.g()) {
            if (com.xunmeng.pinduoduo.pisces.d.d.f()) {
                aG();
                g();
                return;
            }
            com.xunmeng.pinduoduo.pisces.d.d.g(getPageContext(), new com.xunmeng.pinduoduo.permission.scene_manager.c(this) { // from class: com.xunmeng.pinduoduo.pisces.r
                private final MediaSelectorFragment c;

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void a(boolean z) {
                    this.c.v(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                }

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                    com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                }
            });
            return;
        }
        boolean z = false;
        if (com.xunmeng.pinduoduo.pisces.d.f.f()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074pg", "0");
            FragmentActivity activity = getActivity();
            if (activity != null && PermissionManager.hasReadStoragePermission(activity, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO")) {
                z = true;
            }
            if (z) {
                aG();
                g();
                return;
            }
            if (this.ai) {
                PermissionManager.requestReadStoragePermissionWithScene(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.pisces.MediaSelectorFragment.2
                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onFailedCallBack() {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074nE", "0");
                        if (MediaSelectorFragment.this.isAdded() && !com.xunmeng.pinduoduo.util.a.c(MediaSelectorFragment.this.getContext())) {
                            MediaSelectorFragment.this.aE();
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onSuccessCallBack() {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074nc", "0");
                        if (MediaSelectorFragment.this.isAdded() && !com.xunmeng.pinduoduo.util.a.c(MediaSelectorFragment.this.getContext())) {
                            MediaSelectorFragment.this.aG();
                            MediaSelectorFragment.this.g();
                        }
                    }
                }, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO", null);
            } else {
                aF();
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074ph", "0");
        } else if (PmmCheckPermission.needRequestPermissionPmm((Activity) getActivity(), "com.xunmeng.pinduoduo.pisces.MediaSelectorFragment", "onStart", "android.permission.WRITE_EXTERNAL_STORAGE")) {
            if (this.ai) {
                PmmRequestPermission.requestPermissionsWithScenePmm(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.pisces.MediaSelectorFragment.3
                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onFailedCallBack() {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074nE", "0");
                        if (MediaSelectorFragment.this.isAdded() && !com.xunmeng.pinduoduo.util.a.c(MediaSelectorFragment.this.getContext())) {
                            MediaSelectorFragment.this.aE();
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onSuccessCallBack() {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074nc", "0");
                        if (MediaSelectorFragment.this.isAdded() && !com.xunmeng.pinduoduo.util.a.c(MediaSelectorFragment.this.getContext())) {
                            MediaSelectorFragment.this.aG();
                            MediaSelectorFragment.this.g();
                        }
                    }
                }, 5, getActivity(), null, "com.xunmeng.pinduoduo.pisces.MediaSelectorFragment", "onStart", "android.permission.WRITE_EXTERNAL_STORAGE");
            } else {
                aF();
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074pA", "0");
        } else {
            aG();
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(boolean z) {
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.c(getContext())) {
            if (z) {
                aG();
                g();
                return;
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(ac.b);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ay() {
        hideLoading();
    }

    public int f() {
        return R.layout.pdd_res_0x7f0c0405;
    }
}
