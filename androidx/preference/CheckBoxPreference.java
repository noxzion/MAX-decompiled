package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.hwf;
import defpackage.rvb;
import defpackage.ulb;

/* loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        int iE = hwf.e(ulb.checkBoxPreferenceStyle, R.attr.checkBoxPreferenceStyle, context);
        super(context, attributeSet, iE);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rvb.CheckBoxPreference, iE, 0);
        hwf.h(typedArrayObtainStyledAttributes, rvb.CheckBoxPreference_summaryOn, rvb.CheckBoxPreference_android_summaryOn);
        int i = rvb.CheckBoxPreference_summaryOff;
        int i2 = rvb.CheckBoxPreference_android_summaryOff;
        if (typedArrayObtainStyledAttributes.getString(i) == null) {
            typedArrayObtainStyledAttributes.getString(i2);
        }
        typedArrayObtainStyledAttributes.getBoolean(rvb.CheckBoxPreference_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(rvb.CheckBoxPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }
}
