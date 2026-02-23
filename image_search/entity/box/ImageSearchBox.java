package com.xunmeng.pinduoduo.image_search.entity.box;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.image_search.entity.ImageCategoryItem;
import com.xunmeng.pinduoduo.image_search.entity.h;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchBox {
    private static final int CUSTOM_ID = -8;
    public static final int INVALID_LAST_ID = 0;
    public static final int TYPE_SCAN_BAR_CODE = 3;
    public static final int TYPE_SCAN_GOODS = 1;
    public static final int TYPE_SCAN_INIT = -1;
    public static final int TYPE_SCAN_QR_CODE = 2;
    @SerializedName("b_box_type")
    private String b_box_type;
    @SerializedName("b_box")
    private Box box;
    @SerializedName("ext")
    private a ext;
    private transient boolean hasImpr;
    private int id;
    private transient String identifyUrl;
    @SerializedName("is_selected")
    private boolean isSelected;
    private transient boolean isSelectedCopy;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;
    @SerializedName("is_user_defined_cate")
    private boolean userDefinedCate;
    @SerializedName("is_user_defined_loc")
    private boolean userDefinedLoc;
    private transient int idCopy = -1;
    @SerializedName("last_id")
    private int lastId = 0;
    @SerializedName("type")
    private int type = -1;
    private transient ImageCategory finalCategory = null;

    public static boolean isCodeType(int i) {
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.id == ((ImageSearchBox) obj).id;
    }

    public static ImageSearchBox createCustomBox() {
        ImageSearchBox imageSearchBox = new ImageSearchBox();
        imageSearchBox.id = -8;
        imageSearchBox.setUserDefinedLoc(true);
        imageSearchBox.box = new Box();
        imageSearchBox.finalCategory = new ImageCategory();
        return imageSearchBox;
    }

    public Box getBox() {
        if (this.box == null) {
            this.box = new Box();
        }
        return this.box;
    }

    public long getImageCate1Id() {
        ImageCategory imageCategory;
        Box box = this.box;
        if (box != null && (imageCategory = box.getImageCategory()) != null) {
            return imageCategory.getImageCate1Id();
        }
        return -1L;
    }

    public long getImageCate2Id() {
        ImageCategory imageCategory;
        Box box = this.box;
        if (box != null && (imageCategory = box.getImageCategory()) != null) {
            return imageCategory.getImageCate2Id();
        }
        return -1L;
    }

    public ImageCategory getImageCategory() {
        Box box = this.box;
        if (box != null) {
            return box.getImageCategory();
        }
        return null;
    }

    public h getQrResponse() {
        a aVar = this.ext;
        if (aVar == null) {
            return null;
        }
        return aVar.a();
    }

    public String getTitle() {
        a aVar = this.ext;
        if (aVar == null) {
            return null;
        }
        return aVar.b();
    }

    public boolean isCustomBox() {
        if (this.id == -8) {
            return true;
        }
        return false;
    }

    public boolean isGoodsType() {
        return !isCodeType(this.type);
    }

    public void overrideCategory(ImageCategoryItem imageCategoryItem) {
        Box box = this.box;
        if (box != null && imageCategoryItem != null) {
            ImageCategory imageCategory = box.getImageCategory();
            if (this.finalCategory == null) {
                this.finalCategory = imageCategory;
            }
            ImageCategory imageCategory2 = new ImageCategory();
            imageCategory2.setImageCate1Id(imageCategoryItem.getImageCate1Id());
            imageCategory2.setImageCate2Id(imageCategoryItem.getImageCate2Id());
            this.box.setImageCategory(imageCategory2);
        }
    }

    public void revertCategory() {
        ImageCategory imageCategory;
        ImageCategory imageCategory2;
        Box box = this.box;
        if (box != null && (imageCategory = this.finalCategory) != null) {
            if (imageCategory.isInvalid()) {
                imageCategory2 = null;
            } else {
                imageCategory2 = this.finalCategory;
            }
            box.setImageCategory(imageCategory2);
        }
    }

    public void revertManualConfig() {
        int i = this.idCopy;
        if (i >= 0) {
            this.id = i;
            this.idCopy = -8;
        }
        Box box = this.box;
        if (box != null) {
            box.revertManualConfig();
        }
        this.finalCategory = null;
        if (this.isSelectedCopy) {
            this.isSelected = true;
            this.isSelectedCopy = false;
        }
    }

    public JSONObject getParams() {
        try {
            return k.a(JSONFormatUtils.toJson(this));
        } catch (JSONException unused) {
            return null;
        }
    }

    public void setBox(Box box) {
        this.box = box;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIdentifyUrl(String str) {
        this.identifyUrl = str;
    }

    public void setImpr(boolean z) {
        this.hasImpr = z;
    }

    public void setLastId(int i) {
        this.lastId = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUserDefinedCate(boolean z) {
        this.userDefinedCate = z;
    }

    public void setUserDefinedLoc(boolean z) {
        this.userDefinedLoc = z;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("code")
        private h c;
        @SerializedName("title")
        private String d;

        public h a() {
            return this.c;
        }

        public String b() {
            return this.d;
        }
    }

    public int getId() {
        return this.id;
    }

    public String getIdentifyUrl() {
        return this.identifyUrl;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean hasImpr() {
        return this.hasImpr;
    }

    public int hashCode() {
        return this.id;
    }

    public boolean isSelected() {
        return this.isSelected;
    }
}
