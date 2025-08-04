package defpackage;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes2.dex */
public final class ww4 extends gf {
    public final View l;
    public final Rect m;
    public int n;
    public int o;
    public int p;
    public boolean q;

    public ww4(ih0 ih0Var, View view) {
        super(ih0Var, new sy6(0, null, 3), 1, null, 56);
        this.l = view;
        this.m = new Rect();
    }

    @Override // defpackage.gf
    public final void g(nsf nsfVar, s5c s5cVar) {
        lsf lsfVar = nsfVar.a;
        int i = lsfVar.f(8).d;
        int i2 = lsfVar.f(7).d;
        boolean z = i == 0;
        int i3 = ((qy6) s5cVar.c).d;
        this.p = i3;
        Rect rect = this.m;
        this.o = Math.abs(((this.a.getHeight() + ((z ? (rect.bottom + i2) - i3 : (rect.bottom + i3) - i2) - rect.top)) / 2) - this.n);
    }

    @Override // defpackage.gf
    public final nsf h(nsf nsfVar) {
        if (this.q) {
            return nsfVar;
        }
        lsf lsfVar = nsfVar.a;
        qy6 qy6VarF = lsfVar.f(this.j);
        qy6 qy6VarF2 = lsfVar.f(this.d);
        qy6 qy6VarB = qy6.b(qy6VarF.a - qy6VarF2.a, qy6VarF.b - qy6VarF2.b, qy6VarF.c - qy6VarF2.c, qy6VarF.d - qy6VarF2.d);
        this.a.setTranslationY((qy6.b(Math.max(qy6VarB.a, 0), Math.max(qy6VarB.b, 0), Math.max(qy6VarB.c, 0), Math.max(qy6VarB.d, 0)).d / (this.p - r0)) * this.o);
        return nsfVar;
    }

    @Override // defpackage.gf
    public final void i() {
        this.a.setTranslationY(0.0f);
        this.q = false;
    }

    @Override // defpackage.gf
    public final void j() {
        this.l.getGlobalVisibleRect(this.m);
        this.n = this.a.getBottom();
    }
}
