package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class y45 implements Handler.Callback, p88 {
    public final pje A0;
    public final long B0;
    public final boolean C0;
    public final dk D0;
    public final ArrayList E0;
    public final y7e F0;
    public final z35 G0;
    public final y88 H0;
    public final pf8 I0;
    public final a94 J0;
    public wtc K0;
    public txa L0;
    public t45 M0;
    public boolean N0;
    public boolean O0;
    public boolean P0;
    public boolean Q0;
    public boolean R0;
    public int S0;
    public boolean U0;
    public boolean V0;
    public boolean W0;
    public final ope X;
    public int X0;
    public final c94 Y;
    public w45 Y0;
    public final bf0 Z;
    public long Z0;
    public final pi0[] a;
    public int a1;
    public final Set b;
    public boolean b1;
    public final pi0[] c;
    public ExoPlaybackException c1;
    public final du7 o;
    public final g8e w0;
    public final HandlerThread x0;
    public final Looper y0;
    public final sje z0;
    public boolean T0 = false;
    public long d1 = -9223372036854775807L;

    public y45(pi0[] pi0VarArr, du7 du7Var, ope opeVar, c94 c94Var, bf0 bf0Var, int i, f44 f44Var, wtc wtcVar, a94 a94Var, boolean z, Looper looper, y7e y7eVar, z35 z35Var, bza bzaVar) {
        this.G0 = z35Var;
        this.a = pi0VarArr;
        this.o = du7Var;
        this.X = opeVar;
        this.Y = c94Var;
        this.Z = bf0Var;
        this.S0 = i;
        this.K0 = wtcVar;
        this.J0 = a94Var;
        this.O0 = z;
        this.F0 = y7eVar;
        this.B0 = c94Var.h;
        this.C0 = c94Var.i;
        txa txaVarH = txa.h(opeVar);
        this.L0 = txaVarH;
        this.M0 = new t45(txaVarH);
        this.c = new pi0[pi0VarArr.length];
        for (int i2 = 0; i2 < pi0VarArr.length; i2++) {
            pi0 pi0Var = pi0VarArr[i2];
            pi0Var.o = i2;
            pi0Var.X = bzaVar;
            this.c[i2] = pi0Var;
        }
        this.D0 = new dk(this, y7eVar);
        this.E0 = new ArrayList();
        this.b = gp0.B();
        this.z0 = new sje();
        this.A0 = new pje();
        du7Var.a = this;
        du7Var.b = bf0Var;
        this.b1 = true;
        Handler handler = new Handler(looper);
        this.H0 = new y88(f44Var, handler);
        this.I0 = new pf8(this, f44Var, handler, bzaVar);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.x0 = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.y0 = looper2;
        this.w0 = y7eVar.a(looper2, this);
    }

    public static Pair E(uje ujeVar, w45 w45Var, boolean z, int i, boolean z2, sje sjeVar, pje pjeVar) {
        Pair pairJ;
        Object objF;
        uje ujeVar2 = w45Var.a;
        if (ujeVar.q()) {
            return null;
        }
        uje ujeVar3 = ujeVar2.q() ? ujeVar : ujeVar2;
        try {
            pairJ = ujeVar3.j(sjeVar, pjeVar, w45Var.b, w45Var.c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (ujeVar.equals(ujeVar3)) {
            return pairJ;
        }
        if (ujeVar.b(pairJ.first) != -1) {
            return (ujeVar3.h(pairJ.first, pjeVar).Y && ujeVar3.n(pjeVar.c, sjeVar, 0L).D0 == ujeVar3.b(pairJ.first)) ? ujeVar.j(sjeVar, pjeVar, ujeVar.h(pairJ.first, pjeVar).c, w45Var.c) : pairJ;
        }
        if (z && (objF = F(sjeVar, pjeVar, i, z2, pairJ.first, ujeVar3, ujeVar)) != null) {
            return ujeVar.j(sjeVar, pjeVar, ujeVar.h(objF, pjeVar).c, -9223372036854775807L);
        }
        return null;
    }

    public static Object F(sje sjeVar, pje pjeVar, int i, boolean z, Object obj, uje ujeVar, uje ujeVar2) {
        int iB = ujeVar.b(obj);
        int i2 = ujeVar.i();
        int iD = iB;
        int iB2 = -1;
        for (int i3 = 0; i3 < i2 && iB2 == -1; i3++) {
            iD = ujeVar.d(iD, pjeVar, sjeVar, i, z);
            if (iD == -1) {
                break;
            }
            iB2 = ujeVar2.b(ujeVar.m(iD));
        }
        if (iB2 == -1) {
            return null;
        }
        return ujeVar2.m(iB2);
    }

    public static void L(pi0 pi0Var, long j) {
        pi0Var.z0 = true;
        if (pi0Var instanceof zfe) {
            zfe zfeVar = (zfe) pi0Var;
            swb.h(zfeVar.z0);
            zfeVar.P0 = j;
        }
    }

    public static boolean q(pi0 pi0Var) {
        return pi0Var.Y != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0 A[PHI: r5 r6 r8
  0x00c0: PHI (r5v4 re8) = (r5v3 re8), (r5v11 re8) binds: [B:32:0x0094, B:34:0x00b9] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r6v2 long) = (r6v1 long), (r6v8 long) binds: [B:32:0x0094, B:34:0x00b9] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r8v2 long) = (r8v1 long), (r8v4 long) binds: [B:32:0x0094, B:34:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(boolean r31, boolean r32, boolean r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y45.A(boolean, boolean, boolean, boolean):void");
    }

    public final void B() {
        t88 t88Var = this.H0.h;
        this.P0 = t88Var != null && t88Var.f.h && this.O0;
    }

    public final void C(long j) {
        t88 t88Var = this.H0.h;
        long j2 = j + (t88Var == null ? 1000000000000L : t88Var.o);
        this.Z0 = j2;
        ((zb8) this.D0.o).a(j2);
        for (pi0 pi0Var : this.a) {
            if (q(pi0Var)) {
                long j3 = this.Z0;
                pi0Var.z0 = false;
                pi0Var.y0 = j3;
                pi0Var.q(j3, false);
            }
        }
        for (t88 t88Var2 = r0.h; t88Var2 != null; t88Var2 = t88Var2.l) {
            for (f55 f55Var : (f55[]) t88Var2.n.X) {
                if (f55Var != null) {
                    f55Var.n();
                }
            }
        }
    }

    public final void D(uje ujeVar, uje ujeVar2) {
        if (ujeVar.q() && ujeVar2.q()) {
            return;
        }
        ArrayList arrayList = this.E0;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            hr1.r(arrayList.get(size));
            throw null;
        }
    }

    public final void G(long j, long j2) {
        g8e g8eVar = this.w0;
        g8eVar.a.removeMessages(2);
        g8eVar.a.sendEmptyMessageAtTime(2, j + j2);
    }

    public final void H(boolean z) throws ExoPlaybackException {
        re8 re8Var = this.H0.h.f.a;
        long J = J(re8Var, this.L0.s, true, false);
        if (J != this.L0.s) {
            txa txaVar = this.L0;
            this.L0 = o(re8Var, J, txaVar.c, txaVar.d, z, 5);
        }
    }

    public final void I(w45 w45Var) throws Throwable {
        long j;
        long j2;
        boolean z;
        re8 re8Var;
        long j3;
        long j4;
        long j5;
        txa txaVar;
        int i;
        this.M0.a(1);
        Pair pairE = E(this.L0.a, w45Var, true, this.S0, this.T0, this.z0, this.A0);
        if (pairE == null) {
            Pair pairH = h(this.L0.a);
            re8Var = (re8) pairH.first;
            long jLongValue = ((Long) pairH.second).longValue();
            z = !this.L0.a.q();
            j = jLongValue;
            j2 = -9223372036854775807L;
        } else {
            Object obj = pairE.first;
            long jLongValue2 = ((Long) pairE.second).longValue();
            long j6 = w45Var.c == -9223372036854775807L ? -9223372036854775807L : jLongValue2;
            re8 re8VarM = this.H0.m(this.L0.a, obj, jLongValue2);
            if (re8VarM.a()) {
                this.L0.a.h(re8VarM.a, this.A0);
                j = this.A0.e(re8VarM.b) == re8VarM.c ? this.A0.Z.b : 0L;
                j2 = j6;
                re8Var = re8VarM;
                z = true;
            } else {
                j = jLongValue2;
                j2 = j6;
                z = w45Var.c == -9223372036854775807L;
                re8Var = re8VarM;
            }
        }
        try {
            if (this.L0.a.q()) {
                this.Y0 = w45Var;
            } else {
                if (pairE != null) {
                    if (re8Var.equals(this.L0.b)) {
                        t88 t88Var = this.H0.h;
                        long jD = (t88Var == null || !t88Var.d || j == 0) ? j : t88Var.a.D(j, this.K0);
                        if (mze.M(jD) == mze.M(this.L0.s) && ((i = (txaVar = this.L0).e) == 2 || i == 3)) {
                            long j7 = txaVar.s;
                            this.L0 = o(re8Var, j7, j2, j7, z, 2);
                            return;
                        }
                        j4 = jD;
                    } else {
                        j4 = j;
                    }
                    boolean z2 = this.L0.e == 4;
                    y88 y88Var = this.H0;
                    long J = J(re8Var, j4, y88Var.h != y88Var.i, z2);
                    boolean z3 = (j != J) | z;
                    try {
                        txa txaVar2 = this.L0;
                        uje ujeVar = txaVar2.a;
                        e0(ujeVar, re8Var, ujeVar, txaVar2.b, j2);
                        z = z3;
                        j5 = J;
                        this.L0 = o(re8Var, j5, j2, j5, z, 2);
                    } catch (Throwable th) {
                        th = th;
                        z = z3;
                        j3 = J;
                        this.L0 = o(re8Var, j3, j2, j3, z, 2);
                        throw th;
                    }
                }
                if (this.L0.e != 1) {
                    V(4);
                }
                A(false, true, false, true);
            }
            j5 = j;
            this.L0 = o(re8Var, j5, j2, j5, z, 2);
        } catch (Throwable th2) {
            th = th2;
            j3 = j;
        }
    }

    public final long J(re8 re8Var, long j, boolean z, boolean z2) throws ExoPlaybackException {
        a0();
        this.Q0 = false;
        if (z2 || this.L0.e == 3) {
            V(2);
        }
        y88 y88Var = this.H0;
        t88 t88Var = y88Var.h;
        t88 t88Var2 = t88Var;
        while (t88Var2 != null && !re8Var.equals(t88Var2.f.a)) {
            t88Var2 = t88Var2.l;
        }
        if (z || t88Var != t88Var2 || (t88Var2 != null && t88Var2.o + j < 0)) {
            pi0[] pi0VarArr = this.a;
            for (pi0 pi0Var : pi0VarArr) {
                b(pi0Var);
            }
            if (t88Var2 != null) {
                while (y88Var.h != t88Var2) {
                    y88Var.a();
                }
                y88Var.k(t88Var2);
                t88Var2.o = 1000000000000L;
                f(new boolean[pi0VarArr.length]);
            }
        }
        if (t88Var2 != null) {
            y88Var.k(t88Var2);
            if (!t88Var2.d) {
                t88Var2.f = t88Var2.f.b(j);
            } else if (t88Var2.e) {
                r88 r88Var = t88Var2.a;
                j = r88Var.k(j);
                r88Var.s(j - this.B0, this.C0);
            }
            C(j);
            s();
        } else {
            y88Var.b();
            C(j);
        }
        k(false);
        this.w0.c(2);
        return j;
    }

    public final void K(kza kzaVar) {
        Looper looper = kzaVar.f;
        if (!looper.getThread().isAlive()) {
            kzaVar.b(false);
            return;
        }
        g8e g8eVarA = this.F0.a(looper, null);
        g8eVarA.a.post(new ii4(this, 20, kzaVar));
    }

    public final void M(AtomicBoolean atomicBoolean, boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
            if (!z) {
                for (pi0 pi0Var : this.a) {
                    if (!q(pi0Var) && this.b.remove(pi0Var)) {
                        pi0Var.y();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void N(q45 q45Var) throws Throwable {
        this.M0.a(1);
        int i = q45Var.c;
        xed xedVar = q45Var.b;
        List list = q45Var.a;
        if (i != -1) {
            this.Y0 = new w45(new tza(list, xedVar), q45Var.c, q45Var.d);
        }
        pf8 pf8Var = this.I0;
        ArrayList arrayList = (ArrayList) pf8Var.b;
        pf8Var.p(0, arrayList.size());
        l(pf8Var.a(arrayList.size(), list, xedVar), false);
    }

    public final void O(boolean z) {
        if (z == this.W0) {
            return;
        }
        this.W0 = z;
        txa txaVar = this.L0;
        int i = txaVar.e;
        if (z || i == 4 || i == 1) {
            this.L0 = txaVar.c(z);
        } else {
            this.w0.c(2);
        }
    }

    public final void P(boolean z) throws ExoPlaybackException {
        this.O0 = z;
        B();
        if (this.P0) {
            y88 y88Var = this.H0;
            if (y88Var.i != y88Var.h) {
                H(true);
                k(false);
            }
        }
    }

    public final void Q(int i, int i2, boolean z, boolean z2) {
        this.M0.a(z2 ? 1 : 0);
        t45 t45Var = this.M0;
        t45Var.a = true;
        t45Var.f = true;
        t45Var.g = i2;
        this.L0 = this.L0.d(i, z);
        this.Q0 = false;
        for (t88 t88Var = this.H0.h; t88Var != null; t88Var = t88Var.l) {
            for (f55 f55Var : (f55[]) t88Var.n.X) {
                if (f55Var != null) {
                    f55Var.c(z);
                }
            }
        }
        if (!W()) {
            a0();
            d0();
            return;
        }
        int i3 = this.L0.e;
        g8e g8eVar = this.w0;
        if (i3 == 3) {
            Y();
            g8eVar.c(2);
        } else if (i3 == 2) {
            g8eVar.c(2);
        }
    }

    public final void R(vxa vxaVar) {
        dk dkVar = this.D0;
        dkVar.g(vxaVar);
        vxa vxaVarD = dkVar.d();
        n(vxaVarD, vxaVarD.a, true, true);
    }

    public final void S(int i) throws ExoPlaybackException {
        this.S0 = i;
        uje ujeVar = this.L0.a;
        y88 y88Var = this.H0;
        y88Var.f = i;
        if (!y88Var.n(ujeVar)) {
            H(true);
        }
        k(false);
    }

    public final void T(boolean z) throws ExoPlaybackException {
        this.T0 = z;
        uje ujeVar = this.L0.a;
        y88 y88Var = this.H0;
        y88Var.g = z;
        if (!y88Var.n(ujeVar)) {
            H(true);
        }
        k(false);
    }

    public final void U(xed xedVar) throws Throwable {
        this.M0.a(1);
        pf8 pf8Var = this.I0;
        int size = ((ArrayList) pf8Var.b).size();
        if (xedVar.b.length != size) {
            xedVar = new xed(new Random(xedVar.a.nextLong())).a(size);
        }
        pf8Var.l = xedVar;
        l(pf8Var.e(), false);
    }

    public final void V(int i) {
        txa txaVar = this.L0;
        if (txaVar.e != i) {
            if (i != 2) {
                this.d1 = -9223372036854775807L;
            }
            this.L0 = txaVar.f(i);
        }
    }

    public final boolean W() {
        txa txaVar = this.L0;
        return txaVar.l && txaVar.m == 0;
    }

    public final boolean X(uje ujeVar, re8 re8Var) {
        if (re8Var.a() || ujeVar.q()) {
            return false;
        }
        int i = ujeVar.h(re8Var.a, this.A0).c;
        sje sjeVar = this.z0;
        ujeVar.o(i, sjeVar);
        return sjeVar.a() && sjeVar.x0 && sjeVar.Y != -9223372036854775807L;
    }

    public final void Y() {
        this.Q0 = false;
        dk dkVar = this.D0;
        dkVar.c = true;
        ((zb8) dkVar.o).b();
        for (pi0 pi0Var : this.a) {
            if (q(pi0Var)) {
                swb.h(pi0Var.Y == 1);
                pi0Var.Y = 2;
                pi0Var.s();
            }
        }
    }

    public final void Z(boolean z, boolean z2) {
        A(z || !this.U0, false, true, false);
        this.M0.a(z2 ? 1 : 0);
        this.Y.b(true);
        V(1);
    }

    public final void a(q45 q45Var, int i) throws Throwable {
        this.M0.a(1);
        pf8 pf8Var = this.I0;
        if (i == -1) {
            i = ((ArrayList) pf8Var.b).size();
        }
        l(pf8Var.a(i, q45Var.a, q45Var.b), false);
    }

    public final void a0() {
        int i;
        dk dkVar = this.D0;
        dkVar.c = false;
        zb8 zb8Var = (zb8) dkVar.o;
        if (zb8Var.b) {
            zb8Var.a(zb8Var.e());
            zb8Var.b = false;
        }
        for (pi0 pi0Var : this.a) {
            if (q(pi0Var) && (i = pi0Var.Y) == 2) {
                swb.h(i == 2);
                pi0Var.Y = 1;
                pi0Var.t();
            }
        }
    }

    public final void b(pi0 pi0Var) {
        if (q(pi0Var)) {
            dk dkVar = this.D0;
            if (pi0Var == ((pi0) dkVar.Y)) {
                dkVar.Z = null;
                dkVar.Y = null;
                dkVar.b = true;
            }
            int i = pi0Var.Y;
            if (i == 2) {
                swb.h(i == 2);
                pi0Var.Y = 1;
                pi0Var.t();
            }
            swb.h(pi0Var.Y == 1);
            pi0Var.b.w();
            pi0Var.Y = 0;
            pi0Var.Z = null;
            pi0Var.w0 = null;
            pi0Var.z0 = false;
            pi0Var.o();
            this.X0--;
        }
    }

    public final void b0() {
        t88 t88Var = this.H0.j;
        boolean z = this.R0 || (t88Var != null && t88Var.a.b());
        txa txaVar = this.L0;
        if (z != txaVar.g) {
            this.L0 = new txa(txaVar.a, txaVar.b, txaVar.c, txaVar.d, txaVar.e, txaVar.f, z, txaVar.h, txaVar.i, txaVar.j, txaVar.k, txaVar.l, txaVar.m, txaVar.n, txaVar.q, txaVar.r, txaVar.s, txaVar.o, txaVar.p);
        }
    }

    @Override // defpackage.hyc
    public final void c(jyc jycVar) {
        this.w0.a(9, (r88) jycVar).b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void c0(ope opeVar) {
        f55[] f55VarArr = (f55[]) opeVar.X;
        c94 c94Var = this.Y;
        int iMax = c94Var.f;
        if (iMax == -1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                pi0[] pi0VarArr = this.a;
                int i3 = 13107200;
                if (i < pi0VarArr.length) {
                    if (f55VarArr[i] != null) {
                        switch (pi0VarArr[i].a) {
                            case ContentLengthStrategy.CHUNKED /* -2 */:
                                i3 = 0;
                                i2 += i3;
                                break;
                            case -1:
                            default:
                                throw new IllegalArgumentException();
                            case 0:
                                i3 = 144310272;
                                i2 += i3;
                                break;
                            case 1:
                                i2 += i3;
                                break;
                            case 2:
                                i3 = 131072000;
                                i2 += i3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i3 = 131072;
                                i2 += i3;
                                break;
                        }
                    }
                    i++;
                } else {
                    iMax = Math.max(13107200, i2);
                }
            }
        }
        c94Var.j = iMax;
        c94Var.a.c(iMax);
    }

    @Override // defpackage.p88
    public final void d(r88 r88Var) {
        this.w0.a(8, r88Var).b();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d0() {
        /*
            Method dump skipped, instructions count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y45.d0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x02e3 A[EDGE_INSN: B:438:0x02e3->B:181:0x02e3 BREAK  A[LOOP:0: B:153:0x0281->B:180:0x02e0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012c A[EDGE_INSN: B:466:0x012c->B:57:0x012c BREAK  A[LOOP:7: B:67:0x014a->B:84:0x017d], EDGE_INSN: B:467:0x012c->B:57:0x012c BREAK  A[LOOP:7: B:67:0x014a->B:84:0x017d], EDGE_INSN: B:468:0x012c->B:57:0x012c BREAK  A[LOOP:7: B:67:0x014a->B:84:0x017d], EDGE_INSN: B:469:0x012c->B:57:0x012c BREAK  A[LOOP:7: B:67:0x014a->B:84:0x017d]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 1740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y45.e():void");
    }

    public final void e0(uje ujeVar, re8 re8Var, uje ujeVar2, re8 re8Var2, long j) {
        if (!X(ujeVar, re8Var)) {
            vxa vxaVar = re8Var.a() ? vxa.o : this.L0.n;
            dk dkVar = this.D0;
            if (dkVar.d().equals(vxaVar)) {
                return;
            }
            dkVar.g(vxaVar);
            return;
        }
        Object obj = re8Var.a;
        pje pjeVar = this.A0;
        int i = ujeVar.h(obj, pjeVar).c;
        sje sjeVar = this.z0;
        ujeVar.o(i, sjeVar);
        y58 y58Var = sjeVar.z0;
        int i2 = mze.a;
        a94 a94Var = this.J0;
        a94Var.getClass();
        a94Var.e = mze.D(y58Var.a);
        a94Var.h = mze.D(y58Var.b);
        a94Var.i = mze.D(y58Var.c);
        float f = y58Var.o;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        a94Var.l = f;
        float f2 = y58Var.X;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        a94Var.k = f2;
        if (f == 1.0f && f2 == 1.0f) {
            a94Var.e = -9223372036854775807L;
        }
        a94Var.a();
        if (j != -9223372036854775807L) {
            a94Var.f = g(ujeVar, obj, j);
            a94Var.a();
            return;
        }
        if (mze.a(!ujeVar2.q() ? ujeVar2.n(ujeVar2.h(re8Var2.a, pjeVar).c, sjeVar, 0L).a : null, sjeVar.a)) {
            return;
        }
        a94Var.f = -9223372036854775807L;
        a94Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(boolean[] r24) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y45.f(boolean[]):void");
    }

    public final long g(uje ujeVar, Object obj, long j) {
        pje pjeVar = this.A0;
        int i = ujeVar.h(obj, pjeVar).c;
        sje sjeVar = this.z0;
        ujeVar.o(i, sjeVar);
        if (sjeVar.Y != -9223372036854775807L && sjeVar.a() && sjeVar.x0) {
            return mze.D(mze.t(sjeVar.Z) - sjeVar.Y) - (j + pjeVar.X);
        }
        return -9223372036854775807L;
    }

    public final Pair h(uje ujeVar) {
        if (ujeVar.q()) {
            return Pair.create(txa.t, 0L);
        }
        Pair pairJ = ujeVar.j(this.z0, this.A0, ujeVar.a(this.T0), -9223372036854775807L);
        re8 re8VarM = this.H0.m(ujeVar, pairJ.first, 0L);
        long jLongValue = ((Long) pairJ.second).longValue();
        if (re8VarM.a()) {
            Object obj = re8VarM.a;
            pje pjeVar = this.A0;
            ujeVar.h(obj, pjeVar);
            jLongValue = re8VarM.c == pjeVar.e(re8VarM.b) ? pjeVar.Z.b : 0L;
        }
        return Pair.create(re8VarM, Long.valueOf(jLongValue));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i;
        t88 t88Var;
        try {
            switch (message.what) {
                case 0:
                    w();
                    break;
                case 1:
                    Q(message.arg2, 1, message.arg1 != 0, true);
                    break;
                case 2:
                    e();
                    break;
                case 3:
                    I((w45) message.obj);
                    break;
                case 4:
                    R((vxa) message.obj);
                    break;
                case 5:
                    this.K0 = (wtc) message.obj;
                    break;
                case 6:
                    Z(false, true);
                    break;
                case 7:
                    x();
                    return true;
                case 8:
                    m((r88) message.obj);
                    break;
                case 9:
                    i((r88) message.obj);
                    break;
                case 10:
                    z();
                    break;
                case 11:
                    S(message.arg1);
                    break;
                case Protos.Attaches.Attach.PRESENT /* 12 */:
                    T(message.arg1 != 0);
                    break;
                case 13:
                    M((AtomicBoolean) message.obj, message.arg1 != 0);
                    break;
                case Protos.Attaches.Attach.LOCATION /* 14 */:
                    kza kzaVar = (kza) message.obj;
                    kzaVar.getClass();
                    Looper looper = kzaVar.f;
                    Looper looper2 = this.y0;
                    g8e g8eVar = this.w0;
                    if (looper != looper2) {
                        g8eVar.a(15, kzaVar).b();
                        break;
                    } else {
                        synchronized (kzaVar) {
                        }
                        try {
                            kzaVar.a.a(kzaVar.d, kzaVar.e);
                            kzaVar.b(true);
                            int i2 = this.L0.e;
                            if (i2 == 3 || i2 == 2) {
                                g8eVar.c(2);
                                break;
                            }
                        } catch (Throwable th) {
                            kzaVar.b(true);
                            throw th;
                        }
                    }
                case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                    K((kza) message.obj);
                    break;
                case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                    vxa vxaVar = (vxa) message.obj;
                    n(vxaVar, vxaVar.a, true, false);
                    break;
                case LangUtils.HASH_SEED /* 17 */:
                    N((q45) message.obj);
                    break;
                case 18:
                    a((q45) message.obj, message.arg1);
                    break;
                case 19:
                    hr1.r(message.obj);
                    v();
                    throw null;
                case 20:
                    y(message.arg1, message.arg2, (xed) message.obj);
                    break;
                case 21:
                    U((xed) message.obj);
                    break;
                case 22:
                    u();
                    break;
                case 23:
                    P(message.arg1 != 0);
                    break;
                case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                    O(message.arg1 == 1);
                    break;
                case 25:
                    H(true);
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e) {
            e = e;
            if (e.c == 1 && (t88Var = this.H0.i) != null) {
                e = e.a(t88Var.f.a);
            }
            if (e.x0 && this.c1 == null) {
                oyb.b("Recoverable renderer error", e);
                this.c1 = e;
                g8e g8eVar2 = this.w0;
                e8e e8eVarA = g8eVar2.a(25, e);
                g8eVar2.getClass();
                Message message2 = e8eVarA.a;
                message2.getClass();
                g8eVar2.a.sendMessageAtFrontOfQueue(message2);
                e8eVarA.a();
            } else {
                ExoPlaybackException exoPlaybackException = this.c1;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.c1;
                }
                oyb.b("Playback error", e);
                Z(true, false);
                this.L0 = this.L0.e(e);
            }
        } catch (ParserException e2) {
            boolean z = e2.a;
            int i3 = e2.b;
            if (i3 == 1) {
                i = z ? 3001 : 3003;
            } else {
                if (i3 == 4) {
                    i = z ? 3002 : 3004;
                }
                j(i, e2);
            }
            i = i;
            j(i, e2);
        } catch (DrmSession$DrmSessionException e3) {
            j(e3.a, e3);
        } catch (BehindLiveWindowException e4) {
            j(1002, e4);
        } catch (DataSourceException e5) {
            j(e5.a, e5);
        } catch (IOException e6) {
            j(2000, e6);
        } catch (RuntimeException e7) {
            ExoPlaybackException exoPlaybackException2 = new ExoPlaybackException(2, e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            oyb.b("Playback error", exoPlaybackException2);
            Z(true, false);
            this.L0 = this.L0.e(exoPlaybackException2);
        }
        t();
        return true;
    }

    public final void i(r88 r88Var) {
        t88 t88Var = this.H0.j;
        if (t88Var == null || t88Var.a != r88Var) {
            return;
        }
        long j = this.Z0;
        if (t88Var != null) {
            swb.h(t88Var.l == null);
            if (t88Var.d) {
                t88Var.a.u(j - t88Var.o);
            }
        }
        s();
    }

    public final void j(int i, IOException iOException) {
        ExoPlaybackException exoPlaybackException = new ExoPlaybackException(0, iOException, i);
        t88 t88Var = this.H0.h;
        if (t88Var != null) {
            exoPlaybackException = exoPlaybackException.a(t88Var.f.a);
        }
        oyb.b("Playback error", exoPlaybackException);
        Z(false, false);
        this.L0 = this.L0.e(exoPlaybackException);
    }

    public final void k(boolean z) {
        t88 t88Var = this.H0.j;
        re8 re8Var = t88Var == null ? this.L0.b : t88Var.f.a;
        boolean z2 = !this.L0.k.equals(re8Var);
        if (z2) {
            this.L0 = this.L0.a(re8Var);
        }
        txa txaVar = this.L0;
        txaVar.q = t88Var == null ? txaVar.s : t88Var.d();
        txa txaVar2 = this.L0;
        long j = txaVar2.q;
        t88 t88Var2 = this.H0.j;
        txaVar2.r = t88Var2 != null ? Math.max(0L, j - (this.Z0 - t88Var2.o)) : 0L;
        if ((z2 || z) && t88Var != null && t88Var.d) {
            c0(t88Var.n);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02eb A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:166:0x02e5, B:168:0x02eb, B:173:0x02f7, B:175:0x0302, B:177:0x0308, B:179:0x0312, B:180:0x031f, B:181:0x0322, B:185:0x032d), top: B:245:0x0283 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0201  */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(defpackage.uje r38, boolean r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y45.l(uje, boolean):void");
    }

    public final void m(r88 r88Var) throws ExoPlaybackException {
        y88 y88Var = this.H0;
        t88 t88Var = y88Var.j;
        if (t88Var == null || t88Var.a != r88Var) {
            return;
        }
        float f = this.D0.d().a;
        uje ujeVar = this.L0.a;
        t88Var.d = true;
        t88Var.m = t88Var.a.p();
        ope opeVarG = t88Var.g(f, ujeVar);
        w88 w88Var = t88Var.f;
        long jMax = w88Var.b;
        long j = w88Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = t88Var.a(opeVarG, jMax, false, new boolean[t88Var.i.length]);
        long j2 = t88Var.o;
        w88 w88Var2 = t88Var.f;
        t88Var.o = (w88Var2.b - jA) + j2;
        t88Var.f = w88Var2.b(jA);
        c0(t88Var.n);
        if (t88Var == y88Var.h) {
            C(t88Var.f.b);
            f(new boolean[this.a.length]);
            txa txaVar = this.L0;
            re8 re8Var = txaVar.b;
            long j3 = t88Var.f.b;
            this.L0 = o(re8Var, j3, txaVar.c, j3, false, 5);
        }
        s();
    }

    public final void n(vxa vxaVar, float f, boolean z, boolean z2) {
        int i;
        y45 y45Var = this;
        if (z) {
            if (z2) {
                y45Var.M0.a(1);
            }
            txa txaVar = y45Var.L0;
            y45Var = this;
            y45Var.L0 = new txa(txaVar.a, txaVar.b, txaVar.c, txaVar.d, txaVar.e, txaVar.f, txaVar.g, txaVar.h, txaVar.i, txaVar.j, txaVar.k, txaVar.l, txaVar.m, vxaVar, txaVar.q, txaVar.r, txaVar.s, txaVar.o, txaVar.p);
        }
        float f2 = vxaVar.a;
        t88 t88Var = y45Var.H0.h;
        while (true) {
            i = 0;
            if (t88Var == null) {
                break;
            }
            f55[] f55VarArr = (f55[]) t88Var.n.X;
            int length = f55VarArr.length;
            while (i < length) {
                f55 f55Var = f55VarArr[i];
                if (f55Var != null) {
                    f55Var.l(f2);
                }
                i++;
            }
            t88Var = t88Var.l;
        }
        pi0[] pi0VarArr = y45Var.a;
        int length2 = pi0VarArr.length;
        while (i < length2) {
            pi0 pi0Var = pi0VarArr[i];
            if (pi0Var != null) {
                pi0Var.z(f, vxaVar.a);
            }
            i++;
        }
    }

    public final txa o(re8 re8Var, long j, long j2, long j3, boolean z, int i) {
        ope opeVar;
        List list;
        voe voeVar;
        e8c e8cVarJ;
        int i2;
        this.b1 = (!this.b1 && j == this.L0.s && re8Var.equals(this.L0.b)) ? false : true;
        B();
        txa txaVar = this.L0;
        voe voeVar2 = txaVar.h;
        ope opeVar2 = txaVar.i;
        List list2 = txaVar.j;
        if (this.I0.g) {
            t88 t88Var = this.H0.h;
            voe voeVar3 = t88Var == null ? voe.o : t88Var.m;
            ope opeVar3 = t88Var == null ? this.X : t88Var.n;
            f55[] f55VarArr = (f55[]) opeVar3.X;
            ts6 ts6Var = new ts6(4);
            int length = f55VarArr.length;
            int i3 = 0;
            boolean z2 = false;
            while (i3 < length) {
                f55 f55Var = f55VarArr[i3];
                if (f55Var == null) {
                    i2 = 1;
                } else {
                    y29 y29Var = f55Var.d(0).y0;
                    if (y29Var == null) {
                        ts6Var.a(new y29(new w29[0]));
                        i2 = 1;
                    } else {
                        ts6Var.a(y29Var);
                        i2 = 1;
                        z2 = true;
                    }
                }
                i3 += i2;
            }
            if (z2) {
                e8cVarJ = ts6Var.j();
            } else {
                po5 po5Var = ws6.b;
                e8cVarJ = e8c.X;
            }
            if (t88Var != null) {
                w88 w88Var = t88Var.f;
                if (w88Var.c != j2) {
                    t88Var.f = w88Var.a(j2);
                }
            }
            list = e8cVarJ;
            voeVar = voeVar3;
            opeVar = opeVar3;
        } else if (re8Var.equals(txaVar.b)) {
            opeVar = opeVar2;
            list = list2;
            voeVar = voeVar2;
        } else {
            voeVar = voe.o;
            opeVar = this.X;
            list = e8c.X;
        }
        if (z) {
            t45 t45Var = this.M0;
            if (!t45Var.d || t45Var.e == 5) {
                t45Var.a = true;
                t45Var.d = true;
                t45Var.e = i;
            } else {
                swb.e(i == 5);
            }
        }
        txa txaVar2 = this.L0;
        long j4 = txaVar2.q;
        t88 t88Var2 = this.H0.j;
        return txaVar2.b(re8Var, j, j2, j3, t88Var2 == null ? 0L : Math.max(0L, j4 - (this.Z0 - t88Var2.o)), voeVar, opeVar, list);
    }

    public final boolean p() {
        t88 t88Var = this.H0.j;
        if (t88Var == null) {
            return false;
        }
        return (!t88Var.d ? 0L : t88Var.a.f()) != Long.MIN_VALUE;
    }

    public final boolean r() {
        t88 t88Var = this.H0.h;
        long j = t88Var.f.e;
        return t88Var.d && (j == -9223372036854775807L || this.L0.s < j || !W());
    }

    public final void s() {
        int i;
        boolean z;
        boolean zP = p();
        y88 y88Var = this.H0;
        if (zP) {
            t88 t88Var = y88Var.j;
            long jF = !t88Var.d ? 0L : t88Var.a.f();
            t88 t88Var2 = this.H0.j;
            long jMax = t88Var2 != null ? Math.max(0L, jF - (this.Z0 - t88Var2.o)) : 0L;
            if (t88Var != y88Var.h) {
                long j = t88Var.f.b;
            }
            float f = this.D0.d().a;
            c94 c94Var = this.Y;
            l34 l34Var = c94Var.a;
            synchronized (l34Var) {
                i = l34Var.e * l34Var.c;
            }
            boolean z2 = i >= c94Var.j;
            long j2 = c94Var.c;
            long jMin = c94Var.b;
            if (f > 1.0f) {
                jMin = Math.min(mze.s(f, jMin), j2);
            }
            if (jMax < Math.max(jMin, 500000L)) {
                c94Var.k = c94Var.g || !z2;
            } else if (jMax >= j2 || z2) {
                c94Var.k = false;
            }
            z = c94Var.k;
        } else {
            z = false;
        }
        this.R0 = z;
        if (z) {
            t88 t88Var3 = y88Var.j;
            long j3 = this.Z0;
            swb.h(t88Var3.l == null);
            t88Var3.a.F(j3 - t88Var3.o);
        }
        b0();
    }

    public final void t() {
        t45 t45Var = this.M0;
        txa txaVar = this.L0;
        boolean z = t45Var.a | (t45Var.b != txaVar);
        t45Var.a = z;
        t45Var.b = txaVar;
        if (z) {
            m45 m45Var = this.G0.a;
            m45Var.y0.a.post(new ii4(m45Var, 19, t45Var));
            this.M0 = new t45(this.L0);
        }
    }

    public final void u() throws Throwable {
        l(this.I0.e(), true);
    }

    public final void v() {
        this.M0.a(1);
        throw null;
    }

    public final void w() {
        this.M0.a(1);
        int i = 0;
        A(false, false, false, true);
        this.Y.b(false);
        V(this.L0.a.q() ? 4 : 2);
        f54 f54Var = (f54) this.Z;
        f54Var.getClass();
        pf8 pf8Var = this.I0;
        swb.h(!pf8Var.g);
        pf8Var.m = f54Var;
        while (true) {
            ArrayList arrayList = (ArrayList) pf8Var.b;
            if (i >= arrayList.size()) {
                pf8Var.g = true;
                this.w0.c(2);
                return;
            } else {
                mf8 mf8Var = (mf8) arrayList.get(i);
                pf8Var.k(mf8Var);
                ((HashSet) pf8Var.f).add(mf8Var);
                i++;
            }
        }
    }

    public final void x() {
        A(true, false, true, false);
        this.Y.b(true);
        V(1);
        this.x0.quit();
        synchronized (this) {
            this.N0 = true;
            notifyAll();
        }
    }

    public final void y(int i, int i2, xed xedVar) throws Throwable {
        this.M0.a(1);
        pf8 pf8Var = this.I0;
        pf8Var.getClass();
        swb.e(i >= 0 && i <= i2 && i2 <= ((ArrayList) pf8Var.b).size());
        pf8Var.l = xedVar;
        pf8Var.p(i, i2);
        l(pf8Var.e(), false);
    }

    public final void z() throws ExoPlaybackException {
        float f = this.D0.d().a;
        y88 y88Var = this.H0;
        t88 t88Var = y88Var.h;
        t88 t88Var2 = y88Var.i;
        boolean z = true;
        for (t88 t88Var3 = t88Var; t88Var3 != null && t88Var3.d; t88Var3 = t88Var3.l) {
            ope opeVarG = t88Var3.g(f, this.L0.a);
            ope opeVar = t88Var3.n;
            if (opeVar != null) {
                int length = ((f55[]) opeVar.X).length;
                f55[] f55VarArr = (f55[]) opeVarG.X;
                if (length == f55VarArr.length) {
                    for (int i = 0; i < f55VarArr.length; i++) {
                        if (opeVarG.F(opeVar, i)) {
                        }
                    }
                    if (t88Var3 == t88Var2) {
                        z = false;
                    }
                }
            }
            if (z) {
                y88 y88Var2 = this.H0;
                t88 t88Var4 = y88Var2.h;
                boolean zK = y88Var2.k(t88Var4);
                boolean[] zArr = new boolean[this.a.length];
                long jA = t88Var4.a(opeVarG, this.L0.s, zK, zArr);
                txa txaVar = this.L0;
                boolean z2 = (txaVar.e == 4 || jA == txaVar.s) ? false : true;
                txa txaVar2 = this.L0;
                this.L0 = o(txaVar2.b, jA, txaVar2.c, txaVar2.d, z2, 5);
                if (z2) {
                    C(jA);
                }
                boolean[] zArr2 = new boolean[this.a.length];
                int i2 = 0;
                while (true) {
                    pi0[] pi0VarArr = this.a;
                    if (i2 >= pi0VarArr.length) {
                        break;
                    }
                    pi0 pi0Var = pi0VarArr[i2];
                    boolean zQ = q(pi0Var);
                    zArr2[i2] = zQ;
                    xjc xjcVar = t88Var4.c[i2];
                    if (zQ) {
                        if (xjcVar != pi0Var.Z) {
                            b(pi0Var);
                        } else if (zArr[i2]) {
                            long j = this.Z0;
                            pi0Var.z0 = false;
                            pi0Var.y0 = j;
                            pi0Var.q(j, false);
                        }
                    }
                    i2++;
                }
                f(zArr2);
            } else {
                this.H0.k(t88Var3);
                if (t88Var3.d) {
                    t88Var3.a(opeVarG, Math.max(t88Var3.f.b, this.Z0 - t88Var3.o), false, new boolean[t88Var3.i.length]);
                }
            }
            k(true);
            if (this.L0.e != 4) {
                s();
                d0();
                this.w0.c(2);
                return;
            }
            return;
        }
    }
}
