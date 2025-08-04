package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.hwf;
import defpackage.rvb;
import defpackage.ulb;

/* loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchPreference(Context context, AttributeSet attributeSet) {
        int iE = hwf.e(ulb.switchPreferenceStyle, R.attr.switchPreferenceStyle, context);
        super(context, attributeSet, iE);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rvb.SwitchPreference, iE, 0);
        hwf.h(typedArrayObtainStyledAttributes, rvb.SwitchPreference_summaryOn, rvb.SwitchPreference_android_summaryOn);
        int i = rvb.SwitchPreference_summaryOff;
        int i2 = rvb.SwitchPreference_android_summaryOff;
        if (typedArrayObtainStyledAttributes.getString(i) == null) {
            typedArrayObtainStyledAttributes.getString(i2);
        }
        int i3 = rvb.SwitchPreference_switchTextOn;
        int i4 = rvb.SwitchPreference_android_switchTextOn;
        if (typedArrayObtainStyledAttributes.getString(i3) == null) {
            typedArrayObtainStyledAttributes.getString(i4);
        }
        int i5 = rvb.SwitchPreference_switchTextOff;
        int i6 = rvb.SwitchPreference_android_switchTextOff;
        if (typedArrayObtainStyledAttributes.getString(i5) == null) {
            typedArrayObtainStyledAttributes.getString(i6);
        }
        typedArrayObtainStyledAttributes.getBoolean(rvb.SwitchPreference_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(rvb.SwitchPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }
}
