package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class me8 extends Binder implements nn6 {
    public static final /* synthetic */ int i = 0;
    public final WeakReference c;
    public final rd8 d;
    public final nxc e;
    public final Set f;
    public d8c g;
    public int h;

    public me8(cd8 cd8Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.c = new WeakReference(cd8Var);
        this.d = rd8.a(cd8Var.f);
        this.e = new nxc(cd8Var);
        this.f = Collections.synchronizedSet(new HashSet());
        this.g = d8c.y0;
    }

    public static ch7 I0(cd8 cd8Var, ic8 ic8Var, int i2, le8 le8Var, nf3 nf3Var) {
        if (cd8Var.i()) {
            return bs6.b;
        }
        ch7 ch7Var = (ch7) le8Var.h(cd8Var, ic8Var, i2);
        a4d a4dVar = new a4d();
        ch7Var.c(new wc3(cd8Var, a4dVar, nf3Var, ch7Var, 10), lh4.a);
        return a4dVar;
    }

    public static void M0(ic8 ic8Var, int i2, p2d p2dVar) {
        try {
            hc8 hc8Var = ic8Var.d;
            oyb.l(hc8Var);
            hc8Var.i(i2, p2dVar);
        } catch (RemoteException e) {
            ez3.k0("Failed to send result to controller " + ic8Var, e);
        }
    }

    public static hy5 N0(nf3 nf3Var) {
        return new hy5(24, new hy5(25, nf3Var));
    }

    @Override // defpackage.nn6
    public final void A0(hn6 hn6Var, int i2, final int i3, final int i4, final int i5) {
        if (hn6Var == null || i3 < 0 || i4 < i3 || i5 < 0) {
            return;
        }
        K0(hn6Var, i2, 20, N0(new nf3() { // from class: ae8
            @Override // defpackage.nf3, defpackage.of3
            public final void accept(Object obj) {
                ((qza) obj).u0(i3, i4, i5);
            }
        }));
    }

    @Override // defpackage.nn6
    public final void B(hn6 hn6Var, int i2, Bundle bundle) {
        if (hn6Var == null || bundle == null) {
            return;
        }
        try {
            K0(hn6Var, i2, 29, N0(new w48(this, 3, mpe.b(bundle))));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for TrackSelectionParameters", e);
        }
    }

    @Override // defpackage.nn6
    public final void C(hn6 hn6Var, int i2) {
        ic8 ic8VarX;
        if (hn6Var == null || (ic8VarX = this.e.x(hn6Var.asBinder())) == null) {
            return;
        }
        L0(ic8VarX, i2, 12, N0(new x48(21)));
    }

    @Override // defpackage.nn6
    public final void C0(hn6 hn6Var, int i2, int i3, int i4) {
        if (hn6Var == null || i3 < 0 || i4 < 0) {
            return;
        }
        K0(hn6Var, i2, 20, N0(new a45(i3, i4, 4)));
    }

    @Override // defpackage.nn6
    public final void D0(hn6 hn6Var, int i2, int i3, Bundle bundle) {
        if (hn6Var == null || bundle == null || i3 < 0) {
            return;
        }
        try {
            K0(hn6Var, i2, 20, new ee8(new w48(new zd8(1, l68.b(bundle)), 6, new yd8(this, i3, 2)), 1));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.nn6
    public final void E(hn6 hn6Var, int i2, int i3, Bundle bundle) {
        if (hn6Var == null || bundle == null || i3 < 0) {
            return;
        }
        try {
            K0(hn6Var, i2, 20, new ee8(new w48(new zd8(0, l68.b(bundle)), 6, new yd8(this, i3, 1)), 1));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.nn6
    public final void E0(hn6 hn6Var, int i2, boolean z) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 14, N0(new cz0(z, 9)));
    }

    @Override // defpackage.nn6
    public final void F(hn6 hn6Var, int i2, int i3) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 34, N0(new x34(i3, 8)));
    }

    @Override // defpackage.nn6
    public final void G(hn6 hn6Var, int i2) {
        ic8 ic8VarX;
        if (hn6Var == null || (ic8VarX = this.e.x(hn6Var.asBinder())) == null) {
            return;
        }
        L0(ic8VarX, i2, 11, N0(new x48(16)));
    }

    public final fza G0(fza fzaVar) {
        ws6 ws6VarA = fzaVar.D.a();
        ts6 ts6VarI = ws6.i();
        fs6 fs6Var = new fs6(4);
        for (int i2 = 0; i2 < ws6VarA.size(); i2++) {
            rpe rpeVar = (rpe) ws6VarA.get(i2);
            uoe uoeVarB = rpeVar.b();
            String string = (String) this.g.get(uoeVarB);
            if (string == null) {
                StringBuilder sb = new StringBuilder();
                int i3 = this.h;
                this.h = i3 + 1;
                int i4 = oze.a;
                sb.append(Integer.toString(i3, 36));
                sb.append("-");
                sb.append(uoeVarB.b);
                string = sb.toString();
            }
            fs6Var.J(uoeVarB, string);
            ts6VarI.d(rpeVar.a(string));
        }
        this.g = fs6Var.k();
        fza fzaVarB = fzaVar.b(new spe(ts6VarI.j()));
        mpe mpeVar = fzaVarB.E;
        if (mpeVar.A.isEmpty()) {
            return fzaVarB;
        }
        kpe kpeVarC = mpeVar.a().c();
        rue it = mpeVar.A.values().iterator();
        while (it.hasNext()) {
            fpe fpeVar = (fpe) it.next();
            uoe uoeVar = fpeVar.a;
            String str = (String) this.g.get(uoeVar);
            if (str != null) {
                kpeVarC.a(new fpe(uoeVar.a(str), fpeVar.b));
            } else {
                kpeVarC.a(fpeVar);
            }
        }
        return fzaVarB.o(kpeVarC.b());
    }

    public final nxc H0() {
        return this.e;
    }

    @Override // defpackage.nn6
    public final void I(hn6 hn6Var, int i2, int i3) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 34, N0(new x34(i3, 7)));
    }

    @Override // defpackage.nn6
    public final void J(hn6 hn6Var, int i2, IBinder iBinder, boolean z) {
        if (hn6Var == null || iBinder == null) {
            return;
        }
        try {
            ws6 ws6VarA = it0.a(iBinder);
            ts6 ts6VarI = ws6.i();
            for (int i3 = 0; i3 < ws6VarA.size(); i3++) {
                Bundle bundle = (Bundle) ws6VarA.get(i3);
                bundle.getClass();
                ts6VarI.a(l68.b(bundle));
            }
            K0(hn6Var, i2, 20, new ee8(new w48(new eb4(ts6VarI.j(), z, 4), 5, new be8(5)), 1));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    public final int J0(ic8 ic8Var, qza qzaVar, int i2) {
        if (qzaVar.t1(17)) {
            nxc nxcVar = this.e;
            if (!nxcVar.N(ic8Var, 17) && nxcVar.N(ic8Var, 16)) {
                return qzaVar.p0() + i2;
            }
        }
        return i2;
    }

    @Override // defpackage.nn6
    public final void K(hn6 hn6Var, int i2, int i3, int i4) {
        if (hn6Var == null || i3 < 0 || i4 < i3) {
            return;
        }
        K0(hn6Var, i2, 20, new hy5(24, new xd8(this, i3, i4)));
    }

    public final void K0(hn6 hn6Var, int i2, int i3, le8 le8Var) {
        ic8 ic8VarX = this.e.x(hn6Var.asBinder());
        if (ic8VarX != null) {
            L0(ic8VarX, i2, i3, le8Var);
        }
    }

    @Override // defpackage.nn6
    public final void L(hn6 hn6Var, int i2, int i3) {
        if (hn6Var == null || i3 < 0) {
            return;
        }
        K0(hn6Var, i2, 20, new hy5(24, new yd8(this, i3, 4)));
    }

    public final void L0(final ic8 ic8Var, final int i2, final int i3, final le8 le8Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final cd8 cd8Var = (cd8) this.c.get();
            if (cd8Var != null && !cd8Var.i()) {
                oze.W(cd8Var.l, new Runnable() { // from class: de8
                    @Override // java.lang.Runnable
                    public final void run() {
                        nxc nxcVar = this.a.e;
                        final ic8 ic8Var2 = ic8Var;
                        int i4 = i3;
                        boolean zN = nxcVar.N(ic8Var2, i4);
                        final int i5 = i2;
                        if (!zN) {
                            me8.M0(ic8Var2, i5, new p2d(-4));
                            return;
                        }
                        final cd8 cd8Var2 = cd8Var;
                        cd8Var2.s(ic8Var2);
                        cd8Var2.e.getClass();
                        final le8 le8Var2 = le8Var;
                        if (i4 != 27) {
                            nxcVar.n(ic8Var2, i4, new xc3() { // from class: he8
                                @Override // defpackage.xc3
                                public final ch7 run() {
                                    return (ch7) le8Var2.h(cd8Var2, ic8Var2, i5);
                                }
                            });
                        } else {
                            le8Var2.h(cd8Var2, ic8Var2, i5);
                            nxcVar.n(ic8Var2, i4, new ge8());
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.nn6
    public final void N(hn6 hn6Var, int i2, int i3, int i4, IBinder iBinder) {
        if (hn6Var == null || iBinder == null || i3 < 0 || i4 < i3) {
            return;
        }
        try {
            ws6 ws6VarA = it0.a(iBinder);
            ts6 ts6VarI = ws6.i();
            for (int i5 = 0; i5 < ws6VarA.size(); i5++) {
                Bundle bundle = (Bundle) ws6VarA.get(i5);
                bundle.getClass();
                ts6VarI.a(l68.b(bundle));
            }
            K0(hn6Var, i2, 20, new ee8(new w48(new hy5(22, ts6VarI.j()), 6, new xd8(this, i3, i4)), 1));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.nn6
    public final void O(hn6 hn6Var, int i2) {
        ic8 ic8VarX;
        if (hn6Var == null || (ic8VarX = this.e.x(hn6Var.asBinder())) == null) {
            return;
        }
        L0(ic8VarX, i2, 9, N0(new x48(22)));
    }

    @Override // defpackage.nn6
    public final void P(hn6 hn6Var, int i2, int i3, long j) {
        if (hn6Var == null || i3 < 0) {
            return;
        }
        K0(hn6Var, i2, 10, new hy5(24, new b44(this, i3, j, 4)));
    }

    @Override // defpackage.nn6
    public final void Q(hn6 hn6Var, int i2, IBinder iBinder) {
        if (hn6Var == null || iBinder == null) {
            return;
        }
        try {
            ws6 ws6VarA = it0.a(iBinder);
            ts6 ts6VarI = ws6.i();
            for (int i3 = 0; i3 < ws6VarA.size(); i3++) {
                Bundle bundle = (Bundle) ws6VarA.get(i3);
                bundle.getClass();
                ts6VarI.a(l68.b(bundle));
            }
            K0(hn6Var, i2, 20, new ee8(new w48(new d52(18, ts6VarI.j()), 6, new x48(24)), 1));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    public final void R(hn6 hn6Var, final int i2, final v1d v1dVar, final int i3, final le8 le8Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final cd8 cd8Var = (cd8) this.c.get();
            if (cd8Var != null && !cd8Var.i()) {
                final ic8 ic8VarX = this.e.x(hn6Var.asBinder());
                if (ic8VarX == null) {
                    return;
                }
                oze.W(cd8Var.l, new Runnable() { // from class: ce8
                    @Override // java.lang.Runnable
                    public final void run() {
                        nxc nxcVar = this.a.e;
                        ic8 ic8Var = ic8VarX;
                        if (nxcVar.J(ic8Var)) {
                            v1d v1dVar2 = v1dVar;
                            int i4 = i2;
                            if (v1dVar2 != null) {
                                if (!nxcVar.P(ic8Var, v1dVar2)) {
                                    me8.M0(ic8Var, i4, new p2d(-4));
                                    return;
                                }
                            } else if (!nxcVar.O(ic8Var, i3)) {
                                me8.M0(ic8Var, i4, new p2d(-4));
                                return;
                            }
                            le8Var.h(cd8Var, ic8Var, i4);
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.nn6
    public final void S(hn6 hn6Var, int i2) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 4, N0(new be8(1)));
    }

    @Override // defpackage.nn6
    public final void U(hn6 hn6Var, int i2, int i3, IBinder iBinder) {
        if (hn6Var == null || iBinder == null || i3 < 0) {
            return;
        }
        try {
            ws6 ws6VarA = it0.a(iBinder);
            ts6 ts6VarI = ws6.i();
            for (int i4 = 0; i4 < ws6VarA.size(); i4++) {
                Bundle bundle = (Bundle) ws6VarA.get(i4);
                bundle.getClass();
                ts6VarI.a(l68.b(bundle));
            }
            K0(hn6Var, i2, 20, new ee8(new w48(new d52(17, ts6VarI.j()), 6, new yd8(this, i3, 3)), 1));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.nn6
    public final void V(hn6 hn6Var, int i2) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 6, N0(new x48(19)));
    }

    @Override // defpackage.nn6
    public final void X(hn6 hn6Var, int i2, long j) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 5, N0(new f00(j, 23)));
    }

    @Override // defpackage.nn6
    public final void Y(hn6 hn6Var, int i2) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 2, N0(new be8(0)));
    }

    @Override // defpackage.nn6
    public final void Z(hn6 hn6Var, int i2, int i3) {
        if (hn6Var == null || i3 < 0) {
            return;
        }
        K0(hn6Var, i2, 10, new hy5(24, new yd8(this, i3, 0)));
    }

    @Override // defpackage.nn6
    public final void a(hn6 hn6Var, int i2, Bundle bundle) {
        yc3 yc3Var;
        if (hn6Var == null || bundle == null) {
            return;
        }
        try {
            p2d p2dVarA = p2d.a(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                nxc nxcVar = this.e;
                IBinder iBinderAsBinder = hn6Var.asBinder();
                synchronized (nxcVar.a) {
                    try {
                        ic8 ic8VarX = nxcVar.x(iBinderAsBinder);
                        yc3Var = ic8VarX != null ? (yc3) ((yr) nxcVar.c).get(ic8VarX) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                k96 k96Var = yc3Var != null ? yc3Var.b : null;
                if (k96Var == null) {
                    return;
                }
                k96Var.s(i2, p2dVarA);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // defpackage.nn6
    public final void a0(hn6 hn6Var, int i2) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 26, N0(new x48(25)));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // defpackage.nn6
    public final void c0(hn6 hn6Var, int i2, boolean z) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 1, N0(new cz0(z, 7)));
    }

    @Override // defpackage.nn6
    public final void d(hn6 hn6Var, int i2, Bundle bundle, boolean z) {
        if (hn6Var == null || bundle == null) {
            return;
        }
        try {
            K0(hn6Var, i2, 35, N0(new eb4(k20.a(bundle), z, 3)));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for AudioAttributes", e);
        }
    }

    @Override // defpackage.nn6
    public final void d0(hn6 hn6Var, int i2, Bundle bundle) {
        l0(hn6Var, i2, bundle, true);
    }

    @Override // defpackage.nn6
    public final void e(hn6 hn6Var, int i2) {
        ic8 ic8VarX;
        if (hn6Var == null || (ic8VarX = this.e.x(hn6Var.asBinder())) == null) {
            return;
        }
        L0(ic8VarX, i2, 1, N0(new x48(13)));
    }

    @Override // defpackage.nn6
    public final void e0(hn6 hn6Var, int i2) {
        if (hn6Var == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            cd8 cd8Var = (cd8) this.c.get();
            if (cd8Var != null && !cd8Var.i()) {
                oze.W(cd8Var.l, new zo5(this, 24, hn6Var));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.nn6
    public final void i(hn6 hn6Var, int i2, Bundle bundle, long j) {
        if (hn6Var == null || bundle == null) {
            return;
        }
        try {
            K0(hn6Var, i2, 31, new ee8(new w48(new sq1(l68.b(bundle), j, 5), 5, new be8(5)), 1));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.nn6
    public final void i0(hn6 hn6Var, int i2, Surface surface) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 27, N0(new hy5(23, surface)));
    }

    @Override // defpackage.nn6
    public final void j0(hn6 hn6Var, int i2, Bundle bundle) {
        if (hn6Var == null || bundle == null) {
            return;
        }
        try {
            md3 md3VarA = md3.a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = md3VarA.d;
            }
            try {
                pd8 pd8Var = new pd8(md3VarA.c, callingPid, callingUid);
                k(hn6Var, new ic8(pd8Var, md3VarA.a, md3VarA.b, this.d.b(pd8Var), new ie8(hn6Var), md3VarA.e));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for ConnectionRequest", e);
        }
    }

    public final void k(hn6 hn6Var, ic8 ic8Var) {
        if (hn6Var != null) {
            cd8 cd8Var = (cd8) this.c.get();
            if (cd8Var == null || cd8Var.i()) {
                try {
                    hn6Var.c(0);
                } catch (RemoteException unused) {
                }
            } else {
                this.f.add(ic8Var);
                oze.W(cd8Var.l, new wc3(this, ic8Var, cd8Var, hn6Var, 9));
            }
        }
    }

    @Override // defpackage.nn6
    public final void l0(hn6 hn6Var, int i2, Bundle bundle, boolean z) {
        if (hn6Var == null || bundle == null) {
            return;
        }
        try {
            K0(hn6Var, i2, 31, new ee8(new w48(new eb4(l68.b(bundle), z, 2), 5, new be8(5)), 1));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // defpackage.nn6
    public final void m0(hn6 hn6Var) {
        if (hn6Var == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            cd8 cd8Var = (cd8) this.c.get();
            if (cd8Var != null && !cd8Var.i()) {
                ic8 ic8VarX = this.e.x(hn6Var.asBinder());
                if (ic8VarX != null) {
                    oze.W(cd8Var.l, new zo5(this, 25, ic8VarX));
                }
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.nn6
    public final void n0(hn6 hn6Var, int i2, int i3) {
        if (hn6Var == null || i3 < 0) {
            return;
        }
        K0(hn6Var, i2, 25, N0(new x34(i3, 10)));
    }

    @Override // defpackage.nn6
    public final void o0(hn6 hn6Var, int i2, Bundle bundle) {
        if (hn6Var == null || bundle == null) {
            return;
        }
        try {
            K0(hn6Var, i2, 13, N0(new e48(new wxa(bundle.getFloat(wxa.e, 1.0f), bundle.getFloat(wxa.f, 1.0f)), 2)));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for PlaybackParameters", e);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i2 == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        switch (i2) {
            case 3002:
                y(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3003:
                n0(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3004:
                z(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3005:
                a0(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3006:
                w0(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3007:
                l0(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                i(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR), parcel.readLong());
                return true;
            case 3009:
                l0(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                J(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                J(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                v(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                return true;
            case 3013:
                c0(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3014:
                a(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR));
                return true;
            case 3015:
                j0(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR));
                return true;
            case 3016:
                hn6 hn6VarK = z48.k(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                p0(hn6VarK, i4, (Bundle) a06.a(parcel, creator), (Bundle) a06.a(parcel, creator));
                return true;
            case 3017:
                z0(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3018:
                E0(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3019:
                L(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3020:
                K(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3021:
                r0(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3022:
                C0(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3023:
                A0(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3024:
                p(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3025:
                e(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3026:
                Y(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3027:
                o0(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR));
                return true;
            case 3028:
                x(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3029:
                hn6 hn6VarK2 = z48.k(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                Bundle bundle = (Bundle) a06.a(parcel, Bundle.CREATOR);
                if (hn6VarK2 != null && bundle != null) {
                    try {
                        K0(hn6VarK2, i5, 20, new ee8(new w48(new zd8(2, l68.b(bundle)), 6, new x48(26)), 1));
                    } catch (RuntimeException e) {
                        ez3.k0("Ignoring malformed Bundle for MediaItem", e);
                    }
                }
                return true;
            case 3030:
                E(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR));
                return true;
            case 3031:
                Q(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3032:
                U(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3033:
                u0(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR));
                return true;
            case 3034:
                x0(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3035:
                e0(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3036:
                S(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3037:
                Z(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3038:
                X(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                return true;
            case 3039:
                P(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                return true;
            case 3040:
                G(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3041:
                C(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3042:
                V(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3043:
                w(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3044:
                i0(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Surface) a06.a(parcel, Surface.CREATOR));
                return true;
            case 3045:
                m0(z48.k(parcel.readStrongBinder()));
                return true;
            case 3046:
                v0(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3047:
                O(z48.k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3048:
                B(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR));
                return true;
            case 3049:
                hn6 hn6VarK3 = z48.k(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) a06.a(parcel, Bundle.CREATOR);
                if (hn6VarK3 != null && string != null && bundle2 != null) {
                    if (TextUtils.isEmpty(string)) {
                        ez3.j0("setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            R(hn6VarK3, i6, null, 40010, new ee8(new x48(string, 23, ayb.a(bundle2)), 1));
                        } catch (RuntimeException e2) {
                            ez3.k0("Ignoring malformed Bundle for Rating", e2);
                        }
                    }
                }
                return true;
            case 3050:
                hn6 hn6VarK4 = z48.k(parcel.readStrongBinder());
                int i7 = parcel.readInt();
                Bundle bundle3 = (Bundle) a06.a(parcel, Bundle.CREATOR);
                if (hn6VarK4 != null && bundle3 != null) {
                    try {
                        ayb.a(bundle3);
                        R(hn6VarK4, i7, null, 40010, new ee8(new be8(6), 1));
                    } catch (RuntimeException e3) {
                        ez3.k0("Ignoring malformed Bundle for Rating", e3);
                    }
                }
                return true;
            case 3051:
                s(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3052:
                F(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3053:
                I(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3054:
                s0(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                return true;
            case 3055:
                D0(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR));
                return true;
            case 3056:
                N(z48.k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3057:
                d(z48.k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a06.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            default:
                switch (i2) {
                    case 4001:
                        hn6 hn6VarK5 = z48.k(parcel.readStrongBinder());
                        int i8 = parcel.readInt();
                        Bundle bundle4 = (Bundle) a06.a(parcel, Bundle.CREATOR);
                        if (hn6VarK5 != null) {
                            if (bundle4 == null) {
                                R(hn6VarK5, i8, null, 50000, new ee8(new x48(29), 0));
                            } else {
                                try {
                                    h78.a(bundle4);
                                    R(hn6VarK5, i8, null, 50000, new ee8(new x48(29), 0));
                                } catch (RuntimeException e4) {
                                    ez3.k0("Ignoring malformed Bundle for LibraryParams", e4);
                                }
                            }
                        }
                        return true;
                    case 4002:
                        hn6 hn6VarK6 = z48.k(parcel.readStrongBinder());
                        int i9 = parcel.readInt();
                        String string2 = parcel.readString();
                        if (hn6VarK6 != null) {
                            if (TextUtils.isEmpty(string2)) {
                                ez3.j0("getItem(): Ignoring empty mediaId");
                            } else {
                                R(hn6VarK6, i9, null, 50004, new ee8(new x48(20), 0));
                            }
                        }
                        return true;
                    case 4003:
                        hn6 hn6VarK7 = z48.k(parcel.readStrongBinder());
                        int i10 = parcel.readInt();
                        String string3 = parcel.readString();
                        int i11 = parcel.readInt();
                        int i12 = parcel.readInt();
                        Bundle bundle5 = (Bundle) a06.a(parcel, Bundle.CREATOR);
                        if (hn6VarK7 != null) {
                            if (TextUtils.isEmpty(string3)) {
                                ez3.j0("getChildren(): Ignoring empty parentId");
                            } else if (i11 < 0) {
                                ez3.j0("getChildren(): Ignoring negative page");
                            } else if (i12 < 1) {
                                ez3.j0("getChildren(): Ignoring pageSize less than 1");
                            } else if (bundle5 == null) {
                                R(hn6VarK7, i10, null, 50003, new ee8(new x48(12), 0));
                            } else {
                                try {
                                    h78.a(bundle5);
                                    R(hn6VarK7, i10, null, 50003, new ee8(new x48(12), 0));
                                } catch (RuntimeException e5) {
                                    ez3.k0("Ignoring malformed Bundle for LibraryParams", e5);
                                }
                            }
                        }
                        return true;
                    case 4004:
                        hn6 hn6VarK8 = z48.k(parcel.readStrongBinder());
                        int i13 = parcel.readInt();
                        String string4 = parcel.readString();
                        Bundle bundle6 = (Bundle) a06.a(parcel, Bundle.CREATOR);
                        if (hn6VarK8 != null) {
                            if (TextUtils.isEmpty(string4)) {
                                ez3.j0("search(): Ignoring empty query");
                            } else if (bundle6 == null) {
                                R(hn6VarK8, i13, null, 50005, new ee8(new be8(4), 0));
                            } else {
                                try {
                                    h78.a(bundle6);
                                    R(hn6VarK8, i13, null, 50005, new ee8(new be8(4), 0));
                                } catch (RuntimeException e6) {
                                    ez3.k0("Ignoring malformed Bundle for LibraryParams", e6);
                                }
                            }
                        }
                        return true;
                    case 4005:
                        hn6 hn6VarK9 = z48.k(parcel.readStrongBinder());
                        int i14 = parcel.readInt();
                        String string5 = parcel.readString();
                        int i15 = parcel.readInt();
                        int i16 = parcel.readInt();
                        Bundle bundle7 = (Bundle) a06.a(parcel, Bundle.CREATOR);
                        if (hn6VarK9 != null) {
                            if (TextUtils.isEmpty(string5)) {
                                ez3.j0("getSearchResult(): Ignoring empty query");
                            } else if (i15 < 0) {
                                ez3.j0("getSearchResult(): Ignoring negative page");
                            } else if (i16 < 1) {
                                ez3.j0("getSearchResult(): Ignoring pageSize less than 1");
                            } else if (bundle7 == null) {
                                R(hn6VarK9, i14, null, 50006, new ee8(new x48(27), 0));
                            } else {
                                try {
                                    h78.a(bundle7);
                                    R(hn6VarK9, i14, null, 50006, new ee8(new x48(27), 0));
                                } catch (RuntimeException e7) {
                                    ez3.k0("Ignoring malformed Bundle for LibraryParams", e7);
                                }
                            }
                        }
                        return true;
                    case 4006:
                        hn6 hn6VarK10 = z48.k(parcel.readStrongBinder());
                        int i17 = parcel.readInt();
                        String string6 = parcel.readString();
                        Bundle bundle8 = (Bundle) a06.a(parcel, Bundle.CREATOR);
                        if (hn6VarK10 != null) {
                            if (TextUtils.isEmpty(string6)) {
                                ez3.j0("subscribe(): Ignoring empty parentId");
                            } else if (bundle8 == null) {
                                R(hn6VarK10, i17, null, 50001, new ee8(new be8(2), 0));
                            } else {
                                try {
                                    h78.a(bundle8);
                                    R(hn6VarK10, i17, null, 50001, new ee8(new be8(2), 0));
                                } catch (RuntimeException e8) {
                                    ez3.k0("Ignoring malformed Bundle for LibraryParams", e8);
                                }
                            }
                        }
                        return true;
                    case 4007:
                        hn6 hn6VarK11 = z48.k(parcel.readStrongBinder());
                        int i18 = parcel.readInt();
                        String string7 = parcel.readString();
                        if (hn6VarK11 != null) {
                            if (TextUtils.isEmpty(string7)) {
                                ez3.j0("unsubscribe(): Ignoring empty parentId");
                            } else {
                                R(hn6VarK11, i18, null, 50002, new ee8(new x48(11), 0));
                            }
                        }
                        return true;
                    default:
                        return super.onTransact(i2, parcel, parcel2, i3);
                }
        }
    }

    @Override // defpackage.nn6
    public final void p(hn6 hn6Var, int i2) {
        ic8 ic8VarX;
        if (hn6Var == null || (ic8VarX = this.e.x(hn6Var.asBinder())) == null) {
            return;
        }
        L0(ic8VarX, i2, 1, N0(new w48(this, 4, ic8VarX)));
    }

    @Override // defpackage.nn6
    public final void p0(hn6 hn6Var, int i2, Bundle bundle, Bundle bundle2) {
        if (hn6Var == null || bundle == null || bundle2 == null) {
            return;
        }
        try {
            v1d v1dVarA = v1d.a(bundle);
            R(hn6Var, i2, v1dVarA, 0, new ee8(new x48(v1dVarA, 17, bundle2), 1));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // defpackage.nn6
    public final void r0(hn6 hn6Var, int i2) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 20, N0(new be8(3)));
    }

    @Override // defpackage.nn6
    public final void s(hn6 hn6Var, int i2, int i3, int i4) {
        if (hn6Var == null || i3 < 0) {
            return;
        }
        K0(hn6Var, i2, 33, N0(new a45(i3, i4, 3)));
    }

    @Override // defpackage.nn6
    public final void s0(hn6 hn6Var, int i2, boolean z, int i3) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 34, N0(new bi3(z, i3)));
    }

    @Override // defpackage.nn6
    public final void u0(hn6 hn6Var, int i2, Bundle bundle) {
        if (hn6Var == null || bundle == null) {
            return;
        }
        try {
            K0(hn6Var, i2, 19, N0(new y35(z78.b(bundle), 2)));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for MediaMetadata", e);
        }
    }

    @Override // defpackage.nn6
    public final void v(hn6 hn6Var, int i2, IBinder iBinder, int i3, long j) {
        if (hn6Var == null || iBinder == null) {
            return;
        }
        if (i3 == -1 || i3 >= 0) {
            try {
                ws6 ws6VarA = it0.a(iBinder);
                ts6 ts6VarI = ws6.i();
                for (int i4 = 0; i4 < ws6VarA.size(); i4++) {
                    Bundle bundle = (Bundle) ws6VarA.get(i4);
                    bundle.getClass();
                    ts6VarI.a(l68.b(bundle));
                }
                K0(hn6Var, i2, 20, new ee8(new w48(new b44(ts6VarI.j(), i3, j, 5), 5, new be8(5)), 1));
            } catch (RuntimeException e) {
                ez3.k0("Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // defpackage.nn6
    public final void v0(hn6 hn6Var, int i2) {
        ic8 ic8VarX;
        if (hn6Var == null || (ic8VarX = this.e.x(hn6Var.asBinder())) == null) {
            return;
        }
        L0(ic8VarX, i2, 7, N0(new x48(18)));
    }

    @Override // defpackage.nn6
    public final void w(hn6 hn6Var, int i2) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 8, N0(new x48(14)));
    }

    @Override // defpackage.nn6
    public final void w0(hn6 hn6Var, int i2, boolean z) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 26, N0(new cz0(z, 8)));
    }

    @Override // defpackage.nn6
    public final void x(hn6 hn6Var, int i2, float f) {
        if (hn6Var == null || f <= 0.0f) {
            return;
        }
        K0(hn6Var, i2, 13, N0(new u35(3, f)));
    }

    @Override // defpackage.nn6
    public final void x0(hn6 hn6Var, int i2) {
        ic8 ic8VarX;
        if (hn6Var == null || (ic8VarX = this.e.x(hn6Var.asBinder())) == null) {
            return;
        }
        L0(ic8VarX, i2, 3, N0(new x48(28)));
    }

    @Override // defpackage.nn6
    public final void y(hn6 hn6Var, int i2, float f) {
        if (hn6Var == null || f < 0.0f || f > 1.0f) {
            return;
        }
        K0(hn6Var, i2, 24, N0(new u35(4, f)));
    }

    @Override // defpackage.nn6
    public final void z(hn6 hn6Var, int i2) {
        if (hn6Var == null) {
            return;
        }
        K0(hn6Var, i2, 26, N0(new x48(15)));
    }

    @Override // defpackage.nn6
    public final void z0(hn6 hn6Var, int i2, int i3) {
        if (hn6Var == null) {
            return;
        }
        if (i3 == 2 || i3 == 0 || i3 == 1) {
            K0(hn6Var, i2, 15, N0(new x34(i3, 9)));
        }
    }
}
