package com.xunmeng.pinduoduo.ui.widget.gnl;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.xunmeng.pinduoduo.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class GoodsNumberLayout extends LinearLayout implements View.OnClickListener {
    private Context context;
    private float density;
    private int mBackButton;
    private int mBackButtonB;
    private int mBackGoodsNumber;
    private long mCurrent;
    private EditText mEtNumber;
    private ImageView mIvMinus;
    private ImageView mIvPlus;
    private OnTappedListener mListener;
    private long mMaxNumber;
    private long mMinNumber;
    private int mMinusRes;
    private int mMinusResB;
    private int mNumTvWidth;
    private int mPaddingMinus;
    private int mPaddingPlus;
    private int mPlusRes;
    private int mPlusResB;
    private Space mSpaceMax;
    private Space mSpaceMin;
    private TextView mTvNumber;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface OnTappedListener {
        boolean canTap();

        void onChanged(long j);

        void onErrorInput();

        void onMinusBanned(boolean z);

        void onPlusBanned(boolean z);
    }

    public boolean set(long j, long j2, long j3, boolean z) {
        return set(j, j2, j3, z, false);
    }

    public boolean set(long j, long j2, long j3, boolean z, boolean z2) {
        if (z2 && this.mEtNumber.isFocused()) {
            this.mEtNumber.setCursorVisible(false);
        }
        if (j3 < j) {
            OnTappedListener onTappedListener = this.mListener;
            if (onTappedListener != null) {
                onTappedListener.onMinusBanned(z2);
            }
            set(j, z);
            return false;
        } else if (j3 > j2) {
            OnTappedListener onTappedListener2 = this.mListener;
            if (onTappedListener2 != null) {
                onTappedListener2.onPlusBanned(z2);
            }
            set(j2, z);
            return false;
        } else {
            setMinNumber(j);
            setMaxNumber(j2);
            boolean current = setCurrent(j3);
            if (j3 == this.mMinNumber) {
                this.mIvMinus.setImageResource(this.mMinusResB);
                this.mIvMinus.setBackgroundResource(this.mBackButtonB);
            } else {
                this.mIvMinus.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(this.context, this.mMinusRes, (int) R.color.pdd_res_0x7f0602ca, (int) R.color.pdd_res_0x7f0602c9));
                this.mIvMinus.setBackgroundResource(this.mBackButton);
            }
            if (j3 == this.mMaxNumber) {
                this.mIvPlus.setImageResource(this.mPlusResB);
                this.mIvPlus.setBackgroundResource(this.mBackButtonB);
            } else {
                this.mIvPlus.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(this.context, this.mPlusRes, (int) R.color.pdd_res_0x7f0602ca, (int) R.color.pdd_res_0x7f0602c9));
                this.mIvPlus.setBackgroundResource(this.mBackButton);
            }
            if (!z2) {
                l.O(this.mTvNumber, String.valueOf(j3));
                this.mEtNumber.setText(String.valueOf(j3));
            }
            OnTappedListener onTappedListener3 = this.mListener;
            if (onTappedListener3 != null && z && current) {
                onTappedListener3.onChanged(j3);
            }
            l.O(this.mTvNumber, this.mEtNumber.getText());
            return true;
        }
    }

    public void setShow(int i, boolean z) {
        int i2 = 0;
        if (i != -1) {
            if (i != 1) {
                if (i == 2) {
                    if (z) {
                        this.mTvNumber.setVisibility(8);
                        this.mEtNumber.setVisibility(0);
                        return;
                    }
                    this.mEtNumber.setVisibility(8);
                    this.mTvNumber.setVisibility(0);
                    return;
                }
                return;
            }
            ImageView imageView = this.mIvPlus;
            if (!z) {
                i2 = 8;
            }
            l.U(imageView, i2);
            return;
        }
        ImageView imageView2 = this.mIvMinus;
        if (!z) {
            i2 = 8;
        }
        l.U(imageView2, i2);
    }

    private boolean checkCanTap() {
        OnTappedListener onTappedListener = this.mListener;
        if (onTappedListener != null && !onTappedListener.canTap()) {
            return false;
        }
        return true;
    }

    private int dip2px(float f) {
        if (this.density == -1.0f) {
            this.density = getContext().getApplicationContext().getResources().getDisplayMetrics().density;
        }
        return (int) ((f * this.density) + 0.5f);
    }

    private boolean setCurrent(long j) {
        boolean z;
        if (this.mCurrent != j) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.mCurrent = j;
        }
        return z;
    }

    public boolean checkNumber() {
        return set(b.f(this.mEtNumber.getText().toString(), 0L), true, true);
    }

    public boolean set(long j, boolean z) {
        return set(this.mMinNumber, this.mMaxNumber, j, z, false);
    }

    public boolean set(long j, boolean z, boolean z2) {
        return set(this.mMinNumber, this.mMaxNumber, j, z, z2);
    }

    public void setMaxNumber(long j) {
        if (this.mMaxNumber < j) {
            this.mIvPlus.setImageResource(this.mPlusRes);
            this.mIvPlus.setBackgroundResource(this.mBackButton);
        }
        this.mMaxNumber = j;
    }

    public void setMinNumber(long j) {
        if (this.mMinNumber > j) {
            this.mIvMinus.setImageResource(this.mMinusRes);
            this.mIvMinus.setBackgroundResource(this.mBackButton);
        }
        this.mMinNumber = j;
    }

    public void setPaddings(int i, int i2) {
        this.mPaddingMinus = i;
        this.mPaddingPlus = i2;
        requestLayout();
    }

    public GoodsNumberLayout(Context context) {
        super(context);
        this.mCurrent = -1L;
        this.density = -1.0f;
        init(context, null, 0, 0);
    }

    public GoodsNumberLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrent = -1L;
        this.density = -1.0f;
        init(context, attributeSet, 0, 0);
    }

    public GoodsNumberLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCurrent = -1L;
        this.density = -1.0f;
        init(context, attributeSet, i, 0);
    }

    public GoodsNumberLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mCurrent = -1L;
        this.density = -1.0f;
        init(context, attributeSet, i, i2);
    }

    private void init(Context context, AttributeSet attributeSet, int i, int i2) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c00ba, this);
        this.context = context;
        this.mIvMinus = (ImageView) linearLayout.findViewById(R.id.pdd_res_0x7f090b43);
        this.mIvPlus = (ImageView) linearLayout.findViewById(R.id.pdd_res_0x7f090b96);
        this.mTvNumber = (TextView) linearLayout.findViewById(R.id.pdd_res_0x7f0919ea);
        this.mEtNumber = (EditText) linearLayout.findViewById(R.id.pdd_res_0x7f09061d);
        this.mSpaceMin = (Space) linearLayout.findViewById(R.id.pdd_res_0x7f09157f);
        this.mSpaceMax = (Space) linearLayout.findViewById(R.id.pdd_res_0x7f091580);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.dV);
        if (obtainStyledAttributes != null) {
            this.mNumTvWidth = obtainStyledAttributes.getDimensionPixelSize(1, dip2px(47.0f));
            this.mPaddingMinus = obtainStyledAttributes.getDimensionPixelSize(6, dip2px(2.0f));
            this.mPaddingPlus = obtainStyledAttributes.getDimensionPixelSize(7, dip2px(2.0f));
            this.mMinNumber = obtainStyledAttributes.getInt(5, 0);
            this.mMaxNumber = obtainStyledAttributes.getInt(4, 1);
            this.mBackGoodsNumber = obtainStyledAttributes.getResourceId(0, R.drawable.pdd_res_0x7f0704c9);
            this.mMinusRes = obtainStyledAttributes.getResourceId(8, R.drawable.pdd_res_0x7f070550);
            this.mMinusResB = obtainStyledAttributes.getResourceId(9, R.drawable.pdd_res_0x7f070551);
            this.mPlusRes = obtainStyledAttributes.getResourceId(10, R.drawable.pdd_res_0x7f070552);
            this.mPlusResB = obtainStyledAttributes.getResourceId(11, R.drawable.pdd_res_0x7f070553);
            this.mBackButton = obtainStyledAttributes.getResourceId(2, R.drawable.pdd_res_0x7f0704c9);
            this.mBackButtonB = obtainStyledAttributes.getResourceId(3, R.drawable.pdd_res_0x7f0704ca);
            obtainStyledAttributes.recycle();
        }
        this.mIvMinus.setBackgroundResource(this.mBackButton);
        this.mIvPlus.setBackgroundResource(this.mBackButton);
        this.mEtNumber.setBackgroundResource(this.mBackGoodsNumber);
        this.mTvNumber.setBackgroundResource(this.mBackGoodsNumber);
        this.mEtNumber.setVisibility(8);
        this.mIvMinus.setOnClickListener(this);
        this.mIvPlus.setOnClickListener(this);
        this.mEtNumber.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.xunmeng.pinduoduo.ui.widget.gnl.GoodsNumberLayout.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (!z) {
                    GoodsNumberLayout.this.checkNumber();
                }
            }
        });
        this.mEtNumber.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.xunmeng.pinduoduo.ui.widget.gnl.GoodsNumberLayout.2
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                if (i3 == 6) {
                    GoodsNumberLayout.this.checkNumber();
                    return false;
                }
                return false;
            }
        });
        this.mEtNumber.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.ui.widget.gnl.GoodsNumberLayout.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (GoodsNumberLayout.this.mListener.canTap()) {
                    GoodsNumberLayout.this.mEtNumber.setCursorVisible(true);
                    return false;
                }
                return false;
            }
        });
        int i3 = this.mNumTvWidth;
        if (i3 > 0) {
            this.mTvNumber.setMinWidth(i3);
            this.mTvNumber.setMinimumWidth(this.mNumTvWidth);
            this.mEtNumber.setMinWidth(this.mNumTvWidth);
            this.mEtNumber.setMinimumWidth(this.mNumTvWidth);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!checkCanTap()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090b43) {
            set(this.mCurrent - 1, true);
        } else if (id == R.id.pdd_res_0x7f090b96) {
            set(this.mCurrent + 1, true);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mSpaceMin.getMeasuredWidth() != this.mPaddingMinus) {
            this.mSpaceMin.getLayoutParams().width = this.mPaddingMinus;
            this.mSpaceMin.requestLayout();
        }
        if (this.mSpaceMax.getMeasuredWidth() != this.mPaddingPlus) {
            this.mSpaceMax.getLayoutParams().width = this.mPaddingPlus;
            this.mSpaceMax.requestLayout();
        }
    }

    public void setOnChangedListener(OnTappedListener onTappedListener) {
        this.mListener = onTappedListener;
    }

    public long getCurrentNumber() {
        return this.mCurrent;
    }

    public long getMaxNumber() {
        return this.mMaxNumber;
    }

    public long getMinNumber() {
        return this.mMinNumber;
    }
}
