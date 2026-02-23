package com.xunmeng.pinduoduo.map.express;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class GisTrace {
    @SerializedName("bigStatus")
    public Integer bigStatus;
    @SerializedName("cabType")
    public Integer cabType;
    @SerializedName("cabinet")
    public String cabinet;
    @SerializedName("cabinetPicUrl")
    public String cabinetPicUrl;
    @SerializedName("carLocation")
    public String carLocation;
    @SerializedName("focusMargin")
    public double[][] focusMargin;
    @SerializedName("locStatus")
    public Integer locStatus;
    @SerializedName("pickupNavigateButton")
    public Integer pickupNavigateButton;
    @SerializedName("sameCity")
    public boolean sameCity;
    @SerializedName(BaseFragment.EXTRA_KEY_SCENE)
    public String scene;
    @SerializedName("secondTraces")
    public String secondTraces;
    @SerializedName("traces")
    public String traces;
    @SerializedName("warehouse")
    public String warehouse;

    public String toString() {
        return "GisTrace{locStatus='" + this.locStatus + "', traces='" + this.traces + "', carLocation='" + this.carLocation + "', cabinet='" + this.cabinet + "', bigStatus='" + this.bigStatus + "', sameCity=" + this.sameCity + ", focusMargin=" + Arrays.toString(this.focusMargin) + ", pickupNavigateButton=" + this.pickupNavigateButton + ", secondTraces= " + this.secondTraces + '}';
    }
}
