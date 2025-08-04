package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.io.IOException;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class g44 implements hya, cf8, ho4 {
    public final SparseArray X;
    public qh7 Y;
    public kya Z;
    public final z7e a;
    public final qje b;
    public final tje c;
    public final yd3 o;
    public h8e w0;
    public boolean x0;

    public g44(z7e z7eVar) {
        z7eVar.getClass();
        this.a = z7eVar;
        this.Y = new qh7(oze.w(), z7eVar, new t34(3));
        qje qjeVar = new qje();
        this.b = qjeVar;
        this.c = new tje();
        yd3 yd3Var = new yd3();
        yd3Var.a = qjeVar;
        po5 po5Var = ws6.b;
        yd3Var.b = e8c.X;
        yd3Var.c = j8c.w0;
        this.o = yd3Var;
        this.X = new SparseArray();
    }

    @Override // defpackage.cf8
    public final void A(int i, se8 se8Var, i78 i78Var) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1005, new d44(gdVarG, i78Var, 0));
    }

    @Override // defpackage.ho4
    public final void B(int i, se8 se8Var) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1026, new u34(gdVarG, 4));
    }

    @Override // defpackage.ho4
    public final void C(int i, se8 se8Var) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1023, new u34(gdVarG, 6));
    }

    @Override // defpackage.ho4
    public final void D(int i, se8 se8Var) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1027, new u34(gdVarG, 3));
    }

    @Override // defpackage.cf8
    public final void E(int i, se8 se8Var, i78 i78Var) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1004, new d44(gdVarG, i78Var, 1));
    }

    public final gd F(vje vjeVar, int i, se8 se8Var) {
        long jB0;
        se8 se8Var2 = vjeVar.q() ? null : se8Var;
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = vjeVar.equals(this.Z.x0()) && i == this.Z.p0();
        long jH0 = 0;
        if (se8Var2 == null || !se8Var2.b()) {
            if (z) {
                jB0 = this.Z.b0();
                return new gd(jElapsedRealtime, vjeVar, i, se8Var2, jB0, this.Z.x0(), this.Z.p0(), (se8) this.o.d, this.Z.k(), this.Z.q());
            }
            if (!vjeVar.q()) {
                jH0 = oze.h0(vjeVar.n(i, this.c, 0L).l);
            }
        } else if (z && this.Z.o0() == se8Var2.b && this.Z.O() == se8Var2.c) {
            jH0 = this.Z.k();
        }
        jB0 = jH0;
        return new gd(jElapsedRealtime, vjeVar, i, se8Var2, jB0, this.Z.x0(), this.Z.p0(), (se8) this.o.d, this.Z.k(), this.Z.q());
    }

    public final gd G(int i, se8 se8Var) {
        this.Z.getClass();
        if (se8Var != null) {
            return ((vje) ((zs6) this.o.c).get(se8Var)) != null ? e(se8Var) : F(vje.a, i, se8Var);
        }
        vje vjeVarX0 = this.Z.x0();
        if (i >= vjeVarX0.p()) {
            vjeVarX0 = vje.a;
        }
        return F(vjeVarX0, i, null);
    }

    @Override // defpackage.hya
    public final void H(int i, l68 l68Var) {
        gd gdVarA = a();
        J(gdVarA, 1, new p34(gdVarA, l68Var, i));
    }

    public final gd I() {
        return e((se8) this.o.f);
    }

    public final void J(gd gdVar, int i, lh7 lh7Var) {
        this.X.put(i, gdVar);
        this.Y.f(i, lh7Var);
    }

    public final void K(kya kyaVar, Looper looper) {
        oyb.k(this.Z == null || ((ws6) this.o.b).isEmpty());
        this.Z = kyaVar;
        this.w0 = this.a.a(looper, null);
        qh7 qh7Var = this.Y;
        this.Y = new qh7(qh7Var.d, looper, qh7Var.a, new j9(this, 23, kyaVar), qh7Var.i);
    }

    @Override // defpackage.hya
    public final void O(boolean z) {
        gd gdVarA = a();
        J(gdVarA, 9, new n34(gdVarA, z, 2));
    }

    @Override // defpackage.hya
    public final void S(vw3 vw3Var) {
        J(a(), 27, new t34(21));
    }

    @Override // defpackage.hya
    public final void X(spe speVar) {
        gd gdVarA = a();
        J(gdVarA, 2, new j9(gdVarA, 25, speVar));
    }

    @Override // defpackage.hya
    public final void Y(kya kyaVar, fya fyaVar) {
    }

    public final gd a() {
        return e((se8) this.o.d);
    }

    @Override // defpackage.hya
    public final void a0(long j) {
        J(a(), 16, new z34(15));
    }

    @Override // defpackage.hya
    public final void b(int i) {
        gd gdVarA = a();
        J(gdVarA, 6, new p34(gdVarA, i, 0));
    }

    @Override // defpackage.hya
    public final void b0(z78 z78Var) {
        J(a(), 14, new z34(8));
    }

    @Override // defpackage.hya
    public final void c(boolean z) {
        gd gdVarA = a();
        J(gdVarA, 3, new n34(gdVarA, z, 3));
    }

    @Override // defpackage.hya
    public final void c0(z78 z78Var) {
        J(a(), 15, new z34(6));
    }

    @Override // defpackage.hya
    public final void d(int i, boolean z) {
        gd gdVarA = a();
        J(gdVarA, 5, new s34(gdVarA, z, i));
    }

    @Override // defpackage.hya
    public final void d0(long j) {
        J(a(), 17, new z34(18));
    }

    public final gd e(se8 se8Var) {
        this.Z.getClass();
        vje vjeVar = se8Var == null ? null : (vje) ((zs6) this.o.c).get(se8Var);
        if (se8Var != null && vjeVar != null) {
            return F(vjeVar, vjeVar.h(se8Var.a, this.b).c, se8Var);
        }
        int iP0 = this.Z.p0();
        vje vjeVarX0 = this.Z.x0();
        if (iP0 >= vjeVarX0.p()) {
            vjeVarX0 = vje.a;
        }
        return F(vjeVarX0, iP0, null);
    }

    @Override // defpackage.hya
    public final void f(float f) {
        gd gdVarI = I();
        J(gdVarI, 22, new a44(gdVarI, f));
    }

    @Override // defpackage.hya
    public final void f0(vje vjeVar, int i) {
        kya kyaVar = this.Z;
        kyaVar.getClass();
        yd3 yd3Var = this.o;
        yd3Var.d = yd3.d(kyaVar, (ws6) yd3Var.b, (se8) yd3Var.e, (qje) yd3Var.a);
        yd3Var.f(kyaVar.x0());
        gd gdVarA = a();
        J(gdVarA, 0, new p34(gdVarA, i, 5));
    }

    @Override // defpackage.cf8
    public final void g(int i, se8 se8Var, yi7 yi7Var, i78 i78Var, IOException iOException, boolean z) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1003, new q34(gdVarG, yi7Var, i78Var, iOException, z));
    }

    @Override // defpackage.hya
    public final void h(int i) {
        gd gdVarA = a();
        J(gdVarA, 4, new p34(gdVarA, i, 2));
    }

    @Override // defpackage.hya
    public final void i(int i, boolean z) {
        J(a(), 30, new no3(29));
    }

    @Override // defpackage.hya
    public final void i0() {
    }

    @Override // defpackage.hya
    public final void j(boolean z) {
        gd gdVarI = I();
        J(gdVarI, 23, new n34(gdVarI, z, 1));
    }

    @Override // defpackage.hya
    public final void k(List list) {
        J(a(), 27, new t34(1));
    }

    @Override // defpackage.hya
    public final void l(int i, boolean z) {
        J(a(), -1, new no3(18));
    }

    @Override // defpackage.hya
    public final void m(int i, int i2) {
        gd gdVarI = I();
        J(gdVarI, 24, new y34(i, i2, gdVarI));
    }

    @Override // defpackage.hya
    public final void n(boolean z) {
        gd gdVarA = a();
        J(gdVarA, 7, new n34(gdVarA, z, 0));
    }

    @Override // defpackage.hya
    public final void o(boolean z) {
    }

    @Override // defpackage.hya
    public final void onRepeatModeChanged(int i) {
        gd gdVarA = a();
        J(gdVarA, 8, new p34(gdVarA, i, 3));
    }

    @Override // defpackage.hya
    public final void p(int i) {
    }

    @Override // defpackage.hya
    public final void p0(wxa wxaVar) {
        gd gdVarA = a();
        J(gdVarA, 12, new j9(gdVarA, 22, wxaVar));
    }

    @Override // defpackage.hya
    public final void q(jya jyaVar, jya jyaVar2, int i) {
        if (i == 1) {
            this.x0 = false;
        }
        kya kyaVar = this.Z;
        kyaVar.getClass();
        yd3 yd3Var = this.o;
        yd3Var.d = yd3.d(kyaVar, (ws6) yd3Var.b, (se8) yd3Var.e, (qje) yd3Var.a);
        gd gdVarA = a();
        J(gdVarA, 11, new ic0(gdVarA, i, jyaVar, jyaVar2));
    }

    @Override // defpackage.hya
    public final void q0(eya eyaVar) {
        J(a(), 13, new z34(1));
    }

    @Override // defpackage.cf8
    public final void r(int i, se8 se8Var, yi7 yi7Var, i78 i78Var) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1002, new z34(gdVarG, yi7Var, i78Var, 22));
    }

    @Override // defpackage.hya
    public final void r0(PlaybackException playbackException) {
        se8 se8Var;
        J((!(playbackException instanceof ExoPlaybackException) || (se8Var = ((ExoPlaybackException) playbackException).D0) == null) ? a() : e(se8Var), 10, new no3(28));
    }

    @Override // defpackage.ho4
    public final void s(int i, se8 se8Var, Exception exc) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, new e44(gdVarG, 0, exc));
    }

    @Override // defpackage.hya
    public final void s0(a39 a39Var) {
        gd gdVarA = a();
        J(gdVarA, 28, new j9(gdVarA, 24, a39Var));
    }

    @Override // defpackage.cf8
    public final void t(int i, se8 se8Var, yi7 yi7Var, i78 i78Var) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, MultiFileUploader.MSG_TRY_UPLOAD_NEXT, new z34(gdVarG, yi7Var, i78Var, 24));
    }

    @Override // defpackage.hya
    public final void t0(uf4 uf4Var) {
        J(a(), 29, new t34(9));
    }

    @Override // defpackage.ho4
    public final void u(int i, se8 se8Var, int i2) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1022, new p34(gdVarG, i2, 4));
    }

    @Override // defpackage.hya
    public final void u0(long j) {
        J(a(), 18, new z34(16));
    }

    @Override // defpackage.hya
    public final void v(k20 k20Var) {
        gd gdVarI = I();
        J(gdVarI, 20, new j9(gdVarI, 28, k20Var));
    }

    @Override // defpackage.hya
    public final void w(r8f r8fVar) {
        gd gdVarI = I();
        J(gdVarI, 25, new j9(gdVarI, 29, r8fVar));
    }

    @Override // defpackage.cf8
    public final void x(int i, se8 se8Var, yi7 yi7Var, i78 i78Var) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1000, new z34(gdVarG, yi7Var, i78Var, 20));
    }

    @Override // defpackage.hya
    public final void x0(PlaybackException playbackException) {
        se8 se8Var;
        gd gdVarA = (!(playbackException instanceof ExoPlaybackException) || (se8Var = ((ExoPlaybackException) playbackException).D0) == null) ? a() : e(se8Var);
        J(gdVarA, 10, new j9(gdVarA, 26, playbackException));
    }

    @Override // defpackage.ho4
    public final void y(int i, se8 se8Var) {
        gd gdVarG = G(i, se8Var);
        J(gdVarG, 1025, new u34(gdVarG, 5));
    }

    @Override // defpackage.hya
    public final void z(mpe mpeVar) {
        J(a(), 19, new t34(27));
    }
}
