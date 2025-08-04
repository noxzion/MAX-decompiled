package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public class o48 implements q38 {
    public dza A;
    public final r38 a;
    public final k96 b;
    public final z48 c;
    public final Context d;
    public final m3d e;
    public final Bundle f;
    public final g48 g;
    public final qh7 h;
    public final b2b i;
    public final bs j;
    public m3d k;
    public n48 l;
    public boolean m;
    public ws6 o;
    public e8c p;
    public eya r;
    public eya s;
    public eya t;
    public Surface u;
    public nn6 w;
    public long x;
    public long y;
    public fza z;
    public fza n = fza.F;
    public gjd v = gjd.c;
    public w1d q = w1d.b;

    /* JADX WARN: Type inference failed for: r5v4, types: [g48] */
    public o48(Context context, r38 r38Var, m3d m3dVar, Bundle bundle, Looper looper) {
        e8c e8cVar = e8c.X;
        this.o = e8cVar;
        this.p = e8cVar;
        eya eyaVar = eya.b;
        this.r = eyaVar;
        this.s = eyaVar;
        this.t = i(eyaVar, eyaVar);
        this.h = new qh7(looper, z7e.a, new b48(this, 6));
        this.a = r38Var;
        oyb.h(context, "context must not be null");
        oyb.h(m3dVar, "token must not be null");
        this.d = context;
        this.b = new k96();
        this.c = new z48(this);
        this.j = new bs(0);
        this.e = m3dVar;
        this.f = bundle;
        this.g = new IBinder.DeathRecipient() { // from class: g48
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                r38 r38Var2 = this.a.a;
                Objects.requireNonNull(r38Var2);
                r38Var2.G(new eq6(6, r38Var2));
            }
        };
        Bundle bundle2 = Bundle.EMPTY;
        this.l = m3dVar.a.getType() == 0 ? null : new n48(this, bundle);
        this.i = new b2b(this, looper);
        this.x = -9223372036854775807L;
        this.y = -9223372036854775807L;
    }

    public static int P(fza fzaVar) {
        int i = fzaVar.c.a.b;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public static fza W(fza fzaVar, int i, List list, long j, long j2) {
        int size;
        int size2;
        vje vjeVar = fzaVar.j;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < vjeVar.p(); i2++) {
            arrayList.add(vjeVar.n(i2, new tje(), 0L));
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            l68 l68Var = (l68) list.get(i3);
            tje tjeVar = new tje();
            tjeVar.b(0, l68Var, null, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, -1, -1, 0L);
            arrayList.add(i3 + i, tjeVar);
        }
        X0(vjeVar, arrayList, arrayList2);
        rje rjeVarJ = j(arrayList, arrayList2);
        if (fzaVar.j.q()) {
            size2 = 0;
            size = 0;
        } else {
            n2d n2dVar = fzaVar.c;
            size = n2dVar.a.b;
            if (size >= i) {
                size += list.size();
            }
            size2 = n2dVar.a.e;
            if (size2 >= i) {
                size2 += list.size();
            }
        }
        return i0(fzaVar, rjeVarJ, size, size2, j, j2, 5);
    }

    public static void X0(vje vjeVar, ArrayList arrayList, ArrayList arrayList2) {
        for (int i = 0; i < arrayList.size(); i++) {
            tje tjeVar = (tje) arrayList.get(i);
            int i2 = tjeVar.n;
            int i3 = tjeVar.o;
            if (i2 == -1 || i3 == -1) {
                tjeVar.n = arrayList2.size();
                tjeVar.o = arrayList2.size();
                qje qjeVar = new qje();
                qjeVar.j(null, null, i, -9223372036854775807L, 0L, w8.g, true);
                arrayList2.add(qjeVar);
            } else {
                tjeVar.n = arrayList2.size();
                tjeVar.o = (i3 - i2) + arrayList2.size();
                while (i2 <= i3) {
                    qje qjeVar2 = new qje();
                    vjeVar.g(i2, qjeVar2, false);
                    qjeVar2.c = i;
                    arrayList2.add(qjeVar2);
                    i2++;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        r8 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.fza c0(defpackage.fza r46, int r47, int r48, boolean r49, long r50, long r52) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o48.c0(fza, int, int, boolean, long, long):fza");
    }

    public static eya i(eya eyaVar, eya eyaVar2) {
        eya eyaVarS = am7.s(eyaVar, eyaVar2);
        if (eyaVarS.a(32)) {
            return eyaVarS;
        }
        ui5 ui5Var = new ui5(1);
        ui5Var.b(eyaVarS.a);
        ui5Var.a(32);
        return new eya(ui5Var.e());
    }

    public static fza i0(fza fzaVar, rje rjeVar, int i, int i2, long j, long j2, int i3) {
        tje tjeVar = new tje();
        rjeVar.n(i, tjeVar, 0L);
        l68 l68Var = tjeVar.c;
        jya jyaVar = fzaVar.c.a;
        jya jyaVar2 = new jya(null, i, l68Var, null, i2, j, j2, jyaVar.h, jyaVar.i);
        n2d n2dVar = fzaVar.c;
        return y0(fzaVar, rjeVar, jyaVar2, new n2d(jyaVar2, n2dVar.b, SystemClock.elapsedRealtime(), n2dVar.d, n2dVar.e, n2dVar.f, n2dVar.g, n2dVar.h, n2dVar.i, n2dVar.j), i3);
    }

    public static rje j(ArrayList arrayList, ArrayList arrayList2) {
        ts6 ts6Var = new ts6(4);
        ts6Var.e(arrayList);
        e8c e8cVarJ = ts6Var.j();
        ts6 ts6Var2 = new ts6(4);
        ts6Var2.e(arrayList2);
        e8c e8cVarJ2 = ts6Var2.j();
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = i;
        }
        return new rje(e8cVarJ, e8cVarJ2, iArr);
    }

    public static fza y0(fza fzaVar, vje vjeVar, jya jyaVar, n2d n2dVar, int i) {
        PlaybackException playbackException = fzaVar.a;
        jya jyaVar2 = fzaVar.c.a;
        oyb.k(vjeVar.q() || n2dVar.a.b < vjeVar.p());
        return new fza(playbackException, fzaVar.b, n2dVar, jyaVar2, jyaVar, i, fzaVar.g, fzaVar.h, fzaVar.i, fzaVar.l, vjeVar, fzaVar.k, fzaVar.m, fzaVar.n, fzaVar.o, fzaVar.p, fzaVar.q, fzaVar.r, fzaVar.s, fzaVar.t, fzaVar.u, fzaVar.x, fzaVar.y, fzaVar.v, fzaVar.w, fzaVar.z, fzaVar.A, fzaVar.B, fzaVar.C, fzaVar.D, fzaVar.E);
    }

    @Override // defpackage.q38
    public final long A() {
        return this.n.c.i;
    }

    @Override // defpackage.q38
    public final void A0(int i, l68 l68Var) {
        if (T(20)) {
            oyb.d(i >= 0);
            G(new ph0(this, i, l68Var, 7));
            Z0(ws6.n(l68Var), i, i + 1);
        }
    }

    @Override // defpackage.q38
    public final int B() {
        return this.n.c.a.e;
    }

    public final void B0(int i, int i2) {
        gjd gjdVar = this.v;
        if (gjdVar.a == i && gjdVar.b == i2) {
            return;
        }
        this.v = new gjd(i, i2);
        this.h.f(24, new a45(i, i2, 2));
    }

    @Override // defpackage.q38
    public final r8f C() {
        return this.n.l;
    }

    @Override // defpackage.q38
    public final void C0(l68 l68Var) {
        if (T(31)) {
            G(new qa5(this, l68Var, 4));
            d1(Collections.singletonList(l68Var), -1, -9223372036854775807L, true);
        }
    }

    @Override // defpackage.q38
    public final void D() {
        if (T(6)) {
            G(new b48(this, 3));
            if (R0() != -1) {
                a1(R0(), -9223372036854775807L);
            }
        }
    }

    @Override // defpackage.q38
    public final void D0() {
        if (T(26)) {
            G(new b48(this, 10));
            fza fzaVar = this.n;
            int i = fzaVar.r + 1;
            int i2 = fzaVar.q.c;
            if (i2 == 0 || i <= i2) {
                this.n = fzaVar.c(i, fzaVar.s);
                a48 a48Var = new a48(this, i, 3);
                qh7 qh7Var = this.h;
                qh7Var.c(30, a48Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void E() {
        if (T(4)) {
            G(new b48(this, 2));
            a1(P(this.n), -9223372036854775807L);
        }
    }

    @Override // defpackage.q38
    public final boolean E0() {
        return this.n.i;
    }

    @Override // defpackage.q38
    public final k20 F() {
        return this.n.o;
    }

    @Override // defpackage.q38
    public final mpe F0() {
        return this.n.E;
    }

    public final void G(m48 m48Var) {
        b2b b2bVar = this.i;
        if (((o48) b2bVar.c).w != null) {
            Handler handler = (Handler) b2bVar.b;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        o(this.w, m48Var, true);
    }

    @Override // defpackage.q38
    public final long G0() {
        return this.n.c.j;
    }

    @Override // defpackage.q38
    public final void H(int i, boolean z) {
        if (T(34)) {
            G(new s34(this, z, i));
            fza fzaVar = this.n;
            if (fzaVar.s != z) {
                this.n = fzaVar.c(fzaVar.r, z);
                f48 f48Var = new f48(this, z, 0);
                qh7 qh7Var = this.h;
                qh7Var.c(30, f48Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void H0(final int i, final long j, final List list) {
        if (T(20)) {
            G(new m48() { // from class: h48
                @Override // defpackage.m48
                public final void f(nn6 nn6Var, int i2) {
                    o48 o48Var = this.a;
                    o48Var.getClass();
                    ts6 ts6VarI = ws6.i();
                    int i3 = 0;
                    while (true) {
                        List list2 = list;
                        if (i3 >= list2.size()) {
                            nn6Var.v(o48Var.c, i2, new it0(ts6VarI.j()), i, j);
                            return;
                        }
                        ts6VarI.a(((l68) list2.get(i3)).d(true));
                        i3++;
                    }
                }
            });
            d1(list, i, j, false);
        }
    }

    @Override // defpackage.q38
    public final uf4 I() {
        return this.n.q;
    }

    @Override // defpackage.q38
    public final void I0(int i) {
        if (T(25)) {
            G(new a48(this, i, 7));
            fza fzaVar = this.n;
            uf4 uf4Var = fzaVar.q;
            if (fzaVar.r == i || uf4Var.b > i) {
                return;
            }
            int i2 = uf4Var.c;
            if (i2 == 0 || i <= i2) {
                this.n = fzaVar.c(i, fzaVar.s);
                a48 a48Var = new a48(this, i, 8);
                qh7 qh7Var = this.h;
                qh7Var.c(30, a48Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void J() {
        if (T(26)) {
            G(new b48(this, 15));
            fza fzaVar = this.n;
            int i = fzaVar.r - 1;
            if (i >= fzaVar.q.b) {
                this.n = fzaVar.c(i, fzaVar.s);
                a48 a48Var = new a48(this, i, 9);
                qh7 qh7Var = this.h;
                qh7Var.c(30, a48Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void J0() {
        if (T(9)) {
            G(new b48(this, 8));
            vje vjeVar = this.n.j;
            if (vjeVar.q() || n()) {
                return;
            }
            if (j0()) {
                a1(T0(), -9223372036854775807L);
                return;
            }
            tje tjeVarN = vjeVar.n(P(this.n), new tje(), 0L);
            if (tjeVarN.i && tjeVarN.a()) {
                a1(P(this.n), -9223372036854775807L);
            }
        }
    }

    public final void K(m48 m48Var) {
        b2b b2bVar = this.i;
        if (((o48) b2bVar.c).w != null) {
            Handler handler = (Handler) b2bVar.b;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        ch7 ch7VarO = o(this.w, m48Var, true);
        try {
            qa7.v(ch7VarO);
        } catch (ExecutionException e) {
            throw new IllegalStateException(e);
        } catch (TimeoutException e2) {
            if (ch7VarO instanceof lyc) {
                int i = ((lyc) ch7VarO).w0;
                this.j.remove(Integer.valueOf(i));
                this.b.s(i, new p2d(-1));
            }
            ez3.k0("Synchronous command takes too long on the session side.", e2);
        }
    }

    @Override // defpackage.q38
    public final void K0() {
        if (T(12)) {
            G(new b48(this, 1));
            b1(this.n.B);
        }
    }

    @Override // defpackage.q38
    public final void L(int i, int i2) {
        if (T(33)) {
            G(new c48(this, i, i2, 1));
            fza fzaVar = this.n;
            uf4 uf4Var = fzaVar.q;
            if (fzaVar.r == i || uf4Var.b > i) {
                return;
            }
            int i3 = uf4Var.c;
            if (i3 == 0 || i <= i3) {
                this.n = fzaVar.c(i, fzaVar.s);
                a48 a48Var = new a48(this, i, 1);
                qh7 qh7Var = this.h;
                qh7Var.c(30, a48Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void L0() {
        if (T(11)) {
            G(new b48(this, 7));
            b1(-this.n.A);
        }
    }

    @Override // defpackage.q38
    public final boolean M() {
        return R0() != -1;
    }

    public final void M0(int i, int i2, int i3) {
        int i4;
        int i5;
        vje vjeVar = this.n.j;
        int iP = vjeVar.p();
        int iMin = Math.min(i2, iP);
        int i6 = iMin - i;
        int iMin2 = Math.min(i3, iP - i6);
        if (i >= iP || i == iMin || i == iMin2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i7 = 0; i7 < iP; i7++) {
            arrayList.add(vjeVar.n(i7, new tje(), 0L));
        }
        oze.R(arrayList, i, iMin, iMin2);
        X0(vjeVar, arrayList, arrayList2);
        rje rjeVarJ = j(arrayList, arrayList2);
        if (rjeVarJ.q()) {
            return;
        }
        int iP2 = P(this.n);
        if (iP2 >= i && iP2 < iMin) {
            i5 = (iP2 - i) + iMin2;
        } else {
            if (iMin > iP2 || iMin2 <= iP2) {
                i4 = (iMin <= iP2 || iMin2 > iP2) ? iP2 : i6 + iP2;
                tje tjeVar = new tje();
                int i8 = this.n.c.a.e - vjeVar.n(iP2, tjeVar, 0L).n;
                rjeVarJ.n(i4, tjeVar, 0L);
                f1(i0(this.n, rjeVarJ, i4, tjeVar.n + i8, k(), b0(), 5), 0, null, null, null);
            }
            i5 = iP2 - i6;
        }
        i4 = i5;
        tje tjeVar2 = new tje();
        int i82 = this.n.c.a.e - vjeVar.n(iP2, tjeVar2, 0L).n;
        rjeVarJ.n(i4, tjeVar2, 0L);
        f1(i0(this.n, rjeVarJ, i4, tjeVar2.n + i82, k(), b0(), 5), 0, null, null, null);
    }

    @Override // defpackage.q38
    public final void N(int i) {
        if (T(34)) {
            G(new a48(this, i, 4));
            fza fzaVar = this.n;
            int i2 = fzaVar.r + 1;
            int i3 = fzaVar.q.c;
            if (i3 == 0 || i2 <= i3) {
                this.n = fzaVar.c(i2, fzaVar.s);
                a48 a48Var = new a48(this, i2, 5);
                qh7 qh7Var = this.h;
                qh7Var.c(30, a48Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final z78 N0() {
        return this.n.z;
    }

    @Override // defpackage.q38
    public final int O() {
        return this.n.c.a.i;
    }

    @Override // defpackage.q38
    public final void O0(List list) {
        if (T(20)) {
            G(new qa5(this, list, 3));
            d1(list, -1, -9223372036854775807L, true);
        }
    }

    @Override // defpackage.q38
    public final long P0() {
        return this.n.A;
    }

    @Override // defpackage.q38
    public final void Q(mpe mpeVar) {
        if (T(29)) {
            G(new e44(this, 23, mpeVar));
            fza fzaVar = this.n;
            if (mpeVar != fzaVar.E) {
                this.n = fzaVar.o(mpeVar);
                d45 d45Var = new d45(mpeVar, 1);
                qh7 qh7Var = this.h;
                qh7Var.c(19, d45Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final w1d Q0() {
        return this.q;
    }

    public final sz0 R(vje vjeVar, int i, long j) {
        int i2;
        if (vjeVar.q()) {
            return null;
        }
        tje tjeVar = new tje();
        qje qjeVar = new qje();
        if (i == -1 || i >= vjeVar.p()) {
            i = vjeVar.a(this.n.i);
            j = oze.h0(vjeVar.n(i, tjeVar, 0L).l);
        }
        long jS = oze.S(j);
        oyb.f(i, vjeVar.p());
        vjeVar.o(i, tjeVar);
        if (jS == -9223372036854775807L) {
            jS = tjeVar.l;
            if (jS == -9223372036854775807L) {
                return null;
            }
        }
        int i3 = tjeVar.n;
        vjeVar.g(i3, qjeVar, false);
        do {
            i2 = i3;
            if (i2 >= tjeVar.o || qjeVar.e == jS) {
                break;
            }
            i3 = i2 + 1;
        } while (vjeVar.g(i3, qjeVar, false).e <= jS);
        vjeVar.g(i2, qjeVar, false);
        return new sz0(jS - qjeVar.e, i2, 6, false);
    }

    @Override // defpackage.q38
    public final int R0() {
        if (this.n.j.q()) {
            return -1;
        }
        fza fzaVar = this.n;
        vje vjeVar = fzaVar.j;
        int iP = P(fzaVar);
        fza fzaVar2 = this.n;
        int i = fzaVar2.h;
        if (i == 1) {
            i = 0;
        }
        return vjeVar.l(iP, i, fzaVar2.i);
    }

    @Override // defpackage.q38
    public final void S(int i) {
        if (T(20)) {
            oyb.d(i >= 0);
            G(new a48(this, i, 2));
            Y0(i, i + 1);
        }
    }

    @Override // defpackage.q38
    public final ch7 S0(v1d v1dVar, Bundle bundle) {
        nn6 nn6Var;
        xz xzVar = new xz(this, v1dVar, bundle, 15);
        oyb.d(v1dVar.a == 0);
        w1d w1dVar = this.q;
        w1dVar.getClass();
        if (w1dVar.a.contains(v1dVar)) {
            nn6Var = this.w;
        } else {
            ez3.j0("Controller isn't allowed to call custom session command:" + v1dVar.b);
            nn6Var = null;
        }
        return o(nn6Var, xzVar, false);
    }

    public final boolean T(int i) {
        if (this.t.a(i)) {
            return true;
        }
        us8.l(i, "Controller isn't allowed to call command= ");
        return false;
    }

    @Override // defpackage.q38
    public final int T0() {
        if (this.n.j.q()) {
            return -1;
        }
        fza fzaVar = this.n;
        vje vjeVar = fzaVar.j;
        int iP = P(fzaVar);
        fza fzaVar2 = this.n;
        int i = fzaVar2.h;
        if (i == 1) {
            i = 0;
        }
        return vjeVar.e(iP, i, fzaVar2.i);
    }

    @Override // defpackage.q38
    public final void U(int i, int i2) {
        if (T(20)) {
            oyb.d(i >= 0 && i2 >= i);
            G(new c48(this, i, i2, 0));
            Y0(i, i2);
        }
    }

    @Override // defpackage.q38
    public final void U0(l68 l68Var) {
        if (T(31)) {
            G(new e44(this, 24, l68Var));
            d1(Collections.singletonList(l68Var), -1, -9223372036854775807L, true);
        }
    }

    @Override // defpackage.q38
    public final void V() {
        if (T(7)) {
            G(new b48(this, 4));
            vje vjeVar = this.n.j;
            if (vjeVar.q() || n()) {
                return;
            }
            boolean zM = M();
            tje tjeVarN = vjeVar.n(P(this.n), new tje(), 0L);
            if (tjeVarN.i && tjeVarN.a()) {
                if (zM) {
                    a1(R0(), -9223372036854775807L);
                }
            } else if (!zM || k() > this.n.C) {
                a1(P(this.n), 0L);
            } else {
                a1(R0(), -9223372036854775807L);
            }
        }
    }

    @Override // defpackage.q38
    public final ws6 V0() {
        return this.p;
    }

    public final void W0(fza fzaVar, final fza fzaVar2, final Integer num, final Integer num2, final Integer num3, Integer num4) {
        qh7 qh7Var = this.h;
        if (num != null) {
            final int i = 0;
            qh7Var.c(0, new lh7() { // from class: i48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i) {
                        case 0:
                            hyaVar.f0(fzaVar2.j, num.intValue());
                            break;
                        case 1:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.q(fzaVar3.d, fzaVar3.e, num.intValue());
                            break;
                        default:
                            hyaVar.d(num.intValue(), fzaVar2.t);
                            break;
                    }
                }
            });
        }
        if (num3 != null) {
            final int i2 = 1;
            qh7Var.c(11, new lh7() { // from class: i48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i2) {
                        case 0:
                            hyaVar.f0(fzaVar2.j, num3.intValue());
                            break;
                        case 1:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.q(fzaVar3.d, fzaVar3.e, num3.intValue());
                            break;
                        default:
                            hyaVar.d(num3.intValue(), fzaVar2.t);
                            break;
                    }
                }
            });
        }
        l68 l68VarS = fzaVar2.s();
        if (num4 != null) {
            qh7Var.c(1, new e44(l68VarS, 26, num4));
        }
        PlaybackException playbackException = fzaVar.a;
        PlaybackException playbackException2 = fzaVar2.a;
        if (playbackException != playbackException2 && (playbackException == null || !playbackException.a(playbackException2))) {
            qh7Var.c(10, new k48(0, playbackException2));
            if (playbackException2 != null) {
                qh7Var.c(10, new k48(1, playbackException2));
            }
        }
        if (!fzaVar.D.equals(fzaVar2.D)) {
            final int i3 = 17;
            qh7Var.c(2, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i3) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (!fzaVar.z.equals(fzaVar2.z)) {
            final int i4 = 18;
            qh7Var.c(14, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i4) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.w != fzaVar2.w) {
            final int i5 = 19;
            qh7Var.c(3, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i5) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.y != fzaVar2.y) {
            final int i6 = 20;
            qh7Var.c(4, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i6) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (num2 != null) {
            final int i7 = 2;
            qh7Var.c(5, new lh7() { // from class: i48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i7) {
                        case 0:
                            hyaVar.f0(fzaVar2.j, num2.intValue());
                            break;
                        case 1:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.q(fzaVar3.d, fzaVar3.e, num2.intValue());
                            break;
                        default:
                            hyaVar.d(num2.intValue(), fzaVar2.t);
                            break;
                    }
                }
            });
        }
        if (fzaVar.x != fzaVar2.x) {
            final int i8 = 0;
            qh7Var.c(6, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i8) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.v != fzaVar2.v) {
            final int i9 = 1;
            qh7Var.c(7, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i9) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (!fzaVar.g.equals(fzaVar2.g)) {
            final int i10 = 2;
            qh7Var.c(12, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i10) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.h != fzaVar2.h) {
            final int i11 = 3;
            qh7Var.c(8, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i11) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.i != fzaVar2.i) {
            final int i12 = 4;
            qh7Var.c(9, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i12) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (!fzaVar.m.equals(fzaVar2.m)) {
            final int i13 = 5;
            qh7Var.c(15, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i13) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.n != fzaVar2.n) {
            final int i14 = 6;
            qh7Var.c(22, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i14) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (!fzaVar.o.equals(fzaVar2.o)) {
            final int i15 = 7;
            qh7Var.c(20, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i15) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (!fzaVar.p.a.equals(fzaVar2.p.a)) {
            final int i16 = 8;
            qh7Var.c(27, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i16) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
            final int i17 = 9;
            qh7Var.c(27, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i17) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (!fzaVar.q.equals(fzaVar2.q)) {
            final int i18 = 10;
            qh7Var.c(29, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i18) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.r != fzaVar2.r || fzaVar.s != fzaVar2.s) {
            final int i19 = 11;
            qh7Var.c(30, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i19) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (!fzaVar.l.equals(fzaVar2.l)) {
            final int i20 = 12;
            qh7Var.c(25, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i20) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.A != fzaVar2.A) {
            final int i21 = 13;
            qh7Var.c(16, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i21) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.B != fzaVar2.B) {
            final int i22 = 14;
            qh7Var.c(17, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i22) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (fzaVar.C != fzaVar2.C) {
            final int i23 = 15;
            qh7Var.c(18, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i23) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        if (!fzaVar.E.equals(fzaVar2.E)) {
            final int i24 = 16;
            qh7Var.c(19, new lh7() { // from class: j48
                @Override // defpackage.lh7
                public final void invoke(Object obj) {
                    hya hyaVar = (hya) obj;
                    switch (i24) {
                        case 0:
                            hyaVar.b(fzaVar2.x);
                            break;
                        case 1:
                            hyaVar.n(fzaVar2.v);
                            break;
                        case 2:
                            hyaVar.p0(fzaVar2.g);
                            break;
                        case 3:
                            hyaVar.onRepeatModeChanged(fzaVar2.h);
                            break;
                        case 4:
                            hyaVar.O(fzaVar2.i);
                            break;
                        case 5:
                            hyaVar.c0(fzaVar2.m);
                            break;
                        case 6:
                            hyaVar.f(fzaVar2.n);
                            break;
                        case 7:
                            hyaVar.v(fzaVar2.o);
                            break;
                        case 8:
                            hyaVar.k(fzaVar2.p.a);
                            break;
                        case 9:
                            hyaVar.S(fzaVar2.p);
                            break;
                        case 10:
                            hyaVar.t0(fzaVar2.q);
                            break;
                        case 11:
                            fza fzaVar3 = fzaVar2;
                            hyaVar.i(fzaVar3.r, fzaVar3.s);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            hyaVar.w(fzaVar2.l);
                            break;
                        case 13:
                            hyaVar.a0(fzaVar2.A);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            hyaVar.d0(fzaVar2.B);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            hyaVar.u0(fzaVar2.C);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            hyaVar.z(fzaVar2.E);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            hyaVar.X(fzaVar2.D);
                            break;
                        case 18:
                            hyaVar.b0(fzaVar2.z);
                            break;
                        case 19:
                            hyaVar.c(fzaVar2.w);
                            break;
                        default:
                            hyaVar.h(fzaVar2.y);
                            break;
                    }
                }
            });
        }
        qh7Var.b();
    }

    @Override // defpackage.q38
    public final PlaybackException X() {
        return this.n.a;
    }

    @Override // defpackage.q38
    public final void Y(boolean z) {
        if (T(1)) {
            G(new f48(this, z, 4));
            e1(z);
        } else if (z) {
            ez3.j0("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        }
    }

    public final void Y0(int i, int i2) {
        int iP = this.n.j.p();
        int iMin = Math.min(i2, iP);
        if (i >= iP || i == iMin || iP == 0) {
            return;
        }
        boolean z = P(this.n) >= i && P(this.n) < iMin;
        fza fzaVarC0 = c0(this.n, i, iMin, false, k(), b0());
        int i3 = this.n.c.a.b;
        f1(fzaVarC0, 0, null, z ? 4 : null, i3 >= i && i3 < iMin ? 3 : null);
    }

    @Override // defpackage.q38
    public final void Z(int i) {
        if (T(10)) {
            oyb.d(i >= 0);
            G(new a48(this, i, 0));
            a1(i, -9223372036854775807L);
        }
    }

    public final void Z0(List list, int i, int i2) {
        int iP = this.n.j.p();
        if (i > iP) {
            return;
        }
        if (this.n.j.q()) {
            d1(list, -1, -9223372036854775807L, false);
            return;
        }
        int iMin = Math.min(i2, iP);
        fza fzaVarC0 = c0(W(this.n, iMin, list, k(), b0()), i, iMin, true, k(), b0());
        int i3 = this.n.c.a.b;
        boolean z = i3 >= i && i3 < iMin;
        f1(fzaVarC0, 0, null, z ? 4 : null, z ? 3 : null);
    }

    @Override // defpackage.q38
    public final boolean a() {
        return this.n.v;
    }

    @Override // defpackage.q38
    public final long a0() {
        return this.n.B;
    }

    public final void a1(int i, long j) {
        int i2;
        int i3;
        fza fzaVarJ;
        fza fzaVarY0;
        vje vjeVar = this.n.j;
        if ((vjeVar.q() || i < vjeVar.p()) && !n()) {
            fza fzaVar = this.n;
            fza fzaVarF = fzaVar.f(fzaVar.y == 1 ? 1 : 2, fzaVar.a);
            sz0 sz0VarR = R(vjeVar, i, j);
            if (sz0VarR == null) {
                i2 = 1;
                jya jyaVar = new jya(null, i, null, null, i, j == -9223372036854775807L ? 0L : j, j == -9223372036854775807L ? 0L : j, -1, -1);
                fza fzaVar2 = this.n;
                vje vjeVar2 = fzaVar2.j;
                boolean z = this.n.c.b;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                n2d n2dVar = this.n.c;
                fzaVarY0 = y0(fzaVar2, vjeVar2, jyaVar, new n2d(jyaVar, z, jElapsedRealtime, n2dVar.d, j == -9223372036854775807L ? 0L : j, 0, 0L, n2dVar.h, n2dVar.i, j == -9223372036854775807L ? 0L : j), 1);
                i3 = 0;
            } else {
                i2 = 1;
                n2d n2dVar2 = fzaVarF.c;
                int i4 = n2dVar2.a.e;
                qje qjeVar = new qje();
                vjeVar.g(i4, qjeVar, false);
                qje qjeVar2 = new qje();
                int i5 = sz0VarR.b;
                vjeVar.g(i5, qjeVar2, false);
                boolean z2 = i4 != i5;
                long jS = oze.S(k()) - qjeVar.e;
                long j2 = sz0VarR.c;
                if (z2 || j2 != jS) {
                    jya jyaVar2 = n2dVar2.a;
                    oyb.k(jyaVar2.h == -1);
                    boolean z3 = z2;
                    jya jyaVar3 = new jya(null, qjeVar.c, jyaVar2.c, null, i4, oze.h0(qjeVar.e + jS), oze.h0(qjeVar.e + jS), -1, -1);
                    i3 = 0;
                    vjeVar.g(i5, qjeVar2, false);
                    tje tjeVar = new tje();
                    vjeVar.o(qjeVar2.c, tjeVar);
                    jya jyaVar4 = new jya(null, qjeVar2.c, tjeVar.c, null, i5, oze.h0(qjeVar2.e + j2), oze.h0(qjeVar2.e + j2), -1, -1);
                    fza fzaVarH = fzaVarF.h(jyaVar3, jyaVar4, 1);
                    if (z3 || j2 < jS) {
                        fzaVarJ = fzaVarH.j(new n2d(jyaVar4, false, SystemClock.elapsedRealtime(), oze.h0(tjeVar.m), oze.h0(qjeVar2.e + j2), am7.e(oze.h0(qjeVar2.e + j2), oze.h0(tjeVar.m)), 0L, -9223372036854775807L, -9223372036854775807L, oze.h0(qjeVar2.e + j2)));
                    } else {
                        long jMax = Math.max(0L, oze.S(fzaVarH.c.g) - (j2 - jS));
                        long j3 = j2 + jMax;
                        fzaVarJ = fzaVarH.j(new n2d(jyaVar4, false, SystemClock.elapsedRealtime(), oze.h0(tjeVar.m), oze.h0(j3), am7.e(oze.h0(j3), oze.h0(tjeVar.m)), oze.h0(jMax), -9223372036854775807L, -9223372036854775807L, oze.h0(j3)));
                    }
                    fzaVarF = fzaVarJ;
                } else {
                    i3 = 0;
                }
                fzaVarY0 = fzaVarF;
            }
            boolean zQ = this.n.j.q();
            n2d n2dVar3 = fzaVarY0.c;
            int i6 = (zQ || n2dVar3.a.b == this.n.c.a.b) ? i3 : i2;
            if (i6 == 0 && n2dVar3.a.f == this.n.c.a.f) {
                return;
            }
            f1(fzaVarY0, null, null, Integer.valueOf(i2), i6 != 0 ? 2 : null);
        }
    }

    @Override // defpackage.q38
    public final boolean b() {
        return this.n.w;
    }

    @Override // defpackage.q38
    public final long b0() {
        n2d n2dVar = this.n.c;
        return !n2dVar.b ? k() : n2dVar.a.g;
    }

    public final void b1(long j) {
        long jK = k() + j;
        long jC = c();
        if (jC != -9223372036854775807L) {
            jK = Math.min(jK, jC);
        }
        a1(P(this.n), Math.max(jK, 0L));
    }

    @Override // defpackage.q38
    public final long c() {
        return this.n.c.d;
    }

    public final void c1(int i, bs6 bs6Var) {
        bs6Var.c(new wg1(this, bs6Var, i, 13), lh4.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [nn6] */
    @Override // defpackage.q38
    public final void connect() {
        ln6 ln6Var;
        m3d m3dVar = this.e;
        int type = m3dVar.a.getType();
        l3d l3dVar = m3dVar.a;
        Context context = this.d;
        Bundle bundle = this.f;
        if (type == 0) {
            this.l = null;
            Object objC = l3dVar.c();
            oyb.l(objC);
            IBinder iBinder = (IBinder) objC;
            int i = me8.i;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof nn6)) {
                ln6 ln6Var2 = new ln6();
                ln6Var2.c = iBinder;
                ln6Var = ln6Var2;
            } else {
                ln6Var = (nn6) iInterfaceQueryLocalInterface;
            }
            try {
                ln6Var.j0(this.c, this.b.i(), new md3(context.getPackageName(), Process.myPid(), bundle).b());
                return;
            } catch (RemoteException e) {
                ez3.k0("Failed to call connection request.", e);
            }
        } else {
            this.l = new n48(this, bundle);
            int i2 = oze.a >= 29 ? 4097 : 1;
            Intent intent = new Intent("androidx.media3.session.MediaSessionService");
            intent.setClassName(l3dVar.getPackageName(), l3dVar.d());
            if (context.bindService(intent, this.l, i2)) {
                return;
            }
            ez3.j0("bind to " + m3dVar + " failed");
        }
        r38 r38Var = this.a;
        Objects.requireNonNull(r38Var);
        r38Var.G(new eq6(6, r38Var));
    }

    @Override // defpackage.q38
    public final wxa d() {
        return this.n.g;
    }

    @Override // defpackage.q38
    public final void d0(int i, List list) {
        if (T(20)) {
            oyb.d(i >= 0);
            G(new ph0(this, i, list, 8));
            h(i, list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d1(java.util.List r66, int r67, long r68, boolean r70) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o48.d1(java.util.List, int, long, boolean):void");
    }

    @Override // defpackage.q38
    public final float e() {
        return this.n.n;
    }

    @Override // defpackage.q38
    public final long e0() {
        return this.n.c.e;
    }

    public final void e1(boolean z) {
        fza fzaVar = this.n;
        int i = fzaVar.x;
        int i2 = i == 1 ? 0 : i;
        if (fzaVar.t == z && i == i2) {
            return;
        }
        this.x = am7.p(fzaVar, this.x, this.y, this.a.Y);
        this.y = SystemClock.elapsedRealtime();
        f1(this.n.d(1, i2, z), null, 1, null, null);
    }

    @Override // defpackage.q38
    public final void f(wxa wxaVar) {
        if (T(13)) {
            G(new e44(this, 25, wxaVar));
            if (this.n.g.equals(wxaVar)) {
                return;
            }
            this.n = this.n.e(wxaVar);
            e48 e48Var = new e48(wxaVar, 1);
            qh7 qh7Var = this.h;
            qh7Var.c(12, e48Var);
            qh7Var.b();
        }
    }

    @Override // defpackage.q38
    public final void f0() {
        if (T(8)) {
            G(new b48(this, 14));
            if (T0() != -1) {
                a1(T0(), -9223372036854775807L);
            }
        }
    }

    public final void f1(fza fzaVar, Integer num, Integer num2, Integer num3, Integer num4) {
        fza fzaVar2 = this.n;
        this.n = fzaVar;
        W0(fzaVar2, fzaVar, num, num2, num3, num4);
    }

    @Override // defpackage.q38
    public final void g(float f) {
        if (T(24)) {
            G(new d48(this, f, 1));
            fza fzaVar = this.n;
            if (fzaVar.n != f) {
                this.n = fzaVar.p(f);
                u35 u35Var = new u35(2, f);
                qh7 qh7Var = this.h;
                qh7Var.c(22, u35Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void g0(int i) {
        if (T(34)) {
            G(new a48(this, i, 10));
            fza fzaVar = this.n;
            int i2 = fzaVar.r - 1;
            if (i2 >= fzaVar.q.b) {
                this.n = fzaVar.c(i2, fzaVar.s);
                a48 a48Var = new a48(this, i2, 11);
                qh7 qh7Var = this.h;
                qh7Var.c(30, a48Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final int getPlaybackState() {
        return this.n.y;
    }

    @Override // defpackage.q38
    public final int getRepeatMode() {
        return this.n.h;
    }

    public final void h(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.n.j.q()) {
            d1(list, -1, -9223372036854775807L, false);
        } else {
            f1(W(this.n, Math.min(i, this.n.j.p()), list, k(), b0()), 0, null, null, this.n.j.q() ? 3 : null);
        }
    }

    @Override // defpackage.q38
    public final spe h0() {
        return this.n.D;
    }

    @Override // defpackage.q38
    public final boolean isConnected() {
        return this.w != null;
    }

    @Override // defpackage.q38
    public final boolean j0() {
        return T0() != -1;
    }

    @Override // defpackage.q38
    public final long k() {
        long jP = am7.p(this.n, this.x, this.y, this.a.Y);
        this.x = jP;
        return jP;
    }

    @Override // defpackage.q38
    public final z78 k0() {
        return this.n.m;
    }

    @Override // defpackage.q38
    public final int l() {
        return this.n.r;
    }

    @Override // defpackage.q38
    public final vw3 l0() {
        return this.n.p;
    }

    @Override // defpackage.q38
    public final void m(Surface surface) {
        if (T(27)) {
            if (this.u != null) {
                this.u = null;
            }
            this.u = surface;
            K(new e44(this, 22, surface));
            int i = surface == null ? 0 : -1;
            B0(i, i);
        }
    }

    @Override // defpackage.q38
    public final void m0(k20 k20Var, boolean z) {
        if (T(35)) {
            G(new qa5(this, k20Var, z, 2));
            if (this.n.o.equals(k20Var)) {
                return;
            }
            this.n = this.n.a(k20Var);
            c45 c45Var = new c45(k20Var, 1);
            qh7 qh7Var = this.h;
            qh7Var.c(20, c45Var);
            qh7Var.b();
        }
    }

    @Override // defpackage.q38
    public final boolean n() {
        return this.n.c.b;
    }

    @Override // defpackage.q38
    public final void n0(z78 z78Var) {
        if (T(19)) {
            G(new e44(this, 21, z78Var));
            if (this.n.m.equals(z78Var)) {
                return;
            }
            this.n = this.n.g(z78Var);
            y35 y35Var = new y35(z78Var, 1);
            qh7 qh7Var = this.h;
            qh7Var.c(15, y35Var);
            qh7Var.b();
        }
    }

    public final ch7 o(nn6 nn6Var, m48 m48Var, boolean z) {
        int i;
        lyc lycVar;
        if (nn6Var == null) {
            return swb.A(new p2d(-4));
        }
        k96 k96Var = this.b;
        p2d p2dVar = new p2d(1);
        synchronized (k96Var.o) {
            try {
                i = k96Var.i();
                lycVar = new lyc(i, p2dVar);
                if (k96Var.b) {
                    lycVar.n();
                } else {
                    ((yr) k96Var.X).put(Integer.valueOf(i), lycVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.j.add(Integer.valueOf(i));
        }
        try {
            m48Var.f(nn6Var, i);
        } catch (RemoteException e) {
            ez3.k0("Cannot connect to the service or the session is gone", e);
            this.j.remove(Integer.valueOf(i));
            this.b.s(i, new p2d(-100));
        }
        return lycVar;
    }

    @Override // defpackage.q38
    public final int o0() {
        return this.n.c.a.h;
    }

    @Override // defpackage.q38
    public final long p() {
        return this.n.c.h;
    }

    @Override // defpackage.q38
    public final int p0() {
        return P(this.n);
    }

    @Override // defpackage.q38
    public final void pause() {
        if (T(1)) {
            G(new b48(this, 9));
            e1(false);
        }
    }

    @Override // defpackage.q38
    public final void play() {
        if (!T(1)) {
            ez3.j0("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
        } else {
            G(new b48(this, 11));
            e1(true);
        }
    }

    @Override // defpackage.q38
    public final void prepare() {
        if (T(2)) {
            G(new b48(this, 13));
            fza fzaVar = this.n;
            if (fzaVar.y == 1) {
                f1(fzaVar.f(fzaVar.j.q() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    @Override // defpackage.q38
    public final long q() {
        return this.n.c.g;
    }

    @Override // defpackage.q38
    public final void q0(boolean z) {
        if (T(26)) {
            G(new f48(this, z, 2));
            fza fzaVar = this.n;
            if (fzaVar.s != z) {
                this.n = fzaVar.c(fzaVar.r, z);
                f48 f48Var = new f48(this, z, 3);
                qh7 qh7Var = this.h;
                qh7Var.c(30, f48Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void r(int i, long j) {
        if (T(10)) {
            oyb.d(i >= 0);
            G(new b44(this, i, j, 3));
            a1(i, j);
        }
    }

    @Override // defpackage.q38
    public final void r0(hya hyaVar) {
        this.h.e(hyaVar);
    }

    @Override // defpackage.q38
    public final void release() {
        nn6 nn6Var = this.w;
        if (this.m) {
            return;
        }
        this.m = true;
        this.k = null;
        b2b b2bVar = this.i;
        Handler handler = (Handler) b2bVar.b;
        if (handler.hasMessages(1)) {
            try {
                o48 o48Var = (o48) b2bVar.c;
                o48Var.w.m0(o48Var.c);
            } catch (RemoteException unused) {
                ez3.j0("Error in sending flushCommandQueue");
            }
        }
        handler.removeCallbacksAndMessages(null);
        this.w = null;
        if (nn6Var != null) {
            int i = this.b.i();
            try {
                nn6Var.asBinder().unlinkToDeath(this.g, 0);
                nn6Var.e0(this.c, i);
            } catch (RemoteException unused2) {
            }
        }
        this.h.d();
        k96 k96Var = this.b;
        eq6 eq6Var = new eq6(7, this);
        synchronized (k96Var.o) {
            try {
                Handler handlerO = oze.o(null);
                k96Var.Y = handlerO;
                k96Var.c = eq6Var;
                if (((yr) k96Var.X).isEmpty()) {
                    k96Var.j();
                } else {
                    handlerO.postDelayed(new pzb(11, k96Var), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.q38
    public final eya s() {
        return this.t;
    }

    @Override // defpackage.q38
    public final void s0(final List list, final int i, final int i2) {
        if (T(20)) {
            oyb.d(i >= 0 && i <= i2);
            G(new m48() { // from class: l48
                @Override // defpackage.m48
                public final void f(nn6 nn6Var, int i3) {
                    o48 o48Var = this.a;
                    o48Var.getClass();
                    ts6 ts6VarI = ws6.i();
                    int i4 = 0;
                    while (true) {
                        List list2 = list;
                        if (i4 >= list2.size()) {
                            break;
                        }
                        ts6VarI.a(((l68) list2.get(i4)).d(true));
                        i4++;
                    }
                    it0 it0Var = new it0(ts6VarI.j());
                    m3d m3dVar = o48Var.k;
                    m3dVar.getClass();
                    int iF = m3dVar.a.f();
                    int i5 = i;
                    int i6 = i2;
                    if (iF >= 2) {
                        nn6Var.N(o48Var.c, i3, i5, i6, it0Var);
                        return;
                    }
                    z48 z48Var = o48Var.c;
                    nn6Var.U(z48Var, i3, i6, it0Var);
                    nn6Var.K(z48Var, i3, i5, i6);
                }
            });
            Z0(list, i, i2);
        }
    }

    @Override // defpackage.q38
    public final void seekTo(long j) {
        if (T(5)) {
            G(new sq1(this, j, 4));
            a1(P(this.n), j);
        }
    }

    @Override // defpackage.q38
    public final void setPlaybackSpeed(float f) {
        if (T(13)) {
            G(new d48(this, f, 0));
            wxa wxaVar = this.n.g;
            if (wxaVar.a != f) {
                wxa wxaVar2 = new wxa(f, wxaVar.b);
                this.n = this.n.e(wxaVar2);
                e48 e48Var = new e48(wxaVar2, 0);
                qh7 qh7Var = this.h;
                qh7Var.c(12, e48Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void setRepeatMode(int i) {
        if (T(15)) {
            G(new a48(this, i, 6));
            fza fzaVar = this.n;
            if (fzaVar.h != i) {
                this.n = fzaVar.i(i);
                x34 x34Var = new x34(i, 5);
                qh7 qh7Var = this.h;
                qh7Var.c(8, x34Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void stop() {
        if (T(3)) {
            G(new b48(this, 12));
            fza fzaVar = this.n;
            n2d n2dVar = this.n.c;
            jya jyaVar = n2dVar.a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            n2d n2dVar2 = this.n.c;
            long j = n2dVar2.d;
            long j2 = n2dVar2.a.f;
            int iE = am7.e(j2, j);
            n2d n2dVar3 = this.n.c;
            fza fzaVarJ = fzaVar.j(new n2d(jyaVar, n2dVar.b, jElapsedRealtime, j, j2, iE, 0L, n2dVar3.h, n2dVar3.i, n2dVar3.a.f));
            this.n = fzaVarJ;
            if (fzaVarJ.y != 1) {
                this.n = fzaVarJ.f(1, fzaVarJ.a);
                j67 j67Var = new j67(23);
                qh7 qh7Var = this.h;
                qh7Var.c(4, j67Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void t(l68 l68Var, long j) {
        if (T(31)) {
            G(new b52(this, l68Var, j, 8));
            d1(Collections.singletonList(l68Var), -1, j, false);
        }
    }

    @Override // defpackage.q38
    public final void t0(int i, int i2) {
        if (T(20)) {
            oyb.d(i >= 0 && i2 >= 0);
            G(new c48(this, i, i2, 2));
            M0(i, i + 1, i2);
        }
    }

    @Override // defpackage.q38
    public final boolean u() {
        return this.n.t;
    }

    @Override // defpackage.q38
    public final void u0(int i, int i2, int i3) {
        if (T(20)) {
            oyb.d(i >= 0 && i <= i2 && i3 >= 0);
            G(new vq1(this, i, i2, i3));
            M0(i, i2, i3);
        }
    }

    @Override // defpackage.q38
    public final void v() {
        if (T(20)) {
            G(new b48(this, 5));
            Y0(0, Integer.MAX_VALUE);
        }
    }

    @Override // defpackage.q38
    public final int v0() {
        return this.n.x;
    }

    @Override // defpackage.q38
    public final void w(boolean z) {
        if (T(14)) {
            G(new f48(this, z, 1));
            fza fzaVar = this.n;
            if (fzaVar.i != z) {
                this.n = fzaVar.k(z);
                cz0 cz0Var = new cz0(z, 6);
                qh7 qh7Var = this.h;
                qh7Var.c(9, cz0Var);
                qh7Var.b();
            }
        }
    }

    @Override // defpackage.q38
    public final void w0(List list) {
        if (T(20)) {
            G(new e44(this, 27, list));
            h(this.n.j.p(), list);
        }
    }

    @Override // defpackage.q38
    public final int x() {
        return this.n.c.f;
    }

    @Override // defpackage.q38
    public final vje x0() {
        return this.n.j;
    }

    @Override // defpackage.q38
    public final long y() {
        return this.n.C;
    }

    @Override // defpackage.q38
    public final void z(hya hyaVar) {
        this.h.a(hyaVar);
    }

    @Override // defpackage.q38
    public final boolean z0() {
        return this.n.s;
    }
}
