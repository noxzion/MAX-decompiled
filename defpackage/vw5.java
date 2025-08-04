package defpackage;

import androidx.media3.common.PlaybackException;
import java.util.List;

/* loaded from: classes.dex */
public final class vw5 implements hya {
    public final qza a;
    public final hya b;

    public vw5(qza qzaVar, hya hyaVar) {
        this.a = qzaVar;
        this.b = hyaVar;
    }

    @Override // defpackage.hya
    public final void H(int i, l68 l68Var) {
        this.b.H(i, l68Var);
    }

    @Override // defpackage.hya
    public final void O(boolean z) {
        this.b.O(z);
    }

    @Override // defpackage.hya
    public final void S(vw3 vw3Var) {
        this.b.S(vw3Var);
    }

    @Override // defpackage.hya
    public final void X(spe speVar) {
        this.b.X(speVar);
    }

    @Override // defpackage.hya
    public final void Y(kya kyaVar, fya fyaVar) {
        this.b.Y(this.a, fyaVar);
    }

    @Override // defpackage.hya
    public final void a0(long j) {
        this.b.a0(j);
    }

    @Override // defpackage.hya
    public final void b(int i) {
        this.b.b(i);
    }

    @Override // defpackage.hya
    public final void b0(z78 z78Var) {
        this.b.b0(z78Var);
    }

    @Override // defpackage.hya
    public final void c(boolean z) {
        this.b.c(z);
    }

    @Override // defpackage.hya
    public final void c0(z78 z78Var) {
        this.b.c0(z78Var);
    }

    @Override // defpackage.hya
    public final void d(int i, boolean z) {
        this.b.d(i, z);
    }

    @Override // defpackage.hya
    public final void d0(long j) {
        this.b.d0(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw5)) {
            return false;
        }
        vw5 vw5Var = (vw5) obj;
        if (this.a.equals(vw5Var.a)) {
            return this.b.equals(vw5Var.b);
        }
        return false;
    }

    @Override // defpackage.hya
    public final void f(float f) {
        this.b.f(f);
    }

    @Override // defpackage.hya
    public final void f0(vje vjeVar, int i) {
        this.b.f0(vjeVar, i);
    }

    @Override // defpackage.hya
    public final void h(int i) {
        this.b.h(i);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.hya
    public final void i(int i, boolean z) {
        this.b.i(i, z);
    }

    @Override // defpackage.hya
    public final void i0() {
        this.b.i0();
    }

    @Override // defpackage.hya
    public final void j(boolean z) {
        this.b.j(z);
    }

    @Override // defpackage.hya
    public final void k(List list) {
        this.b.k(list);
    }

    @Override // defpackage.hya
    public final void l(int i, boolean z) {
        this.b.l(i, z);
    }

    @Override // defpackage.hya
    public final void m(int i, int i2) {
        this.b.m(i, i2);
    }

    @Override // defpackage.hya
    public final void n(boolean z) {
        this.b.n(z);
    }

    @Override // defpackage.hya
    public final void o(boolean z) {
        this.b.c(z);
    }

    @Override // defpackage.hya
    public final void onRepeatModeChanged(int i) {
        this.b.onRepeatModeChanged(i);
    }

    @Override // defpackage.hya
    public final void p(int i) {
        this.b.p(i);
    }

    @Override // defpackage.hya
    public final void p0(wxa wxaVar) {
        this.b.p0(wxaVar);
    }

    @Override // defpackage.hya
    public final void q(jya jyaVar, jya jyaVar2, int i) {
        this.b.q(jyaVar, jyaVar2, i);
    }

    @Override // defpackage.hya
    public final void q0(eya eyaVar) {
        this.b.q0(eyaVar);
    }

    @Override // defpackage.hya
    public final void r0(PlaybackException playbackException) {
        this.b.r0(playbackException);
    }

    @Override // defpackage.hya
    public final void s0(a39 a39Var) {
        this.b.s0(a39Var);
    }

    @Override // defpackage.hya
    public final void t0(uf4 uf4Var) {
        this.b.t0(uf4Var);
    }

    @Override // defpackage.hya
    public final void u0(long j) {
        this.b.u0(j);
    }

    @Override // defpackage.hya
    public final void v(k20 k20Var) {
        this.b.v(k20Var);
    }

    @Override // defpackage.hya
    public final void w(r8f r8fVar) {
        this.b.w(r8fVar);
    }

    @Override // defpackage.hya
    public final void x0(PlaybackException playbackException) {
        this.b.x0(playbackException);
    }

    @Override // defpackage.hya
    public final void z(mpe mpeVar) {
        this.b.z(mpeVar);
    }
}
