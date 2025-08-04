package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;

/* loaded from: classes.dex */
public class cd8 {
    public final ws6 A;
    public final Bundle B;
    public final Object a = new Object();
    public final Uri b;
    public final zc8 c;
    public final f18 d;
    public final hk9 e;
    public final Context f;
    public final me8 g;
    public final md8 h;
    public final String i;
    public final m3d j;
    public final kc8 k;
    public final Handler l;
    public final wm0 m;
    public final wc8 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public fza r;
    public qza s;
    public final PendingIntent t;
    public ad8 u;
    public wwc v;
    public wd8 w;
    public boolean x;
    public final long y;
    public boolean z;

    static {
        new p2d(1);
    }

    public cd8(kc8 kc8Var, Context context, n45 n45Var, e8c e8cVar, hk9 hk9Var, Bundle bundle, Bundle bundle2, mn mnVar) {
        ez3.M("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + oze.e + "]");
        this.k = kc8Var;
        this.f = context;
        this.i = "";
        this.t = null;
        this.A = e8cVar;
        this.e = hk9Var;
        this.B = bundle2;
        this.m = mnVar;
        this.p = true;
        this.q = true;
        me8 me8Var = new me8(this);
        this.g = me8Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper looper = n45Var.I0;
        Handler handler = new Handler(looper);
        this.l = handler;
        this.r = fza.F;
        this.c = new zc8(this, looper);
        this.d = new f18(this, looper);
        Uri uriBuild = new Uri.Builder().scheme(cd8.class.getName()).appendPath("").appendPath(String.valueOf(SystemClock.elapsedRealtime())).build();
        this.b = uriBuild;
        this.j = new m3d(Process.myUid(), 1004001300, 4, context.getPackageName(), me8Var, bundle);
        this.h = new md8(this, uriBuild, handler);
        qza qzaVar = new qza(n45Var, e8cVar, gc8.d, gc8.e, bundle2);
        this.s = qzaVar;
        oze.W(handler, new zo5(this, 20, qzaVar));
        this.y = CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS;
        this.n = new wc8(this, 2);
        oze.W(handler, new wc8(this, 3));
    }

