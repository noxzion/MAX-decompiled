package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.kt3;
import defpackage.nt3;
import defpackage.wn6;
import defpackage.xvb;

/* loaded from: classes.dex */
public class ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior<T> extends kt3 {
    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior() {
    }

    @Override // defpackage.kt3
    public final /* bridge */ /* synthetic */ boolean e(View view) {
        wn6.o(view);
        throw null;
    }

    @Override // defpackage.kt3
    public final void g(nt3 nt3Var) {
        if (nt3Var.h == 0) {
            nt3Var.h = 80;
        }
    }

    @Override // defpackage.kt3
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        wn6.o(view);
        throw null;
    }

    @Override // defpackage.kt3
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        wn6.o(view);
        throw null;
    }

    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvb.ExtendedFloatingActionButton_Behavior_Layout);
        typedArrayObtainStyledAttributes.getBoolean(xvb.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
        typedArrayObtainStyledAttributes.getBoolean(xvb.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
