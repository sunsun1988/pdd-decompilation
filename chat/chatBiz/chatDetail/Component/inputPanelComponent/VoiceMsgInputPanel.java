package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.PowerManager;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MultiMediaStatusEntity;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.VoiceMsgMessage;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class VoiceMsgInputPanel extends ConstraintLayout implements SensorEventListener, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a {
    private static final int K = ScreenUtil.dip2px(270.0f);
    private long L;
    private com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b M;
    private ag N;
    private AudioFocusRequest O;
    private AudioAttributes P;
    private AudioManager Q;
    private SensorManager R;
    private Sensor S;
    private PowerManager T;
    private boolean U;
    private int V;
    private boolean W;
    private String aa;
    private MsgPageProps ab;
    private a ac;
    private Message ad;
    private boolean ae;
    private Boolean af;
    private Boolean ag;
    private ObjectAnimator ah;
    private ObjectAnimator ai;
    private boolean aj;
    private TextView ak;
    private VoiceMsgVolumeView al;
    private VoiceMsgVolumeView am;
    private ImageView an;
    private Float ao;
    private int ap;
    private boolean aq;
    private final Runnable ar;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void pauseMultiMedia();

        void playAudio(Message message);

        void showPlayMethodTip(boolean z);

        void toggleLayerVisibility(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void D(boolean z, AudioManager audioManager) {
        String str;
        Object[] objArr = new Object[1];
        if (z) {
            str = "earphone";
        } else {
            str = "loudspeaker";
        }
        objArr[0] = str;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072UE\u0005\u0007%s", "0", objArr);
        audioManager.setMode(3);
        audioManager.setSpeakerphoneOn(!z);
    }

    private void aA() {
        this.W = false;
        this.aq = false;
        if (this.M.c()) {
            this.M.f();
        }
        q();
        this.an.setImageResource(R.drawable.pdd_res_0x7f070186);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, "按住说话");
        this.al.setVisibility(8);
        this.am.setVisibility(8);
        aB(false);
        ax();
    }

    private void au() {
        this.aq = false;
        this.W = true;
        this.U = false;
        aC();
        aB(true);
        this.an.setImageResource(R.drawable.pdd_res_0x7f070187);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, "松开发送，上滑取消");
        p();
        if (this.M.c()) {
            this.L = System.currentTimeMillis();
            this.M.e();
            this.al.setVisibility(0);
            this.am.setVisibility(0);
            this.ap = 60;
            J();
            return;
        }
        this.M.d();
    }

    private void aB(boolean z) {
        a aVar = this.ac;
        if (aVar != null) {
            aVar.toggleLayerVisibility(z);
        }
    }

    private void aC() {
        a aVar = this.ac;
        if (aVar != null) {
            aVar.pauseMultiMedia();
        }
    }

    private void aD(boolean z) {
        if (this.ad != null) {
            a aVar = this.ac;
            if (aVar != null) {
                aVar.showPlayMethodTip(z);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.ad.getTempExt(), "voice_msg_transient_play_method", Boolean.valueOf(z));
            a aVar2 = this.ac;
            if (aVar2 != null) {
                aVar2.playAudio(this.ad);
            }
            if (z) {
                aE();
            } else {
                A();
            }
        }
    }

    private void at() {
        this.an.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.y

            /* renamed from: a  reason: collision with root package name */
            private final VoiceMsgInputPanel f9854a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f9854a.G(view, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9854a = this;
            }
        });
    }

    private void av() {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b bVar = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b(this);
        this.M = bVar;
        bVar.a(16000, true, false);
    }

    private void aw() {
        if (!TextUtils.isEmpty(this.aa)) {
            File file = new File(this.aa);
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                StorageApi.a.a(file, "com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel");
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072TC\u0005\u0007%s", "0", this.aa);
            }
            this.aa = null;
        }
    }

    private void ay() {
        this.al.setVisibility(8);
        this.am.setVisibility(8);
        aB(false);
        this.an.setImageResource(R.drawable.pdd_res_0x7f070186);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, "按住说话");
    }

    private int getAudioSize() {
        if (!TextUtils.isEmpty(this.aa)) {
            File file = new File(this.aa);
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(file) && file.isFile()) {
                return (int) (file.length() / 1024);
            }
            return 0;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(double d) {
        int i = (int) d;
        this.al.setVolume(i);
        this.am.setVolume(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H() {
        this.M.f();
        ax();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a
    public void b(boolean z) {
        if (this.W && z) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("VoiceMsgRecordingButton#notifyPrepareResult", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.aa

                /* renamed from: a  reason: collision with root package name */
                private final VoiceMsgInputPanel f9807a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9807a.F();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9807a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a
    public void d(final double d) {
        int i = this.V + 1;
        this.V = i;
        if (i % 2 == 0 && this.M.c()) {
            post(new Runnable(this, d) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ab

                /* renamed from: a  reason: collision with root package name */
                private final VoiceMsgInputPanel f9808a;
                private final double b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9808a.E(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9808a = this;
                    this.b = d;
                }
            });
        }
    }

    public int getCurrentMusicVolume() {
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(this.Q).g(ad.f9810a).c(-1));
    }

    public void n() {
        com.xunmeng.pinduoduo.sensitive_api.p.b(this.R, this, this.S, 3, "com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel");
    }

    public void o() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.M, z.f9855a);
        ay();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.ar);
        q();
        this.aq = false;
        this.W = false;
        this.R.unregisterListener(this);
        this.aa = null;
        this.ad = null;
        ag agVar = this.N;
        if (agVar != null) {
            agVar.a();
            this.N = null;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Ua", "0");
    }

    public void p() {
        if (Build.VERSION.SDK_INT >= 26) {
            if (this.O == null) {
                if (this.P == null) {
                    this.P = new AudioAttributes.Builder().setUsage(1).setContentType(1).build();
                }
                this.O = new AudioFocusRequest.Builder(2).setAudioAttributes(this.P).build();
            }
            this.Q.requestAudioFocus(this.O);
            return;
        }
        this.Q.requestAudioFocus(null, 3, 2);
    }

    public void q() {
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.O;
            if (audioFocusRequest != null) {
                this.Q.abandonAudioFocusRequest(audioFocusRequest);
                return;
            }
            return;
        }
        this.Q.abandonAudioFocus(null);
    }

    public void s() {
        if (!this.aj && !r()) {
            if (this.ah == null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationY", K, 0.0f);
                this.ah = ofFloat;
                ofFloat.addListener(new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel.2
                    @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        VoiceMsgInputPanel.this.aj = false;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        VoiceMsgInputPanel.this.setVisibility(0);
                    }
                });
                this.ah.setDuration(250L);
            }
            this.aj = true;
            this.ah.start();
        }
    }

    public boolean v() {
        ag agVar = this.N;
        if (agVar != null) {
            return agVar.f();
        }
        return false;
    }

    public void w() {
        ag agVar = this.N;
        if (agVar != null) {
            agVar.a();
        }
    }

    public void x() {
        ag agVar = this.N;
        if (agVar != null) {
            agVar.e();
        }
    }

    public void y(boolean z) {
        Boolean bool = this.af;
        if (bool == null || com.xunmeng.pinduoduo.aop_defensor.p.g(bool) != z) {
            this.af = Boolean.valueOf(z);
            a aVar = this.ac;
            if (aVar != null) {
                aVar.showPlayMethodTip(z);
            }
        }
    }

    public void z(final boolean z) {
        Boolean bool = this.ag;
        if (bool == null || com.xunmeng.pinduoduo.aop_defensor.p.g(bool) != z) {
            this.ag = Boolean.valueOf(z);
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.Q, new com.xunmeng.pinduoduo.chat.api.foundation.c(z) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ac

                /* renamed from: a  reason: collision with root package name */
                private final boolean f9809a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    VoiceMsgInputPanel.D(this.f9809a, (AudioManager) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9809a = z;
                }
            });
        }
    }

    public VoiceMsgInputPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = 0;
        this.af = null;
        this.ag = null;
        this.ar = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.w

            /* renamed from: a  reason: collision with root package name */
            private final VoiceMsgInputPanel f9852a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9852a.J();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9852a = this;
            }
        };
    }

    private void as() {
        this.ak = (TextView) findViewById(R.id.pdd_res_0x7f091916);
        this.al = (VoiceMsgVolumeView) findViewById(R.id.pdd_res_0x7f090ceb);
        this.am = (VoiceMsgVolumeView) findViewById(R.id.pdd_res_0x7f091386);
        this.an = (ImageView) findViewById(R.id.pdd_res_0x7f090ae4);
        this.al.setLeftDirection(true);
        this.am.setLeftDirection(false);
    }

    private void ax() {
        int i;
        long currentTimeMillis = System.currentTimeMillis() - this.L;
        if (this.ab != null && !TextUtils.isEmpty(this.aa) && currentTimeMillis > 1000) {
            int i2 = (int) (currentTimeMillis / 1000);
            if (i2 == 0) {
                i2 = 1;
            }
            if (i2 > 60) {
                i = 60;
            } else {
                i = i2;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072U6", "0");
            VoiceMsgMessage.sendVoiceMsgMessage(this.aa, i, getAudioSize(), this.ab.identifier, this.ab.selfUserId, this.ab.uid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: az */
    public void J() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("VoiceMsgInputPanel#count", this.ar, 1000L);
        int i = this.ap;
        if (i <= 10 && i > 0) {
            this.aq = true;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, com.xunmeng.pinduoduo.aop_defensor.h.h("%d秒后停止录制", Integer.valueOf(i)));
        } else if (i == 0) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.ar);
            aA();
        }
        this.ap--;
    }

    private Activity getActivity() {
        if (getContext() instanceof Activity) {
            return (Activity) getContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F() {
        this.L = System.currentTimeMillis();
        this.M.e();
        this.al.setVisibility(0);
        this.am.setVisibility(0);
        this.ap = 60;
        J();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean G(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!this.W) {
                if (PmmCheckPermission.needRequestPermissionPmm((Activity) getContext(), "com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel", "lambda$initListener$1$VoiceMsgInputPanel", "android.permission.RECORD_AUDIO")) {
                    PmmRequestPermission.requestPermissionsWithScenePmm(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel.1
                        @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                        public void onFailedCallBack() {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00072U3", "0");
                        }

                        @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                        public void onSuccessCallBack() {
                        }
                    }, 2, getActivity(), null, "com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel", "lambda$initListener$1$VoiceMsgInputPanel", "android.permission.RECORD_AUDIO");
                } else {
                    au();
                }
            }
        } else if (action == 2) {
            if (this.W && this.M.c()) {
                if (motionEvent.getRawY() < getTop()) {
                    this.U = true;
                    if (!this.aq) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, "松开取消");
                    }
                    if (this.N == null) {
                        this.N = new ag(getContext(), true);
                    }
                    this.N.b(this);
                } else {
                    this.U = false;
                    if (!this.aq) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, "松开发送，上滑取消");
                    }
                    ag agVar = this.N;
                    if (agVar != null) {
                        agVar.a();
                    }
                }
            }
        } else if (action == 1 && this.W) {
            this.aq = false;
            this.W = false;
            ay();
            q();
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.ar);
            if (this.M.c()) {
                if (this.U) {
                    ag agVar2 = this.N;
                    if (agVar2 != null) {
                        agVar2.a();
                    }
                    this.M.f();
                    aw();
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072UF", "0");
                } else if (System.currentTimeMillis() - this.L < 1000) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072UG", "0");
                    this.M.f();
                    if (this.N == null) {
                        this.N = new ag(getContext(), true);
                    }
                    this.N.c(this);
                    aw();
                } else {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("VoiceMsgInputPanel#initListener", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.x

                        /* renamed from: a  reason: collision with root package name */
                        private final VoiceMsgInputPanel f9853a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f9853a.H();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9853a = this;
                        }
                    }, 200L);
                    ag agVar3 = this.N;
                    if (agVar3 != null) {
                        agVar3.a();
                    }
                }
            } else {
                ag agVar4 = this.N;
                if (agVar4 != null) {
                    agVar4.a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        as();
        av();
        at();
        this.Q = (AudioManager) com.xunmeng.pinduoduo.aop_defensor.l.P(getContext(), "audio");
        SensorManager sensorManager = (SensorManager) com.xunmeng.pinduoduo.aop_defensor.l.P(getContext(), "sensor");
        this.R = sensorManager;
        this.S = com.xunmeng.pinduoduo.sensitive_api.p.a(sensorManager, 8, "com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel");
        this.T = (PowerManager) com.xunmeng.pinduoduo.aop_defensor.l.P(getContext(), "power");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(sensorEvent).g(ae.f9811a).g(af.f9812a).c(Integer.MIN_VALUE));
        Sensor sensor = this.S;
        if (sensor != null && sensor.getType() == b) {
            float maximumRange = this.S.getMaximumRange();
            float d = com.xunmeng.pinduoduo.aop_defensor.l.d(sensorEvent.values, 0);
            if (this.ao == null) {
                this.ao = Float.valueOf(d);
            }
            MultiMediaStatusEntity o = com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().o(this.ad, 65);
            if (o != null && o.getMultiMediaStatus() == 6) {
                if (com.xunmeng.pinduoduo.aop_defensor.p.d(this.ao) < maximumRange && d >= maximumRange) {
                    aD(false);
                    PLog.logI("VoiceMsgRecordingButton", "play last audio by loudspeaker, sensor maximum range: " + this.S.getMaximumRange() + ", last range: " + this.ao + ", current range: " + d, "0");
                } else if (com.xunmeng.pinduoduo.aop_defensor.p.d(this.ao) >= maximumRange && d < maximumRange) {
                    aD(true);
                    PLog.logI("VoiceMsgRecordingButton", "play last audio by earphone, sensor maximum range: " + this.S.getMaximumRange() + ", last range: " + this.ao + ", current range: " + d, "0");
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.p.d(this.ao) != d) {
                this.ao = Float.valueOf(d);
            }
        }
    }

    public boolean r() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void t(int i) {
        o();
        if (i <= 0) {
            this.aj = false;
            setVisibility(8);
            clearAnimation();
        } else if (!this.aj && r()) {
            if (this.ai == null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationY", 0.0f, K);
                this.ai = ofFloat;
                ofFloat.setDuration(i);
                this.ai.addListener(new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel.3
                    @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        VoiceMsgInputPanel.this.aj = false;
                        VoiceMsgInputPanel.this.setVisibility(8);
                    }
                });
            }
            this.aj = true;
            this.ai.start();
        }
    }

    public void u(Event event) {
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().b) {
            this.ad = null;
            return;
        }
        this.ad = (Message) event.object;
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().c == 1 && getCurrentMusicVolume() <= 0) {
            if (this.N == null) {
                this.N = new ag(getContext(), true);
            }
            this.N.d(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a
    public void c(boolean z, boolean z2, String str) {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a
    public void e(String str) {
        this.aa = str;
    }

    public void setCallback(a aVar) {
        this.ac = aVar;
    }

    public void setMsgPageProps(MsgPageProps msgPageProps) {
        this.ab = msgPageProps;
    }

    private void aE() {
    }

    public void A() {
    }
}
