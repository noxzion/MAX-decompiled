package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.hwf;
import defpackage.rvb;
import defpackage.ulb;

/* loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        int i = ulb.switchPreferenceCompatStyle;
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rvb.SwitchPreferenceCompat, i, 0);
        hwf.h(typedArrayObtainStyledAttributes, rvb.SwitchPreferenceCompat_summaryOn, rvb.SwitchPreferenceCompat_android_summaryOn);
        int i2 = rvb.SwitchPreferenceCompat_summaryOff;
        int i3 = rvb.SwitchPreferenceCompat_android_summaryOff;
        if (typedArrayObtainStyledAttributes.getString(i2) == null) {
            typedArrayObtainStyledAttributes.getString(i3);
        }
        int i4 = rvb.SwitchPreferenceCompat_switchTextOn;
        int i5 = rvb.SwitchPreferenceCompat_android_switchTextOn;
        if (typedArrayObtainStyledAttributes.getString(i4) == null) {
            typedArrayObtainStyledAttributes.getString(i5);
        }
        int i6 = rvb.SwitchPreferenceCompat_switchTextOff;
        int i7 = rvb.SwitchPreferenceCompat_android_switchTextOff;
        if (typedArrayObtainStyledAttributes.getString(i6) == null) {
            typedArrayObtainStyledAttributes.getString(i7);
        }
        typedArrayObtainStyledAttributes.getBoolean(rvb.SwitchPreferenceCompat_disableDependentsState, typedArrayObtainStyledAttributes.getBoolean(rvb.SwitchPreferenceCompat_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }
}
