package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import defpackage.hwf;
import defpackage.rvb;
import defpackage.ulb;

/* loaded from: classes.dex */
public abstract class DialogPreference extends Preference {
    public final Drawable w0;

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rvb.DialogPreference, i, 0);
        hwf.h(typedArrayObtainStyledAttributes, rvb.DialogPreference_dialogTitle, rvb.DialogPreference_android_dialogTitle);
        hwf.h(typedArrayObtainStyledAttributes, rvb.DialogPreference_dialogMessage, rvb.DialogPreference_android_dialogMessage);
        int i2 = rvb.DialogPreference_dialogIcon;
        int i3 = rvb.DialogPreference_android_dialogIcon;
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(i2);
        this.w0 = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(i3) : drawable;
        hwf.h(typedArrayObtainStyledAttributes, rvb.DialogPreference_positiveButtonText, rvb.DialogPreference_android_positiveButtonText);
        hwf.h(typedArrayObtainStyledAttributes, rvb.DialogPreference_negativeButtonText, rvb.DialogPreference_android_negativeButtonText);
        typedArrayObtainStyledAttributes.getResourceId(rvb.DialogPreference_dialogLayout, typedArrayObtainStyledAttributes.getResourceId(rvb.DialogPreference_android_dialogLayout, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, hwf.e(ulb.dialogPreferenceStyle, R.attr.dialogPreferenceStyle, context));
    }
}
