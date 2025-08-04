package defpackage;

import android.os.RemoteException;
import androidx.media3.common.PlaybackException;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class ad8 implements hya {
    public final WeakReference a;
    public final WeakReference b;

    public ad8(cd8 cd8Var, qza qzaVar) {
        this.a = new WeakReference(cd8Var);
        this.b = new WeakReference(qzaVar);
    }

    @Override // defpackage.hya
    public final void H(int i, l68 l68Var) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(fzaVar.a, i, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, fzaVar.z, fzaVar.A, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.s(l68Var);
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void O(boolean z) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.k(z);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.C(z);
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void S(vw3 vw3Var) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        PlaybackException playbackException = fzaVar.a;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(playbackException, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, vw3Var, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, fzaVar.z, fzaVar.A, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
    }

    @Override // defpackage.hya
    public final void X(spe speVar) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.b(speVar);
        cd8VarA.c.a(true, false);
        cd8VarA.c(new x48(8));
    }

    public final cd8 a() {
        return (cd8) this.a.get();
    }

    @Override // defpackage.hya
    public final void a0(long j) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(fzaVar.a, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, fzaVar.z, j, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.getClass();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void b(int i) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        cd8VarA.r = fzaVar.d(fzaVar.u, i, fzaVar.t);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.w();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void b0(z78 z78Var) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(fzaVar.a, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, z78Var, fzaVar.A, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.E();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void c(boolean z) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(fzaVar.a, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, z, fzaVar.z, fzaVar.A, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.getClass();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
        cd8VarA.t();
    }

    @Override // defpackage.hya
    public final void c0(z78 z78Var) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        cd8VarA.r = cd8VarA.r.g(z78Var);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.z(z78Var);
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void d(int i, boolean z) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        cd8VarA.r = fzaVar.d(i, fzaVar.x, z);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.t();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void d0(long j) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(fzaVar.a, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, fzaVar.z, fzaVar.A, j, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.getClass();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void f(float f) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        cd8VarA.r = cd8VarA.r.p(f);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.getClass();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void f0(vje vjeVar, int i) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        qza qzaVar = (qza) this.b.get();
        if (qzaVar == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.n(vjeVar, qzaVar.K(), i);
        cd8VarA.c.a(false, true);
        try {
            cd8VarA.h.h.D(vjeVar);
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void h(int i) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        qza qzaVar = (qza) this.b.get();
        if (qzaVar == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.f(i, qzaVar.X());
        cd8VarA.c.a(true, true);
        try {
            kd8 kd8Var = cd8VarA.h.h;
            qzaVar.X();
            kd8Var.v();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void i(int i, boolean z) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.c(i, z);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.q(i, z);
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void i0() {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        cd8VarA.c(new x48(10));
    }

    @Override // defpackage.hya
    public final void n(boolean z) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(fzaVar.a, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, z, fzaVar.w, fzaVar.z, fzaVar.A, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.r();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
        cd8VarA.t();
    }

    @Override // defpackage.hya
    public final void onRepeatModeChanged(int i) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.i(i);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.B(i);
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void p0(wxa wxaVar) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.e(wxaVar);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.u();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void q(jya jyaVar, jya jyaVar2, int i) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.h(jyaVar, jyaVar2, i);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.A();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void q0(eya eyaVar) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        cd8VarA.f(eyaVar);
    }

    @Override // defpackage.hya
    public final void t0(uf4 uf4Var) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(fzaVar.a, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, uf4Var, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, fzaVar.z, fzaVar.A, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.p();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void u0(long j) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(fzaVar.a, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, fzaVar.z, fzaVar.A, fzaVar.B, j, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
    }

    @Override // defpackage.hya
    public final void v(k20 k20Var) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.a(k20Var);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.o(k20Var);
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void w(r8f r8fVar) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(fzaVar.a, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, r8fVar, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, fzaVar.z, fzaVar.A, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.getClass();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void x0(PlaybackException playbackException) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        fza fzaVar = cd8VarA.r;
        vje vjeVar = fzaVar.j;
        boolean zQ = vjeVar.q();
        n2d n2dVar = fzaVar.c;
        oyb.k(zQ || n2dVar.a.b < vjeVar.p());
        cd8VarA.r = new fza(playbackException, fzaVar.b, n2dVar, fzaVar.d, fzaVar.e, fzaVar.f, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, fzaVar.z, fzaVar.A, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
        cd8VarA.c.a(true, true);
        try {
            cd8VarA.h.h.y();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    @Override // defpackage.hya
    public final void z(mpe mpeVar) {
        cd8 cd8VarA = a();
        if (cd8VarA == null) {
            return;
        }
        cd8VarA.u();
        if (((qza) this.b.get()) == null) {
            return;
        }
        cd8VarA.r = cd8VarA.r.o(mpeVar);
        cd8VarA.c.a(true, true);
        cd8VarA.c(new x48(9));
    }
}
