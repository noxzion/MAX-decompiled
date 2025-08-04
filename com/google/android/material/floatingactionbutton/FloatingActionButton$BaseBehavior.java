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
public class FloatingActionButton$BaseBehavior<T> extends kt3 {
    public FloatingActionButton$BaseBehavior() {
    }

    @Override // defpackage.kt3
    public final boolean e(View view) {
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

    public FloatingActionButton$BaseBehavior(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvb.FloatingActionButton_Behavior_Layout);
        typedArrayObtainStyledAttributes.getBoolean(xvb.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}
