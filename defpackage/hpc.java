package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class hpc implements rcf {
    public final /* synthetic */ j1c a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Rect d;
    public final /* synthetic */ int e;

    public hpc(j1c j1cVar, Rect rect, Rect rect2, Rect rect3, int i) {
        this.a = j1cVar;
        this.b = rect;
        this.c = rect2;
        this.d = rect3;
        this.e = i;
    }

    @Override // defpackage.rcf
    public final void a() {
    }

    @Override // defpackage.rcf
    public final void b() {
        j1c j1cVar = this.a;
        View view = (View) j1cVar.c;
        RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
        if (recyclerView != null) {
            z3d.L(recyclerView, new qta(recyclerView, 1));
        }
        j1cVar.c = null;
    }

    @Override // defpackage.rcf
    public final void c(Rect rect, View view) {
        hhd hhdVarH;
        t0b callback;
        j1c j1cVar = this.a;
        if (((View) j1cVar.c) == null) {
            View viewI = j1c.i(view);
            if (viewI == null) {
                viewI = (View) view.getParent();
            }
            j1cVar.c = viewI;
            RecyclerView recyclerView = viewI instanceof RecyclerView ? (RecyclerView) viewI : null;
            if (recyclerView != null) {
                z3d.L(recyclerView, new qta(recyclerView, 2));
            }
        }
        View view2 = (View) j1cVar.b;
        Rect rect2 = this.b;
        mcf.d(rect2, view2);
        ViewParent parent = view2.getParent();
        z0b z0bVar = parent instanceof z0b ? (z0b) parent : null;
        int iC = (z0bVar == null || (callback = z0bVar.getCallback()) == null) ? rect2.top : callback.c();
        View view3 = (View) j1cVar.c;
        Rect rect3 = this.c;
        if (view3 != null) {
            mcf.d(rect3, view3);
        }
        int i = rect3.top;
        int i2 = this.e;
        Rect rect4 = this.d;
        rect4.top = i + i2;
        rect4.bottom = iC - i2;
        rect4.left = rect3.left;
        rect4.right = rect3.right;
        if (rect4.contains(rect) || (hhdVarH = j1c.h(view)) == null) {
            return;
        }
        hhdVarH.u(rect, rect4);
    }
}
