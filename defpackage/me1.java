package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class me1 implements ne1 {
    public final le1 a;
    public final k88 b;
    public final k88 c;
    public final k88 d;
    public final boolean e;
    public final boolean f;
    public final t8f g;
    public final t8f h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final List u;
    public final int v;

    public me1(le1 le1Var, k88 k88Var, k88 k88Var2, k88 k88Var3, boolean z, boolean z2, t8f t8fVar, t8f t8fVar2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, long j, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, List list, int i) {
        this.a = le1Var;
        this.b = k88Var;
        this.c = k88Var2;
        this.d = k88Var3;
        this.e = z;
        this.f = z2;
        this.g = t8fVar;
        this.h = t8fVar2;
        this.i = z3;
        this.j = z4;
        this.k = z5;
        this.l = z6;
        this.m = z7;
        this.n = j;
        this.o = z8;
        this.p = z9;
        this.q = z10;
        this.r = z11;
        this.s = z12;
        this.t = z13;
        this.u = list;
        this.v = i;
    }

    @Override // defpackage.ne1
    public final boolean b() {
        return this.e;
    }

    @Override // defpackage.ne1
    public final boolean e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof me1)) {
            return false;
        }
        me1 me1Var = (me1) obj;
        return hhd.f(this.a, me1Var.a) && this.b == me1Var.b && this.c == me1Var.c && this.d == me1Var.d && this.e == me1Var.e && this.f == me1Var.f && hhd.f(this.g, me1Var.g) && hhd.f(this.h, me1Var.h) && this.i == me1Var.i && this.j == me1Var.j && this.k == me1Var.k && this.l == me1Var.l && this.m == me1Var.m && this.n == me1Var.n && this.o == me1Var.o && this.p == me1Var.p && this.q == me1Var.q && this.r == me1Var.r && this.s == me1Var.s && this.t == me1Var.t && hhd.f(this.u, me1Var.u) && this.v == me1Var.v;
    }

    @Override // defpackage.ne1
    public final boolean f() {
        return this.f;
    }

    @Override // defpackage.ne1
    public final boolean g() {
        return this.p;
    }

    @Override // defpackage.ne1
    public final le1 getId() {
        return this.a;
    }

    @Override // defpackage.ne1
    public final boolean h() {
        return this.r;
    }

    public final int hashCode() {
        return hr1.t(this.v) + c3d.f(this.u, th2.f(th2.f(th2.f(th2.f(th2.f(th2.f(sxe.m(th2.f(th2.f(th2.f(th2.f(th2.f((this.h.hashCode() + ((this.g.hashCode() + th2.f(th2.f((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e), 31, this.f)) * 31)) * 31, 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31);
    }

    @Override // defpackage.ne1
    public final boolean i() {
        return this.j;
    }

    @Override // defpackage.ne1
    public final boolean isConnected() {
        return this.l;
    }

    @Override // defpackage.ne1
    public final boolean k() {
        return this.q;
    }

    @Override // defpackage.ne1
    public final boolean n() {
        return this.k;
    }

    @Override // defpackage.ne1
    public final boolean o() {
        return this.o;
    }

    @Override // defpackage.ne1
    public final t8f p() {
        return this.h;
    }

    @Override // defpackage.ne1
    public final int r() {
        return this.v;
    }

    @Override // defpackage.ne1
    public final t8f s() {
        return this.g;
    }

    @Override // defpackage.ne1
    public final boolean t() {
        return this.m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallParticipantImpl(id=");
        sb.append(this.a);
        sb.append(", audioOptionState=");
        sb.append(this.b);
        sb.append(", videoOptionState=");
        sb.append(this.c);
        sb.append(", screenShareOptionState=");
        sb.append(this.d);
        sb.append(", isAudioEnabled=");
        sb.append(this.e);
        sb.append(", isShareAudioEnabled=");
        sb.append(this.f);
        sb.append(", videoState=");
        sb.append(this.g);
        sb.append(", screenCaptureState=");
        sb.append(this.h);
        sb.append(", isCreator=");
        sb.append(this.i);
        sb.append(", isAdmin=");
        sb.append(this.j);
        sb.append(", isConnectedOnce=");
        sb.append(this.k);
        sb.append(", isConnected=");
        sb.append(this.l);
        sb.append(", isAccepted=");
        sb.append(this.m);
        sb.append(", acceptCallEpochMs=");
        sb.append(this.n);
        sb.append(", isSelf=");
        sb.append(this.o);
        sb.append(", isPrimarySpeaker=");
        sb.append(this.p);
        sb.append(", isTalking=");
        sb.append(this.q);
        sb.append(", isRaiseHand=");
        sb.append(this.r);
        sb.append(", hasRegisteredPeers=");
        sb.append(this.s);
        sb.append(", hasMediaBytes=");
        sb.append(this.t);
        sb.append(", movies=");
        sb.append(this.u);
        sb.append(", networkStatus=");
        int i = this.v;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "BAD" : "MEDIUM" : "GOOD");
        sb.append(")");
        return sb.toString();
    }
}
