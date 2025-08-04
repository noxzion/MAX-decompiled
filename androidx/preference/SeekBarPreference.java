package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.rvb;
import defpackage.ulb;

/* loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    public final int w0;
    public final int x0;

    /* JADX WARN: Illegal instructions before constructor call */
    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        int i = ulb.seekBarPreferenceStyle;
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rvb.SeekBarPreference, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(rvb.SeekBarPreference_min, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(rvb.SeekBarPreference_android_max, 100);
        i3 = i3 < i2 ? i2 : i3;
        if (i3 != this.w0) {
            this.w0 = i3;
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(rvb.SeekBarPreference_seekBarIncrement, 0);
        if (i4 != this.x0) {
            this.x0 = Math.min(this.w0 - i2, Math.abs(i4));
        }
        typedArrayObtainStyledAttributes.getBoolean(rvb.SeekBarPreference_adjustable, true);
        typedArrayObtainStyledAttributes.getBoolean(rvb.SeekBarPreference_showSeekBarValue, false);
        typedArrayObtainStyledAttributes.getBoolean(rvb.SeekBarPreference_updatesContinuously, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }
}
