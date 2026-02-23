package com.xunmeng.pinduoduo.pisces;

import android.os.Bundle;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class BaseCaptureFragment extends PDDFragment {

    /* renamed from: a  reason: collision with root package name */
    protected List<MediaEntity> f19244a;
    protected boolean b;
    protected MediaEntity c;
    protected boolean d;
    protected boolean e;
    protected int f;
    protected boolean g;

    public void h(List<MediaEntity> list) {
        try {
            Message0 message0 = new Message0("media_preview_finish");
            message0.payload.put("select_entities", JSONFormatUtils.toJson(list));
            MessageCenter.getInstance().send(message0);
            com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(this) { // from class: com.xunmeng.pinduoduo.pisces.a

                /* renamed from: a  reason: collision with root package name */
                private final BaseCaptureFragment f19258a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19258a.k();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19258a = this;
                }
            }, "BaseCaptureFragment#finishPreviewPage");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void i(MediaEntity mediaEntity) {
        if (mediaEntity == null) {
            return;
        }
        if (this.f19244a == null) {
            this.f19244a = new ArrayList();
        }
        this.f19244a.add(mediaEntity);
    }

    public void j(MediaEntity mediaEntity) {
        if (mediaEntity == null) {
            return;
        }
        if (this.f19244a == null) {
            this.f19244a = new ArrayList();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.C(this.f19244a, 0, mediaEntity);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                this.b = jSONObject.optBoolean("has_video");
                this.d = jSONObject.optBoolean("finish_self", false);
                this.e = jSONObject.optBoolean("finish_all", false);
                this.f = jSONObject.optInt("video_duration", 60);
                this.g = jSONObject.optBoolean("record_video", true);
                String optString = jSONObject.optString("media_info");
                String optString2 = jSONObject.optString("select_media");
                this.f19244a = JSONFormatUtils.fromJson2List(optString, MediaEntity.class);
                this.c = (MediaEntity) JSONFormatUtils.fromJson(optString2, MediaEntity.class);
                PLog.logI("BaseCaptureFragment", "onCreate hasVideo is " + this.b + ", selectionEntity is " + this.f19244a + ",selectEntity is " + this.c + ", finishSelf is " + this.d + ", videoMaxDuration is " + this.f + ", finishAll is " + this.e + ", canRecordVideo is" + this.g, "0");
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
                PLog.logI("BaseCaptureFragment", "onCreate exception is " + th, "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k() {
        finish();
    }
}
