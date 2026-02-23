package com.xunmeng.pinduoduo.comment.b;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u {
    private static final int l = ScreenUtil.dip2px(16.0f);

    /* renamed from: a  reason: collision with root package name */
    public RelativeLayout f13448a;
    public TextView b;
    public IconSVGView c;
    String d = "\\d+";
    Pattern e = Pattern.compile("\\d+");
    private View m;
    private Context n;
    private View o;
    private com.xunmeng.pinduoduo.comment.interfaces.a p;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(com.xunmeng.pinduoduo.comment.interfaces.a aVar, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000737S", "0");
        aVar.E();
    }

    private SpannableStringBuilder q(List<CommentGoodsEntity.Reward.a.C0596a> list, Object... objArr) {
        int m;
        String str;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i = 0;
            while (V.hasNext()) {
                CommentGoodsEntity.Reward.a.C0596a c0596a = (CommentGoodsEntity.Reward.a.C0596a) V.next();
                if (c0596a != null && c0596a.b != null && com.xunmeng.pinduoduo.aop_defensor.l.m(c0596a.b) != 0) {
                    try {
                        if (c0596a.d) {
                            str = String.format(c0596a.b, objArr);
                        } else {
                            str = c0596a.b;
                        }
                        spannableStringBuilder.append((CharSequence) str);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(c0596a.f13770a, -16777216)), i, str.length() + i, 17);
                        if (c0596a.c > 0) {
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(c0596a.c, true), i, str.length() + i, 17);
                        }
                        m = str.length();
                    } catch (Exception unused) {
                        Logger.logE("CommentRewardHolder", "content:%s, replace:%s", "0", c0596a.b, Arrays.asList(objArr).toString());
                        spannableStringBuilder.append((CharSequence) c0596a.b);
                        m = com.xunmeng.pinduoduo.aop_defensor.l.m(c0596a.b);
                    }
                    i += m;
                }
            }
        }
        return spannableStringBuilder;
    }

    public void i() {
        RelativeLayout relativeLayout = this.f13448a;
        if (relativeLayout != null) {
            relativeLayout.setClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000737R", "0");
        this.p.E();
    }

    public u(View view, final com.xunmeng.pinduoduo.comment.interfaces.a aVar) {
        this.o = view;
        this.p = aVar;
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0917cd);
        this.c = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a36);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913c5);
        this.f13448a = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener(aVar) { // from class: com.xunmeng.pinduoduo.comment.b.v

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.comment.interfaces.a f13449a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    u.k(this.f13449a, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13449a = aVar;
                }
            });
        }
        this.n = view.getContext();
    }

    private String r(int i) {
        try {
            return Integer.toHexString(i);
        } catch (Exception e) {
            Logger.e("CommentRewardHolder", e);
            return com.pushsdk.a.d;
        }
    }

    private SpannableStringBuilder s(String str, Object... objArr) {
        if (TextUtils.isEmpty(str)) {
            return new SpannableStringBuilder();
        }
        try {
            return t(String.format(str, objArr));
        } catch (Exception unused) {
            Logger.logE("CommentRewardHolder", "str:%s, replace:%s", "0", str, Arrays.asList(objArr).toString());
            return new SpannableStringBuilder(str);
        }
    }

    private SpannableStringBuilder t(String str) {
        if (TextUtils.isEmpty(str)) {
            return new SpannableStringBuilder();
        }
        Matcher matcher = this.e.matcher(str);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        while (matcher.find()) {
            Logger.logI("CommentRewardHolder", "group :%s", "0", matcher.group());
            int start = matcher.start();
            int end = matcher.end();
            if (end > start && end < com.xunmeng.pinduoduo.aop_defensor.l.m(str) && start >= 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-65536), start, end, 17);
            }
        }
        return spannableStringBuilder;
    }

    public void f(CommentGoodsEntity.Reward reward) {
        List<CommentGoodsEntity.Reward.a.C0596a> arrayList;
        if (com.xunmeng.pinduoduo.comment.f.a.f() && reward.rewardPosition == 1) {
            if (reward.isValidV2()) {
                this.b = (TextView) this.o.findViewById(R.id.pdd_res_0x7f0917ce);
                this.c = (IconSVGView) this.o.findViewById(R.id.pdd_res_0x7f090a37);
                this.f13448a = (RelativeLayout) this.o.findViewById(R.id.pdd_res_0x7f0913c6);
                View findViewById = this.o.findViewById(R.id.pdd_res_0x7f090210);
                this.m = findViewById;
                if (findViewById != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
                }
                RelativeLayout relativeLayout = this.f13448a;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.comment.b.w

                        /* renamed from: a  reason: collision with root package name */
                        private final u f13450a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f13450a.j(view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f13450a = this;
                        }
                    });
                    this.f13448a.setVisibility(0);
                    this.f13448a.setBackgroundColor(com.xunmeng.pinduoduo.util.r.b(reward.getBgColor(), -460552));
                }
                if (reward.params != null && reward.params.g != null && com.xunmeng.pinduoduo.aop_defensor.l.m(reward.params.g) != 0) {
                    GlideUtils.with(this.n).fitCenter().load(reward.params.g).into(this.c);
                }
                TextView textView = this.b;
                if (textView != null) {
                    if (reward.params != null) {
                        arrayList = reward.params.f13769a;
                    } else {
                        arrayList = new ArrayList<>();
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, q(arrayList, new Object[0]));
                }
                ITracker.event().with(this.n).pageElSn(5480138).append("reward_style", reward.rewardStyle).impr().track();
                return;
            }
            RelativeLayout relativeLayout2 = this.f13448a;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
        } else if (reward.isValid()) {
            RelativeLayout relativeLayout3 = this.f13448a;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(0);
                this.f13448a.setBackgroundColor(com.xunmeng.pinduoduo.util.r.b(reward.getBgColor(), -460552));
            }
            this.c.setSVG(r(reward.getIcon()), l, reward.getIconColor());
            String initDesc = reward.getInitDesc();
            if (this.b != null && !TextUtils.isEmpty(initDesc)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, t(initDesc));
            }
            ITracker.event().with(this.n).pageElSn(5480138).append("reward_style", reward.rewardStyle).impr().track();
        } else {
            RelativeLayout relativeLayout4 = this.f13448a;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(8);
            }
        }
    }

    public void g(CommentGoodsEntity.Reward reward, int i, int i2, int i3) {
        boolean z;
        boolean z2;
        if (reward.isValid() && this.b != null) {
            int wordsCount = reward.getWordsCount();
            int picCount = reward.getPicCount();
            int i4 = i2 + i3;
            if (reward.getPicCount() > 0 && i4 < picCount) {
                z = false;
            } else {
                z = true;
            }
            if (i < wordsCount) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = wordsCount - i;
            if (i > 0) {
                if (z) {
                    if (z2) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, s(reward.getInputWordsDesc(), Integer.valueOf(i5)));
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, t(reward.getConditionDesc()));
                    }
                } else if (z2) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, s(reward.getInputWordsPicDesc(), Integer.valueOf(i5), Integer.valueOf(picCount - i4)));
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, s(reward.getInputPicDesc(), Integer.valueOf(picCount - i4)));
                }
            } else if (z) {
                if (z2) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, s(reward.getInputWordsDesc(), Integer.valueOf(wordsCount)));
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, t(reward.getConditionDesc()));
                }
            } else if (i4 == 0) {
                String initDesc = reward.getInitDesc();
                if (!TextUtils.isEmpty(initDesc)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, t(initDesc));
                }
            } else if (z2) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, s(reward.getInputWordsPicDesc(), Integer.valueOf(wordsCount), Integer.valueOf(picCount - i4)));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, s(reward.getInputPicDesc(), Integer.valueOf(picCount - i4)));
            }
        }
    }

    public void h(CommentGoodsEntity.Reward reward, int i, int i2, int i3) {
        boolean z;
        boolean z2;
        List<CommentGoodsEntity.Reward.a.C0596a> list;
        List<CommentGoodsEntity.Reward.a.C0596a> list2;
        List<CommentGoodsEntity.Reward.a.C0596a> list3;
        List<CommentGoodsEntity.Reward.a.C0596a> list4;
        List<CommentGoodsEntity.Reward.a.C0596a> list5;
        List<CommentGoodsEntity.Reward.a.C0596a> list6;
        List<CommentGoodsEntity.Reward.a.C0596a> list7;
        List<CommentGoodsEntity.Reward.a.C0596a> list8;
        if (reward.isValidV2() && this.b != null) {
            int wordsCount = reward.getWordsCount();
            int picCount = reward.getPicCount();
            int i4 = i2 + i3;
            if (reward.getPicCount() > 0 && i4 < picCount) {
                z = false;
            } else {
                z = true;
            }
            if (i < wordsCount) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i5 = wordsCount - i;
            if (i > 0) {
                if (z) {
                    if (z2) {
                        TextView textView = this.b;
                        if (reward.params != null) {
                            list8 = reward.params.d;
                        } else {
                            list8 = Collections.EMPTY_LIST;
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, q(list8, Integer.valueOf(i5)));
                        return;
                    }
                    TextView textView2 = this.b;
                    if (reward.params != null) {
                        list7 = reward.params.f;
                    } else {
                        list7 = Collections.EMPTY_LIST;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, q(list7, new Object[0]));
                } else if (z2) {
                    TextView textView3 = this.b;
                    if (reward.params != null) {
                        list6 = reward.params.e;
                    } else {
                        list6 = Collections.EMPTY_LIST;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, q(list6, Integer.valueOf(i5), Integer.valueOf(picCount - i4)));
                } else {
                    TextView textView4 = this.b;
                    if (reward.params != null) {
                        list5 = reward.params.c;
                    } else {
                        list5 = Collections.EMPTY_LIST;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView4, q(list5, Integer.valueOf(picCount - i4)));
                }
            } else if (z) {
                if (z2) {
                    TextView textView5 = this.b;
                    if (reward.params != null) {
                        list4 = reward.params.d;
                    } else {
                        list4 = Collections.EMPTY_LIST;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView5, q(list4, Integer.valueOf(wordsCount)));
                    return;
                }
                TextView textView6 = this.b;
                if (reward.params != null) {
                    list3 = reward.params.f;
                } else {
                    list3 = Collections.EMPTY_LIST;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView6, q(list3, new Object[0]));
            } else if (i4 == 0) {
                TextView textView7 = this.b;
                if (reward.params != null) {
                    list2 = reward.params.f13769a;
                } else {
                    list2 = Collections.EMPTY_LIST;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView7, q(list2, new Object[0]));
            } else if (z2) {
                TextView textView8 = this.b;
                if (reward.params != null) {
                    list = reward.params.e;
                } else {
                    list = Collections.EMPTY_LIST;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView8, q(list, Integer.valueOf(wordsCount), Integer.valueOf(picCount - i4)));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, q(reward.params != null ? reward.params.c : Collections.EMPTY_LIST, Integer.valueOf(picCount - i4)));
            }
        }
    }
}
