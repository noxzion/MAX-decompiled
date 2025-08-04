package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes.dex */
public final class sw7 extends AppCompatTextView {
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i) throws Resources.NotFoundException {
        super.setTextAppearance(context, i);
        if (bm3.E(wlb.textAppearanceLineHeightEnabled, context, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i, xvb.MaterialTextAppearance);
            Context context2 = getContext();
            int[] iArr = {xvb.MaterialTextAppearance_android_lineHeight, xvb.MaterialTextAppearance_lineHeight};
            int iJ = -1;
            for (int i2 = 0; i2 < 2 && iJ < 0; i2++) {
                iJ = wx3.j(context2, typedArrayObtainStyledAttributes, iArr[i2], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iJ >= 0) {
                setLineHeight(iJ);
            }
        }
    }
}
