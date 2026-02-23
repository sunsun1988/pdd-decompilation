package com.xunmeng.pinduoduo.comment.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pdd_av_foundation.pddimagekit.service.IImageEditService;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.business_ui.components.btn.PddButtonDesign;
import com.xunmeng.pinduoduo.comment.b.n;
import com.xunmeng.pinduoduo.comment.b.s;
import com.xunmeng.pinduoduo.comment.entity.CommentBaseMessage;
import com.xunmeng.pinduoduo.comment.entity.CommentCacheData;
import com.xunmeng.pinduoduo.comment.ui.widget.RatingStarBar;
import com.xunmeng.pinduoduo.comment.widget.LockableNestedScrollView;
import com.xunmeng.pinduoduo.comment.widget.PasteObserverEditText;
import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity;
import com.xunmeng.pinduoduo.upload_base.entity.UploadMessage;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BaseCommentFragment extends PDDFragment implements TextWatcher, View.OnClickListener, ViewTreeObserver.OnGlobalLayoutListener, com.xunmeng.pinduoduo.comment.interfaces.a, com.xunmeng.pinduoduo.comment.interfaces.c, RatingStarBar.a, PasteObserverEditText.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13557a;
    public static final int b = com.xunmeng.pinduoduo.comment.f.a.e();
    private JSONObject aM;
    private int aR;
    private com.xunmeng.pinduoduo.widget.picker.a aX;
    private int aY;
    private int aZ;
    private int ba;
    protected com.xunmeng.pinduoduo.comment.interfaces.d d;
    protected LockableNestedScrollView e;
    protected PddButtonDesign f;
    protected PasteObserverEditText g;
    protected View h;
    protected RatingStarBar i;
    protected n j;
    protected s k;
    protected com.xunmeng.pinduoduo.comment.e.c l;
    protected boolean n;
    protected boolean o;
    @EventTrackInfo(key = "order_sn")
    protected String orderSn;
    protected com.xunmeng.pinduoduo.popup.highlayer.a p;
    boolean q;
    boolean r;
    protected boolean s;
    public String v;
    protected final com.xunmeng.pinduoduo.comment.c.d c = new com.xunmeng.pinduoduo.comment.c.d();
    private final List<String> aN = new ArrayList();
    private final List<String> aO = new ArrayList();
    private List<String> aP = new CopyOnWriteArrayList();
    protected boolean m = true;
    private final Rect aQ = new Rect();
    private int aS = 0;
    private int aT = 0;
    private int aU = 0;
    private int aV = 0;
    private int aW = 0;
    protected boolean t = com.xunmeng.pinduoduo.comment.f.a.r();
    protected final boolean u = com.xunmeng.pinduoduo.comment.f.a.F();
    protected final View.OnTouchListener w = new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.comment.fragment.a

        /* renamed from: a  reason: collision with root package name */
        private final BaseCommentFragment f13564a;

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return this.f13564a.aG(view, motionEvent);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f13564a = this;
        }
    };

    private void bb(Intent intent) {
        if (!com.android.efix.d.c(new Object[]{intent}, this, f13557a, false, 5716).f1422a && intent != null && this.j != null) {
            String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_path");
            String f2 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_original_path");
            Logger.logI("BaseCommentFragment", "onReceiveEditVideo.from preview edit video fragment:" + f, "0");
            long b2 = (long) com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "video_edit_duration", 0);
            String f3 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_music_id");
            this.v = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_song_id");
            SelectVideoEntity selectVideoEntity = new SelectVideoEntity(f, b2, f3);
            selectVideoEntity.setVideoOriginalPath(f2);
            this.c.J((WorksTrackData) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_track_data"), WorksTrackData.class), selectVideoEntity, f2);
            this.j.g(selectVideoEntity);
        }
    }

    private void bc(Intent intent) {
        if (!com.android.efix.d.c(new Object[]{intent}, this, f13557a, false, 5719).f1422a && intent != null && this.j != null) {
            String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "image_edit_list");
            String f2 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "origin_path_list");
            Logger.logI("BaseCommentFragment", "onReceiveEditImage.from preview edit image activity:" + f, "0");
            String f3 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "image_beautify_ability");
            String f4 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "works_track_list");
            List<String> fromJson2List = JSONFormatUtils.fromJson2List(f, String.class);
            List<String> fromJson2List2 = JSONFormatUtils.fromJson2List(f2, String.class);
            List fromJson2List3 = JSONFormatUtils.fromJson2List(f3, Boolean.class);
            List<WorksTrackData> fromJson2List4 = JSONFormatUtils.fromJson2List(f4, WorksTrackData.class);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) > 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) == com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List2) && com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) == com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List3) && com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) == com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List4)) {
                this.c.K(fromJson2List2, fromJson2List, fromJson2List4);
                this.j.h(fromJson2List, fromJson2List2);
            }
        }
    }

    private boolean bd() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13557a, false, 5724);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        FragmentActivity activity = getActivity();
        if (!x.a(activity)) {
            return true;
        }
        boolean z = this.c.j().c;
        int i = R.string.app_comment_exit_dialog_text;
        if (!z && this.m && bq()) {
            AlertDialogHelper.Builder build = AlertDialogHelper.build(activity);
            if (bq()) {
                i = R.string.app_comment_exit_dialog_text_new;
            }
            AlertDialogHelper.Builder showCloseBtn = build.title(ImString.get(i)).cancel(ImString.get(R.string.app_comment_picture_continue_edit)).showCloseBtn(true);
            showCloseBtn.confirm(Html.fromHtml("<b>" + ImString.get(R.string.app_comment_exit_dialog_button_cancel) + "</b>")).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.comment.fragment.b

                /* renamed from: a  reason: collision with root package name */
                private final BaseCommentFragment f13565a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13565a.aF(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13565a = this;
                }
            }).onCancel(c.f13566a).show();
            return true;
        }
        CommentGoodsEntity.b bVar = this.c.k().quitPopWin;
        if (bVar == null) {
            av(0);
            return true;
        } else if (as() || at()) {
            return true;
        } else {
            if (bVar != null && bVar.c != 5) {
                av(0);
                return true;
            } else if (this.m) {
                if (DateUtil.isToday(com.xunmeng.pinduoduo.comment_base.c.a.a().f())) {
                    av(0);
                    return true;
                }
                AlertDialogHelper.build(activity).title(ImString.get(R.string.app_comment_exit_dialog_text)).cancel().showCloseBtn(true).confirm(ImString.get(R.string.app_comment_exit_dialog_button_cancel)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.comment.fragment.d

                    /* renamed from: a  reason: collision with root package name */
                    private final BaseCommentFragment f13567a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f13567a.aD(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13567a = this;
                    }
                }).show();
                com.xunmeng.pinduoduo.comment_base.c.a.a().g(TimeStamp.getRealLocalTimeV2());
                return true;
            } else {
                av(0);
                return false;
            }
        }
    }

    private void be(boolean z) {
        com.xunmeng.pinduoduo.comment.e.c cVar;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f13557a, false, 5727).f1422a) {
            return;
        }
        if (z) {
            CommentCacheData commentCacheData = new CommentCacheData();
            commentCacheData.setComment(this.c.w());
            commentCacheData.setComprehensiveRating(this.c.j().i);
            commentCacheData.anonymousChecked = y();
            commentCacheData.orderSN = this.c.n().orderSn;
            n nVar = this.j;
            if (nVar != null) {
                commentCacheData.setImageInfo(nVar.k());
                CommentBaseMessage l = this.j.l();
                if (l != null && !TextUtils.isEmpty(this.v)) {
                    l.songId = this.v;
                }
                if (l != null && !TextUtils.isEmpty(this.c.j().t)) {
                    l.songId = this.c.j().t;
                }
                commentCacheData.setVideoInfo(l);
            }
            commentCacheData.mWorksTrackMap.clear();
            commentCacheData.mWorksTrackMap.putAll(this.c.L());
            com.xunmeng.pinduoduo.comment.f.i.a(commentCacheData);
            if (this.u && (cVar = this.l) != null) {
                cVar.h(commentCacheData);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.comment.f.i.c(this.c.n().orderSn);
    }

    private JSONArray bf(List<UploadMessage> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f13557a, false, 5802);
        if (c.f1422a) {
            return (JSONArray) c.b;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, ((UploadMessage) V.next()).getContent());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e) {
            Logger.e("BaseCommentFragment", e);
        }
        return jSONArray;
    }

    private JSONObject bg(JSONArray jSONArray, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONArray, new Integer(i)}, this, f13557a, false, 5807);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("browse_items", jSONArray);
            jSONObject.put("current_index", i);
            jSONObject.put("show_indicator", true);
            jSONObject.put("show_label", false);
            jSONObject.put("is_loop", false);
        } catch (JSONException e) {
            Logger.e("BaseCommentFragment", e);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bh() {
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5857).f1422a) {
            return;
        }
        if (!this.c.h()) {
            ah(null);
            return;
        }
        com.xunmeng.pinduoduo.comment.interfaces.d dVar = this.d;
        if (dVar != null) {
            dVar.c();
        }
    }

    private void bi() {
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5860).f1422a) {
            return;
        }
        this.rootView.getWindowVisibleDisplayFrame(this.aQ);
        int height = this.aQ.height();
        int i = this.aY;
        if (i == 0) {
            this.aY = height;
            this.ba = height;
        } else if (i == height) {
            if (this.s) {
                S();
                this.s = false;
                this.ba = height;
            }
        } else if (this.ba == height) {
        } else {
            if (i - height > 200) {
                int i2 = i - height;
                this.aZ = i2;
                T(i2);
                this.s = true;
            }
            this.ba = height;
        }
    }

    private void bj(Editable editable) {
        PasteObserverEditText pasteObserverEditText;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{editable}, this, f13557a, false, 5864).f1422a) {
            return;
        }
        int length = editable.length();
        if (!this.u && (pasteObserverEditText = this.g) != null) {
            if (length > 0 && pasteObserverEditText.getLayout() != null) {
                i = this.g.getLayout().getLineForOffset(length) + 1;
            }
            this.aW = i;
        }
    }

    private boolean bk() {
        com.xunmeng.pinduoduo.comment.e.c cVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13557a, false, 5870);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.u && (cVar = this.l) != null) {
            return cVar.k();
        }
        PasteObserverEditText pasteObserverEditText = this.g;
        if (pasteObserverEditText == null || pasteObserverEditText.getLineHeight() == 0) {
            return false;
        }
        return this.aW <= (this.g.getHeight() / this.g.getLineHeight()) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean bl(android.content.Intent r11) {
        /*
            r10 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r11
            com.android.efix.a r3 = com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.f13557a
            r4 = 5871(0x16ef, float:8.227E-42)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r10, r3, r2, r4)
            boolean r3 = r1.f1422a
            if (r3 == 0) goto L1b
            java.lang.Object r11 = r1.b
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            return r11
        L1b:
            if (r11 != 0) goto L1e
            return r0
        L1e:
            java.lang.String r1 = "data"
            java.lang.String r11 = com.xunmeng.pinduoduo.aop_defensor.j.f(r11, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r11)
            java.lang.String r3 = ""
            if (r1 == 0) goto L34
            java.lang.String r11 = "\u0005\u00073cE"
            java.lang.String r1 = "0"
            com.xunmeng.core.log.Logger.logE(r3, r11, r1)
            return r0
        L34:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4 = 0
            org.json.JSONObject r11 = com.xunmeng.pinduoduo.aop_defensor.k.a(r11)     // Catch: org.json.JSONException -> L7d
            java.lang.String r5 = "selected_pic"
            java.lang.String r5 = r11.optString(r5)     // Catch: org.json.JSONException -> L7d
            java.lang.String r6 = "origin_path_list"
            java.lang.String r6 = r11.optString(r6)     // Catch: org.json.JSONException -> L78
            java.lang.String r7 = "selected_video"
            java.lang.String r3 = r11.optString(r7)     // Catch: org.json.JSONException -> L73
            boolean r7 = android.text.TextUtils.isEmpty(r3)     // Catch: org.json.JSONException -> L73
            if (r7 != 0) goto L66
            java.lang.String r7 = "video_edit_song_id"
            java.lang.String r7 = r11.optString(r7)     // Catch: org.json.JSONException -> L73
            r10.v = r7     // Catch: org.json.JSONException -> L73
            com.xunmeng.pinduoduo.comment.c.d r7 = r10.c     // Catch: org.json.JSONException -> L73
            com.xunmeng.pinduoduo.comment_base.extension.a r7 = r7.j()     // Catch: org.json.JSONException -> L73
            r7.t = r4     // Catch: org.json.JSONException -> L73
        L66:
            java.lang.String r7 = "works_track_list"
            java.lang.String r11 = r11.optString(r7)     // Catch: org.json.JSONException -> L73
            java.lang.Class<com.xunmeng.pinduoduo.comment_base.WorksTrackData> r7 = com.xunmeng.pinduoduo.comment_base.WorksTrackData.class
            java.util.List r1 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson2List(r11, r7)     // Catch: org.json.JSONException -> L73
            goto L88
        L73:
            r11 = move-exception
            r9 = r5
            r5 = r3
            r3 = r9
            goto L80
        L78:
            r11 = move-exception
            r6 = r3
            r3 = r5
            r5 = r6
            goto L80
        L7d:
            r11 = move-exception
            r5 = r3
            r6 = r5
        L80:
            java.lang.String r7 = "BaseCommentFragment"
            com.xunmeng.core.log.Logger.e(r7, r11)
            r9 = r5
            r5 = r3
            r3 = r9
        L88:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r8 != 0) goto La0
            java.lang.Class<java.lang.String> r11 = java.lang.String.class
            java.util.List r11 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson2List(r5, r11)
            java.util.ArrayList r11 = (java.util.ArrayList) r11
        La0:
            boolean r5 = android.text.TextUtils.isEmpty(r6)
            if (r5 != 0) goto Laf
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.util.List r5 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson2List(r6, r5)
            r7 = r5
            java.util.ArrayList r7 = (java.util.ArrayList) r7
        Laf:
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto Lbe
            java.lang.Class<com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity> r4 = com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity.class
            java.lang.Object r3 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson(r3, r4)
            r4 = r3
            com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity r4 = (com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity) r4
        Lbe:
            r10.ap(r7, r11, r4, r1)
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.v(r7)
            if (r1 != 0) goto Ld0
            int r11 = com.xunmeng.pinduoduo.aop_defensor.l.v(r11)
            if (r11 != 0) goto Ld0
            if (r4 != 0) goto Ld0
            goto Ld1
        Ld0:
            r0 = 0
        Ld1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.bl(android.content.Intent):boolean");
    }

    private boolean bm(CommentGoodsEntity.b bVar, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, new Integer(i)}, this, f13557a, false, 5876);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return bn(com.pushsdk.a.d, bVar, i);
    }

    private boolean bn(final String str, CommentGoodsEntity.b bVar, final int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, bVar, new Integer(i)}, this, f13557a, false, 5877);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Context context = getContext();
        if (!(context instanceof Activity)) {
            return false;
        }
        bVar.f = i;
        com.xunmeng.pinduoduo.popup.j.w().b(com.xunmeng.pinduoduo.comment.d.a.h()).k(true).i().c("comment_retention_dialog").d(JSONFormatUtils.toJson(bVar)).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.6

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f13562a;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i2, String str2) {
                if (com.android.efix.d.c(new Object[]{aVar, new Integer(i2), str2}, this, f13562a, false, 5654).f1422a) {
                    return;
                }
                super.b(aVar, i2, str2);
                Logger.logI("BaseCommentFragment", "showLegoRetentionDialog onLoadError, errorCode:" + i2 + ", errorMsg:" + str2, "0");
                if (!x.a(BaseCommentFragment.this.getContext())) {
                    return;
                }
                int i3 = i;
                if (i3 == 2) {
                    BaseCommentFragment.this.Z(str);
                } else if (i3 == 1) {
                    if (com.xunmeng.pinduoduo.comment.f.a.C()) {
                        BaseCommentFragment.this.av(0);
                    }
                    BaseCommentFragment.this.finish();
                }
            }
        }).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.5
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject) {
                String jSONObject2;
                int optInt;
                if (com.android.efix.d.c(new Object[]{jSONObject}, this, b, false, 5655).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("showLegoRetentionDialog onComplete jsonObject:");
                if (jSONObject == null) {
                    jSONObject2 = com.pushsdk.a.d;
                } else {
                    jSONObject2 = jSONObject.toString();
                }
                sb.append(jSONObject2);
                Logger.logI("BaseCommentFragment", sb.toString(), "0");
                if (jSONObject != null && x.a(BaseCommentFragment.this.getContext()) && (optInt = jSONObject.optInt("confirmed")) != 1) {
                    if (optInt == 2) {
                        if (com.xunmeng.pinduoduo.comment.f.a.P()) {
                            BaseCommentFragment.this.av(0);
                        }
                        BaseCommentFragment.this.finish();
                    } else if (optInt == 3) {
                        BaseCommentFragment.this.Z(str);
                    }
                }
            }
        }).o(300).A((Activity) context);
        return true;
    }

    private String bo(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f13557a, false, 5878);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.aO) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aO);
            while (V.hasNext()) {
                String str2 = ((String) V.next()) + ":\n";
                while (str.contains(str2)) {
                    Logger.logI("BaseCommentFragment", "handleInvalidPhrase.before:" + str, "0");
                    int indexOf = str.indexOf(str2);
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf);
                    Logger.logI("BaseCommentFragment", "handleInvalidPhrase.after:" + str, "0");
                }
            }
        }
        return str;
    }

    private void bp() {
        String str;
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5879).f1422a) {
            return;
        }
        SelectVideoEntity v = this.c.v();
        boolean z = v != null;
        String str2 = "0";
        if (!z) {
            str = "0";
        } else {
            str = "video";
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        com.xunmeng.pinduoduo.comment.c.d dVar = this.c;
        dVar.N(sb2, sb, dVar.o());
        String str3 = this.c.n().enterType;
        EventTrackSafetyUtils.Builder append = com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(1528445).append("review_id", this.c.z()).append("pinxiaoquan_share", au()).append("firs_review", String.valueOf(true ^ this.c.j().c)).append("review_with", str).append("motion_type", sb.toString()).append("motion_id", sb2.toString()).append("works", this.c.M());
        if (!TextUtils.isEmpty(str3)) {
            str2 = str3;
        }
        EventTrackSafetyUtils.Builder append2 = append.append("enter_type", str2);
        if (z) {
            append2.append("music_id", v.getMusicId());
        }
        append2.click().track();
    }

    private boolean bq() {
        PasteObserverEditText pasteObserverEditText;
        com.xunmeng.pinduoduo.comment.e.c cVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13557a, false, 5881);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.u) {
            if (this.i == null || this.j == null || (cVar = this.l) == null) {
                return false;
            }
            return !TextUtils.isEmpty(cVar.g()) || this.i.getRating() > 0 || this.j.j();
        } else if (this.i == null || this.j == null || (pasteObserverEditText = this.g) == null) {
            return false;
        } else {
            return !TextUtils.isEmpty(pasteObserverEditText.getText()) || this.i.getRating() > 0 || this.j.j();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.widget.PasteObserverEditText.a
    public void A() {
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5729).f1422a) {
            return;
        }
        if (!this.c.j().c) {
            com.xunmeng.pinduoduo.comment.c.a.c().op(EventStat.Op.PASTE).pageElSn(66876).track();
        } else {
            com.xunmeng.pinduoduo.comment.c.a.c().op(EventStat.Op.PASTE).pageElSn(65488).track();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void B(ArrayList<String> arrayList, int i) {
        int i2;
        String str;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{arrayList, new Integer(i)}, this, f13557a, false, 5732).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000739x", "0");
        if (com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            return;
        }
        EventTrackSafetyUtils.Builder c = com.xunmeng.pinduoduo.comment.c.a.c();
        if (this.c.i()) {
            i2 = 5068587;
        } else if (this.c.j().c) {
            i2 = 65487;
        } else {
            i2 = 66387;
        }
        c.pageElSn(i2).click().track();
        if (this.c.v() == null && this.q && J()) {
            z = true;
        }
        String str2 = "true";
        Uri.Builder appendQueryParameter = new Uri.Builder().path("pdd_comment_camera.html").appendQueryParameter("selectCount", String.valueOf(i)).appendQueryParameter("from_comment", "true").appendQueryParameter("from_comment_type", "1").appendQueryParameter("goods_id", this.c.k().getGoodsId()).appendQueryParameter("goods_name", this.c.k().getGoodsName()).appendQueryParameter("thumb_url", this.c.k().getThumbUrl()).appendQueryParameter("cate1_id", this.c.k().getCate1Id()).appendQueryParameter("order_sn", this.c.n().orderSn).appendQueryParameter("videoed", String.valueOf(this.c.n().videoed)).appendQueryParameter("select_type", "0").appendQueryParameter("templateval", String.valueOf(this.c.n().templateVal)).appendQueryParameter("take_picture", "true").appendQueryParameter("old_comment_camera", "1");
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("take_video", str);
        if (!this.c.j().c) {
            str2 = "false";
        }
        Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter("is_additional", str2).appendQueryParameter("is_multi_pic_user", String.valueOf(this.c.n().isMultiPicUser));
        appendQueryParameter3.appendQueryParameter("review_source", this.c.n().reviewSource);
        RouterService.getInstance().builder(getContext(), appendQueryParameter3.build().toString()).x(10001, this).r();
        E();
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void C(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f13557a, false, 5740).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000739B", "0");
        if (com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            return;
        }
        String str = "true";
        Uri.Builder appendQueryParameter = new Uri.Builder().path("pdd_comment_camera.html").appendQueryParameter("from_comment", "true").appendQueryParameter("from_comment_type", "2").appendQueryParameter("selectCount", String.valueOf(i)).appendQueryParameter("goods_id", this.c.k().getGoodsId()).appendQueryParameter("goods_name", this.c.k().getGoodsName()).appendQueryParameter("order_sn", this.c.n().orderSn).appendQueryParameter("thumb_url", this.c.k().getThumbUrl()).appendQueryParameter("cate1_id", this.c.k().getCate1Id()).appendQueryParameter("select_type", "1").appendQueryParameter("videoed", String.valueOf(this.c.n().videoed)).appendQueryParameter("templateval", String.valueOf(this.c.n().templateVal)).appendQueryParameter("take_picture", "false").appendQueryParameter("take_video", "true").appendQueryParameter("old_comment_camera", "1");
        if (!this.c.j().c) {
            str = "false";
        }
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("is_additional", str);
        appendQueryParameter2.appendQueryParameter("review_source", this.c.n().reviewSource);
        RouterService.getInstance().builder(getContext(), appendQueryParameter2.build().toString()).x(10001, this).r();
        E();
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void D(String str, int i) {
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f13557a, false, 5745).f1422a && !TextUtils.isEmpty(str) && this.g != null) {
            NewEventTrackerUtils.with(this).pageElSn(3151782).appendSafely("fast_emoji", (Object) Integer.valueOf(i)).click().track();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073a4\u0005\u0007%s", "0", str);
            if (this.u) {
                com.xunmeng.pinduoduo.comment.e.c cVar = this.l;
                if (cVar != null) {
                    cVar.j(str);
                    return;
                }
                return;
            }
            Editable text = this.g.getText();
            if (text != null) {
                int selectionStart = this.g.getSelectionStart();
                int selectionEnd = this.g.getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    text.replace(Math.min(selectionStart, selectionEnd), Math.max(selectionStart, selectionEnd), str);
                } else {
                    text.insert(selectionStart, str);
                }
                try {
                    this.g.setSelection(selectionStart + com.xunmeng.pinduoduo.aop_defensor.l.m(str));
                } catch (IndexOutOfBoundsException e) {
                    Logger.logE("BaseCommentFragment", e.toString(), "0");
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void F() {
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5750).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073a8", "0");
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void G(UploadMessage uploadMessage) {
        if (com.android.efix.d.c(new Object[]{uploadMessage}, this, f13557a, false, 5754).f1422a) {
            return;
        }
        Logger.logI("BaseCommentFragment", "onDeleteImage:" + uploadMessage.getContent(), "0");
        this.c.s(uploadMessage.getContent());
        this.c.L().remove(uploadMessage.getContent());
        aa();
        E();
        x();
        ((IImageEditService) Router.build("route_image_edit_service").getModuleService(IImageEditService.class)).clearImageEditTemp(getContext(), Collections.singletonList(uploadMessage.getContent()));
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void H(UploadMessage uploadMessage) {
        if (!com.android.efix.d.c(new Object[]{uploadMessage}, this, f13557a, false, 5758).f1422a && uploadMessage != null && this.c.v() != null) {
            this.c.u();
            this.c.L().remove(uploadMessage.getContent());
            aa();
            SelectVideoEntity v = this.c.v();
            E();
            x();
            if (v == null || TextUtils.isEmpty(v.getPath())) {
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void K(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f13557a, false, 5763).f1422a) {
            return;
        }
        Logger.logI("BaseCommentFragment", "onClickPhrase:" + str, "0");
        if (!TextUtils.isEmpty(str)) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Comment, "BaseCommentFragment#onClickPhrase", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.comment.fragment.e

                /* renamed from: a  reason: collision with root package name */
                private final BaseCommentFragment f13568a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13568a.aC(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13568a = this;
                    this.b = str;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void L(String str, boolean z) {
        if (!com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f13557a, false, 5766).f1422a && this.l != null && this.k != null && !TextUtils.isEmpty(str)) {
            String r = this.l.r();
            if (!TextUtils.isEmpty(r) && com.xunmeng.pinduoduo.aop_defensor.l.m(r) > b) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ay", "0");
                ActivityToastUtil.showActivityToast(getActivity(), ImString.getStringForAop(this, R.string.app_comment_char_count));
                return;
            }
            if (z) {
                this.l.b(str);
            } else {
                this.l.e(str);
            }
            this.k.g(str, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void M(String str, final CommentGoodsEntity.c cVar, int i) {
        if (com.android.efix.d.c(new Object[]{str, cVar, new Integer(i)}, this, f13557a, false, 5771).f1422a) {
            return;
        }
        Logger.logI("BaseCommentFragment", "onClickSizePhrase phrase:" + str + ", userSizeTag:" + cVar.toString(), "0");
        if (i == 0) {
            final Context context = getContext();
            if (context != null) {
                final String string = ImString.getString((int) R.string.app_comment_size_phrase_dialog_selector_height_unit);
                final String string2 = ImString.getString((int) R.string.app_comment_size_phrase_dialog_selector_weight_unit);
                if (this.aX == null) {
                    com.xunmeng.pinduoduo.widget.picker.a aVar = new com.xunmeng.pinduoduo.widget.picker.a(context, R.style.pdd_res_0x7f110210);
                    com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.picker.CommonPickerDialog");
                    this.aX = aVar;
                    aVar.e = ImString.getString((int) R.string.app_comment_size_phrase_dialog_selector_title);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = cVar.k().f13774a; i2 <= cVar.j().f13774a; i2++) {
                        arrayList.add(new com.xunmeng.pinduoduo.widget.picker.wheel.b(i2 + string));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = cVar.k().b; i3 <= cVar.j().b; i3++) {
                        arrayList2.add(new com.xunmeng.pinduoduo.widget.picker.wheel.b(i3 + string2));
                    }
                    this.aX.g(arrayList2, arrayList, null);
                    this.aX.d = new com.xunmeng.pinduoduo.widget.picker.a.b() { // from class: com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.2

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f13559a;

                        @Override // com.xunmeng.pinduoduo.widget.picker.a.b
                        public void f(int i4, String str2) {
                            String str3;
                            boolean z;
                            if (com.android.efix.d.c(new Object[]{new Integer(i4), str2}, this, f13559a, false, 5650).f1422a) {
                                return;
                            }
                            List fromJson2List = JSONFormatUtils.fromJson2List(str2, String.class);
                            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List);
                            String str4 = com.pushsdk.a.d;
                            if (u < 2) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000739z", "0");
                                return;
                            }
                            String str5 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List, 0);
                            String str6 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List, 1);
                            if (!TextUtils.isEmpty(str5)) {
                                str3 = str5.replace(string, com.pushsdk.a.d);
                            } else {
                                str3 = com.pushsdk.a.d;
                            }
                            if (!TextUtils.isEmpty(str6)) {
                                str4 = str6.replace(string2, com.pushsdk.a.d);
                            }
                            Logger.logI("BaseCommentFragment", "onClickSizePhrase data height:" + str3 + ", weight:" + str4, "0");
                            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                                int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(str3);
                                int a3 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(str4);
                                if (cVar.k().f13774a <= a2 && cVar.j().f13774a >= a2 && cVar.k().b <= a3 && cVar.j().b >= a3) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (a2 > 0 && a3 > 0 && z) {
                                    String string3 = ImString.getString(R.string.app_comment_cloth_size_phrase, Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.a(str3)), Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.a(str4)));
                                    BaseCommentFragment.this.K(string3);
                                    if (BaseCommentFragment.this.k != null) {
                                        BaseCommentFragment.this.k.f(string3, com.xunmeng.pinduoduo.basekit.commonutil.b.a(str3), com.xunmeng.pinduoduo.basekit.commonutil.b.a(str4));
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("height", str3);
                                        jSONObject.put("weight", str4);
                                    } catch (JSONException e) {
                                        Logger.e("BaseCommentFragment", e);
                                    }
                                    if (BaseCommentFragment.this.d != null) {
                                        BaseCommentFragment.this.d.e(jSONObject);
                                        return;
                                    }
                                    return;
                                }
                                Logger.logI("BaseCommentFragment", "onClickSizePhrase heightValue:" + a2 + ", weightValue:" + a3 + ", sizeValid:" + z, "0");
                            }
                        }
                    };
                }
                E();
                com.xunmeng.pinduoduo.widget.picker.a aVar2 = this.aX;
                com.xunmeng.pinduoduo.widget.picker.wheel.b bVar = new com.xunmeng.pinduoduo.widget.picker.wheel.b(cVar.i().b + string2);
                aVar2.h(bVar, new com.xunmeng.pinduoduo.widget.picker.wheel.b(cVar.i().f13774a + string), new com.xunmeng.pinduoduo.widget.picker.wheel.b(com.pushsdk.a.d));
                if (!this.s) {
                    this.aX.show();
                } else {
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Comment, "BaseCommentFragment#onClickSizePhrase", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.3

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f13560a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (!com.android.efix.d.c(new Object[0], this, f13560a, false, 5648).f1422a && x.a(context) && BaseCommentFragment.this.aX != null) {
                                BaseCommentFragment.this.aX.show();
                            }
                        }
                    }, 300L);
                }
            }
        } else if (i == 1) {
            K(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void O() {
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5783).f1422a) {
            return;
        }
        aa();
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void Q(UploadMessage uploadMessage) {
        if (com.android.efix.d.c(new Object[]{uploadMessage}, this, f13557a, false, 5786).f1422a) {
            return;
        }
        if (uploadMessage != null && uploadMessage.getStatus() == 1) {
            String str = "pdd_comment_video_play.html?video_play_path=" + uploadMessage.getContent();
            RouterService.getInstance().go(getContext(), str, null);
            Logger.logI("BaseCommentFragment", "previewVideo.forward:" + str, "0");
            return;
        }
        ActivityToastUtil.showActivityToast(getActivity(), ImString.getString((int) R.string.app_comment_uploading_video));
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void R(int i, List<UploadMessage> list) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), list}, this, f13557a, false, 5790).f1422a) {
            return;
        }
        JSONArray bf = bf(list);
        if (this.t) {
            JSONObject b2 = com.xunmeng.pinduoduo.comment.f.c.b(bf, com.xunmeng.pinduoduo.comment.f.c.c(list, this.c), i);
            Bundle bundle = new Bundle();
            bundle.putString("photo_browse", b2.toString());
            Router.build("PhotoBrowseMainActivity").with(bundle).anim(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029).go(NewBaseApplication.c());
            return;
        }
        JSONObject bg = bg(bf, i);
        Bundle bundle2 = new Bundle();
        bundle2.putString("photo_browse", bg.toString());
        Router.build("PhotoBrowseActivity").with(bundle2).anim(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029).go(NewBaseApplication.c());
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void U() {
        PasteObserverEditText pasteObserverEditText;
        String str;
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5796).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073aC", "0");
        FragmentActivity activity = getActivity();
        if (x.a(activity) && (pasteObserverEditText = this.g) != null) {
            pasteObserverEditText.clearFocus();
            ar();
            HighLayerData highLayerData = new HighLayerData();
            highLayerData.setDisplayType(0);
            highLayerData.setUrl("psnl_app_pxq_privacy_popup.html");
            highLayerData.setData("{}");
            StringBuilder sb = new StringBuilder();
            sb.append("{\"page_sn\":");
            if (this.c.j().c) {
                str = "10022";
            } else {
                str = "10042";
            }
            sb.append(str);
            sb.append("}");
            highLayerData.setStatData(sb.toString());
            highLayerData.setBlockLoading(1);
            highLayerData.setLoadingTimeout(5000);
            this.p = com.xunmeng.pinduoduo.popup.j.C(activity, highLayerData);
        }
    }

    public void V(boolean z) {
        int i;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f13557a, false, 5811).f1422a) {
            return;
        }
        this.o = z;
        if (z) {
            i = R.string.app_comment_button_is_submitting;
        } else {
            i = R.string.app_comment_submit_comments_text;
        }
        String string = ImString.getString(i);
        boolean z2 = !z ? 1 : 0;
        PddButtonDesign pddButtonDesign = this.f;
        if (pddButtonDesign != null) {
            pddButtonDesign.setText(string);
            this.f.setClickable(z2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0114, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(r4) > com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.b) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0116, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0124, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(r1) > com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.b) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void W() {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.W():void");
    }

    public boolean X(Editable editable, int i, final String str) {
        int wordsCount;
        int length;
        boolean z;
        String string;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{editable, new Integer(i), str}, this, f13557a, false, 5834);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (DateUtil.isToday(com.xunmeng.pinduoduo.comment_base.c.a.a().n()) || !this.c.k().getReward().isValid() || editable == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.comment.f.a.N()) {
            wordsCount = this.c.k().getReward().getWordsCount();
            length = com.xunmeng.pinduoduo.aop_defensor.l.m(StringUtil.removeBlanks(String.valueOf(editable)));
        } else {
            wordsCount = this.c.k().getReward().getWordsCount();
            length = editable.length();
        }
        int i2 = wordsCount - length;
        int picCount = this.c.k().getReward().getPicCount() - i;
        if (i2 <= 0 && picCount <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        FragmentActivity activity = getActivity();
        if (!x.a(activity)) {
            return false;
        }
        CommentGoodsEntity.b bVar = this.c.k().submitPopWin;
        if (bVar != null) {
            if (bVar.c != 1 || !bn(str, bVar, 2)) {
                return false;
            }
            com.xunmeng.pinduoduo.comment_base.c.a.a().o(TimeStamp.getRealLocalTimeV2());
            return true;
        }
        int rewardCoupon = this.c.k().getReward().getRewardCoupon();
        if (i2 > 0 && picCount > 0) {
            string = ImString.getString(R.string.app_comment_reward_alert_lack_words_pic_video, Integer.valueOf(i2), Integer.valueOf(picCount), Integer.valueOf(rewardCoupon));
        } else if (i2 > 0) {
            string = ImString.getString(R.string.app_comment_reward_alert_lack_words, Integer.valueOf(i2), Integer.valueOf(rewardCoupon));
        } else {
            string = ImString.getString(R.string.app_comment_reward_alert_lack_pic_video, Integer.valueOf(picCount), Integer.valueOf(rewardCoupon));
        }
        Logger.logI("BaseCommentFragment", "showRewardDialog.title:" + string, "0");
        com.xunmeng.pinduoduo.comment_base.c.a.a().o(TimeStamp.getRealLocalTimeV2());
        AlertDialogHelper.build(activity).title(Html.fromHtml(string)).cancel(ImString.getString((int) R.string.app_comment_reward_alert_commit)).showCloseBtn(true).cancelable(false).canceledOnTouchOutside(false).onCancel(new View.OnClickListener(this, str) { // from class: com.xunmeng.pinduoduo.comment.fragment.f

            /* renamed from: a  reason: collision with root package name */
            private final BaseCommentFragment f13569a;
            private final String b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f13569a.aB(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13569a = this;
                this.b = str;
            }
        }).confirm(ImString.get(R.string.app_comment_reward_alert_continue)).show();
        return true;
    }

    public void Z(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f13557a, false, 5847).f1422a) {
            return;
        }
        V(true);
        this.c.j().b = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(getReferPageContext(), "refer_page_sn");
        if (com.xunmeng.pinduoduo.comment.f.a.J()) {
            int i = this.c.k().phraseType;
            if (i == 0) {
                this.c.j().l = this.aN;
            } else if (i == 3 && this.l != null) {
                this.c.j().l = this.l.q();
            }
        } else {
            this.c.j().l = this.aN;
        }
        if (!TextUtils.isEmpty(this.v)) {
            this.c.j().t = this.v;
        }
        this.c.y(str);
        n nVar = this.j;
        if (nVar != null) {
            nVar.r(this.c.j());
        }
        s sVar = this.k;
        if (sVar != null) {
            sVar.d(this.c.j());
        }
        n nVar2 = this.j;
        if (nVar2 != null) {
            this.c.E(nVar2.k(), this.j.l());
        }
        ab(this.c.j());
        this.aM = new com.xunmeng.pinduoduo.comment.impl.a().a(this.c.j(), new CommonCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f13561a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public JSONObject parseResponseString(String str2) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str2}, this, f13561a, false, 5649);
                if (c.f1422a) {
                    return (JSONObject) c.b;
                }
                Logger.logI("BaseCommentFragment", "uploadComment.parseResponseString:" + str2, "0");
                return (JSONObject) super.parseResponseString(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, JSONObject jSONObject) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), jSONObject}, this, f13561a, false, 5651).f1422a) {
                    return;
                }
                if (jSONObject == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u000739y", "0");
                }
                BaseCommentFragment.this.ai(jSONObject);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String s;
                if (com.android.efix.d.c(new Object[]{exc}, this, f13561a, false, 5652).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("uploadComment.onFailure:");
                if (exc == null) {
                    s = com.pushsdk.a.d;
                } else {
                    s = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
                }
                sb.append(s);
                Logger.logI("BaseCommentFragment", sb.toString(), "0");
                BaseCommentFragment.this.al();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                String error_msg;
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError}, this, f13561a, false, 5653).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("uploadComment.onResponseError:");
                if (httpError == null) {
                    error_msg = com.pushsdk.a.d;
                } else {
                    error_msg = httpError.getError_msg();
                }
                sb.append(error_msg);
                Logger.logI("BaseCommentFragment", sb.toString(), "0");
                BaseCommentFragment.this.ak(httpError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aF(View view) {
        av(0);
        be(bq());
    }

    public void ad(boolean z) {
        LockableNestedScrollView lockableNestedScrollView;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f13557a, false, 5854).f1422a && (lockableNestedScrollView = this.e) != null) {
            lockableNestedScrollView.setOnLayout(z);
        }
    }

    public void af() {
        View view;
        int i;
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5855).f1422a) {
            return;
        }
        if (this.rootView.getViewTreeObserver() != null) {
            this.rootView.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
        if (this.f != null && this.g != null && (view = this.h) != null && this.i != null) {
            if (this.c.j().c) {
                i = 8;
            } else {
                i = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
            this.f.setOnClickListener(this);
            LockableNestedScrollView lockableNestedScrollView = this.e;
            if (lockableNestedScrollView != null) {
                lockableNestedScrollView.setVisibility(8);
                showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT.name);
            }
            this.i.d(this);
            if (!this.u) {
                this.g.addTextChangedListener(this);
                this.g.addOnEditTextContentChangeListener(this);
                this.g.setOnTouchListener(this.w);
            }
            bh();
            addFVCListener(this.k);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (com.android.efix.d.c(new Object[]{editable}, this, f13557a, false, 5780).f1422a) {
            return;
        }
        Logger.logI("BaseCommentFragment", "afterTextChanged." + ((Object) editable), "0");
        this.c.y(editable.toString());
        bj(editable);
        aa();
    }

    public void ag() {
        int i;
        RatingStarBar ratingStarBar;
        if (!com.android.efix.d.c(new Object[0], this, f13557a, false, 5858).f1422a && (i = this.c.n().starCount) != 0 && (ratingStarBar = this.i) != null && ratingStarBar.c(i)) {
            this.i.setRating(i);
            this.i.b(i);
            this.c.j().i = i;
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.c
    public void ah(HttpError httpError) {
        int i;
        if (com.android.efix.d.c(new Object[]{httpError}, this, f13557a, false, 5862).f1422a || !x.a(getActivity())) {
            return;
        }
        if (!this.c.h()) {
            i = 60000;
        } else {
            i = -1;
        }
        showErrorStateView(i);
        LockableNestedScrollView lockableNestedScrollView = this.e;
        if (lockableNestedScrollView != null) {
            lockableNestedScrollView.setVisibility(0);
            hideLoading();
        }
    }

    public void ai(JSONObject jSONObject) {
        String str;
        String str2;
        int i;
        String str3;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f13557a, false, 5863).f1422a || !x.a(getActivity())) {
            return;
        }
        if (!com.xunmeng.pinduoduo.comment.f.a.D()) {
            V(false);
        }
        if (jSONObject != null) {
            if (!this.c.j().c) {
                str3 = "review_id";
            } else {
                str3 = "rating_id";
            }
            str = jSONObject.optString(str3);
        } else {
            str = null;
        }
        String str4 = this.c.n().orderSn;
        if (!TextUtils.isEmpty(str)) {
            this.c.A(str);
            com.xunmeng.pinduoduo.comment.f.e.a(str4);
            if (this.c.B()) {
                str2 = this.c.k().getExpertSubmitToast();
                if (TextUtils.isEmpty(str2)) {
                    str2 = ImString.get(R.string.app_comment_submit_success);
                }
            } else {
                str2 = this.c.n().submitSuccessToast;
                if (TextUtils.isEmpty(str2)) {
                    str2 = ImString.get(R.string.app_comment_submit_success);
                }
            }
            FragmentActivity activity = getActivity();
            if (this.c.B()) {
                i = VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS;
            } else {
                i = VideoResolutionLevel.DEFAULT_MAX_SOFT_ENCODE_KBPS;
            }
            ActivityToastUtil.showCustomActivityToast(activity, str2, i);
        }
        bp();
        com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(3365184).append("works", this.c.M()).append("review_id", this.c.z()).click().track();
        if (getContext() != null) {
            z = com.xunmeng.pinduoduo.comment_base.c.b.c(getActivity(), 2);
        }
        com.xunmeng.pinduoduo.comment.f.i.i(this.j, this.c, z);
    }

    public void aj() {
        String f;
        if (!com.android.efix.d.c(new Object[0], this, f13557a, false, 5865).f1422a && !TextUtils.isEmpty(this.c.z())) {
            String z = this.c.z();
            long j = 2000;
            if (this.c.j().c) {
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Comment;
                Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.fragment.g

                    /* renamed from: a  reason: collision with root package name */
                    private final BaseCommentFragment f13570a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f13570a.aA();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13570a = this;
                    }
                };
                if (!this.c.B()) {
                    j = 1000;
                }
                threadPool.uiTaskDelay(threadBiz, "BaseCommentFragment#finishComment#notifyCommentFinishToH5#isAdditional", runnable, j);
                return;
            }
            if (com.xunmeng.pinduoduo.comment.f.a.M() && !TextUtils.isEmpty(this.c.n().payAfterUse)) {
                f = com.xunmeng.pinduoduo.comment.d.a.g(z, this.c.k().getGoodsId(), this.c.k().getTimelinePublishMode(), z(), this.c.n().payAfterUse);
            } else {
                f = com.xunmeng.pinduoduo.comment.d.a.f(z, this.c.k().getGoodsId(), this.c.k().getTimelinePublishMode(), z());
            }
            if (this.c.S() == 4) {
                this.c.n().noForwardLanding = true;
            }
            if (!this.c.n().noForwardLanding) {
                RouterService.getInstance().go(getActivity(), f, null);
            }
            ThreadPool threadPool2 = ThreadPool.getInstance();
            ThreadBiz threadBiz2 = ThreadBiz.Comment;
            Runnable runnable2 = new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.fragment.h

                /* renamed from: a  reason: collision with root package name */
                private final BaseCommentFragment f13571a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13571a.az();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13571a = this;
                }
            };
            if (!this.c.B()) {
                j = 0;
            }
            threadPool2.uiTaskDelay(threadBiz2, "BaseCommentFragment#finishComment#notifyCommentFinishToH5#noAdditional", runnable2, j);
        }
    }

    public void ak(HttpError httpError) {
        String error_msg;
        if (com.android.efix.d.c(new Object[]{httpError}, this, f13557a, false, 5866).f1422a || !x.a(getActivity())) {
            return;
        }
        V(false);
        if (httpError == null) {
            error_msg = ImString.getString((int) R.string.app_comment_submit_error);
        } else {
            error_msg = httpError.getError_msg();
        }
        bp();
        FragmentActivity activity = getActivity();
        if (TextUtils.isEmpty(error_msg)) {
            error_msg = ImString.getString((int) R.string.app_comment_submit_error);
        }
        ActivityToastUtil.showActivityToast(activity, error_msg);
    }

    public void al() {
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5867).f1422a || !x.a(getActivity())) {
            return;
        }
        V(false);
        bp();
        ActivityToastUtil.showActivityToast(getActivity(), ImString.get(R.string.app_comment_submit_net_error));
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.c
    public Object an() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13557a, false, 5869);
        if (c.f1422a) {
            return c.b;
        }
        return requestTag();
    }

    public void ap(ArrayList<String> arrayList, ArrayList<String> arrayList2, SelectVideoEntity selectVideoEntity, List<WorksTrackData> list) {
        n nVar;
        boolean z = false;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{arrayList, arrayList2, selectVideoEntity, list}, this, f13557a, false, 5872).f1422a) {
            return;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            this.c.r(arrayList2);
            this.c.F(list, arrayList2);
            z = true;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            this.c.q(arrayList);
            z = true;
        }
        if (selectVideoEntity != null) {
            this.c.g(selectVideoEntity);
            this.c.I(list, selectVideoEntity);
        } else {
            z2 = z;
        }
        if (z2 && (nVar = this.j) != null) {
            nVar.f(arrayList, arrayList2, selectVideoEntity);
            x();
        }
    }

    public void aq() {
        com.xunmeng.pinduoduo.comment.e.c cVar;
        if (!com.android.efix.d.c(new Object[0], this, f13557a, false, 5873).f1422a && !this.s) {
            if (this.u && (cVar = this.l) != null) {
                cVar.n();
            } else {
                v.b(getActivity(), this.g);
            }
        }
    }

    public boolean as() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13557a, false, 5874);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean isToday = DateUtil.isToday(com.xunmeng.pinduoduo.comment_base.c.a.a().l());
        CommentGoodsEntity.Reward reward = this.c.k().getReward();
        if (isToday || !x.a(getActivity()) || !reward.isValid() || TextUtils.isEmpty(reward.getPopupTitle())) {
            return false;
        }
        CommentGoodsEntity.b bVar = this.c.k().quitPopWin;
        if (bVar != null) {
            if (bVar.c == 1 && bm(bVar, 1)) {
                com.xunmeng.pinduoduo.comment_base.c.a.a().m(TimeStamp.getRealLocalTimeV2());
                return true;
            }
            return false;
        }
        AlertDialogHelper.build(getActivity()).title(reward.getPopupTitle()).cancel(ImString.getString((int) R.string.app_comment_reward_popup_cancel)).showCloseBtn(true).confirm(Html.fromHtml(ImString.getString((int) R.string.app_comment_camera_popup_confirm))).onConfirm(i.f13572a).onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.comment.fragment.j

            /* renamed from: a  reason: collision with root package name */
            private final BaseCommentFragment f13573a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f13573a.ax(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13573a = this;
            }
        }).show();
        com.xunmeng.pinduoduo.comment_base.c.a.a().m(TimeStamp.getRealLocalTimeV2());
        return true;
    }

    public boolean at() {
        CommentGoodsEntity.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13557a, false, 5875);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!DateUtil.isToday(com.xunmeng.pinduoduo.comment_base.c.a.a().j()) && (bVar = this.c.k().quitPopWin) != null && bVar.c == 3 && bm(bVar, 1)) {
            com.xunmeng.pinduoduo.comment_base.c.a.a().k(TimeStamp.getRealLocalTimeV2());
            return true;
        }
        return false;
    }

    public void av(int i) {
        com.xunmeng.pinduoduo.comment.interfaces.d dVar;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f13557a, false, 5880).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.comment.f.a.p() && i == 0) {
            finish();
        } else if (i == -1 && (dVar = this.d) != null) {
            dVar.d(this.aM);
        } else if (i == 0) {
            if (com.xunmeng.pinduoduo.comment.f.a.C()) {
                this.c.Q();
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(-1, new Intent());
            }
            if (com.xunmeng.pinduoduo.comment.f.a.O() && !TextUtils.isEmpty(this.c.n().commentPageBackUrl)) {
                RouterService.getInstance().go(getContext(), this.c.n().commentPageBackUrl, null);
            }
            finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.ui.widget.RatingStarBar.a
    public void aw(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f13557a, false, 5882).f1422a) {
            return;
        }
        this.c.j().i = i;
        com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(2790236).click().track();
        if (this.n) {
            this.n = false;
        } else {
            I();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f13557a, false, 5712).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        this.c.D(ScreenUtil.getDisplayWidth(getActivity()), ScreenUtil.getDisplayHeight(getActivity()));
        this.c.c();
        ag();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, f13557a, false, 5714).f1422a) {
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            switch (i) {
                case 10001:
                    bl(intent);
                    return;
                case 10002:
                    bb(intent);
                    return;
                case 10003:
                    bc(intent);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f13557a, false, 5705).f1422a) {
            return;
        }
        super.onAttach(context);
        com.xunmeng.pinduoduo.comment.g.a aVar = new com.xunmeng.pinduoduo.comment.g.a(this.c);
        this.d = aVar;
        aVar.attachView(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f13557a, false, 5721);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        super.onBackPressed();
        if (!this.m) {
            av(0);
            return false;
        }
        com.xunmeng.pinduoduo.popup.highlayer.a aVar = this.p;
        if (aVar != null && aVar.onBackPressed()) {
            return true;
        }
        NewEventTrackerUtils.with(this).pageElSn(5480140).click().track();
        return bd();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f13557a, false, 5709).f1422a) {
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            Logger.logI("BaseCommentFragment", "onCreate.forward props:" + arguments.toString(), "0");
            ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (forwardProps == null) {
                finish();
                return;
            } else if (!this.c.b(forwardProps)) {
                finish();
                return;
            } else {
                this.orderSn = this.c.n().orderSn;
                com.xunmeng.pinduoduo.aop_defensor.l.I(getPageContext(), "order_sn", this.orderSn);
                if (!com.aimi.android.common.auth.b.K() || TextUtils.isEmpty(this.c.n().orderSn)) {
                    finish();
                }
                if (TextUtils.equals(this.c.j().d, String.valueOf(25))) {
                    this.c.R(4);
                    return;
                }
                return;
            }
        }
        finish();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5713).f1422a) {
            return;
        }
        super.onDestroy();
        if (this.rootView != null && this.rootView.getViewTreeObserver() != null) {
            if (Build.VERSION.SDK_INT < 16) {
                this.rootView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            } else {
                this.rootView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
        n nVar = this.j;
        if (nVar != null) {
            nVar.u();
        }
        s sVar = this.k;
        if (sVar != null) {
            sVar.e();
        }
        com.xunmeng.pinduoduo.widget.picker.a aVar = this.aX;
        if (aVar != null) {
            aVar.dismiss();
        }
        com.xunmeng.pinduoduo.comment.c.a.d();
        ((IImageEditService) Router.build("route_image_edit_service").getModuleService(IImageEditService.class)).clearImageEditTemp(getContext(), this.c.o());
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (com.android.efix.d.c(new Object[0], this, f13557a, false, 5861).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.comment.f.a.Q()) {
            bi();
            return;
        }
        this.rootView.getWindowVisibleDisplayFrame(this.aQ);
        int height = this.aQ.height();
        int i = this.aR;
        if (i == 0) {
            this.aR = height;
        } else if (i == height) {
        } else {
            if (i - height > 200) {
                this.aR = height;
                T(i - height);
                this.s = true;
            } else if (height - i > 200) {
                this.aR = height;
                S();
                this.s = false;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, f13557a, false, 5707).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        ErrorStateView errorStateView = getErrorStateView();
        if (errorStateView != null && this.e != null) {
            errorStateView.setOnRetryListener(new OnRetryListener() { // from class: com.xunmeng.pinduoduo.comment.fragment.BaseCommentFragment.1
                @Override // com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
                public void onRetry() {
                    if (BaseCommentFragment.this.e != null) {
                        BaseCommentFragment.this.e.setVisibility(8);
                    }
                    BaseCommentFragment.this.dismissErrorStateView();
                    BaseCommentFragment.this.showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT.name);
                    BaseCommentFragment.this.bh();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aA() {
        this.c.P(this.aM);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aC(String str) {
        String str2;
        String str3;
        if (this.c.k().isGuide()) {
            com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(1479709).append("guidance", str).click().track();
        } else {
            EventTrackSafetyUtils.with(getContext()).pageElSn(486179).click().append("guiding_words_content", str).track();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.aN) <= com.xunmeng.pinduoduo.comment.f.a.b()) {
            this.aN.add(str);
        }
        if (!this.aO.contains(str)) {
            this.aO.add(str);
        }
        String w = this.c.w();
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(w);
        if (com.xunmeng.pinduoduo.comment.f.a.N()) {
            m = this.c.x();
        }
        int m2 = m + com.xunmeng.pinduoduo.aop_defensor.l.m(str) + 1;
        int i = b;
        String str4 = com.pushsdk.a.d;
        if (m2 > i) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073cG", "0");
            ActivityToastUtil.showActivityToast(getActivity(), ImString.getStringForAop(this, R.string.app_comment_char_count));
            return;
        }
        if (!TextUtils.isEmpty(w)) {
            if (!this.c.k().isGuide()) {
                str3 = "，";
            } else {
                str3 = "\n";
            }
            if (this.u) {
                str2 = "，" + str;
            } else {
                str2 = str;
            }
        } else {
            str2 = str;
            str3 = com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append(str);
        if (this.c.k().isGuide()) {
            str4 = "：";
        }
        sb.append(str4);
        String str5 = w + sb.toString();
        this.c.y(str5);
        if (this.u && this.l != null) {
            if (com.xunmeng.pinduoduo.comment.f.a.I()) {
                this.l.p();
            }
            this.l.c(str2);
        } else {
            PasteObserverEditText pasteObserverEditText = this.g;
            if (pasteObserverEditText != null) {
                pasteObserverEditText.setText(str5);
                this.g.setSelection(com.xunmeng.pinduoduo.aop_defensor.l.m(str5));
                this.g.setFocusable(true);
                this.g.requestFocus();
            }
        }
        aq();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aD(View view) {
        if (!this.c.j().c) {
            com.xunmeng.pinduoduo.comment.f.i.c(this.orderSn);
        }
        av(0);
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.c
    public void ac(CommentGoodsEntity commentGoodsEntity) {
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2 = true;
        if (!com.android.efix.d.c(new Object[]{commentGoodsEntity}, this, f13557a, false, 5851).f1422a && x.a(getActivity()) && this.e != null && this.g != null && this.j != null && this.k != null) {
            dismissErrorStateView();
            this.e.setVisibility(0);
            hideLoading();
            this.e.setVisibility(0);
            hideLoading();
            if (com.xunmeng.pinduoduo.comment.f.a.a() && com.xunmeng.pinduoduo.comment_base.c.f.a() && commentGoodsEntity.isCanUploadVideo() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.q = z;
            boolean isUploadPicture = commentGoodsEntity.isUploadPicture();
            this.r = isUploadPicture;
            if (isUploadPicture && this.q) {
                i = 2;
            } else if (!isUploadPicture && this.q) {
                i = 5;
            } else if (!isUploadPicture) {
                i = 4;
            } else {
                i = 0;
            }
            if (!this.q) {
                this.c.g(null);
            }
            String inputBoxHintText = this.c.k().getInputBoxHintText();
            if (this.u && this.l != null) {
                if (!TextUtils.isEmpty(inputBoxHintText)) {
                    this.l.l(inputBoxHintText);
                } else {
                    this.l.l(ImString.getString((int) R.string.app_comment_content_hint_text));
                }
            } else if (!TextUtils.isEmpty(inputBoxHintText)) {
                this.g.setHint(inputBoxHintText);
            } else {
                this.g.setHint(ImString.getString((int) R.string.app_comment_content_hint_text));
            }
            this.j.d(i, this.r, this.q, this.c.p(), this.c.o(), this.c.v(), this.c.e(), this.c.C(), this.c.f(), this.c.k().isExpertValid(), this.c.i());
            List<String> phraseList = this.c.k().getPhraseList();
            s sVar = this.k;
            if (sVar != null) {
                if (this.u) {
                    sVar.b(this.c.k());
                } else {
                    sVar.c(this.c.k().getUserSizeTag(), phraseList, this.c.k().isShortcutPhrase());
                }
            }
            x();
            if (this.j.t() < 6) {
                z2 = (this.q && this.c.v() == null) ? false : false;
                boolean z3 = this.q;
                boolean z4 = this.c.j().c;
                if (z3) {
                    EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(getContext());
                    if (z4) {
                        i3 = 5482753;
                    } else {
                        i3 = 5480126;
                    }
                    with.pageElSn(i3).impr().track();
                }
                if (z2) {
                    EventTrackSafetyUtils.Builder with2 = NewEventTrackerUtils.with(this);
                    if (z4) {
                        i2 = 5482748;
                    } else {
                        i2 = 5480125;
                    }
                    with2.pageElSn(i2).impr().track();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.c
    public void am(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f13557a, false, 5868).f1422a || !x.a(getActivity())) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("comment_content", jSONObject.toString());
            jSONObject2.put("time", System.currentTimeMillis() / 1000);
            jSONObject2.put(CommentInfo.CARD_COMMENT, CommentInfo.CARD_COMMENT);
        } catch (Exception e) {
            Logger.e("BaseCommentFragment", e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073cf\u0005\u0007%s", "0", jSONObject2.toString());
        AMNotification.get().broadcast("update_comment_notify", jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void az() {
        this.c.P(this.aM);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean aG(View view, MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            this.aS = (int) motionEvent.getX();
            this.aT = (int) motionEvent.getY();
            view.getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 2) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 1) {
            this.aU = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.aV = y;
            int abs = Math.abs(y - this.aT);
            int abs2 = Math.abs(this.aU - this.aS);
            if (abs > 50 && abs > abs2 && this.s && bk()) {
                E();
                return true;
            }
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(this);
            if (this.c.j().c) {
                i = 65488;
            } else {
                i = 66876;
            }
            with.pageElSn(i).click().track();
            Logger.logI("BaseCommentFragment", "etInput ACTION UP absY: " + abs + "，absX: " + abs2, "0");
            view.getParent().requestDisallowInterceptTouchEvent(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void aE(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void ay(View view) {
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void N(List<JsonObject> list) {
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void P(boolean z) {
    }

    public void T(int i) {
    }

    public void ab(com.xunmeng.pinduoduo.comment_base.extension.a aVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ax(View view) {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.xunmeng.pinduoduo.comment.interfaces.a
    public void E() {
    }

    public void I() {
    }

    public boolean J() {
        return false;
    }

    public void S() {
    }

    public void aa() {
    }

    public int ae() {
        return 0;
    }

    public void ao() {
    }

    public void ar() {
    }

    public int au() {
        return 1;
    }

    public void x() {
    }

    public boolean y() {
        return false;
    }

    public boolean z() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aB(String str, View view) {
        Z(str);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public boolean Y(Editable editable, int i, String str) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }
}
