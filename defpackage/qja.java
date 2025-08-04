package defpackage;

/* loaded from: classes.dex */
public final class qja implements ne1, vl1 {
    public static final qja c = new qja(xja.a(), new cze(0, "", "", true, null));
    public final ne1 a;
    public final vl1 b;

    public qja(ne1 ne1Var, vl1 vl1Var) {
        this.a = ne1Var;
        this.b = vl1Var;
    }

    @Override // defpackage.ne1
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.ne1
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.vl1
    public final boolean c() {
        return this.b.c();
    }

    @Override // defpackage.vl1
    public final long d() {
        return this.b.d();
    }

    @Override // defpackage.ne1
    public final boolean e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qja)) {
            return false;
        }
        qja qjaVar = (qja) obj;
        return hhd.f(this.a, qjaVar.a) && hhd.f(this.b, qjaVar.b);
    }

    @Override // defpackage.ne1
    public final boolean f() {
        return this.a.f();
    }

    @Override // defpackage.ne1
    public final boolean g() {
        return this.a.g();
    }

    @Override // defpackage.ne1
    public final le1 getId() {
        return this.a.getId();
    }

    @Override // defpackage.vl1
    public final String getName() {
        return this.b.getName();
    }

    @Override // defpackage.ne1
    public final boolean h() {
        return this.a.h();
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.ne1
    public final boolean i() {
        return this.a.i();
    }

    @Override // defpackage.ne1
    public final boolean isConnected() {
        return this.a.isConnected();
    }

    @Override // defpackage.ne1
    public final boolean isScreenCaptureEnabled() {
        return this.a.isScreenCaptureEnabled();
    }

    @Override // defpackage.vl1
    public final CharSequence j() {
        return this.b.j();
    }

    @Override // defpackage.ne1
    public final boolean k() {
        return this.a.k();
    }

    @Override // defpackage.ne1
    public final boolean l() {
        return this.a.l();
    }

    @Override // defpackage.ne1
    public final boolean m() {
        return this.a.m();
    }

    @Override // defpackage.ne1
    public final boolean n() {
        return this.a.n();
    }

    @Override // defpackage.ne1
    public final boolean o() {
        return this.a.o();
    }

    @Override // defpackage.ne1
    public final t8f p() {
        return this.a.p();
    }

    @Override // defpackage.vl1
    public final String q() {
        return this.b.q();
    }

    @Override // defpackage.ne1
    public final int r() {
        return this.a.r();
    }

    @Override // defpackage.ne1
    public final t8f s() {
        return this.a.s();
    }

    @Override // defpackage.ne1
    public final boolean t() {
        return this.a.t();
    }

    public final String toString() {
        return "ParticipantPair(member=" + this.a + ", user=" + this.b + ")";
    }
}
