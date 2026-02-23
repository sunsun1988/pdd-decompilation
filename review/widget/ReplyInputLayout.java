package com.xunmeng.pinduoduo.review.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.review.a.aq;
import com.xunmeng.pinduoduo.review.utils.h;
import com.xunmeng.pinduoduo.review.utils.j;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.rich.emoji.EmojiEntity;
import com.xunmeng.pinduoduo.rich.emoji.i;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ReplyInputLayout extends LinearLayout implements TextWatcher, View.OnClickListener, View.OnTouchListener, aq.a, BottomBoardContainer.a {
    private static final int J = ScreenUtil.dip2px(100.0f);
    private static final int K = ScreenUtil.dip2px(240.0f);
    private Rect E;
    private int H;
    private int I;
    private IconSVGView L;
    private EditText M;
    private BottomBoardContainer N;
    private a O;
    private RecyclerView P;
    private View Q;
    private String R;
    private int S;
    private boolean T;
    private ViewTreeObserver.OnGlobalLayoutListener U;
    private ImpressionTracker V;
    private aq W;
    private int aa;
    private boolean ab;
    private String ac;
    private String ad;
    private int ae;
    private int af;
    private Window ag;
    public int c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void d();

        void e(String str, int i);

        void f(int i, String str);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.af = i + i3;
    }

    public void n(boolean z, String str, String str2, String str3) {
        int i;
        String format;
        EditText editText;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        this.S = i;
        if (z) {
            this.c = 1;
            this.L.setText(ImString.getString((int) R.string.app_review_reply_emoji_show));
            this.N.setVisibility(0);
        }
        if (!TextUtils.isEmpty(str) && (editText = this.M) != null) {
            editText.getText().insert(this.M.getSelectionStart(), str);
        }
        if (TextUtils.isEmpty(str2)) {
            format = ImString.get(R.string.app_review_reply_input_hint);
        } else {
            format = ImString.format(R.string.app_review_reply_input_hint_reply, str2);
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = format;
        }
        EditText editText2 = this.M;
        if (editText2 != null) {
            editText2.setHint(str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074FV\u0005\u0007%s", "0", Integer.valueOf(this.c));
        com.xunmeng.pinduoduo.review.k.c.c(getContext(), this.R, this.ac, this.ab, this.ad);
        if (this.c != 1) {
            this.S = 1;
            this.c = 1;
            this.L.setText(ImString.getString((int) R.string.app_review_reply_emoji_show));
            this.N.setVisibility(0);
            k();
            return;
        }
        this.S = 2;
        this.c = 0;
        this.L.setText(ImString.getString((int) R.string.app_review_reply_emoji_no_show));
        l();
        f();
    }

    @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
    public void F(String str) {
        EditText editText = this.M;
        if (editText != null && editText.getText() != null) {
            this.M.getText().insert(this.M.getSelectionStart(), str);
        }
    }

    @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
    public void G() {
        EditText editText = this.M;
        if (editText != null) {
            editText.dispatchKeyEvent(new KeyEvent(0, 67));
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null && editable.length() > this.ae) {
            ActivityToastUtil.showActivityToastWithWindow(getContext(), this.ag, ImString.get(R.string.app_review_reply_max_length_tip));
            int q = q(editable, this.ae);
            int i = this.af;
            if (i > q && i <= editable.length()) {
                editable.delete(q, this.af);
            }
        }
    }

    public void d(final View view, Window window) {
        this.ag = window;
        this.U = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.review.widget.ReplyInputLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                boolean z;
                view.getWindowVisibleDisplayFrame(ReplyInputLayout.this.E);
                if (ReplyInputLayout.this.H == 0) {
                    ReplyInputLayout replyInputLayout = ReplyInputLayout.this;
                    replyInputLayout.H = replyInputLayout.E.bottom;
                }
                int i = ReplyInputLayout.this.I - ReplyInputLayout.this.E.bottom;
                if (i > ReplyInputLayout.J) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int max = Math.max(Math.max(i, ReplyInputLayout.this.H - ReplyInputLayout.this.E.bottom), ReplyInputLayout.K);
                    if (ReplyInputLayout.this.S == 2) {
                        ReplyInputLayout.this.S = 0;
                    }
                    ReplyInputLayout.this.T = true;
                    if (j.a().b() != max) {
                        j.a().c(max);
                        ReplyInputLayout.this.setPanelHeight(max);
                    }
                } else if (ReplyInputLayout.this.T) {
                    if (ReplyInputLayout.this.S == 1) {
                        ReplyInputLayout.this.S = 0;
                    } else if (ReplyInputLayout.this.c != 1 && ReplyInputLayout.this.S == 0 && ReplyInputLayout.this.O != null) {
                        ReplyInputLayout.this.O.d();
                    }
                }
            }
        };
        view.getViewTreeObserver().addOnGlobalLayoutListener(this.U);
    }

    public void e() {
        this.L.setText(ImString.getString((int) R.string.app_review_reply_emoji_no_show));
        f();
    }

    public void g() {
        EditText editText = this.M;
        if (editText != null) {
            editText.setText(com.pushsdk.a.d);
        }
    }

    public String getContent() {
        EditText editText = this.M;
        if (editText == null) {
            return com.pushsdk.a.d;
        }
        Editable text = editText.getText();
        if (TextUtils.isEmpty(text)) {
            return com.pushsdk.a.d;
        }
        return text.toString();
    }

    public void h() {
        ImpressionTracker impressionTracker = this.V;
        if (impressionTracker != null) {
            impressionTracker.stopTracking();
        }
    }

    public void i() {
        EditText editText = this.M;
        if (editText != null) {
            editText.requestFocus();
        }
    }

    public void j(boolean z, String str) {
        this.ab = z;
        this.ac = str;
    }

    public void m(List<String> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            this.aa = z ? 1 : 0;
            aq aqVar = new aq(list, z);
            this.W = aqVar;
            aqVar.f19720a = this;
            this.P.setVisibility(0);
            this.P.setAdapter(this.W);
            RecyclerView recyclerView = this.P;
            aq aqVar2 = this.W;
            this.V = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, aqVar2, aqVar2));
            return;
        }
        this.P.setVisibility(8);
    }

    public boolean o() {
        if (this.c != 1) {
            return true;
        }
        return false;
    }

    public void p(View view) {
        if (this.U != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.U);
            } else {
                view.getViewTreeObserver().removeGlobalOnLayoutListener(this.U);
            }
        }
    }

    public int q(Editable editable, int i) {
        int i2;
        int length = (this.af - editable.length()) + i;
        List<EmojiEntity.Emoji> b = i.b();
        if (b == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Fe", "0");
            return length;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = length; i3 < editable.length() && i3 < length + 10; i3++) {
            char charAt = editable.charAt(i3);
            sb.append(charAt);
            if (charAt == ']' || charAt == '[') {
                break;
            }
        }
        int i4 = length - 1;
        while (true) {
            if (i4 < 0 || i4 < length - 10) {
                break;
            }
            char charAt2 = editable.charAt(i4);
            sb.insert(0, charAt2);
            if (charAt2 == '[' || charAt2 == ']') {
                break;
            }
            i4--;
        }
        String sb2 = sb.toString();
        Logger.logI("ReplyInputLayout", "emo is %s", "0", sb2);
        if (l.m(sb2) >= 2 && sb2.charAt(0) == '[' && sb2.charAt(l.m(sb2) - 1) == ']') {
            String b2 = com.xunmeng.pinduoduo.aop_defensor.i.b(sb2, 1, l.m(sb2) - 1);
            for (i2 = 0; i2 < l.u(b); i2++) {
                if (TextUtils.equals(b2, ((EmojiEntity.Emoji) l.y(b, i2)).desc)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074FU", "0");
                    return i4;
                }
            }
            return length;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074FP", "0");
        return length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        BottomBoardContainer bottomBoardContainer = this.N;
        if (bottomBoardContainer != null) {
            bottomBoardContainer.setVisibility(4);
        }
        this.c = 0;
    }

    public void setPanelHeight(int i) {
        this.N.setBordContainerHeight(i);
        requestLayout();
    }

    public ReplyInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.E = new Rect();
        this.I = (int) ScreenUtil.getScreenHeight();
        this.c = -1;
        this.S = 0;
        this.T = false;
        this.aa = 1;
        this.ae = CommandConfig.VIDEO_DUMP;
    }

    public ReplyInputLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.E = new Rect();
        this.I = (int) ScreenUtil.getScreenHeight();
        this.c = -1;
        this.S = 0;
        this.T = false;
        this.aa = 1;
        this.ae = CommandConfig.VIDEO_DUMP;
    }

    private void ah() {
        BottomBoardContainer bottomBoardContainer = (BottomBoardContainer) findViewById(R.id.pdd_res_0x7f09034e);
        this.N = bottomBoardContainer;
        bottomBoardContainer.setEmojiIconClickListener(this);
        int b = j.a().b();
        if (b != 0) {
            setPanelHeight(b);
        }
        this.L = (IconSVGView) findViewById(R.id.pdd_res_0x7f090a64);
        this.M = (EditText) findViewById(R.id.pdd_res_0x7f090624);
        this.P = (RecyclerView) findViewById(R.id.pdd_res_0x7f0912ed);
        this.Q = findViewById(R.id.pdd_res_0x7f090378);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        int i = 0;
        linearLayoutManager.setOrientation(0);
        this.P.setLayoutManager(linearLayoutManager);
        EditText editText = this.M;
        if (editText != null) {
            editText.setOnTouchListener(this);
            this.M.addTextChangedListener(this);
        }
        this.Q.setOnClickListener(this);
        IconSVGView iconSVGView = this.L;
        if (!i.g()) {
            i = 8;
        }
        iconSVGView.setVisibility(i);
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.review.widget.f

            /* renamed from: a  reason: collision with root package name */
            private final ReplyInputLayout f19917a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19917a.s(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19917a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.review.a.aq.a
    public void a(String str, int i) {
        a aVar;
        com.xunmeng.pinduoduo.review.k.c.b(getContext(), i, this.R, this.ad);
        EditText editText = this.M;
        if (editText != null && editText.getText() != null) {
            this.M.getText().insert(this.M.getSelectionStart(), str);
        }
        if (com.xunmeng.pinduoduo.review.c.a.r() && (aVar = this.O) != null) {
            aVar.f(i, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.review.a.aq.a
    public void b(int i) {
        com.xunmeng.pinduoduo.review.k.c.a(getContext(), i, this.R, this.ad);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            a aVar = this.O;
            if (aVar != null) {
                aVar.d();
                return true;
            }
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    public void f() {
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Goods, "ReplyInputLayout#dismissPanelDelay", new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.widget.g

            /* renamed from: a  reason: collision with root package name */
            private final ReplyInputLayout f19918a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19918a.r();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19918a = this;
            }
        }, com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.apollo.a.l().y("timeline.moments_hide_panel_internal", "200"), CommandConfig.VIDEO_DUMP));
    }

    public void k() {
        v.a(getContext(), this.M);
    }

    public void l() {
        v.b(getContext(), this.M);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImpressionTracker impressionTracker = this.V;
        if (impressionTracker != null) {
            impressionTracker.startTracking();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if (!aa.a() && this.M != null) {
            com.xunmeng.pinduoduo.review.k.c.d(getContext(), this.R, this.ad);
            Editable text = this.M.getText();
            if (text != null && !TextUtils.isEmpty(text) && h.c(text.toString())) {
                if (view == this.Q && (aVar = this.O) != null) {
                    aVar.e(this.M.getText().toString(), this.aa);
                    return;
                }
                return;
            }
            ActivityToastUtil.showActivityToastWithWindow(getContext(), this.ag, ImString.get(R.string.app_review_reply_input_empty));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImpressionTracker impressionTracker = this.V;
        if (impressionTracker != null) {
            impressionTracker.stopTracking();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ah();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && this.c == 1) {
            e();
            return false;
        }
        return false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void setOnResizeListener(a aVar) {
        this.O = aVar;
    }

    public void setPageSn(String str) {
        this.ad = str;
    }

    public void setReviewId(String str) {
        this.R = str;
    }
}
