package com.xunmeng.pinduoduo.chat.camera;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.chat.camera.CaptureFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CaptureFragment extends AbsChatCameraFragment implements com.xunmeng.pdd_av_foundation.androidcamera.l.b, MessageReceiver {
    private final String W = "chat_camera_CaptureFragment";
    private int X = 0;
    private ImageView Y;
    private ImageView Z;
    private View aa;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.camera.CaptureFragment$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements GlideUtils.Listener {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            CaptureFragment.this.z(true);
            CaptureFragment.this.A(false);
            com.xunmeng.pinduoduo.aop_defensor.l.U(CaptureFragment.this.Y, 4);
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
        public boolean onException(Exception exc, Object obj, Target target, boolean z) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072T2", "0");
            return false;
        }

        @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
        public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("CaptureFragment#OnTakePicSucc", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.camera.t

                /* renamed from: a  reason: collision with root package name */
                private final CaptureFragment.AnonymousClass2 f9750a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9750a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9750a = this;
                }
            }, 200L);
            return false;
        }
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.l.b
    public void c(String str) {
        this.j = true;
        this.X = 2;
        this.Z.setImageResource(0);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.Z, 0);
        if (D()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            ac(arrayList);
            return;
        }
        GlideUtils.with(getContext()).load(str).diskCacheStrategy(DiskCacheStrategy.NONE).memoryCache(false).build().listener(new AnonymousClass2()).into(this.Z);
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.l.b
    public void d() {
        this.X = 0;
        PLog.logW(com.pushsdk.a.d, "\u0005\u00072T8", "0");
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment
    protected void w() {
        this.X = 0;
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.Y, 0);
        this.h.p(0);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.Z, 4);
    }

    private void ab() {
        if (!TextUtils.isEmpty(this.g) && this.i) {
            this.X = 1;
            this.h.o(this.g, this);
        }
    }

    private void ac(List<String> list) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072TA", "0");
        if (!com.xunmeng.pinduoduo.util.a.d(getActivity()) && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("image_edit_list", (ArrayList) list);
            bundle.putString("image_edit_save_path", this.g);
            bundle.putString("photo_edit_page_param", "{\"source\":\"app_chat\", \"hide_single\":true, \"finish_text\":\"发送\", \"use_doodle\":true, \"save_to_gallery_any_case\":false}");
            Router.build("ImagePreviewActivity").requestCode(1001).with(bundle).go(this);
            this.j = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a() {
        View view = this.aa;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment
    protected void x(String str) {
        StorageApi.l(StorageApi.Params.p().q(new File(str)).z(SceneType.CHAT).x(true).u(StorageApi.Params.FileType.IMAGE).v(System.currentTimeMillis() + ".jpg").y(false).A(), new com.xunmeng.pinduoduo.sensitive_api.storage.e() { // from class: com.xunmeng.pinduoduo.chat.camera.CaptureFragment.1
            @Override // com.xunmeng.pinduoduo.sensitive_api.storage.e
            public void a(int i) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072T4\u0005\u0007%d", "0", Integer.valueOf(i));
            }
        });
    }

    private void ad() {
        MessageCenter.getInstance().register(this, "image_edit_finish");
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (com.xunmeng.pinduoduo.chat.camera.b.a.d()) {
            w();
        } else {
            this.X = 0;
        }
        if (i == 1001 && i2 == 0 && intent != null && !com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "success", true)) {
            com.xunmeng.pinduoduo.chat.camera.b.c.b(this.g);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            if (view.getId() == R.id.pdd_res_0x7f090a05) {
                if (this.X == 0) {
                    ab();
                    return;
                }
                return;
            }
            super.onClick(view);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        MessageCenter.getInstance().unregister(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072U8\u0005\u0007%s", "0", message0.payload.toString());
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("image_edit_finish", message0.name)) {
            String optString = message0.payload.optString("image_edit_list");
            List list = null;
            if (!TextUtils.isEmpty(optString)) {
                list = com.xunmeng.pinduoduo.chat.api.foundation.f.g(optString, String.class);
            }
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                v(this.g, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
            } else {
                this.X = 0;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a05);
        this.Y = imageView;
        imageView.setOnClickListener(this);
        this.Z = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b8b);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, ImString.getString((int) R.string.app_chat_camera_capture_note));
        this.aa = view.findViewById(R.id.pdd_res_0x7f091d07);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("CaptureFragment#onViewCreated", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.camera.s

            /* renamed from: a  reason: collision with root package name */
            private final CaptureFragment f9749a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9749a.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9749a = this;
            }
        }, 500L);
        ad();
        PLog.logD("time", "3 " + System.currentTimeMillis(), "0");
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment
    protected int n() {
        return R.layout.pdd_res_0x7f0c0744;
    }

    @Override // com.xunmeng.pinduoduo.chat.camera.AbsChatCameraFragment
    protected int y() {
        return 0;
    }
}
