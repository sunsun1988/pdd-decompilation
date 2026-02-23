package com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.a;
import com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.rich.emoji.i;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a {
    public FrameLayout g;
    public BottomBoardContainer.a h;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.a$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements i.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ImageView f9163a;
        final /* synthetic */ LinearLayout b;
        final /* synthetic */ Context c;
        final /* synthetic */ RelativeLayout d;

        AnonymousClass2(ImageView imageView, LinearLayout linearLayout, Context context, RelativeLayout relativeLayout) {
            this.f9163a = imageView;
            this.b = linearLayout;
            this.c = context;
            this.d = relativeLayout;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void h(ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout) {
            com.xunmeng.pinduoduo.chat.chatBiz.view.utils.b.b(imageView);
            linearLayout.setVisibility(8);
            relativeLayout.setVisibility(0);
        }

        @Override // com.xunmeng.pinduoduo.rich.emoji.i.b
        public void f() {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Chat;
            final ImageView imageView = this.f9163a;
            final LinearLayout linearLayout = this.b;
            final Context context = this.c;
            threadPool.uiTask(threadBiz, "EmojiEmotionView onUpdateSuccess", new Runnable(this, imageView, linearLayout, context) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.c

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass2 f9165a;
                private final ImageView b;
                private final LinearLayout c;
                private final Context d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f9165a.i(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9165a = this;
                    this.b = imageView;
                    this.c = linearLayout;
                    this.d = context;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.rich.emoji.i.b
        public void g() {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Chat;
            final ImageView imageView = this.f9163a;
            final LinearLayout linearLayout = this.b;
            final RelativeLayout relativeLayout = this.d;
            threadPool.uiTask(threadBiz, "EmojiEmotionView onUpdateError", new Runnable(imageView, linearLayout, relativeLayout) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.d

                /* renamed from: a  reason: collision with root package name */
                private final ImageView f9166a;
                private final LinearLayout b;
                private final RelativeLayout c;

                @Override // java.lang.Runnable
                public void run() {
                    a.AnonymousClass2.h(this.f9166a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9166a = imageView;
                    this.b = linearLayout;
                    this.c = relativeLayout;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i(ImageView imageView, LinearLayout linearLayout, Context context) {
            com.xunmeng.pinduoduo.chat.chatBiz.view.utils.b.b(imageView);
            linearLayout.setVisibility(8);
            a.this.g.addView(a.this.j(context));
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a
    public View b(Context context) {
        this.g = new FrameLayout(context);
        if (i.g()) {
            this.g.addView(j(context));
        } else {
            this.g.addView(l(context));
        }
        return this.g;
    }

    public View j(final Context context) {
        BottomBoardContainer bottomBoardContainer = new BottomBoardContainer(context);
        bottomBoardContainer.setBackgroundColor(f9161a);
        bottomBoardContainer.setEmojiIconClickListener(new BottomBoardContainer.a() { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.a.1
            @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
            public void F(String str) {
                if (a.this.h != null) {
                    a.this.h.F(str);
                    NewEventTrackerUtils.with(context).pageElSn(2086170).click().track();
                }
            }

            @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
            public void G() {
                if (a.this.h != null) {
                    a.this.h.G();
                }
            }
        });
        return bottomBoardContainer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(RelativeLayout relativeLayout, LinearLayout linearLayout, ImageView imageView, Context context, View view) {
        relativeLayout.setVisibility(8);
        linearLayout.setVisibility(0);
        com.xunmeng.pinduoduo.chat.chatBiz.view.utils.b.a(imageView, R.anim.pdd_res_0x7f01002c);
        i.n(new AnonymousClass2(imageView, linearLayout, context, relativeLayout));
    }

    public static a i() {
        boolean z;
        if (!i.g() && com.xunmeng.pinduoduo.chat.sync.b.c.a("comp_downgrade", "emoji_emotion")) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new a();
        }
        return null;
    }

    private View l(final Context context) {
        View N = l.N(context, R.layout.pdd_res_0x7f0c014e, null);
        final RelativeLayout relativeLayout = (RelativeLayout) N.findViewById(R.id.pdd_res_0x7f09140c);
        final LinearLayout linearLayout = (LinearLayout) N.findViewById(R.id.pdd_res_0x7f0913e3);
        TextView textView = (TextView) N.findViewById(R.id.pdd_res_0x7f091ad9);
        final ImageView imageView = (ImageView) N.findViewById(R.id.pdd_res_0x7f090b19);
        relativeLayout.setVisibility(0);
        linearLayout.setVisibility(8);
        l.O((TextView) N.findViewById(R.id.pdd_res_0x7f091ada), "表情加载失败");
        l.O((TextView) N.findViewById(R.id.pdd_res_0x7f09195d), "正在加载表情");
        l.O(textView, ImString.get(R.string.app_chat_reload_emotion));
        v.e(textView, context.getResources().getColor(R.color.pdd_res_0x7f0600c8), ScreenUtil.dip2px(4.0f));
        textView.setOnClickListener(new View.OnClickListener(this, relativeLayout, linearLayout, imageView, context) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f9164a;
            private final RelativeLayout b;
            private final LinearLayout c;
            private final ImageView d;
            private final Context e;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f9164a.k(this.b, this.c, this.d, this.e, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9164a = this;
                this.b = relativeLayout;
                this.c = linearLayout;
                this.d = imageView;
                this.e = context;
            }
        });
        return N;
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a
    public Object c() {
        return Integer.valueOf((int) R.drawable.pdd_res_0x7f070172);
    }

    private a() {
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a
    public int d() {
        return 1;
    }
}
