package com.xunmeng.pinduoduo.comment.video.fragment;

import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.VideoClipActivity;
import com.xunmeng.pinduoduo.comment.media.VideoInfo;
import com.xunmeng.pinduoduo.comment.widget.VideoEditClipView;
import com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView;
import com.xunmeng.pinduoduo.comment.widget.VideoEditView;
import com.xunmeng.pinduoduo.comment.widget.d;
import com.xunmeng.pinduoduo.comment_base.c.e;
import com.xunmeng.pinduoduo.interfaces.o;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.z;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VideoClipFragment extends PDDFragment implements View.OnClickListener, d, o {
    private String k;
    private VideoEditClipView l;
    private VideoEditView m;
    private TextView n;
    private View o;
    private boolean p;
    private LinearLayout q;

    private void s(int i, int i2) {
        VideoEditView videoEditView = this.m;
        if (videoEditView != null && this.l != null) {
            videoEditView.setVideoPath(this.k);
            int endPos = this.l.getEndPos();
            int i3 = i2 * 1000;
            if (this.m.getVideoDuration() >= i3) {
                endPos = i3;
            }
            this.m.setMediaCallback(this);
            this.m.m(this.l.getStartPos(), endPos);
            this.l.d(this.m.getVideoDuration(), i * 1000, i3, new VideoEditFrameRangeView.a() { // from class: com.xunmeng.pinduoduo.comment.video.fragment.VideoClipFragment.1
                @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
                public void b(float f, float f2, String str) {
                    if (VideoClipFragment.this.n != null) {
                        l.O(VideoClipFragment.this.n, str);
                    }
                }

                @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
                public void c() {
                    if (VideoClipFragment.this.m != null) {
                        VideoClipFragment.this.m.n();
                    }
                }

                @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
                public void d(boolean z, float f, float f2, String str) {
                    Logger.logI("VideoClipFragment", "initData.onProgress.startTime " + f + " endTime " + f2 + " clipDuration " + str, "0");
                    if (VideoClipFragment.this.m != null) {
                        if (z) {
                            VideoClipFragment.this.m.s((int) f);
                        } else {
                            VideoClipFragment.this.m.s((int) f2);
                        }
                        VideoClipFragment.this.m.m((int) f, (int) f2);
                    }
                    if (VideoClipFragment.this.n != null) {
                        l.O(VideoClipFragment.this.n, str);
                    }
                }

                @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
                public void e() {
                    if (VideoClipFragment.this.m != null) {
                        VideoClipFragment.this.m.n();
                    }
                }

                @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
                public void f(float f) {
                    if (VideoClipFragment.this.m != null) {
                        VideoClipFragment.this.m.s((int) f);
                    }
                }

                @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
                public void g() {
                    if (VideoClipFragment.this.m != null) {
                        VideoClipFragment.this.m.p();
                    }
                }
            });
            this.l.a(this.k, this.m.getVideoDuration());
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.widget.d
    public void g(float f) {
        VideoEditClipView videoEditClipView = this.l;
        if (videoEditClipView != null) {
            videoEditClipView.setVideoPlayProgress(f);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        VideoEditView videoEditView = this.m;
        if (videoEditView != null) {
            videoEditView.l();
        }
        VideoEditClipView videoEditClipView = this.l;
        if (videoEditClipView != null) {
            videoEditClipView.e();
        }
        e.m(e.b());
        super.onDestroy();
    }

    private void r() {
        if (z.a(getContext())) {
            LinearLayout linearLayout = this.q;
            linearLayout.setPadding(linearLayout.getPaddingLeft(), this.q.getPaddingTop() + ScreenUtil.dip2px(10.0f), this.q.getPaddingRight(), this.q.getPaddingBottom());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c0190, viewGroup, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        VideoEditClipView videoEditClipView;
        int id = view.getId();
        FragmentActivity activity = getActivity();
        if (id == R.id.pdd_res_0x7f090a39) {
            Logger.logI(a.d, "\u0005\u00073bt", "0");
            if (activity instanceof VideoClipActivity) {
                ((VideoClipActivity) activity).n();
            }
        } else if (id != R.id.pdd_res_0x7f0917d5 || aa.a()) {
        } else {
            Logger.logI(a.d, "\u0005\u00073bu", "0");
            if ((activity instanceof VideoClipActivity) && (videoEditClipView = this.l) != null) {
                ((VideoClipActivity) activity).b(this.o, view, this.k, videoEditClipView.getStartPos(), this.l.getEndPos());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("video_path");
            this.k = string;
            if (TextUtils.isEmpty(string)) {
                finish();
                return;
            }
            return;
        }
        finish();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onFinished() {
        super.onFinished();
        VideoEditView videoEditView = this.m;
        if (videoEditView != null) {
            videoEditView.o();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        VideoEditView videoEditView = this.m;
        if (videoEditView != null) {
            videoEditView.n();
        }
        VideoEditClipView videoEditClipView = this.l;
        if (videoEditClipView != null) {
            videoEditClipView.c();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        VideoEditView videoEditView = this.m;
        if (videoEditView != null && this.p) {
            videoEditView.p();
        }
        VideoEditClipView videoEditClipView = this.l;
        if (videoEditClipView != null) {
            videoEditClipView.b();
        }
        this.p = true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        JSONObject jSONObject;
        super.onViewCreated(view, bundle);
        view.findViewById(R.id.pdd_res_0x7f090a39).setOnClickListener(this);
        view.findViewById(R.id.pdd_res_0x7f0917d5).setOnClickListener(this);
        this.l = (VideoEditClipView) view.findViewById(R.id.pdd_res_0x7f091d5d);
        this.m = (VideoEditView) view.findViewById(R.id.pdd_res_0x7f091cc1);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f0917d6);
        this.o = view.findViewById(R.id.pdd_res_0x7f0906b9);
        this.q = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090faf);
        r();
        try {
            jSONObject = k.a(com.xunmeng.pinduoduo.comment.utils.a.b());
        } catch (JSONException e) {
            JSONObject jSONObject2 = new JSONObject();
            Logger.e("VideoClipFragment", e);
            jSONObject = jSONObject2;
        }
        int optInt = jSONObject.optInt("video_min_seconds");
        int optInt2 = jSONObject.optInt("video_max_seconds");
        s(optInt, optInt2);
        ActivityToastUtil.showActivityToast(getActivity(), ImString.format(R.string.app_comment_camera_video_time_max_text, String.valueOf(optInt2)));
    }

    @Override // com.xunmeng.pinduoduo.comment.widget.d
    public void f(VideoInfo videoInfo) {
    }

    @Override // com.xunmeng.pinduoduo.comment.widget.d
    public void b() {
    }

    @Override // com.xunmeng.pinduoduo.comment.widget.d
    public void c() {
    }

    @Override // com.xunmeng.pinduoduo.comment.widget.d
    public void d() {
    }

    @Override // com.xunmeng.pinduoduo.comment.widget.d
    public void e() {
    }

    @Override // com.xunmeng.pinduoduo.comment.widget.d
    public void h(int i, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.comment.widget.d
    public void i(float f, boolean z) {
    }
}
