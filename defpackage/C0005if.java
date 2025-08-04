package defpackage;

/* renamed from: if, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0005if extends gf {
    @Override // defpackage.gf
    public final nsf h(nsf nsfVar) {
        lsf lsfVar = nsfVar.a;
        qy6 qy6VarF = lsfVar.f(this.j);
        qy6 qy6VarF2 = lsfVar.f(this.d);
        qy6 qy6VarB = qy6.b(qy6VarF.a - qy6VarF2.a, qy6VarF.b - qy6VarF2.b, qy6VarF.c - qy6VarF2.c, qy6VarF.d - qy6VarF2.d);
        qy6 qy6VarB2 = qy6.b(Math.max(qy6VarB.a, 0), Math.max(qy6VarB.b, 0), Math.max(qy6VarB.c, 0), Math.max(qy6VarB.d, 0));
        this.a.setTranslationY(qy6VarB2.b - qy6VarB2.d);
        return nsfVar;
    }

    @Override // defpackage.gf
    public final void i() {
        this.a.setTranslationY(0.0f);
    }
}
