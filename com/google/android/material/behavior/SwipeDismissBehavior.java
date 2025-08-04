package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.eaf;
import defpackage.g4;
import defpackage.iaf;
import defpackage.kt3;
import defpackage.u5g;
import defpackage.u6e;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends kt3 {
    public iaf a;
    public boolean b;
    public boolean c;
    public int d = 2;
    public final float e = 0.5f;
    public float f = 0.0f;
    public float g = 0.5f;
    public final u6e h = new u6e(this);

    @Override // defpackage.kt3
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zH = this.b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zH = coordinatorLayout.h(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.b = zH;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.b = false;
        }
        if (!zH) {
            return false;
        }
        if (this.a == null) {
            this.a = new iaf(coordinatorLayout.getContext(), coordinatorLayout, this.h);
        }
        return !this.c && this.a.o(motionEvent);
    }

    @Override // defpackage.kt3
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = eaf.a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            eaf.h(view, 1048576);
            eaf.e(view, 0);
            if (x(view)) {
                eaf.i(view, g4.j, new u5g(29, this));
            }
        }
        return false;
    }

    @Override // defpackage.kt3
    public final boolean w(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.a == null) {
            return false;
        }
        if (this.c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.a.i(motionEvent);
        return true;
    }

    public boolean x(View view) {
        return true;
    }
}
