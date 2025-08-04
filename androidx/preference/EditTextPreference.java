package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.hwf;
import defpackage.om3;
import defpackage.rvb;
import defpackage.ulb;

/* loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iE = hwf.e(ulb.editTextPreferenceStyle, R.attr.editTextPreferenceStyle, context);
        super(context, attributeSet, iE);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rvb.EditTextPreference, iE, 0);
        int i = rvb.EditTextPreference_useSimpleSummaryProvider;
        if (typedArrayObtainStyledAttributes.getBoolean(i, typedArrayObtainStyledAttributes.getBoolean(i, false))) {
            if (om3.Y == null) {
                om3.Y = new om3();
            }
            this.Z = om3.Y;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }
}
