package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.hwf;
import defpackage.rvb;
import defpackage.ulb;
import java.util.HashSet;

/* loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {
    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iE = hwf.e(ulb.dialogPreferenceStyle, R.attr.dialogPreferenceStyle, context);
        super(context, attributeSet, iE);
        new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rvb.MultiSelectListPreference, iE, 0);
        int i = rvb.MultiSelectListPreference_entries;
        int i2 = rvb.MultiSelectListPreference_android_entries;
        if (typedArrayObtainStyledAttributes.getTextArray(i) == null) {
            typedArrayObtainStyledAttributes.getTextArray(i2);
        }
        int i3 = rvb.MultiSelectListPreference_entryValues;
        int i4 = rvb.MultiSelectListPreference_android_entryValues;
        if (typedArrayObtainStyledAttributes.getTextArray(i3) == null) {
            typedArrayObtainStyledAttributes.getTextArray(i4);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }
}
