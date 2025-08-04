package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class f44 implements gya, bf8, go4 {
    public final SparseArray X;
    public oz2 Y;
    public u2 Z;
    public final y7e a;
    public final pje b;
    public final sje c;
    public final oz2 o;
    public boolean w0;

    public f44(y7e y7eVar) {
        y7eVar.getClass();
        this.a = y7eVar;
        int i = mze.a;
        Looper looperMyLooper = Looper.myLooper();
        this.Y = new oz2(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, y7eVar, new t34(8));
        pje pjeVar = new pje();
        this.b = pjeVar;
        this.c = new sje();
        oz2 oz2Var = new oz2();
        oz2Var.b = pjeVar;
        po5 po5Var = ws6.b;
        oz2Var.a = e8c.X;
        oz2Var.c = j8c.w0;
        this.o = oz2Var;
        this.X = new SparseArray();
    }

    @Override // defpackage.go4
    public final void A(int i, re8 re8Var) {
        Q(O(i, re8Var), 1027, new t34(16));
    }

    @Override // defpackage.gya
    public final void B(j68 j68Var, int i) {
        Q(a(), 1, new t34(0));
    }

    @Override // defpackage.gya
    public final void C(iya iyaVar, iya iyaVar2, int i) {
        if (i == 1) {
            this.w0 = false;
        }
        u2 u2Var = this.Z;
        u2Var.getClass();
        oz2 oz2Var = this.o;
        oz2Var.d = oz2.g(u2Var, (ws6) oz2Var.a, (re8) oz2Var.e, (pje) oz2Var.b);
        Q(a(), 11, new z34(0));
    }

    @Override // defpackage.bf8
    public final void D(int i, re8 re8Var, i78 i78Var) {
        Q(O(i, re8Var), 1004, new no3(24));
    }

    @Override // defpackage.bf8
    public final void E(int i, re8 re8Var, i78 i78Var) {
        Q(O(i, re8Var), 1005, new t34(26));
    }

    @Override // defpackage.go4
    public final void F(int i, re8 re8Var) {
        Q(O(i, re8Var), 1025, new z34(21));
    }

    @Override // defpackage.gya
    public final void G(PlaybackException playbackException) {
        v88 v88Var;
        Q((!(playbackException instanceof ExoPlaybackException) || (v88Var = ((ExoPlaybackException) playbackException).w0) == null) ? a() : M(new re8(v88Var)), 10, new t34(18));
    }

    @Override // defpackage.go4
    public final void H(int i, re8 re8Var) {
        Q(O(i, re8Var), 1026, new z34(14));
    }

    @Override // defpackage.gya
    public final void I(voe voeVar, epe epeVar) {
        Q(a(), 2, new z34(2));
    }

    @Override // defpackage.gya
    public final void J(dya dyaVar) {
        Q(a(), 13, new t34(2));
    }

    @Override // defpackage.bf8
    public final void K(int i, re8 re8Var, xi7 xi7Var, i78 i78Var) {
        Q(O(i, re8Var), MultiFileUploader.MSG_TRY_UPLOAD_NEXT, new no3(19));
    }

    @Override // defpackage.bf8
    public final void L(int i, re8 re8Var, xi7 xi7Var, i78 i78Var) {
        Q(O(i, re8Var), 1000, new t34(24));
    }

    public final fd M(re8 re8Var) {
        this.Z.getClass();
        uje ujeVar = re8Var == null ? null : (uje) ((zs6) this.o.c).get(re8Var);
        if (re8Var != null && ujeVar != null) {
            return N(ujeVar, ujeVar.h(re8Var.a, this.b).c, re8Var);
        }
        int iP0 = this.Z.p0();
        uje ujeVarO1 = this.Z.O1();
        if (iP0 >= ujeVarO1.p()) {
            ujeVarO1 = uje.a;
        }
        return N(ujeVarO1, iP0, null);
    }

    public final fd N(uje ujeVar, int i, re8 re8Var) {
        long jB0;
        re8 re8Var2 = ujeVar.q() ? null : re8Var;
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = ujeVar.equals(this.Z.O1()) && i == this.Z.p0();
        long jM = 0;
        if (re8Var2 == null || !re8Var2.a()) {
            if (z) {
                jB0 = this.Z.b0();
                return new fd(jElapsedRealtime, ujeVar, i, re8Var2, jB0, this.Z.O1(), this.Z.p0(), (re8) this.o.d, this.Z.k(), this.Z.q());
            }
            if (!ujeVar.q()) {
                jM = mze.M(ujeVar.n(i, this.c, 0L).B0);
            }
        } else if (z && this.Z.o0() == re8Var2.b && this.Z.O() == re8Var2.c) {
            jM = this.Z.k();
        }
        jB0 = jM;
        return new fd(jElapsedRealtime, ujeVar, i, re8Var2, jB0, this.Z.O1(), this.Z.p0(), (re8) this.o.d, this.Z.k(), this.Z.q());
    }

    public final fd O(int i, re8 re8Var) {
        this.Z.getClass();
        uje ujeVar = uje.a;
        if (re8Var != null) {
            return ((uje) ((zs6) this.o.c).get(re8Var)) != null ? M(re8Var) : N(ujeVar, i, re8Var);
        }
        uje ujeVarO1 = this.Z.O1();
        if (i < ujeVarO1.p()) {
            ujeVar = ujeVarO1;
        }
        return N(ujeVar, i, null);
    }

    public final fd P() {
        return M((re8) this.o.f);
    }

    public final void Q(fd fdVar, int i, kh7 kh7Var) {
        this.X.put(i, fdVar);
        this.Y.m(i, kh7Var);
    }

    public final void R(u2 u2Var, Looper looper) {
        swb.h(this.Z == null || ((ws6) this.o.a).isEmpty());
        u2Var.getClass();
        this.Z = u2Var;
        this.a.a(looper, null);
        oz2 oz2Var = this.Y;
        this.Y = new oz2((CopyOnWriteArraySet) oz2Var.d, looper, (y7e) oz2Var.b, new zx1(this, u2Var));
    }

    public final fd a() {
        return M((re8) this.o.d);
    }

    @Override // defpackage.gya
    public final void b(int i) {
        Q(a(), 6, new t34(20));
    }

    @Override // defpackage.gya
    public final void c(boolean z) {
        fd fdVarA = a();
        Q(fdVarA, 3, new z34(fdVarA, z));
    }

    @Override // defpackage.gya
    public final void d(int i, boolean z) {
        Q(a(), 5, new no3(14));
    }

    @Override // defpackage.bf8
    public final void e(int i, re8 re8Var, xi7 xi7Var, i78 i78Var) {
        Q(O(i, re8Var), 1002, new z34(23));
    }

    @Override // defpackage.gya
    public final void f(float f) {
        Q(P(), 22, new z34(7));
    }

    @Override // defpackage.go4
    public final void g(int i, re8 re8Var, Exception exc) {
        Q(O(i, re8Var), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, new t34(28));
    }

    @Override // defpackage.gya
    public final void h(int i) {
        Q(a(), 4, new t34(7));
    }

    @Override // defpackage.gya
    public final void i(int i, boolean z) {
        Q(a(), 30, new z34(11));
    }

    @Override // defpackage.gya
    public final void j(boolean z) {
        Q(P(), 23, new z34(17));
    }

    @Override // defpackage.gya
    public final void k(List list) {
        Q(a(), 27, new t34(17));
    }

    @Override // defpackage.gya
    public final void l(int i, boolean z) {
        Q(a(), -1, new no3(20));
    }

    @Override // defpackage.gya
    public final void m(int i, int i2) {
        Q(P(), 24, new no3(25));
    }

    @Override // defpackage.gya
    public final void n(boolean z) {
        Q(a(), 7, new z34(25));
    }

    @Override // defpackage.gya
    public final void o(sf4 sf4Var) {
        Q(a(), 29, new z34(9));
    }

    @Override // defpackage.gya
    public final void onRepeatModeChanged(int i) {
        Q(a(), 8, new t34(13));
    }

    @Override // defpackage.gya
    public final void p() {
        Q(a(), -1, new no3(23));
    }

    @Override // defpackage.gya
    public final void q(y78 y78Var) {
        Q(a(), 14, new no3(16));
    }

    @Override // defpackage.gya
    public final void r(PlaybackException playbackException) {
        v88 v88Var;
        fd fdVarA = (!(playbackException instanceof ExoPlaybackException) || (v88Var = ((ExoPlaybackException) playbackException).w0) == null) ? a() : M(new re8(v88Var));
        Q(fdVarA, 10, new r34(fdVarA, playbackException));
    }

    @Override // defpackage.gya
    public final void s(y29 y29Var) {
        Q(a(), 28, new z34(12));
    }

    @Override // defpackage.gya
    public final void t(upe upeVar) {
        Q(a(), 2, new no3(27));
    }

    @Override // defpackage.bf8
    public final void u(int i, re8 re8Var, xi7 xi7Var, i78 i78Var, IOException iOException, boolean z) {
        fd fdVarO = O(i, re8Var);
        Q(fdVarO, 1003, new q34(fdVarO, xi7Var, i78Var, iOException, z));
    }

    @Override // defpackage.go4
    public final void v(int i, re8 re8Var) {
        Q(O(i, re8Var), 1023, new z34(19));
    }

    @Override // defpackage.go4
    public final void w(int i, re8 re8Var, int i2) {
        fd fdVarO = O(i, re8Var);
        Q(fdVarO, 1022, new z34(fdVarO, i2));
    }

    @Override // defpackage.gya
    public final void x(vxa vxaVar) {
        Q(a(), 12, new no3(17));
    }

    @Override // defpackage.gya
    public final void y(int i) {
        u2 u2Var = this.Z;
        u2Var.getClass();
        oz2 oz2Var = this.o;
        oz2Var.d = oz2.g(u2Var, (ws6) oz2Var.a, (re8) oz2Var.e, (pje) oz2Var.b);
        oz2Var.n(u2Var.O1());
        Q(a(), 0, new z34(4));
    }

    @Override // defpackage.gya
    public final void z(q8f q8fVar) {
        fd fdVarP = P();
        Q(fdVarP, 25, new c44(fdVarP, q8fVar));
    }
}
