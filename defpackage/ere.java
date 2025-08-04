package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class ere extends wr3 {
    public boolean X;
    public ur3 Y;
    public boolean o;

    @Override // defpackage.wr3
    public final void a() {
        this.X = true;
    }

    @Override // defpackage.wr3
    public final boolean d() {
        return true;
    }

    @Override // defpackage.wr3
    public void f(wr3 wr3Var, rr3 rr3Var) {
        this.o = true;
    }

    @Override // defpackage.wr3
    public final void g(ViewGroup viewGroup, View view, View view2, boolean z, ur3 ur3Var) {
        this.Y = ur3Var;
        if (this.o) {
            ur3Var.q();
            return;
        }
        if (this.X) {
            k(viewGroup, view, view2, null, z);
            ur3Var.q();
        } else {
            lde ldeVar = new lde(5, ur3Var);
            kre kreVarL = l(viewGroup, view, view2, z);
            kreVarL.a(new dre(this, viewGroup, ldeVar));
            m(viewGroup, view, view2, kreVarL, z, new k40(this, viewGroup, kreVarL, view, view2, z, ldeVar, 6));
        }
    }

    public void k(ViewGroup viewGroup, View view, View view2, cre creVar, boolean z) {
        if (view != null && view.getParent() == viewGroup) {
            viewGroup.removeView(view);
        }
        if (view2 == null || view2.getParent() != null) {
            return;
        }
        viewGroup.addView(view2);
    }

    public abstract kre l(ViewGroup viewGroup, View view, View view2, boolean z);

    public void m(ViewGroup viewGroup, View view, View view2, cre creVar, boolean z, k40 k40Var) {
        k40Var.g();
    }
}
