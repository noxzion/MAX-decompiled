package defpackage;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public abstract class fbf extends kt3 {
    public gbf a;
    public int b = 0;

    public fbf() {
    }

    @Override // defpackage.kt3
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        y(coordinatorLayout, view, i);
        if (this.a == null) {
            this.a = new gbf(view);
        }
        gbf gbfVar = this.a;
        View view2 = gbfVar.a;
        gbfVar.b = view2.getTop();
        gbfVar.c = view2.getLeft();
        this.a.a();
        int i2 = this.b;
        if (i2 == 0) {
            return true;
        }
        this.a.b(i2);
        this.b = 0;
        return true;
    }

    public final int x() {
        gbf gbfVar = this.a;
        if (gbfVar != null) {
            return gbfVar.d;
        }
        return 0;
    }

    public void y(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.p(view, i);
    }

    public boolean z(int i) {
        gbf gbfVar = this.a;
        if (gbfVar != null) {
            return gbfVar.b(i);
        }
        this.b = i;
        return false;
    }

    public fbf(int i) {
    }
}
