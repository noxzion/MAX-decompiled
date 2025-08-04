package defpackage;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class ecc implements ot1 {
    public final ot1 b;
    public final /* synthetic */ int c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ecc(ot1 ot1Var) {
        this(ot1Var, (byte) 0);
        this.c = 0;
        this.d = ot1Var;
    }

    @Override // defpackage.ot1
    public final void a() {
        this.b.a();
    }

    @Override // defpackage.ot1
    public ch7 b(float f) {
        switch (this.c) {
            case 0:
                return ((ot1) this.d).b(f);
            default:
                return q(f);
        }
    }

    @Override // defpackage.ot1
    public final void c(ia3 ia3Var) {
        this.b.c(ia3Var);
    }

    @Override // defpackage.ot1
    public ch7 d(float f) {
        switch (this.c) {
            case 0:
                return ((ot1) this.d).d(f);
            default:
                return r(f);
        }
    }

    @Override // defpackage.ot1
    public final Rect e() {
        return this.b.e();
    }

    @Override // defpackage.ot1
    public final void f(int i) {
        this.b.f(i);
    }

    @Override // defpackage.ot1
    public final void g(aq6 aq6Var) {
        this.b.g(aq6Var);
    }

    @Override // defpackage.ot1
    public ch7 h(ws4 ws4Var) {
        switch (this.c) {
            case 0:
                return ((ot1) this.d).h(ws4Var);
            default:
                return s(ws4Var);
        }
    }

    @Override // defpackage.ot1
    public ch7 i(ArrayList arrayList, int i, int i2) {
        switch (this.c) {
            case 1:
                e07.j("Only support one capture config.", arrayList.size() == 1);
                ch7 ch7VarL = this.b.l(i, i2);
                j36 j36VarA = j36.a(ch7VarL);
                n36 n36Var = new n36(ch7VarL, 2);
                mh4 mh4VarJ = pa2.j();
                j36VarA.getClass();
                return ct0.b(Collections.singletonList(ct0.N(ct0.N(ct0.N(j36VarA, n36Var, mh4VarJ), new joc(this, 24, arrayList), pa2.j()), new n36(ch7VarL, 3), pa2.j())));
            default:
                return t(arrayList, i, i2);
        }
    }

    @Override // defpackage.ot1
    public final void j(y1d y1dVar) {
        this.b.j(y1dVar);
    }

    @Override // defpackage.ot1
    public ch7 k(boolean z) {
        switch (this.c) {
            case 0:
                return ((ot1) this.d).k(z);
            default:
                return p(z);
        }
    }

    @Override // defpackage.ot1
    public final ch7 l(int i, int i2) {
        return this.b.l(i, i2);
    }

    @Override // defpackage.ot1
    public final ia3 m() {
        return this.b.m();
    }

    @Override // defpackage.ot1
    public final void n() {
        this.b.n();
    }

    @Override // defpackage.ot1
    public final void o() {
        this.b.o();
    }

    public final ch7 p(boolean z) {
        return this.b.k(z);
    }

    public final ch7 q(float f) {
        return this.b.b(f);
    }

    public final ch7 r(float f) {
        return this.b.d(f);
    }

    public final ch7 s(ws4 ws4Var) {
        return this.b.h(ws4Var);
    }

    public final ch7 t(ArrayList arrayList, int i, int i2) {
        return this.b.i(arrayList, i, i2);
    }

    public ecc(ot1 ot1Var, byte b) {
        this.b = ot1Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ecc(ot1 ot1Var, sic sicVar) {
        this(ot1Var, (byte) 0);
        this.c = 1;
        this.d = sicVar;
    }
}
