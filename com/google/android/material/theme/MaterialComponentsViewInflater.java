package com.google.android.material.theme;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import defpackage.bm3;
import defpackage.gw7;
import defpackage.jm;
import defpackage.jw7;
import defpackage.l93;
import defpackage.nn;
import defpackage.qv7;
import defpackage.she;
import defpackage.sw7;
import defpackage.to;
import defpackage.tw7;
import defpackage.wlb;
import defpackage.wx3;
import defpackage.xvb;

/* loaded from: classes.dex */
public class MaterialComponentsViewInflater extends to {
    @Override // defpackage.to
    public final jm a(Context context, AttributeSet attributeSet) {
        return new qv7(context, attributeSet);
    }

    @Override // defpackage.to
    public final AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // defpackage.to
    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new gw7(context, attributeSet);
    }

    @Override // defpackage.to
    public final nn d(Context context, AttributeSet attributeSet) {
        int i = wlb.radioButtonStyle;
        int i2 = jw7.y0;
        jw7 jw7Var = new jw7(tw7.a(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = jw7Var.getContext();
        TypedArray typedArrayD = she.d(context2, attributeSet, xvb.MaterialRadioButton, i, i2, new int[0]);
        if (typedArrayD.hasValue(xvb.MaterialRadioButton_buttonTint)) {
            l93.c(jw7Var, wx3.i(context2, typedArrayD, xvb.MaterialRadioButton_buttonTint));
        }
        jw7Var.x0 = typedArrayD.getBoolean(xvb.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayD.recycle();
        return jw7Var;
    }

    @Override // defpackage.to
    public final AppCompatTextView e(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        sw7 sw7Var = new sw7(tw7.a(context, attributeSet, R.attr.textViewStyle, 0), attributeSet, R.attr.textViewStyle);
        Context context2 = sw7Var.getContext();
        if (bm3.E(wlb.textAppearanceLineHeightEnabled, context2, true)) {
            Resources.Theme theme = context2.getTheme();
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, xvb.MaterialTextView, R.attr.textViewStyle, 0);
            int[] iArr = {xvb.MaterialTextView_android_lineHeight, xvb.MaterialTextView_lineHeight};
            int iJ = -1;
            for (int i = 0; i < 2 && iJ < 0; i++) {
                iJ = wx3.j(context2, typedArrayObtainStyledAttributes, iArr[i], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iJ == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, xvb.MaterialTextView, R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(xvb.MaterialTextView_android_textAppearance, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, xvb.MaterialTextAppearance);
                    Context context3 = sw7Var.getContext();
                    int[] iArr2 = {xvb.MaterialTextAppearance_android_lineHeight, xvb.MaterialTextAppearance_lineHeight};
                    int iJ2 = -1;
                    for (int i2 = 0; i2 < 2 && iJ2 < 0; i2++) {
                        iJ2 = wx3.j(context3, typedArrayObtainStyledAttributes3, iArr2[i2], -1);
                    }
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iJ2 >= 0) {
                        sw7Var.setLineHeight(iJ2);
                    }
                }
            }
        }
        return sw7Var;
    }
}
