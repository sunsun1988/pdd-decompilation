package com.xunmeng.pinduoduo.chat.timeline.video;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.clip.impl.ClipConstraintLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.utils.ac;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MessageFlowProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MomentsChatVideoInfoEntity;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MultiMediaStatusEntity;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoInfoEntity;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends BaseShareViewHolder {
    private Context L;
    private final int M = 60000;
    private int N;
    private ClipConstraintLayout O;
    private FrameLayout P;
    private ImageView Q;
    private IconSVGView R;
    private View S;
    private TextView T;
    private TextView U;
    private TextView V;
    private TextView W;
    private View X;
    private View Y;

    /* renamed from: a  reason: collision with root package name */
    public MultiMediaStatusEntity f13010a;
    public long b;
    public ImageView c;
    public MessageFlowProps d;
    public Message e;

    private void aj(int i) {
        if (i != 2 && i != 7) {
            if (i == 6) {
                this.R.setVisibility(0);
                this.R.setText(ImString.getString((int) R.string.app_timeline_chat_sound_video_icon_pause));
            } else {
                this.R.setVisibility(8);
            }
        } else {
            this.R.setVisibility(0);
            this.R.setText(ImString.getString((int) R.string.app_timeline_chat_sound_video_icon_ready));
        }
        if (this.r && i != 6) {
            this.R.setAlpha(0.5f);
        } else {
            this.R.setAlpha(1.0f);
        }
    }

    private void Z() {
        this.O.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.chat.timeline.video.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.d != null && a.this.e != null && a.this.f13010a != null) {
                    com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.c.a.a(view, a.this.e, a.this.d, a.this.f13010a, a.this.b);
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000732P", "0");
                }
            }
        });
    }

    private void aa() {
        this.O.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.video.b

            /* renamed from: a  reason: collision with root package name */
            private final a f13014a;

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                return this.f13014a.k(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13014a = this;
            }
        });
    }

    private boolean ab() {
        if (this.N == 0) {
            return true;
        }
        return false;
    }

    private void ac(int i) {
        if (!this.r) {
            this.O.setStrokeColor(201326592);
            this.O.setStrokeWidth(ScreenUtil.dip2px(0.5f));
        } else if (i != 4 && i != 1) {
            if (i == 6) {
                this.O.setStrokeColor(-1);
                this.O.setStrokeWidth(ScreenUtil.dip2px(1.0f));
                return;
            }
            this.O.setStrokeColor(1291845631);
            this.O.setStrokeWidth(ScreenUtil.dip2px(0.5f));
        } else {
            this.O.setStrokeColor(-2085340);
            this.O.setStrokeWidth(ScreenUtil.dip2px(0.5f));
        }
    }

    private int ag(long j) {
        int i;
        final int dip2px = ScreenUtil.dip2px(24.0f);
        int dip2px2 = ScreenUtil.dip2px(40.0f);
        int max = (int) Math.max(dip2px2 + (((ScreenUtil.dip2px(128.0f) - dip2px2) * j) / 60000), ScreenUtil.dip2px(84.0f));
        this.c.getLayoutParams().width = max;
        GlideUtils.Builder override = com.xunmeng.pinduoduo.social.common.util.e.a(this.L).override(max, dip2px);
        if (this.r) {
            i = R.drawable.pdd_res_0x7f070445;
        } else {
            i = R.drawable.pdd_res_0x7f070444;
        }
        override.load(Integer.valueOf(i)).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.chat.timeline.video.a.3
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                int intrinsicHeight;
                if (!(obj instanceof Drawable) || (intrinsicHeight = ((Drawable) obj).getIntrinsicHeight()) == 0) {
                    return false;
                }
                float f = (dip2px * 1.0f) / intrinsicHeight;
                Matrix matrix = new Matrix();
                matrix.setScale(f, f);
                a.this.c.setImageMatrix(matrix);
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        }).into(this.c);
        return max;
    }

    private void ah(int i, int i2) {
        int i3 = -15395562;
        int i4 = -1;
        if (i == 0) {
            l.T(this.X, 0);
            this.W.setVisibility(8);
            this.V.setVisibility(0);
            this.U.setVisibility(0);
            this.V.setTextColor(ai(false));
            l.O(this.V, ImString.getString((int) R.string.app_timeline_chat_progress_text_sending));
            TextView textView = this.U;
            if (this.r) {
                i3 = -1;
            }
            textView.setTextColor(i3);
            TextView textView2 = this.U;
            l.O(textView2, i2 + "%");
        } else if (i == 1) {
            l.T(this.X, 0);
            this.W.setVisibility(0);
            this.V.setVisibility(8);
            this.U.setVisibility(8);
            TextPaint paint = this.W.getPaint();
            if (!this.r) {
                i4 = -2085340;
            }
            paint.setColor(i4);
            l.O(this.W, ImString.getString((int) R.string.app_timeline_chat_progress_text_send_failed));
        } else if (i == 3) {
            l.T(this.X, 0);
            this.W.setVisibility(8);
            this.V.setVisibility(0);
            this.U.setVisibility(0);
            this.V.setTextColor(ai(false));
            l.O(this.V, ImString.getString((int) R.string.app_timeline_chat_progress_text_downloading));
            TextView textView3 = this.U;
            if (this.r) {
                i3 = -1;
            }
            textView3.setTextColor(i3);
            TextView textView4 = this.U;
            l.O(textView4, i2 + "%");
        } else if (i == 4) {
            l.T(this.X, 0);
            this.W.setVisibility(0);
            this.V.setVisibility(0);
            this.U.setVisibility(8);
            TextView textView5 = this.W;
            if (!this.r) {
                i4 = -2085340;
            }
            textView5.setTextColor(i4);
            l.O(this.W, ImString.getString((int) R.string.app_timeline_chat_progress_text_download_failed));
            this.V.setTextColor(ai(true));
            l.O(this.V, ImString.getString((int) R.string.app_timeline_chat_progress_text_download_failed_retry));
        } else if (i == 5) {
            l.T(this.X, 0);
            this.W.setVisibility(0);
            this.V.setVisibility(8);
            this.U.setVisibility(8);
            this.W.setTextColor(ai(true));
            l.O(this.W, ImString.getString((int) R.string.app_timeline_chat_progress_text_download_exception));
        } else {
            l.T(this.X, 8);
        }
    }

    private int ai(boolean z) {
        int i;
        if (z) {
            i = -1278029102;
        } else {
            i = -1277108000;
        }
        if (!this.r) {
            return -15395562;
        }
        return i;
    }

    private void ak(String str, int i, VideoInfoEntity.Preview preview) {
        String url;
        int dip2px = ScreenUtil.dip2px(65.0f);
        if (!TextUtils.isEmpty(preview.getSize().getLocalPath())) {
            url = preview.getSize().getLocalPath();
        } else {
            url = preview.getUrl();
        }
        com.xunmeng.pinduoduo.social.common.util.e.a(this.L).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(url).transform(new com.xunmeng.android_ui.transforms.d(this.L, ScreenUtil.dip2px(4.0f))).diskCacheStrategy(DiskCacheStrategy.ALL).priority(Priority.IMMEDIATE).error(R.drawable.pdd_res_0x7f070442).placeHolder(R.drawable.pdd_res_0x7f070442).override(dip2px, dip2px).centerCrop().dontAnimate().into(this.Q);
        if (this.r && i != 6) {
            this.Q.setAlpha(0.2f);
        } else {
            this.Q.setAlpha(1.0f);
        }
    }

    public static void g(View view, int i) {
        int px2dip;
        if (Build.VERSION.SDK_INT >= 17 && (px2dip = ScreenUtil.px2dip(ScreenUtil.getFullScreenWidth(null))) < 375) {
            int dip2px = i - ScreenUtil.dip2px(375 - px2dip);
            if (view instanceof ConstraintLayout) {
                ((ConstraintLayout) view).setMaxWidth(dip2px);
            }
            if (view instanceof TextView) {
                ((TextView) view).setMaxWidth(dip2px);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(MomentsChatVideoInfoEntity momentsChatVideoInfoEntity, Object obj) {
        if (obj instanceof String) {
            momentsChatVideoInfoEntity.getPreview().getSize().setLocalPath((String) obj);
        }
    }

    public void f(MessageFlowProps messageFlowProps, View view, int i) {
        this.N = i;
        this.d = messageFlowProps;
        this.L = view.getContext();
        this.O = (ClipConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09065b);
        this.Q = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a4a);
        this.R = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f09098d);
        this.S = view.findViewById(R.id.pdd_res_0x7f090c79);
        this.U = (TextView) view.findViewById(R.id.pdd_res_0x7f091a92);
        this.V = (TextView) view.findViewById(R.id.pdd_res_0x7f091bb1);
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f09186a);
        this.X = view.findViewById(R.id.pdd_res_0x7f090f1e);
        this.Y = view.findViewById(R.id.pdd_res_0x7f090f2f);
        this.T = (TextView) view.findViewById(R.id.pdd_res_0x7f091be2);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f091e48);
        this.P = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090768);
        ClipConstraintLayout clipConstraintLayout = this.O;
        g(clipConstraintLayout, clipConstraintLayout.getMaxWidth());
        if (ab()) {
            ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).leftMargin = ScreenUtil.dip2px(5.0f);
            ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).rightMargin = ScreenUtil.dip2px(0.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).leftMargin = ScreenUtil.dip2px(0.0f);
            ((ViewGroup.MarginLayoutParams) this.O.getLayoutParams()).rightMargin = ScreenUtil.dip2px(5.0f);
        }
        Z();
    }

    public void h() {
        this.f13010a.getMultiMediaStatus();
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().k(p.c(this.e.getId()));
        PLog.logI("Pdd.MomentsChatSoundVideoShareViewHolder", "delete sound video msg: " + this.e.getId(), "0");
    }

    public void i(Message message) {
        if (message != null && message.getMessageBody() != null) {
            this.e = message;
            aa();
            final MomentsChatVideoInfoEntity a2 = ac.a(message);
            MultiMediaStatusEntity p = com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().p(message, a2);
            this.f13010a = p;
            if (a2 != null) {
                int multiMediaStatus = p.getMultiMediaStatus();
                if (multiMediaStatus != 0) {
                    if (multiMediaStatus != 101) {
                        if (multiMediaStatus == 102) {
                            this.f13010a.setMultiMediaStatus(2);
                        }
                    } else {
                        long mills = TimeStamp.getMills(a2.getExpireTime());
                        if (mills != 0 && mills < p.c(TimeStamp.getRealLocalTime()) && com.xunmeng.pinduoduo.chat.timeline.b.a.b()) {
                            this.f13010a.setMultiMediaStatus(5);
                        } else {
                            this.d.singleEventDispatch.dispatchSingleEvent(Event.obtain("moments_chat_card_video_download", message));
                        }
                    }
                } else if (message.getStatus() == 2) {
                    this.f13010a.setProgress(0);
                    this.f13010a.setMultiMediaStatus(1);
                } else if (message.getStatus() == 1) {
                    if (this.f13010a.getProgress() < 100) {
                        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().l(p.c(message.getId()), 100, 0);
                        if (com.xunmeng.pinduoduo.chat.timeline.b.a.c()) {
                            ad();
                        }
                    } else {
                        this.f13010a.setProgress(0);
                        this.f13010a.setMultiMediaStatus(2);
                    }
                }
                ac(this.f13010a.getMultiMediaStatus());
                m.b.a(l.h(message.getExt(), "msgImgLocalPath")).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(a2) { // from class: com.xunmeng.pinduoduo.chat.timeline.video.c

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsChatVideoInfoEntity f13015a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        a.j(this.f13015a, obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13015a = a2;
                    }
                });
                ak(message.getMsgId(), this.f13010a.getMultiMediaStatus(), a2.getPreview());
                aj(this.f13010a.getMultiMediaStatus());
                ah(this.f13010a.getMultiMediaStatus(), this.f13010a.getProgress());
                long durationMs = a2.getDurationMs();
                if (durationMs <= 0) {
                    durationMs = a2.getDuration() * 1000;
                }
                af(this.f13010a.getMultiMediaStatus(), this.f13010a.getProgress(), durationMs);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean k(View view) {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.c.b(view, w(this.e, this.N), this.q);
        return true;
    }

    private void ad() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("Pdd.MomentsChatSoundVideoShareViewHolder delayRefreshSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.timeline.video.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.f13010a.setProgress(0);
                a.this.f13010a.setMultiMediaStatus(2);
                a aVar = a.this;
                aVar.i(aVar.e);
            }
        }, 200L);
    }

    private long ae(long j) {
        if (j > 60000) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732Q", "0");
            return 60000L;
        } else if (j <= 0) {
            return 1L;
        } else {
            return j;
        }
    }

    private void af(int i, int i2, long j) {
        long ae = ae(j);
        this.b = ae;
        l.T(this.Y, 0);
        this.T.setVisibility(0);
        l.U(this.c, 0);
        this.T.setTextColor(ai(false));
        l.O(this.T, ImString.getString(R.string.app_timeline_chat_progress_ready_time, Integer.valueOf(ac.b(ae))));
        int ag = ((ag(ae) + ScreenUtil.dip2px(107.0f)) * i2) / 1000;
        ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
        if (i != 7 && i != 6) {
            if (i == 2) {
                layoutParams.width = 0;
            } else {
                layoutParams.width = 0;
                l.U(this.c, 8);
                this.T.setVisibility(4);
            }
        } else {
            layoutParams.width = ag;
        }
        this.P.setLayoutParams(layoutParams);
    }
}
