package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent;

import android.app.Activity;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Vibrator;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.chatBiz.a.l;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ChatVoiceInputPanel;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ab;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatVoiceInputPanel extends ConstraintLayout {
    private AudioManager U;
    private AudioFocusRequest V;
    private AudioAttributes W;
    private com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b aa;
    private TextView ab;
    private ImageView ac;
    private View ad;
    private TextView ae;
    private TextView af;
    private com.xunmeng.pinduoduo.chat.foundation.baseComponent.e ag;
    private boolean ah;
    private boolean ai;
    private boolean aj;
    private boolean ak;
    private String al;
    private String am;
    private String an;
    private Runnable ao;
    private final Runnable ap;
    private boolean aq;
    private final Runnable ar;
    private int as;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ChatVoiceInputPanel$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a {
        AnonymousClass2() {
        }

        @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a
        public void d(final double d) {
            if (ChatVoiceInputPanel.this.ah) {
                ChatVoiceInputPanel.this.post(new Runnable(this, d) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.t

                    /* renamed from: a  reason: collision with root package name */
                    private final ChatVoiceInputPanel.AnonymousClass2 f9851a;
                    private final double b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f9851a.f(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9851a = this;
                        this.b = d;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(double d) {
            ChatVoiceInputPanel.this.setVoiceBtnBgScaleByVolume(d);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(String str, boolean z, boolean z2) {
            if (ChatVoiceInputPanel.this.r() && !ChatVoiceInputPanel.this.ai) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        ChatVoiceInputPanel.this.am = str;
                        if (!ChatVoiceInputPanel.this.aq && !ChatVoiceInputPanel.this.ak) {
                            ChatVoiceInputPanel.this.T();
                        }
                    }
                    if (z) {
                        ChatVoiceInputPanel.this.aj = false;
                        ChatVoiceInputPanel.this.aq = false;
                        ChatVoiceInputPanel.this.as = 0;
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(ChatVoiceInputPanel.this.ar);
                        ChatVoiceInputPanel chatVoiceInputPanel = ChatVoiceInputPanel.this;
                        ChatVoiceInputPanel.M(chatVoiceInputPanel, chatVoiceInputPanel.am);
                        ChatVoiceInputPanel.this.am = com.pushsdk.a.d;
                        ChatVoiceInputPanel.this.aD();
                        ChatVoiceInputPanel.this.aG();
                    } else if (z2) {
                        ChatVoiceInputPanel chatVoiceInputPanel2 = ChatVoiceInputPanel.this;
                        ChatVoiceInputPanel.M(chatVoiceInputPanel2, chatVoiceInputPanel2.am);
                        ChatVoiceInputPanel.this.am = com.pushsdk.a.d;
                    }
                } catch (Exception e) {
                    PLog.e("ChatVoiceInputPanel", "receive text failed, error message is: ", e);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(boolean z) {
            if (ChatVoiceInputPanel.this.ah) {
                if (z) {
                    ChatVoiceInputPanel.this.ax();
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(ChatVoiceInputPanel.this.ab, "准备失败，请重试");
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a
        public void b(final boolean z) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("ChatVoiceInputPanel#notifyPrepareResult", new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.r

                /* renamed from: a  reason: collision with root package name */
                private final ChatVoiceInputPanel.AnonymousClass2 f9849a;
                private final boolean b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9849a.h(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9849a = this;
                    this.b = z;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a
        public void c(final boolean z, final boolean z2, final String str) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("ChatVoiceInputPanel#onRecognizeResponse", new Runnable(this, str, z, z2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.s

                /* renamed from: a  reason: collision with root package name */
                private final ChatVoiceInputPanel.AnonymousClass2 f9850a;
                private final String b;
                private final boolean c;
                private final boolean d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9850a.g(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9850a = this;
                    this.b = str;
                    this.c = z;
                    this.d = z2;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a
        public void e(String str) {
        }
    }

    private void aE() {
        this.ai = true;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("InputPanelComponent#judgeIsRecordingTooShort", this.ap, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aF */
    public void T() {
        this.aq = true;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("ChatVoiceInputPanel#startSuffixDotAnimation", this.ar, 250L);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.al);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(this.am + getSuffixDot());
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#9C9C9C")), 0, spannableStringBuilder2.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
        spannableStringBuilder.append((CharSequence) this.an);
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.ag;
        if (eVar != null) {
            eVar.handleEvent(Event.obtain("input_panel_set_input_text", spannableStringBuilder));
            this.ag.handleEvent(Event.obtain("input_panel_set_cursor_index", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(this.al) + spannableStringBuilder2.length())));
        }
        aG();
    }

    static /* synthetic */ String M(ChatVoiceInputPanel chatVoiceInputPanel, Object obj) {
        String str = chatVoiceInputPanel.al + obj;
        chatVoiceInputPanel.al = str;
        return str;
    }

    private void aA() {
        if (Build.VERSION.SDK_INT >= 26) {
            if (this.V == null) {
                if (this.W == null) {
                    this.W = new AudioAttributes.Builder().setUsage(1).setContentType(1).build();
                }
                this.V = new AudioFocusRequest.Builder(2).setAudioAttributes(this.W).build();
            }
            this.U.requestAudioFocus(this.V);
            return;
        }
        this.U.requestAudioFocus(null, 3, 2);
    }

    private void aB() {
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.V;
            if (audioFocusRequest != null) {
                this.U.abandonAudioFocusRequest(audioFocusRequest);
                return;
            }
            return;
        }
        this.U.abandonAudioFocus(null);
    }

    private void aC() {
        setVoiceBtnBgScale(1.0f);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ad, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aD() {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.ag;
        if (eVar != null) {
            eVar.handleEvent(Event.obtain("input_panel_set_input_text", new SpannableStringBuilder(this.al + this.am + this.an)));
            this.ag.handleEvent(Event.obtain("input_panel_set_cursor_index", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(this.al) + com.xunmeng.pinduoduo.aop_defensor.l.m(this.am))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aG() {
        if (!this.ah && !this.aj) {
            if (TextUtils.isEmpty(getInputText())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, "按住说话转文字");
                this.ab.setVisibility(0);
                this.ae.setVisibility(8);
                this.af.setVisibility(8);
                return;
            }
            this.ab.setVisibility(8);
            this.ae.setVisibility(0);
            this.af.setVisibility(0);
            NewEventTrackerUtils.with(getContext()).pageElSn(3862361).append("type", 1).impr().track();
            NewEventTrackerUtils.with(getContext()).pageElSn(3862362).append("type", 1).append("asr_message", "asr_message").impr().track();
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, "识别中...");
        this.ab.setVisibility(0);
        this.ae.setVisibility(8);
        this.af.setVisibility(8);
    }

    private void at() {
        this.ac.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.q

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9848a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f9848a.z(view, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9848a = this;
            }
        });
        this.ae.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9804a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f9804a.y(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9804a = this;
            }
        });
        this.af.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9815a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f9815a.x(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9815a = this;
            }
        });
        if (this.aa == null) {
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b bVar = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b(new AnonymousClass2());
            this.aa = bVar;
            bVar.a(0, false, true);
        }
        this.U = (AudioManager) com.xunmeng.pinduoduo.aop_defensor.l.P(getContext(), "audio");
    }

    private void au() {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.ag;
        if (eVar != null) {
            eVar.handleEvent(Event.obtain("input_panel_click_voice_to_word_panel_send", null));
            NewEventTrackerUtils.with(getContext()).pageElSn(3862362).append("type", 1).append("asr_message", "asr_message").click().track();
            p();
        }
    }

    private void av() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ad, 0);
        aA();
        this.ak = false;
        this.ah = true;
        aG();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, "准备中...");
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ChatVoiceInputPanel#onVoiceBtnPressed", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.c

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9834a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9834a.S();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9834a = this;
            }
        });
        getTextStatus();
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b bVar = this.aa;
        if (bVar != null) {
            if (bVar.c()) {
                ax();
            } else {
                this.aa.d();
            }
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.ao);
        NewEventTrackerUtils.with(getContext()).pageElSn(3862359).append("type", 1).click().track();
    }

    private void aw() {
        if (!this.ah) {
            return;
        }
        this.ab.setVisibility(8);
        this.ah = false;
        aC();
        ay();
        aG();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.ap);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("ChatVoiceInputPanel#onVoiceBtnReleased", this.ao, 4000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, "识别中...");
        if (this.aa != null) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ChatVoiceInputPanel#startAudioRecord", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.d

                /* renamed from: a  reason: collision with root package name */
                private final ChatVoiceInputPanel f9835a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9835a.w();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9835a = this;
                }
            });
        }
        aE();
        com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 59, 1);
    }

    private void ay() {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b bVar = this.aa;
        if (bVar != null && bVar.c()) {
            if (this.ai) {
                ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ChatVoiceInputPanel#pauseAudioRecord", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.e

                    /* renamed from: a  reason: collision with root package name */
                    private final ChatVoiceInputPanel f9836a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f9836a.v();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9836a = this;
                    }
                });
                aB();
                ToastUtil.showCustomToast("说话时间太短");
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072TN", "0");
                return;
            }
            this.aj = true;
            if (!this.aq && !this.ak) {
                T();
            }
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("ChatVoiceInputPanel#pauseAudioRecord", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.f

                /* renamed from: a  reason: collision with root package name */
                private final ChatVoiceInputPanel f9837a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9837a.t();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9837a = this;
                }
            }, 600L);
        }
    }

    private int getCursorEndIndex() {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.ag;
        if (eVar instanceof u) {
            return ((u) eVar).getCursorEndIndex();
        }
        return 0;
    }

    private int getCursorStartIndex() {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.ag;
        if (eVar instanceof u) {
            return ((u) eVar).getCursorStartIndex();
        }
        return 0;
    }

    private int getDotCount() {
        if (this.as > 3) {
            this.as = 0;
        }
        int i = this.as;
        this.as = i + 1;
        return i;
    }

    private String getInputText() {
        com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar = this.ag;
        if (eVar instanceof u) {
            return ((u) eVar).getInputText();
        }
        return com.pushsdk.a.d;
    }

    private void setVoiceBtnBgScale(float f) {
        this.ad.setScaleX(f);
        this.ad.setScaleY(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A() {
        if (!this.ah) {
            o();
        }
    }

    public void n(String str, String str2) {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b bVar = this.aa;
        if (bVar != null) {
            bVar.b(str, str2);
        }
    }

    public void o() {
        if (this.aj) {
            this.al += this.am;
            this.am = com.pushsdk.a.d;
            aD();
        }
        this.am = com.pushsdk.a.d;
        this.an = com.pushsdk.a.d;
        this.al = com.pushsdk.a.d;
        this.ah = false;
        this.ai = false;
        this.aj = false;
        this.aq = false;
        this.ak = true;
        this.as = 0;
        aG();
        aB();
        aC();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.ar);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.ap);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.ao);
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b bVar = this.aa;
        if (bVar != null) {
            bVar.g();
        }
    }

    public void p() {
        this.al = com.pushsdk.a.d;
        this.am = com.pushsdk.a.d;
        this.an = com.pushsdk.a.d;
        aD();
        aG();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s() {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.b bVar = this.aa;
        if (bVar != null && bVar.c() && this.ah) {
            this.ai = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t() {
        if (this.aa != null) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ChatVoiceInputPanel#pauseAudioRecord", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.g

                /* renamed from: a  reason: collision with root package name */
                private final ChatVoiceInputPanel f9838a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9838a.u();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9838a = this;
                }
            });
        }
        aB();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.aa, h.f9839a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.aa, i.f9840a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.aa, j.f9841a);
    }

    public ChatVoiceInputPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.al = com.pushsdk.a.d;
        this.am = com.pushsdk.a.d;
        this.an = com.pushsdk.a.d;
        this.ao = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.k

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9842a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9842a.A();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9842a = this;
            }
        };
        this.ap = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.l

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9843a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9843a.s();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9843a = this;
            }
        };
        this.ar = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.m

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9844a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9844a.T();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9844a = this;
            }
        };
        this.as = 0;
    }

    public ChatVoiceInputPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.al = com.pushsdk.a.d;
        this.am = com.pushsdk.a.d;
        this.an = com.pushsdk.a.d;
        this.ao = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.n

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9845a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9845a.A();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9845a = this;
            }
        };
        this.ap = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.o

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9846a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9846a.s();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9846a = this;
            }
        };
        this.ar = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.p

            /* renamed from: a  reason: collision with root package name */
            private final ChatVoiceInputPanel f9847a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9847a.T();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9847a = this;
            }
        };
        this.as = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: az */
    public void S() {
        try {
            Vibrator vibrator = (Vibrator) NewBaseApplication.getContext().getSystemService("vibrator");
            if (vibrator != null) {
                com.xunmeng.pinduoduo.sensitive_api.o.a.c(vibrator, new long[]{0, 80}, -1, "com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ChatVoiceInputPanel");
            }
        } catch (Throwable th) {
            PLog.e("ChatVoiceInputPanel", "vibrate ", th);
        }
    }

    private Activity getActivity() {
        if (getContext() instanceof Activity) {
            return (Activity) getContext();
        }
        return null;
    }

    private String getSuffixDot() {
        int dotCount = getDotCount();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < dotCount; i++) {
            sb.append(".");
        }
        return sb.toString();
    }

    private void getTextStatus() {
        String inputText = getInputText();
        if (TextUtils.isEmpty(inputText)) {
            this.an = com.pushsdk.a.d;
            this.al = com.pushsdk.a.d;
        } else {
            int cursorStartIndex = getCursorStartIndex();
            int cursorEndIndex = getCursorEndIndex();
            if (cursorStartIndex >= 0 && cursorStartIndex <= com.xunmeng.pinduoduo.aop_defensor.l.m(inputText)) {
                this.al = com.xunmeng.pinduoduo.aop_defensor.i.b(inputText, 0, cursorStartIndex);
            } else {
                this.al = inputText;
            }
            if (cursorEndIndex >= 0 && cursorEndIndex <= com.xunmeng.pinduoduo.aop_defensor.l.m(inputText)) {
                this.an = com.xunmeng.pinduoduo.aop_defensor.i.a(inputText, cursorEndIndex);
            } else {
                this.an = com.pushsdk.a.d;
            }
        }
        this.am = com.pushsdk.a.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.ab = (TextView) findViewById(R.id.pdd_res_0x7f091e4c);
        this.ac = (ImageView) findViewById(R.id.pdd_res_0x7f091e4a);
        this.ad = findViewById(R.id.pdd_res_0x7f091e4b);
        this.ae = (TextView) findViewById(R.id.pdd_res_0x7f090138);
        this.af = (TextView) findViewById(R.id.pdd_res_0x7f090139);
        at();
    }

    public boolean r() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(View view) {
        p();
        NewEventTrackerUtils.with(getContext()).pageElSn(3862361).append("type", 1).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean z(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!com.aimi.android.common.util.j.l(getContext())) {
                ToastUtil.showCustomToast("请检查网络连接");
                return true;
            } else if (this.aj) {
                return true;
            } else {
                if (PmmCheckPermission.needRequestPermissionPmm((Activity) getContext(), "com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ChatVoiceInputPanel", "lambda$initListener$1$ChatVoiceInputPanel", "android.permission.RECORD_AUDIO")) {
                    com.xunmeng.pinduoduo.chat.chatBiz.a.l.a((Activity) getContext(), new l.b() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ChatVoiceInputPanel.1
                        @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.l.b
                        public void d(int i, String... strArr) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00072TE", "0");
                            Context context = ChatVoiceInputPanel.this.getContext();
                            if (context == null) {
                                return;
                            }
                            new ab.b(context).h();
                        }

                        @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.l.b
                        public void c() {
                        }
                    }, new l.a(2, false, "android.permission.RECORD_AUDIO"));
                } else {
                    av();
                }
            }
        } else if (action != 1 || this.aj) {
            return true;
        } else {
            aw();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVoiceBtnBgScaleByVolume(double d) {
        float f;
        if (d < 33.0d) {
            f = 1.0f;
        } else if (d < 38.0d) {
            f = 1.0428572f;
        } else if (d < 43.0d) {
            f = 1.0857143f;
        } else if (d < 48.0d) {
            f = 1.1285714f;
        } else if (d < 53.0d) {
            f = 1.1714286f;
        } else if (d < 58.0d) {
            f = 1.2142857f;
        } else if (d < 63.0d) {
            f = 1.2571429f;
        } else {
            f = 1.3f;
        }
        setVoiceBtnBgScale(f);
    }

    public void setMallChatEventHandler(com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar) {
        this.ag = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(View view) {
        au();
    }

    public void q() {
        aG();
    }
}
