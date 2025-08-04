package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import defpackage.hwf;
import defpackage.ulb;

/* loaded from: classes.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, hwf.e(ulb.preferenceCategoryStyle, R.attr.preferenceCategoryStyle, context));
    }
}
