package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import defpackage.hwf;
import defpackage.ulb;

/* loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, hwf.e(ulb.preferenceScreenStyle, R.attr.preferenceScreenStyle, context));
    }
}
