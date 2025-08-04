package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes.dex */
public final class ycf implements hu1 {
    public final hu1 a;
    public final ecc b;
    public final adf c;
    public final lye o;

    public ycf(hu1 hu1Var, lye lyeVar, sic sicVar) {
        this.a = hu1Var;
        this.o = lyeVar;
        this.b = new ecc(hu1Var.g(), sicVar);
        this.c = new adf(hu1Var.p());
    }

    @Override // defpackage.lye
    public final void c(mye myeVar) {
        gt0.i();
        this.o.c(myeVar);
    }

    @Override // defpackage.lye
    public final void e(mye myeVar) {
        gt0.i();
        this.o.e(myeVar);
    }

    @Override // defpackage.hu1
    public final ns9 f() {
        return this.a.f();
    }

    @Override // defpackage.hu1
    public final ot1 g() {
        return this.b;
    }

    @Override // defpackage.lye
    public final void i(mye myeVar) {
        gt0.i();
        this.o.i(myeVar);
    }

    @Override // defpackage.hu1
    public final void k(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.hu1
    public final void l(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.lye
    public final void m(mye myeVar) {
        gt0.i();
        this.o.m(myeVar);
    }

    @Override // defpackage.hu1
    public final boolean n() {
        return false;
    }

    @Override // defpackage.hu1
    public final fu1 p() {
        return this.c;
    }
}