    public static boolean j(ic8 ic8Var) {
        return ic8Var != null && ic8Var.b == 0 && Objects.equals(ic8Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.view.KeyEvent r4, boolean r5) {
        /*
            r3 = this;
            kc8 r0 = r3.k
            cd8 r0 = r0.a
            ic8 r0 = r0.e()
            r0.getClass()
            int r4 = r4.getKeyCode()
            r1 = 85
            if (r4 == r1) goto L17
            r1 = 79
            if (r4 != r1) goto L1b
        L17:
            if (r5 == 0) goto L1b
            r4 = 87
        L1b:
            r5 = 126(0x7e, float:1.77E-43)
            if (r4 == r5) goto L72
            r5 = 127(0x7f, float:1.78E-43)
            if (r4 == r5) goto L6b
            r5 = 272(0x110, float:3.81E-43)
            if (r4 == r5) goto L63
            r5 = 273(0x111, float:3.83E-43)
            if (r4 == r5) goto L5b
            switch(r4) {
                case 85: goto L45;
                case 86: goto L3e;
                case 87: goto L63;
                case 88: goto L5b;
                case 89: goto L37;
                case 90: goto L30;
                default: goto L2e;
            }
        L2e:
            r3 = 0
            return r3
        L30:
            uc3 r4 = new uc3
            r5 = 1
            r4.<init>(r3, r0, r5)
            goto L78
        L37:
            uc3 r4 = new uc3
            r5 = 2
            r4.<init>(r3, r0, r5)
            goto L78
        L3e:
            uc3 r4 = new uc3
            r5 = 3
            r4.<init>(r3, r0, r5)
            goto L78
        L45:
            qza r4 = r3.s
            boolean r4 = r4.u()
            if (r4 == 0) goto L54
            uc3 r4 = new uc3
            r5 = 4
            r4.<init>(r3, r0, r5)
            goto L78
        L54:
            uc3 r4 = new uc3
            r5 = 5
            r4.<init>(r3, r0, r5)
            goto L78
        L5b:
            uc3 r4 = new uc3
            r5 = 9
            r4.<init>(r3, r0, r5)
            goto L78
        L63:
            uc3 r4 = new uc3
            r5 = 8
            r4.<init>(r3, r0, r5)
            goto L78
        L6b:
            uc3 r4 = new uc3
            r5 = 7
            r4.<init>(r3, r0, r5)
            goto L78
        L72:
            uc3 r4 = new uc3
            r5 = 6
            r4.<init>(r3, r0, r5)
        L78:
            android.os.Handler r5 = r3.l
            px4 r1 = new px4
            r2 = 13
            r1.<init>(r3, r4, r0, r2)
            defpackage.oze.W(r5, r1)
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd8.a(android.view.KeyEvent, boolean):boolean");
    }

    public final void b(ic8 ic8Var, bd8 bd8Var) {
        int i;
        me8 me8Var = this.g;
        try {
            k96 k96VarB = me8Var.e.B(ic8Var);
            if (k96VarB != null) {
                i = k96VarB.i();
            } else {
                if (!(me8Var.e.J(ic8Var) || this.h.e.J(ic8Var))) {
                    return;
                } else {
                    i = 0;
                }
            }
            hc8 hc8Var = ic8Var.d;
            if (hc8Var != null) {
                bd8Var.a(hc8Var, i);
            }
        } catch (DeadObjectException unused) {
            me8Var.e.V(ic8Var);
        } catch (RemoteException e) {
            ez3.k0("Exception in " + ic8Var.toString(), e);
        }
    }

    public final void c(bd8 bd8Var) {
        ws6 ws6VarT = this.g.e.t();
        for (int i = 0; i < ws6VarT.size(); i++) {
            b((ic8) ws6VarT.get(i), bd8Var);
        }
        try {
            bd8Var.a(this.h.h, 0);
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    public final Handler d() {
        return this.l;
    }

    public final ic8 e() {
        ws6 ws6VarT = this.g.H0().t();
        for (int i = 0; i < ws6VarT.size(); i++) {
            ic8 ic8Var = (ic8) ws6VarT.get(i);
            if (h(ic8Var)) {
                return ic8Var;
            }
        }
        return null;
    }

    public final void f(eya eyaVar) {
        this.c.a(false, false);
        c(new v48(eyaVar));
        try {
            kd8 kd8Var = this.h.h;
            uf4 uf4Var = this.r.q;
            kd8Var.p();
        } catch (RemoteException e) {
            ez3.B("Exception in using media1 API", e);
        }
    }

    public final void g(ic8 ic8Var, boolean z) {
        if (o()) {
            boolean z2 = this.s.t1(16) && this.s.R0() != null;
            boolean z3 = this.s.t1(31) || this.s.t1(20);
            ic8 ic8VarS = s(ic8Var);
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            oyb.k(!false);
            sparseBooleanArray.append(1, true);
            oyb.k(!false);
            eya eyaVar = new eya(new wi5(sparseBooleanArray));
            if (z2 || !z3) {
                if (!z2) {
                    ez3.j0("Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                }
                oze.I(this.s);
                if (z) {
                    p(ic8VarS);
                    return;
                }
                return;
            }
            this.e.getClass();
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
            yr6 yr6Var = new yr6();
            yr6Var.m(unsupportedOperationException);
            yr6Var.c(new p36(yr6Var, 0, new ud(this, ic8VarS, z, eyaVar)), new eo1(2, this));
        }
    }

    public final boolean h(ic8 ic8Var) {
        return Objects.equals(ic8Var.a.a.a, this.f.getPackageName()) && ic8Var.b != 0 && new Bundle(ic8Var.e).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.x;
        }
        return z;
    }

    public final ch7 k(ic8 ic8Var, e8c e8cVar) {
        return this.e.j(this.k, s(ic8Var), e8cVar);
    }

    public final gc8 l(ic8 ic8Var) {
        int i = 0;
        if (this.z && j(ic8Var)) {
            w1d w1dVar = gc8.d;
            w1d w1dVar2 = this.s.o;
            w1dVar2.getClass();
            eya eyaVar = this.s.X;
            eyaVar.getClass();
            ws6 ws6Var = this.s.c;
            return new gc8(w1dVar2, eyaVar, ws6Var != null ? ws6.j(ws6Var) : null);
        }
        this.e.getClass();
        eya eyaVar2 = gc8.e;
        w1d w1dVar3 = gc8.d;
        gc8 gc8Var = new gc8(w1dVar3, eyaVar2, null);
        if (h(ic8Var)) {
            this.z = true;
            qza qzaVar = this.s;
            qzaVar.c = this.k.a.A;
            boolean z = qzaVar.X.a(17) != eyaVar2.a(17);
            qza qzaVar2 = this.s;
            qzaVar2.o = w1dVar3;
            qzaVar2.X = eyaVar2;
            md8 md8Var = this.h;
            if (z) {
                oze.W(md8Var.f.l, new fd8(md8Var, qzaVar2, i));
            } else {
                md8Var.S(qzaVar2);
            }
        }
        return gc8Var;
    }

    public final bs6 m(ic8 ic8Var) {
        s(ic8Var);
        this.e.getClass();
        return swb.A(new p2d(-6));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(defpackage.ic8 r10, android.content.Intent r11) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd8.n(ic8, android.content.Intent):boolean");
    }

    public final boolean o() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            a4d a4dVar = new a4d();
            this.o.post(new zo5(this, 18, a4dVar));
            try {
                return ((Boolean) a4dVar.get()).booleanValue();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        }
        wwc wwcVar = this.v;
        if (wwcVar == null) {
            return true;
        }
        wwcVar.getClass();
        int i = oze.a;
        if (i < 31 || i >= 33) {
            return true;
        }
        vd8 vd8Var = (vd8) wwcVar.b;
        if (vd8Var.c().b) {
            return true;
        }
        return vd8Var.f(this.k, true);
    }

    public final void p(ic8 ic8Var) {
        s(ic8Var);
        this.e.getClass();
    }

    public final a4d q(ic8 ic8Var, e8c e8cVar, int i, long j) {
        return oze.g0(this.e.j(this.k, s(ic8Var), e8cVar), new y85(i, j));
    }

    public final void r() {
        ez3.M("Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + oze.e + "] [" + g78.b() + "]");
        synchronized (this.a) {
            try {
                if (this.x) {
                    return;
                }
                this.x = true;
                f18 f18Var = this.d;
                px4 px4Var = (px4) f18Var.b;
                if (px4Var != null) {
                    f18Var.removeCallbacks(px4Var);
                    f18Var.b = null;
                }
                this.l.removeCallbacksAndMessages(null);
                try {
                    oze.W(this.l, new wc8(this, 0));
                } catch (Exception e) {
                    ez3.k0("Exception thrown while closing", e);
                }
                md8 md8Var = this.h;
                md8Var.getClass();
                int i = oze.a;
                cd8 cd8Var = md8Var.f;
                vc8 vc8Var = md8Var.j;
                if (i < 31) {
                    ComponentName componentName = md8Var.l;
                    if (componentName == null) {
                        vc8Var.a.a.setMediaButtonReceiver(null);
                    } else {
                        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", cd8Var.b);
                        intent.setComponent(componentName);
                        vc8Var.a.a.setMediaButtonReceiver(PendingIntent.getBroadcast(cd8Var.f, 0, intent, md8.q));
                    }
                }
                an anVar = md8Var.k;
                if (anVar != null) {
                    cd8Var.f.unregisterReceiver(anVar);
                }
                qc8 qc8Var = vc8Var.a;
                qc8Var.f.kill();
                MediaSession mediaSession = qc8Var.a;
                mediaSession.setCallback(null);
                qc8Var.b.c.set(null);
                mediaSession.release();
                me8 me8Var = this.g;
                Iterator it = me8Var.e.t().iterator();
                while (it.hasNext()) {
                    hc8 hc8Var = ((ic8) it.next()).d;
                    if (hc8Var != null) {
                        try {
                            hc8Var.onDisconnected();
                        } catch (RemoteException unused) {
                        }
                    }
                }
                Iterator it2 = me8Var.f.iterator();
                while (it2.hasNext()) {
                    hc8 hc8Var2 = ((ic8) it2.next()).d;
                    if (hc8Var2 != null) {
                        try {
                            hc8Var2.onDisconnected();
                        } catch (RemoteException unused2) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ic8 s(ic8 ic8Var) {
        if (!this.z || !j(ic8Var)) {
            return ic8Var;
        }
        ic8 ic8VarE = e();
        ic8VarE.getClass();
        return ic8VarE;
    }

    public final void t() {
        Handler handler = this.l;
        wc8 wc8Var = this.n;
        handler.removeCallbacks(wc8Var);
        if (this.q) {
            long j = this.y;
            if (j > 0) {
                if (this.s.a() || this.s.b()) {
                    handler.postDelayed(wc8Var, j);
                }
            }
        }
    }

    public final void u() {
        if (Looper.myLooper() != this.l.getLooper()) {
            throw new IllegalStateException("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
        }
    }
}
