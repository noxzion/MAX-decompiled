package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.work.WorkRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class z45 implements Handler.Callback, q88, npe, of8, e94, hza {
    public static final long j1 = oze.h0(WorkRequest.MIN_BACKOFF_MILLIS);
    public final qje A0;
    public final long B0;
    public final boolean C0;
    public final dk D0;
    public final ArrayList E0;
    public final z7e F0;
    public final b45 G0;
    public final z88 H0;
    public final pf8 I0;
    public final a94 J0;
    public final long K0;
    public final cza L0;
    public xtc M0;
    public uxa N0;
    public u45 O0;
    public boolean P0;
    public boolean Q0;
    public boolean R0;
    public boolean S0;
    public long T0;
    public boolean U0;
    public int V0;
    public boolean W0;
    public final ope X;
    public boolean X0;
    public final pi7 Y;
    public boolean Y0;
    public final cf0 Z;
    public boolean Z0;
    public final qi0[] a;
    public int a1;
    public final Set b;
    public x45 b1;
    public final qi0[] c;
    public long c1;
    public long d1;
    public int e1;
    public boolean f1;
    public ExoPlaybackException g1;
    public long h1;
    public r35 i1;
    public final eu7 o;
    public final h8e w0;
    public final HandlerThread x0;
    public final Looper y0;
    public final tje z0;

    public z45(qi0[] qi0VarArr, eu7 eu7Var, ope opeVar, pi7 pi7Var, cf0 cf0Var, int i, boolean z, g44 g44Var, xtc xtcVar, a94 a94Var, long j, Looper looper, z7e z7eVar, b45 b45Var, cza czaVar) {
        r35 r35Var = r35.a;
        this.G0 = b45Var;
        this.a = qi0VarArr;
        this.o = eu7Var;
        this.X = opeVar;
        this.Y = pi7Var;
        this.Z = cf0Var;
        this.V0 = i;
        this.W0 = z;
        this.M0 = xtcVar;
        this.J0 = a94Var;
        this.K0 = j;
        this.Q0 = false;
        this.F0 = z7eVar;
        this.L0 = czaVar;
        this.i1 = r35Var;
        this.h1 = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.B0 = pi7Var.f();
        this.C0 = pi7Var.a();
        oje ojeVar = vje.a;
        uxa uxaVarI = uxa.i(opeVar);
        this.N0 = uxaVarI;
        this.O0 = new u45(uxaVarI);
        this.c = new qi0[qi0VarArr.length];
        bc4 bc4Var = (bc4) eu7Var;
        bc4Var.getClass();
        for (int i2 = 0; i2 < qi0VarArr.length; i2++) {
            qi0 qi0Var = qi0VarArr[i2];
            qi0Var.X = i2;
            qi0Var.Y = czaVar;
            qi0Var.Z = z7eVar;
            qi0[] qi0VarArr2 = this.c;
            qi0Var.getClass();
            qi0VarArr2[i2] = qi0Var;
            qi0 qi0Var2 = this.c[i2];
            synchronized (qi0Var2.a) {
                qi0Var2.F0 = bc4Var;
            }
        }
        this.D0 = new dk(this, z7eVar);
        this.E0 = new ArrayList();
        this.b = gp0.B();
        this.z0 = new tje();
        this.A0 = new qje();
        eu7Var.a = this;
        eu7Var.b = cf0Var;
        this.f1 = true;
        h8e h8eVarA = z7eVar.a(looper, null);
        this.H0 = new z88(g44Var, h8eVarA, new r34(22, this));
        this.I0 = new pf8(this, g44Var, h8eVarA, czaVar);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.x0 = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.y0 = looper2;
        this.w0 = z7eVar.a(looper2, this);
    }

    public static Pair F(vje vjeVar, x45 x45Var, boolean z, int i, boolean z2, tje tjeVar, qje qjeVar) {
        Pair pairJ;
        int iG;
        vje vjeVar2 = x45Var.a;
        if (vjeVar.q()) {
            return null;
        }
        vje vjeVar3 = vjeVar2.q() ? vjeVar : vjeVar2;
        try {
            pairJ = vjeVar3.j(tjeVar, qjeVar, x45Var.b, x45Var.c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (vjeVar.equals(vjeVar3)) {
            return pairJ;
        }
        if (vjeVar.b(pairJ.first) != -1) {
            return (vjeVar3.h(pairJ.first, qjeVar).f && vjeVar3.n(qjeVar.c, tjeVar, 0L).n == vjeVar3.b(pairJ.first)) ? vjeVar.j(tjeVar, qjeVar, vjeVar.h(pairJ.first, qjeVar).c, x45Var.c) : pairJ;
        }
        if (z && (iG = G(tjeVar, qjeVar, i, z2, pairJ.first, vjeVar3, vjeVar)) != -1) {
            return vjeVar.j(tjeVar, qjeVar, iG, -9223372036854775807L);
        }
        return null;
    }

    public static int G(tje tjeVar, qje qjeVar, int i, boolean z, Object obj, vje vjeVar, vje vjeVar2) {
        Object obj2 = vjeVar.n(vjeVar.h(obj, qjeVar).c, tjeVar, 0L).a;
        for (int i2 = 0; i2 < vjeVar2.p(); i2++) {
            if (vjeVar2.n(i2, tjeVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int iB = vjeVar.b(obj);
        int i3 = vjeVar.i();
        int iD = iB;
        int iB2 = -1;
        for (int i4 = 0; i4 < i3 && iB2 == -1; i4++) {
            iD = vjeVar.d(iD, qjeVar, tjeVar, i, z);
            if (iD == -1) {
                break;
            }
            iB2 = vjeVar2.b(vjeVar.m(iD));
        }
        if (iB2 == -1) {
            return -1;
        }
        return vjeVar2.g(iB2, qjeVar, false).c;
    }

    public static void M(qi0 qi0Var, long j) {
        qi0Var.C0 = true;
        if (qi0Var instanceof age) {
            age ageVar = (age) qi0Var;
            oyb.k(ageVar.C0);
            ageVar.Z0 = j;
        }
    }

    public static boolean q(qi0 qi0Var) {
        return qi0Var.w0 != 0;
    }

    public final void A() throws ExoPlaybackException {
        float f = this.D0.mo1d().a;
        z88 z88Var = this.H0;
        u88 u88Var = z88Var.i;
        u88 u88Var2 = z88Var.j;
        ope opeVar = null;
        u88 u88Var3 = u88Var;
        boolean z = true;
        while (u88Var3 != null && u88Var3.d) {
            ope opeVarH = u88Var3.h(f, this.N0.a);
            ope opeVar2 = u88Var3 == this.H0.i ? opeVarH : opeVar;
            ope opeVar3 = u88Var3.n;
            if (opeVar3 != null) {
                int length = ((g55[]) opeVar3.X).length;
                g55[] g55VarArr = (g55[]) opeVarH.X;
                if (length == g55VarArr.length) {
                    for (int i = 0; i < g55VarArr.length; i++) {
                        if (opeVarH.G(opeVar3, i)) {
                        }
                    }
                    if (u88Var3 == u88Var2) {
                        z = false;
                    }
                    u88Var3 = u88Var3.l;
                    opeVar = opeVar2;
                }
            }
            if (z) {
                z88 z88Var2 = this.H0;
                u88 u88Var4 = z88Var2.i;
                boolean zL = z88Var2.l(u88Var4);
                boolean[] zArr = new boolean[this.a.length];
                opeVar2.getClass();
                long jA = u88Var4.a(opeVar2, this.N0.s, zL, zArr);
                uxa uxaVar = this.N0;
                boolean z2 = (uxaVar.e == 4 || jA == uxaVar.s) ? false : true;
                uxa uxaVar2 = this.N0;
                this.N0 = o(uxaVar2.b, jA, uxaVar2.c, uxaVar2.d, z2, 5);
                if (z2) {
                    D(jA);
                }
                boolean[] zArr2 = new boolean[this.a.length];
                int i2 = 0;
                while (true) {
                    qi0[] qi0VarArr = this.a;
                    if (i2 >= qi0VarArr.length) {
                        break;
                    }
                    qi0 qi0Var = qi0VarArr[i2];
                    boolean zQ = q(qi0Var);
                    zArr2[i2] = zQ;
                    yjc yjcVar = u88Var4.c[i2];
                    if (zQ) {
                        if (yjcVar != qi0Var.x0) {
                            b(qi0Var);
                        } else if (zArr[i2]) {
                            long j = this.c1;
                            qi0Var.C0 = false;
                            qi0Var.A0 = j;
                            qi0Var.B0 = j;
                            qi0Var.s(j, false);
                        }
                    }
                    i2++;
                }
                e(zArr2, this.c1);
            } else {
                this.H0.l(u88Var3);
                if (u88Var3.d) {
                    u88Var3.a(opeVarH, Math.max(u88Var3.f.b, this.c1 - u88Var3.o), false, new boolean[u88Var3.i.length]);
                }
            }
            k(true);
            if (this.N0.e != 4) {
                s();
                e0();
                this.w0.f(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf A[PHI: r5 r6 r8
  0x00bf: PHI (r5v4 se8) = (r5v3 se8), (r5v13 se8) binds: [B:32:0x0093, B:34:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x00bf: PHI (r6v2 long) = (r6v1 long), (r6v25 long) binds: [B:32:0x0093, B:34:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x00bf: PHI (r8v2 long) = (r8v1 long), (r8v7 long) binds: [B:32:0x0093, B:34:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B(boolean r34, boolean r35, boolean r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z45.B(boolean, boolean, boolean, boolean):void");
    }

    public final void C() {
        u88 u88Var = this.H0.i;
        this.R0 = u88Var != null && u88Var.f.h && this.Q0;
    }

    public final void D(long j) {
        u88 u88Var = this.H0.i;
        long j2 = j + (u88Var == null ? 1000000000000L : u88Var.o);
        this.c1 = j2;
        ((zb8) this.D0.o).a(j2);
        for (qi0 qi0Var : this.a) {
            if (q(qi0Var)) {
                long j3 = this.c1;
                qi0Var.C0 = false;
                qi0Var.A0 = j3;
                qi0Var.B0 = j3;
                qi0Var.s(j3, false);
            }
        }
        for (u88 u88Var2 = r0.i; u88Var2 != null; u88Var2 = u88Var2.l) {
            for (g55 g55Var : (g55[]) u88Var2.n.X) {
                if (g55Var != null) {
                    g55Var.n();
                }
            }
        }
    }

    public final void E(vje vjeVar, vje vjeVar2) {
        if (vjeVar.q() && vjeVar2.q()) {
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

    public final void H(long j) {
        this.w0.a.sendEmptyMessageAtTime(2, j + ((this.N0.e != 3 || X()) ? j1 : 1000L));
    }

    public final void I(boolean z) throws ExoPlaybackException {
        se8 se8Var = this.H0.i.f.a;
        long jK = K(se8Var, this.N0.s, true, false);
        if (jK != this.N0.s) {
            uxa uxaVar = this.N0;
            this.N0 = o(se8Var, jK, uxaVar.c, uxaVar.d, z, 5);
        }
    }

    public final void J(x45 x45Var) throws Throwable {
        long j;
        long j2;
        boolean z;
        se8 se8Var;
        long j3;
        long j4;
        long j5;
        uxa uxaVar;
        int i;
        this.O0.d(1);
        Pair pairF = F(this.N0.a, x45Var, true, this.V0, this.W0, this.z0, this.A0);
        if (pairF == null) {
            Pair pairG = g(this.N0.a);
            se8Var = (se8) pairG.first;
            long jLongValue = ((Long) pairG.second).longValue();
            z = !this.N0.a.q();
            j = jLongValue;
            j2 = -9223372036854775807L;
        } else {
            Object obj = pairF.first;
            long jLongValue2 = ((Long) pairF.second).longValue();
            long j6 = x45Var.c == -9223372036854775807L ? -9223372036854775807L : jLongValue2;
            se8 se8VarN = this.H0.n(this.N0.a, obj, jLongValue2);
            if (se8VarN.b()) {
                this.N0.a.h(se8VarN.a, this.A0);
                j = this.A0.f(se8VarN.b) == se8VarN.c ? this.A0.g.c : 0L;
                j2 = j6;
                se8Var = se8VarN;
                z = true;
            } else {
                j = jLongValue2;
                j2 = j6;
                z = x45Var.c == -9223372036854775807L;
                se8Var = se8VarN;
            }
        }
        try {
            if (this.N0.a.q()) {
                this.b1 = x45Var;
            } else {
                if (pairF != null) {
                    if (se8Var.equals(this.N0.b)) {
                        u88 u88Var = this.H0.i;
                        long jH = (u88Var == null || !u88Var.d || j == 0) ? j : u88Var.a.h(j, this.M0);
                        if (oze.h0(jH) == oze.h0(this.N0.s) && ((i = (uxaVar = this.N0).e) == 2 || i == 3)) {
                            long j7 = uxaVar.s;
                            this.N0 = o(se8Var, j7, j2, j7, z, 2);
                            return;
                        }
                        j4 = jH;
                    } else {
                        j4 = j;
                    }
                    boolean z2 = this.N0.e == 4;
                    z88 z88Var = this.H0;
                    long jK = K(se8Var, j4, z88Var.i != z88Var.j, z2);
                    z |= j != jK;
                    try {
                        uxa uxaVar2 = this.N0;
                        vje vjeVar = uxaVar2.a;
                        f0(vjeVar, se8Var, vjeVar, uxaVar2.b, j2, true);
                        j5 = jK;
                        this.N0 = o(se8Var, j5, j2, j5, z, 2);
                    } catch (Throwable th) {
                        th = th;
                        j3 = jK;
                        this.N0 = o(se8Var, j3, j2, j3, z, 2);
                        throw th;
                    }
                }
                if (this.N0.e != 1) {
                    W(4);
                }
                B(false, true, false, true);
            }
            j5 = j;
            this.N0 = o(se8Var, j5, j2, j5, z, 2);
        } catch (Throwable th2) {
            th = th2;
            j3 = j;
        }
    }

    public final long K(se8 se8Var, long j, boolean z, boolean z2) throws ExoPlaybackException {
        b0();
        g0(false, true);
        if (z2 || this.N0.e == 3) {
            W(2);
        }
        z88 z88Var = this.H0;
        u88 u88Var = z88Var.i;
        u88 u88Var2 = u88Var;
        while (u88Var2 != null && !se8Var.equals(u88Var2.f.a)) {
            u88Var2 = u88Var2.l;
        }
        if (z || u88Var != u88Var2 || (u88Var2 != null && u88Var2.o + j < 0)) {
            qi0[] qi0VarArr = this.a;
            for (qi0 qi0Var : qi0VarArr) {
                b(qi0Var);
            }
            if (u88Var2 != null) {
                while (z88Var.i != u88Var2) {
                    z88Var.a();
                }
                z88Var.l(u88Var2);
                u88Var2.o = 1000000000000L;
                e(new boolean[qi0VarArr.length], z88Var.j.e());
            }
        }
        if (u88Var2 != null) {
            z88Var.l(u88Var2);
            if (!u88Var2.d) {
                u88Var2.f = u88Var2.f.b(j);
            } else if (u88Var2.e) {
                s88 s88Var = u88Var2.a;
                j = s88Var.k(j);
                s88Var.s(j - this.B0, this.C0);
            }
            D(j);
            s();
        } else {
            z88Var.b();
            D(j);
        }
        k(false);
        this.w0.f(2);
        return j;
    }

    public final void L(lza lzaVar) {
        Looper looper = lzaVar.f;
        if (looper.getThread().isAlive()) {
            this.F0.a(looper, null).d(new ii4(this, 21, lzaVar));
        } else {
            ez3.j0("Trying to send message on a dead thread.");
            lzaVar.b(false);
        }
    }

    public final void N(AtomicBoolean atomicBoolean, boolean z) {
        if (this.X0 != z) {
            this.X0 = z;
            if (!z) {
                for (qi0 qi0Var : this.a) {
                    if (!q(qi0Var) && this.b.remove(qi0Var)) {
                        qi0Var.B();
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

    public final void O(r45 r45Var) throws Throwable {
        this.O0.d(1);
        int i = r45Var.c;
        yed yedVar = r45Var.b;
        List list = r45Var.a;
        if (i != -1) {
            this.b1 = new x45(new uza(list, yedVar), r45Var.c, r45Var.d);
        }
        pf8 pf8Var = this.I0;
        ArrayList arrayList = (ArrayList) pf8Var.b;
        pf8Var.p(0, arrayList.size());
        l(pf8Var.b(arrayList.size(), list, yedVar), false);
    }

    public final void P(boolean z) throws ExoPlaybackException {
        this.Q0 = z;
        C();
        if (this.R0) {
            z88 z88Var = this.H0;
            if (z88Var.j != z88Var.i) {
                I(true);
                k(false);
            }
        }
    }

    public final void Q(int i, int i2, boolean z, boolean z2) {
        this.O0.d(z2 ? 1 : 0);
        this.N0 = this.N0.d(i2, i, z);
        g0(false, false);
        for (u88 u88Var = this.H0.i; u88Var != null; u88Var = u88Var.l) {
            for (g55 g55Var : (g55[]) u88Var.n.X) {
                if (g55Var != null) {
                    g55Var.c(z);
                }
            }
        }
        if (!X()) {
            b0();
            e0();
            return;
        }
        int i3 = this.N0.e;
        h8e h8eVar = this.w0;
        if (i3 != 3) {
            if (i3 == 2) {
                h8eVar.f(2);
            }
        } else {
            dk dkVar = this.D0;
            dkVar.c = true;
            ((zb8) dkVar.o).b();
            Z();
            h8eVar.f(2);
        }
    }

    public final void R(wxa wxaVar) {
        this.w0.e(16);
        dk dkVar = this.D0;
        dkVar.f(wxaVar);
        wxa wxaVarMo1d = dkVar.mo1d();
        n(wxaVarMo1d, wxaVarMo1d.a, true, true);
    }

    public final void S(r35 r35Var) {
        this.i1 = r35Var;
        vje vjeVar = this.N0.a;
        z88 z88Var = this.H0;
        z88Var.getClass();
        r35Var.getClass();
        if (z88Var.o.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < z88Var.o.size(); i++) {
            ((u88) z88Var.o.get(i)).g();
        }
        z88Var.o = arrayList;
    }

    public final void T(int i) throws ExoPlaybackException {
        this.V0 = i;
        vje vjeVar = this.N0.a;
        z88 z88Var = this.H0;
        z88Var.g = i;
        if (!z88Var.p(vjeVar)) {
            I(true);
        }
        k(false);
    }

    public final void U(boolean z) throws ExoPlaybackException {
        this.W0 = z;
        vje vjeVar = this.N0.a;
        z88 z88Var = this.H0;
        z88Var.h = z;
        if (!z88Var.p(vjeVar)) {
            I(true);
        }
        k(false);
    }

    public final void V(yed yedVar) throws Throwable {
        this.O0.d(1);
        pf8 pf8Var = this.I0;
        int size = ((ArrayList) pf8Var.b).size();
        if (yedVar.b.length != size) {
            yedVar = new yed(new Random(yedVar.a.nextLong())).a(0, size);
        }
        pf8Var.l = yedVar;
        l(pf8Var.f(), false);
    }

    public final void W(int i) {
        uxa uxaVar = this.N0;
        if (uxaVar.e != i) {
            if (i != 2) {
                this.h1 = -9223372036854775807L;
            }
            this.N0 = uxaVar.g(i);
        }
    }

    public final boolean X() {
        uxa uxaVar = this.N0;
        return uxaVar.l && uxaVar.n == 0;
    }

    public final boolean Y(vje vjeVar, se8 se8Var) {
        if (se8Var.b() || vjeVar.q()) {
            return false;
        }
        int i = vjeVar.h(se8Var.a, this.A0).c;
        tje tjeVar = this.z0;
        vjeVar.o(i, tjeVar);
        return tjeVar.a() && tjeVar.i && tjeVar.f != -9223372036854775807L;
    }

    public final void Z() {
        u88 u88Var = this.H0.i;
        if (u88Var == null) {
            return;
        }
        ope opeVar = u88Var.n;
        int i = 0;
        while (true) {
            qi0[] qi0VarArr = this.a;
            if (i >= qi0VarArr.length) {
                return;
            }
            if (opeVar.I(i)) {
                qi0 qi0Var = qi0VarArr[i];
                int i2 = qi0Var.w0;
                if (i2 == 1) {
                    oyb.k(i2 == 1);
                    qi0Var.w0 = 2;
                    qi0Var.v();
                }
            }
            i++;
        }
    }

    public final void a(r45 r45Var, int i) throws Throwable {
        this.O0.d(1);
        pf8 pf8Var = this.I0;
        if (i == -1) {
            i = ((ArrayList) pf8Var.b).size();
        }
        l(pf8Var.b(i, r45Var.a, r45Var.b), false);
    }

    public final void a0(boolean z, boolean z2) {
        B(z || !this.X0, false, true, false);
        this.O0.d(z2 ? 1 : 0);
        this.Y.d(this.L0);
        W(1);
    }

    public final void b(qi0 qi0Var) {
        if (q(qi0Var)) {
            dk dkVar = this.D0;
            if (qi0Var == ((qi0) dkVar.Y)) {
                dkVar.Z = null;
                dkVar.Y = null;
                dkVar.b = true;
            }
            int i = qi0Var.w0;
            if (i == 2) {
                oyb.k(i == 2);
                qi0Var.w0 = 1;
                qi0Var.w();
            }
            oyb.k(qi0Var.w0 == 1);
            qi0Var.c.t();
            qi0Var.w0 = 0;
            qi0Var.x0 = null;
            qi0Var.y0 = null;
            qi0Var.C0 = false;
            qi0Var.q();
            this.a1--;
        }
    }

    public final void b0() {
        int i;
        dk dkVar = this.D0;
        dkVar.c = false;
        zb8 zb8Var = (zb8) dkVar.o;
        if (zb8Var.b) {
            zb8Var.a(zb8Var.e());
            zb8Var.b = false;
        }
        for (qi0 qi0Var : this.a) {
            if (q(qi0Var) && (i = qi0Var.w0) == 2) {
                oyb.k(i == 2);
                qi0Var.w0 = 1;
                qi0Var.w();
            }
        }
    }

    @Override // defpackage.q88
    public final void c(s88 s88Var) {
        this.w0.a(8, s88Var).b();
    }

    public final void c0() {
        u88 u88Var = this.H0.k;
        boolean z = this.U0 || (u88Var != null && u88Var.a.b());
        uxa uxaVar = this.N0;
        if (z != uxaVar.g) {
            this.N0 = new uxa(uxaVar.a, uxaVar.b, uxaVar.c, uxaVar.d, uxaVar.e, uxaVar.f, z, uxaVar.h, uxaVar.i, uxaVar.j, uxaVar.k, uxaVar.l, uxaVar.m, uxaVar.n, uxaVar.o, uxaVar.q, uxaVar.r, uxaVar.s, uxaVar.t, uxaVar.p);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0176  */
    /* JADX WARN: Type inference failed for: r0v67, types: [ope] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29, types: [int] */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39, types: [int] */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 1896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z45.d():void");
    }

    public final void d0(List list, int i, int i2) throws Throwable {
        this.O0.d(1);
        pf8 pf8Var = this.I0;
        pf8Var.getClass();
        ArrayList arrayList = (ArrayList) pf8Var.b;
        oyb.d(i >= 0 && i <= i2 && i2 <= arrayList.size());
        oyb.d(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((nf8) arrayList.get(i3)).a.t((l68) list.get(i3 - i));
        }
        l(pf8Var.f(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(boolean[] r24, long r25) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z45.e(boolean[], long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e0() {
        /*
            Method dump skipped, instructions count: 754
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z45.e0():void");
    }

    public final long f(vje vjeVar, Object obj, long j) {
        qje qjeVar = this.A0;
        int i = vjeVar.h(obj, qjeVar).c;
        tje tjeVar = this.z0;
        vjeVar.o(i, tjeVar);
        if (tjeVar.f != -9223372036854775807L && tjeVar.a() && tjeVar.i) {
            return oze.S(oze.B(tjeVar.g) - tjeVar.f) - (j + qjeVar.e);
        }
        return -9223372036854775807L;
    }

    public final void f0(vje vjeVar, se8 se8Var, vje vjeVar2, se8 se8Var2, long j, boolean z) {
        if (!Y(vjeVar, se8Var)) {
            wxa wxaVar = se8Var.b() ? wxa.d : this.N0.o;
            dk dkVar = this.D0;
            if (dkVar.mo1d().equals(wxaVar)) {
                return;
            }
            this.w0.e(16);
            dkVar.f(wxaVar);
            n(this.N0.o, wxaVar.a, false, false);
            return;
        }
        Object obj = se8Var.a;
        qje qjeVar = this.A0;
        int i = vjeVar.h(obj, qjeVar).c;
        tje tjeVar = this.z0;
        vjeVar.o(i, tjeVar);
        z58 z58Var = tjeVar.j;
        a94 a94Var = this.J0;
        a94Var.getClass();
        a94Var.e = oze.S(z58Var.a);
        a94Var.h = oze.S(z58Var.b);
        a94Var.i = oze.S(z58Var.c);
        float f = z58Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        a94Var.l = f;
        float f2 = z58Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        a94Var.k = f2;
        if (f == 1.0f && f2 == 1.0f) {
            a94Var.e = -9223372036854775807L;
        }
        a94Var.a();
        if (j != -9223372036854775807L) {
            a94Var.f = f(vjeVar, obj, j);
            a94Var.a();
            return;
        }
        if (!oze.a(!vjeVar2.q() ? vjeVar2.n(vjeVar2.h(se8Var2.a, qjeVar).c, tjeVar, 0L).a : null, tjeVar.a) || z) {
            a94Var.f = -9223372036854775807L;
            a94Var.a();
        }
    }

    public final Pair g(vje vjeVar) {
        if (vjeVar.q()) {
            return Pair.create(uxa.u, 0L);
        }
        Pair pairJ = vjeVar.j(this.z0, this.A0, vjeVar.a(this.W0), -9223372036854775807L);
        se8 se8VarN = this.H0.n(vjeVar, pairJ.first, 0L);
        long jLongValue = ((Long) pairJ.second).longValue();
        if (se8VarN.b()) {
            Object obj = se8VarN.a;
            qje qjeVar = this.A0;
            vjeVar.h(obj, qjeVar);
            jLongValue = se8VarN.c == qjeVar.f(se8VarN.b) ? qjeVar.g.c : 0L;
        }
        return Pair.create(se8VarN, Long.valueOf(jLongValue));
    }

    public final void g0(boolean z, boolean z2) {
        long jElapsedRealtime;
        this.S0 = z;
        if (!z || z2) {
            jElapsedRealtime = -9223372036854775807L;
        } else {
            this.F0.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.T0 = jElapsedRealtime;
    }

    public final void h(s88 s88Var) {
        u88 u88Var = this.H0.k;
        if (u88Var == null || u88Var.a != s88Var) {
            return;
        }
        long j = this.c1;
        if (u88Var != null) {
            oyb.k(u88Var.l == null);
            if (u88Var.d) {
                u88Var.a.u(j - u88Var.o);
            }
        }
        s();
    }

    public final synchronized void h0(k94 k94Var, long j) {
        this.F0.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) k94Var.get()).booleanValue() && j > 0) {
            try {
                this.F0.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            this.F0.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        u88 u88Var;
        int i;
        u88 u88Var2;
        int i2;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    Q(i3 >> 4, i3 & 15, z, true);
                    break;
                case 2:
                    d();
                    break;
                case 3:
                    J((x45) message.obj);
                    break;
                case 4:
                    R((wxa) message.obj);
                    break;
                case 5:
                    this.M0 = (xtc) message.obj;
                    break;
                case 6:
                    a0(false, true);
                    break;
                case 7:
                    x();
                    return true;
                case 8:
                    m((s88) message.obj);
                    break;
                case 9:
                    h((s88) message.obj);
                    break;
                case 10:
                    A();
                    break;
                case 11:
                    T(message.arg1);
                    break;
                case Protos.Attaches.Attach.PRESENT /* 12 */:
                    U(message.arg1 != 0);
                    break;
                case 13:
                    N((AtomicBoolean) message.obj, message.arg1 != 0);
                    break;
                case Protos.Attaches.Attach.LOCATION /* 14 */:
                    lza lzaVar = (lza) message.obj;
                    lzaVar.getClass();
                    Looper looper = lzaVar.f;
                    Looper looper2 = this.y0;
                    h8e h8eVar = this.w0;
                    if (looper != looper2) {
                        h8eVar.a(15, lzaVar).b();
                        break;
                    } else {
                        synchronized (lzaVar) {
                        }
                        try {
                            lzaVar.a.a(lzaVar.d, lzaVar.e);
                            lzaVar.b(true);
                            int i4 = this.N0.e;
                            if (i4 == 3 || i4 == 2) {
                                h8eVar.f(2);
                                break;
                            }
                        } catch (Throwable th) {
                            lzaVar.b(true);
                            throw th;
                        }
                    }
                case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                    L((lza) message.obj);
                    break;
                case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                    wxa wxaVar = (wxa) message.obj;
                    n(wxaVar, wxaVar.a, true, false);
                    break;
                case LangUtils.HASH_SEED /* 17 */:
                    O((r45) message.obj);
                    break;
                case 18:
                    a((r45) message.obj, message.arg1);
                    break;
                case 19:
                    v((s45) message.obj);
                    break;
                case 20:
                    z(message.arg1, message.arg2, (yed) message.obj);
                    break;
                case 21:
                    V((yed) message.obj);
                    break;
                case 22:
                    u();
                    break;
                case 23:
                    P(message.arg1 != 0);
                    break;
                case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                default:
                    return false;
                case 25:
                    A();
                    I(true);
                    break;
                case 26:
                    A();
                    I(true);
                    break;
                case 27:
                    d0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    S((r35) message.obj);
                    break;
                case 29:
                    w();
                    break;
            }
        } catch (ParserException e) {
            boolean z2 = e.a;
            int i5 = e.b;
            if (i5 == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (i5 == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                i(i, e);
            }
            i = i2;
            i(i, e);
        } catch (DataSourceException e2) {
            i(e2.a, e2);
        } catch (ExoPlaybackException e3) {
            ExoPlaybackException exoPlaybackExceptionD = e3;
            int i6 = exoPlaybackExceptionD.y0;
            z88 z88Var = this.H0;
            if (i6 == 1 && (u88Var2 = z88Var.j) != null) {
                exoPlaybackExceptionD = exoPlaybackExceptionD.d(u88Var2.f.a);
            }
            if (exoPlaybackExceptionD.E0 && (this.g1 == null || (i = exoPlaybackExceptionD.a) == 5004 || i == 5003)) {
                ez3.k0("Recoverable renderer error", exoPlaybackExceptionD);
                ExoPlaybackException exoPlaybackException = this.g1;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(exoPlaybackExceptionD);
                    exoPlaybackExceptionD = this.g1;
                } else {
                    this.g1 = exoPlaybackExceptionD;
                }
                h8e h8eVar2 = this.w0;
                f8e f8eVarA = h8eVar2.a(25, exoPlaybackExceptionD);
                h8eVar2.getClass();
                Message message2 = f8eVarA.a;
                message2.getClass();
                h8eVar2.a.sendMessageAtFrontOfQueue(message2);
                f8eVarA.a();
            } else {
                ExoPlaybackException exoPlaybackException2 = this.g1;
                if (exoPlaybackException2 != null) {
                    exoPlaybackException2.addSuppressed(exoPlaybackExceptionD);
                    exoPlaybackExceptionD = this.g1;
                }
                ExoPlaybackException exoPlaybackException3 = exoPlaybackExceptionD;
                ez3.B("Playback error", exoPlaybackException3);
                if (exoPlaybackException3.y0 == 1 && z88Var.i != z88Var.j) {
                    while (true) {
                        u88Var = z88Var.i;
                        if (u88Var == z88Var.j) {
                            break;
                        }
                        z88Var.a();
                    }
                    u88Var.getClass();
                    t();
                    x88 x88Var = u88Var.f;
                    se8 se8Var = x88Var.a;
                    long j = x88Var.b;
                    this.N0 = o(se8Var, j, x88Var.c, j, true, 0);
                }
                a0(true, false);
                this.N0 = this.N0.e(exoPlaybackException3);
            }
        } catch (DrmSession$DrmSessionException e4) {
            i(e4.a, e4);
        } catch (BehindLiveWindowException e5) {
            i(1002, e5);
        } catch (IOException e6) {
            i(2000, e6);
        } catch (RuntimeException e7) {
            ExoPlaybackException exoPlaybackException4 = new ExoPlaybackException(2, e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            ez3.B("Playback error", exoPlaybackException4);
            a0(true, false);
            this.N0 = this.N0.e(exoPlaybackException4);
        }
        t();
        return true;
    }

    public final void i(int i, IOException iOException) {
        ExoPlaybackException exoPlaybackException = new ExoPlaybackException(0, iOException, i);
        u88 u88Var = this.H0.i;
        if (u88Var != null) {
            exoPlaybackException = exoPlaybackException.d(u88Var.f.a);
        }
        ez3.B("Playback error", exoPlaybackException);
        a0(false, false);
        this.N0 = this.N0.e(exoPlaybackException);
    }

    @Override // defpackage.iyc
    public final void j(kyc kycVar) {
        this.w0.a(9, (s88) kycVar).b();
    }

    public final void k(boolean z) {
        u88 u88Var = this.H0.k;
        se8 se8Var = u88Var == null ? this.N0.b : u88Var.f.a;
        boolean z2 = !this.N0.k.equals(se8Var);
        if (z2) {
            this.N0 = this.N0.b(se8Var);
        }
        uxa uxaVar = this.N0;
        uxaVar.q = u88Var == null ? uxaVar.s : u88Var.d();
        uxa uxaVar2 = this.N0;
        long j = uxaVar2.q;
        u88 u88Var2 = this.H0.k;
        uxaVar2.r = u88Var2 != null ? Math.max(0L, j - (this.c1 - u88Var2.o)) : 0L;
        if ((z2 || z) && u88Var != null && u88Var.d) {
            se8 se8Var2 = u88Var.f.a;
            ope opeVar = u88Var.n;
            vje vjeVar = this.N0.a;
            this.Y.h(this.L0, this.a, (g55[]) opeVar.X);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e8  */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r40v0, types: [java.lang.Object, vje] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [z88] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(defpackage.vje r40, boolean r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1120
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z45.l(vje, boolean):void");
    }

    public final void m(s88 s88Var) throws ExoPlaybackException {
        z88 z88Var = this.H0;
        u88 u88Var = z88Var.k;
        if (u88Var == null || u88Var.a != s88Var) {
            return;
        }
        float f = this.D0.mo1d().a;
        vje vjeVar = this.N0.a;
        u88Var.d = true;
        u88Var.m = u88Var.a.p();
        ope opeVarH = u88Var.h(f, vjeVar);
        x88 x88Var = u88Var.f;
        long jMax = x88Var.b;
        long j = x88Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = u88Var.a(opeVarH, jMax, false, new boolean[u88Var.i.length]);
        long j2 = u88Var.o;
        x88 x88Var2 = u88Var.f;
        u88Var.o = (x88Var2.b - jA) + j2;
        u88Var.f = x88Var2.b(jA);
        ope opeVar = u88Var.n;
        vje vjeVar2 = this.N0.a;
        g55[] g55VarArr = (g55[]) opeVar.X;
        pi7 pi7Var = this.Y;
        cza czaVar = this.L0;
        qi0[] qi0VarArr = this.a;
        pi7Var.h(czaVar, qi0VarArr, g55VarArr);
        if (u88Var == z88Var.i) {
            D(u88Var.f.b);
            e(new boolean[qi0VarArr.length], z88Var.j.e());
            uxa uxaVar = this.N0;
            se8 se8Var = uxaVar.b;
            long j3 = u88Var.f.b;
            this.N0 = o(se8Var, j3, uxaVar.c, j3, false, 5);
        }
        s();
    }

    public final void n(wxa wxaVar, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.O0.d(1);
            }
            this.N0 = this.N0.f(wxaVar);
        }
        float f2 = wxaVar.a;
        u88 u88Var = this.H0.i;
        while (true) {
            i = 0;
            if (u88Var == null) {
                break;
            }
            g55[] g55VarArr = (g55[]) u88Var.n.X;
            int length = g55VarArr.length;
            while (i < length) {
                g55 g55Var = g55VarArr[i];
                if (g55Var != null) {
                    g55Var.l(f2);
                }
                i++;
            }
            u88Var = u88Var.l;
        }
        qi0[] qi0VarArr = this.a;
        int length2 = qi0VarArr.length;
        while (i < length2) {
            qi0 qi0Var = qi0VarArr[i];
            if (qi0Var != null) {
                qi0Var.C(f, wxaVar.a);
            }
            i++;
        }
    }

    public final uxa o(se8 se8Var, long j, long j2, long j3, boolean z, int i) {
        ope opeVar;
        List list;
        woe woeVar;
        e8c e8cVarJ;
        boolean z2;
        int i2;
        int i3;
        this.f1 = (!this.f1 && j == this.N0.s && se8Var.equals(this.N0.b)) ? false : true;
        C();
        uxa uxaVar = this.N0;
        woe woeVar2 = uxaVar.h;
        ope opeVar2 = uxaVar.i;
        List list2 = uxaVar.j;
        if (this.I0.g) {
            u88 u88Var = this.H0.i;
            woe woeVar3 = u88Var == null ? woe.d : u88Var.m;
            ope opeVar3 = u88Var == null ? this.X : u88Var.n;
            g55[] g55VarArr = (g55[]) opeVar3.X;
            ts6 ts6Var = new ts6(4);
            int length = g55VarArr.length;
            int i4 = 0;
            boolean z3 = false;
            while (i4 < length) {
                g55 g55Var = g55VarArr[i4];
                if (g55Var == null) {
                    i3 = 1;
                } else {
                    a39 a39Var = g55Var.d(0).k;
                    if (a39Var == null) {
                        ts6Var.a(new a39(new x29[0]));
                        i3 = 1;
                    } else {
                        ts6Var.a(a39Var);
                        i3 = 1;
                        z3 = true;
                    }
                }
                i4 += i3;
            }
            if (z3) {
                e8cVarJ = ts6Var.j();
            } else {
                po5 po5Var = ws6.b;
                e8cVarJ = e8c.X;
            }
            if (u88Var != null) {
                x88 x88Var = u88Var.f;
                if (x88Var.c != j2) {
                    u88Var.f = x88Var.a(j2);
                }
            }
            u88 u88Var2 = this.H0.i;
            if (u88Var2 != null) {
                ope opeVar4 = u88Var2.n;
                boolean z4 = false;
                int i5 = 0;
                while (true) {
                    qi0[] qi0VarArr = this.a;
                    if (i5 >= qi0VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (opeVar4.I(i5)) {
                        i2 = 1;
                        if (qi0VarArr[i5].b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((j9c[]) opeVar4.o)[i5].a != 0) {
                            z4 = true;
                        }
                    } else {
                        i2 = 1;
                    }
                    i5 += i2;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.Z0) {
                    this.Z0 = z5;
                    if (!z5 && this.N0.p) {
                        this.w0.f(2);
                    }
                }
            }
            list = e8cVarJ;
            woeVar = woeVar3;
            opeVar = opeVar3;
        } else if (se8Var.equals(uxaVar.b)) {
            opeVar = opeVar2;
            list = list2;
            woeVar = woeVar2;
        } else {
            woeVar = woe.d;
            opeVar = this.X;
            list = e8c.X;
        }
        if (z) {
            u45 u45Var = this.O0;
            if (!u45Var.e || u45Var.c == 5) {
                u45Var.d = true;
                u45Var.e = true;
                u45Var.c = i;
            } else {
                oyb.d(i == 5);
            }
        }
        uxa uxaVar2 = this.N0;
        long j4 = uxaVar2.q;
        u88 u88Var3 = this.H0.k;
        return uxaVar2.c(se8Var, j, j2, j3, u88Var3 == null ? 0L : Math.max(0L, j4 - (this.c1 - u88Var3.o)), woeVar, opeVar, list);
    }

    public final boolean p() {
        u88 u88Var = this.H0.k;
        if (u88Var == null) {
            return false;
        }
        try {
            s88 s88Var = u88Var.a;
            if (u88Var.d) {
                for (yjc yjcVar : u88Var.c) {
                    if (yjcVar != null) {
                        yjcVar.c();
                    }
                }
            } else {
                s88Var.i();
            }
            return (!u88Var.d ? 0L : s88Var.f()) != Long.MIN_VALUE;
        } catch (IOException unused) {
            return false;
        }
    }

    public final boolean r() {
        u88 u88Var = this.H0.i;
        long j = u88Var.f.e;
        return u88Var.d && (j == -9223372036854775807L || this.N0.s < j || !X());
    }

    public final void s() {
        long j;
        long j2;
        boolean zI;
        if (p()) {
            u88 u88Var = this.H0.k;
            long jF = !u88Var.d ? 0L : u88Var.a.f();
            u88 u88Var2 = this.H0.k;
            long jMax = u88Var2 == null ? 0L : Math.max(0L, jF - (this.c1 - u88Var2.o));
            if (u88Var == this.H0.i) {
                j = this.c1;
                j2 = u88Var.o;
            } else {
                j = this.c1 - u88Var.o;
                j2 = u88Var.f.b;
            }
            long j3 = j - j2;
            long j4 = Y(this.N0.a, u88Var.f.a) ? this.J0.j : -9223372036854775807L;
            cza czaVar = this.L0;
            vje vjeVar = this.N0.a;
            se8 se8Var = u88Var.f.a;
            float f = this.D0.mo1d().a;
            boolean z = this.N0.l;
            oi7 oi7Var = new oi7(czaVar, vjeVar, se8Var, j3, jMax, f, this.S0, j4);
            zI = this.Y.i(oi7Var);
            u88 u88Var3 = this.H0.i;
            if (!zI && u88Var3.d && jMax < 500000 && (this.B0 > 0 || this.C0)) {
                u88Var3.a.s(this.N0.s, false);
                zI = this.Y.i(oi7Var);
            }
        } else {
            zI = false;
        }
        this.U0 = zI;
        if (zI) {
            u88 u88Var4 = this.H0.k;
            long j5 = this.c1;
            float f2 = this.D0.mo1d().a;
            long j6 = this.T0;
            oyb.k(u88Var4.l == null);
            long j7 = j5 - u88Var4.o;
            s88 s88Var = u88Var4.a;
            pj7 pj7Var = new pj7();
            pj7Var.a = j7;
            oyb.d(f2 > 0.0f || f2 == -3.4028235E38f);
            pj7Var.b = f2;
            oyb.d(j6 >= 0 || j6 == -9223372036854775807L);
            pj7Var.c = j6;
            s88Var.m(new qj7(pj7Var));
        }
        c0();
    }

    public final void t() {
        u45 u45Var = this.O0;
        uxa uxaVar = this.N0;
        boolean z = u45Var.d | (((uxa) u45Var.f) != uxaVar);
        u45Var.d = z;
        u45Var.f = uxaVar;
        if (z) {
            n45 n45Var = this.G0.b;
            n45Var.y0.d(new ii4(n45Var, 18, u45Var));
            this.O0 = new u45(this.N0);
        }
    }

    public final void u() throws Throwable {
        l(this.I0.f(), true);
    }

    public final void v(s45 s45Var) throws Throwable {
        vje vjeVarF;
        this.O0.d(1);
        int i = s45Var.a;
        pf8 pf8Var = this.I0;
        pf8Var.getClass();
        ArrayList arrayList = (ArrayList) pf8Var.b;
        int i2 = s45Var.b;
        int i3 = s45Var.c;
        oyb.d(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        pf8Var.l = s45Var.d;
        if (i == i2 || i == i3) {
            vjeVarF = pf8Var.f();
        } else {
            int iMin = Math.min(i, i3);
            int iMax = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int iP = ((nf8) arrayList.get(iMin)).d;
            oze.R(arrayList, i, i2, i3);
            while (iMin <= iMax) {
                nf8 nf8Var = (nf8) arrayList.get(iMin);
                nf8Var.d = iP;
                iP += nf8Var.a.o.e.p();
                iMin++;
            }
            vjeVarF = pf8Var.f();
        }
        l(vjeVarF, false);
    }

    public final void w() {
        this.O0.d(1);
        int i = 0;
        B(false, false, false, true);
        this.Y.g(this.L0);
        W(this.N0.a.q() ? 4 : 2);
        g54 g54Var = (g54) this.Z;
        g54Var.getClass();
        pf8 pf8Var = this.I0;
        oyb.k(!pf8Var.g);
        pf8Var.m = g54Var;
        while (true) {
            ArrayList arrayList = (ArrayList) pf8Var.b;
            if (i >= arrayList.size()) {
                pf8Var.g = true;
                this.w0.f(2);
                return;
            } else {
                nf8 nf8Var = (nf8) arrayList.get(i);
                pf8Var.l(nf8Var);
                ((HashSet) pf8Var.f).add(nf8Var);
                i++;
            }
        }
    }

    public final void x() {
        try {
            B(true, false, true, false);
            y();
            this.Y.c(this.L0);
            W(1);
            HandlerThread handlerThread = this.x0;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.P0 = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.x0;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.P0 = true;
                notifyAll();
                throw th;
            }
        }
    }

    public final void y() {
        for (int i = 0; i < this.a.length; i++) {
            qi0 qi0Var = this.c[i];
            synchronized (qi0Var.a) {
                qi0Var.F0 = null;
            }
            qi0 qi0Var2 = this.a[i];
            oyb.k(qi0Var2.w0 == 0);
            qi0Var2.t();
        }
    }

    public final void z(int i, int i2, yed yedVar) throws Throwable {
        this.O0.d(1);
        pf8 pf8Var = this.I0;
        pf8Var.getClass();
        oyb.d(i >= 0 && i <= i2 && i2 <= ((ArrayList) pf8Var.b).size());
        pf8Var.l = yedVar;
        pf8Var.p(i, i2);
        l(pf8Var.f(), false);
    }
}
