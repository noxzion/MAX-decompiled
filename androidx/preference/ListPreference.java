package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import defpackage.hwf;
import defpackage.rvb;
import defpackage.s59;
import defpackage.ulb;
import defpackage.z1b;

/* loaded from: classes.dex */
public class ListPreference extends DialogPreference {
    public final CharSequence[] x0;
    public final String y0;

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rvb.ListPreference, i, 0);
        int i2 = rvb.ListPreference_entries;
        int i3 = rvb.ListPreference_android_entries;
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(i2);
        this.x0 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(i3) : textArray;
        int i4 = rvb.ListPreference_entryValues;
        int i5 = rvb.ListPreference_android_entryValues;
        if (typedArrayObtainStyledAttributes.getTextArray(i4) == null) {
            typedArrayObtainStyledAttributes.getTextArray(i5);
        }
        int i6 = rvb.ListPreference_useSimpleSummaryProvider;
        if (typedArrayObtainStyledAttributes.getBoolean(i6, typedArrayObtainStyledAttributes.getBoolean(i6, false))) {
            if (s59.Y == null) {
                s59.Y = new s59();
            }
            this.Z = s59.Y;
            b();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, rvb.Preference, i, 0);
        this.y0 = hwf.h(typedArrayObtainStyledAttributes2, rvb.Preference_summary, rvb.Preference_android_summary);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final CharSequence a() {
        z1b z1bVar = this.Z;
        if (z1bVar != null) {
            return z1bVar.k(this);
        }
        CharSequence charSequenceD = d();
        CharSequence charSequenceA = super.a();
        String str = this.y0;
        if (str == null) {
            return charSequenceA;
        }
        if (charSequenceD == null) {
            charSequenceD = "";
        }
        String str2 = String.format(str, charSequenceD);
        return TextUtils.equals(str2, charSequenceA) ? charSequenceA : str2;
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    public final CharSequence d() {
        return null;
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, hwf.e(ulb.dialogPreferenceStyle, R.attr.dialogPreferenceStyle, context));
    }
}
