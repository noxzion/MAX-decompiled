package defpackage;

import android.text.TextUtils;
import androidx.camera.core.CameraControl$OperationCanceledException;
import com.google.firebase.installations.FirebaseInstallationsException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;
import one.me.chats.search.ChatsListSearchScreen;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class t50 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t50(int i, Object obj) {
        this.a = i;
        this.c = obj;
        this.b = false;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        ha0 ha0VarA;
        ha0 ha0VarG;
        int i = 3;
        int i2 = 4;
        boolean z = true;
        ScheduledFuture scheduledFuture = null;
        switch (this.a) {
            case 0:
                otf otfVar = (otf) this.c;
                otfVar.getClass();
                int i3 = mze.a;
                m45 m45Var = ((g45) otfVar.b).a;
                boolean z2 = m45Var.j1;
                boolean z3 = this.b;
                if (z2 == z3) {
                    return;
                }
                m45Var.j1 = z3;
                m45Var.B0.m(23, new cz0(z3, i2));
                return;
            case 1:
                qe4 qe4Var = (qe4) this.c;
                qe4Var.getClass();
                int i4 = oze.a;
                n45 n45Var = ((h45) qe4Var.c).a;
                boolean z4 = n45Var.m1;
                boolean z5 = this.b;
                if (z4 == z5) {
                    return;
                }
                n45Var.m1 = z5;
                n45Var.B0.f(23, new cz0(z5, i));
                return;
            case 2:
                y5c y5cVar = (y5c) ((f2b) this.c).c;
                boolean z6 = y5cVar.X;
                boolean z7 = this.b;
                if (z6 != z7) {
                    y5cVar.X = z7;
                    y5cVar.H();
                    return;
                }
                return;
            case 3:
                d60 d60Var = (d60) ((nfc) this.c).b;
                d60Var.q = this.b;
                if (d60Var.g == 2) {
                    d60Var.a();
                    return;
                }
                return;
            case 4:
                CallsAudioManagerV3Impl.updateProximityTrackingState$lambda$10(this.b, (CallsAudioManagerV3Impl) this.c);
                return;
            case 5:
                rp1 rp1Var = (rp1) this.c;
                boolean z8 = this.b;
                rp1Var.e();
                if (rp1Var.w0 != 0) {
                    return;
                }
                long j = rp1Var.c.a.a;
                Iterator it = rp1Var.o.iterator();
                long j2 = Long.MAX_VALUE;
                while (it.hasNext()) {
                    long j3 = ((xm8) it.next()).a.o;
                    if (j3 < j2) {
                        j2 = j3;
                    }
                }
                long j4 = j2 - 1;
                udd.q("rp1", "loadNext: from db from: " + ez3.T(Long.valueOf(j)) + " to: " + ez3.T(Long.valueOf(j4)));
                ArrayList arrayListM = rp1Var.B0.m(j, j4);
                rp1Var.b(rp1Var.o.size(), arrayListM);
                udd.q("rp1", "loadNext: loaded from db: " + arrayListM.size() + " messages");
                rp1Var.b = arrayListM.isEmpty();
                rp1Var.f();
                if (z8 && arrayListM.size() < 100 && rp1Var.c.o) {
                    rp1Var.d();
                    return;
                }
                return;
            case 6:
                ew0 ew0Var = (ew0) this.c;
                boolean z9 = ew0Var.b;
                boolean z10 = this.b;
                if (z9 == z10) {
                    return;
                }
                ew0Var.b = z10;
                if (z10) {
                    if (ew0Var.Y) {
                        zq1 zq1Var = (zq1) ew0Var.c;
                        zq1Var.getClass();
                        ct0.A(hwf.f(new rgc(22, zq1Var))).c(new b(25, ew0Var), (Executor) ew0Var.o);
                        ew0Var.Y = false;
                        return;
                    }
                    return;
                }
                CameraControl$OperationCanceledException cameraControl$OperationCanceledException = new CameraControl$OperationCanceledException("The camera control has became inactive.");
                sn1 sn1Var = (sn1) ew0Var.w0;
                if (sn1Var != null) {
                    sn1Var.d(cameraControl$OperationCanceledException);
                    ew0Var.w0 = null;
                    return;
                }
                return;
            case 7:
                lr1 lr1Var = (lr1) this.c;
                boolean z11 = this.b;
                lr1Var.R0 = z11;
                if (z11 && lr1Var.W0 == 4) {
                    lr1Var.I(false);
                    return;
                }
                return;
            case 8:
                k77[] k77VarArr = ChatsListSearchScreen.N0;
                if (this.b) {
                    ((ChatsListSearchScreen) this.c).p0();
                    return;
                }
                return;
            case 9:
                lh5 lh5Var = (lh5) this.c;
                boolean z12 = this.b;
                lh5Var.getClass();
                Object obj = lh5.m;
                synchronized (obj) {
                    try {
                        ih5 ih5Var = lh5Var.a;
                        ih5Var.a();
                        afc afcVarI = afc.i(ih5Var.a);
                        try {
                            ha0VarA = lh5Var.c.A();
                            if (afcVarI != null) {
                                afcVarI.F();
                            }
                        } catch (Throwable th) {
                            if (afcVarI != null) {
                                afcVarI.F();
                            }
                            throw th;
                        }
                    } finally {
                    }
                }
                try {
                    int i5 = ha0VarA.b;
                    if (i5 == 5) {
                        ha0VarG = lh5Var.g(ha0VarA);
                    } else {
                        if ((i5 == 3 ? 1 : 0) != 0) {
                            ha0VarG = lh5Var.g(ha0VarA);
                        } else {
                            if (!z12 && !lh5Var.d.a(ha0VarA)) {
                                return;
                            }
                            ha0VarG = lh5Var.b(ha0VarA);
                        }
                    }
                    synchronized (obj) {
                        try {
                            ih5 ih5Var2 = lh5Var.a;
                            ih5Var2.a();
                            afc afcVarI2 = afc.i(ih5Var2.a);
                            try {
                                lh5Var.c.u(ha0VarG);
                                if (afcVarI2 != null) {
                                    afcVarI2.F();
                                }
                            } catch (Throwable th2) {
                                if (afcVarI2 != null) {
                                    afcVarI2.F();
                                }
                                throw th2;
                            }
                        } finally {
                        }
                    }
                    synchronized (lh5Var) {
                        if (lh5Var.k.size() != 0 && !TextUtils.equals(ha0VarA.a, ha0VarG.a)) {
                            Iterator it2 = lh5Var.k.iterator();
                            if (it2.hasNext()) {
                                hr1.r(it2.next());
                                throw null;
                            }
                        }
                    }
                    if (ha0VarG.b == 4) {
                        String str = ha0VarG.a;
                        synchronized (lh5Var) {
                            lh5Var.j = str;
                        }
                    }
                    int i6 = ha0VarG.b;
                    if (i6 == 5) {
                        lh5Var.h(new FirebaseInstallationsException());
                        return;
                    } else if (i6 == 2 || i6 == 1) {
                        lh5Var.h(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        lh5Var.i(ha0VarG);
                        return;
                    }
                } catch (FirebaseInstallationsException e) {
                    lh5Var.h(e);
                    return;
                }
            case 10:
                g9a g9aVar = (g9a) this.c;
                boolean z13 = this.b;
                try {
                    ScheduledFuture scheduledFuture2 = g9aVar.w0;
                    if (scheduledFuture2 != null) {
                        scheduledFuture = scheduledFuture2;
                    }
                    if (scheduledFuture.isCancelled()) {
                        throw new InterruptedException("ScheduledFuture is cancelled");
                    }
                    g9aVar.Y = g9aVar.a.call();
                    if (z13) {
                        return;
                    }
                    g9aVar.o.set(true);
                    g9aVar.X.countDown();
                    return;
                } catch (Exception e2) {
                    g9aVar.Z.set(e2);
                    g9aVar.o.set(true);
                    g9aVar.c.set(true);
                    g9aVar.X.countDown();
                    return;
                }
            case 11:
                ((hva) this.c).O0.setVisibility(this.b ? 0 : 8);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                dhc dhcVar = (dhc) this.c;
                az3 az3Var = (az3) dhcVar.b.get();
                if (az3Var != null) {
                    hxf hxfVar = dhcVar.c;
                    if (hxfVar == null) {
                        throw new IllegalArgumentException("Illegal 'listener' value: null");
                    }
                    az3Var.c.remove(hxfVar);
                    az3Var.c(dhcVar.d);
                    if (this.b) {
                        az3Var.a.close();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                km4 km4Var = (km4) this.c;
                az3 az3Var2 = (az3) ((AtomicReference) km4Var.w0).get();
                if (az3Var2 != null) {
                    az3Var2.c((owf) km4Var.x0);
                    if (this.b) {
                        az3Var2.a.close();
                        return;
                    }
                    return;
                }
                return;
            default:
                gx0 gx0Var = (gx0) ((ygd) this.c).a;
                try {
                    boolean zI = gx0Var.i();
                    cc9 cc9Var = gx0Var.C1;
                    if (zI) {
                        gx0Var.P1.getClass();
                        if (cc9Var.b) {
                            cc9Var.b = false;
                            cc9Var.c = false;
                            cc9Var.a();
                        } else {
                            z = false;
                        }
                        if (z) {
                            gx0Var.x();
                            gx0Var.k(g41.X, null);
                        }
                        sl1 sl1Var = gx0Var.x1;
                        if (sl1Var == null) {
                            return;
                        }
                        ema emaVar = (!cc9Var.b || gx0Var.h2) ? gx0Var.q2 : gx0Var.p2;
                        if (emaVar == null) {
                            return;
                        }
                        if (sl1Var.I()) {
                            sl1 sl1Var2 = gx0Var.x1;
                            sl1Var2.F0 = emaVar;
                            py7 py7Var = sl1Var2.B0;
                            if (py7Var != null) {
                                py7Var.e(emaVar);
                                return;
                            }
                            return;
                        }
                        sl1 sl1Var3 = gx0Var.x1;
                        sl1Var3.F0 = emaVar;
                        py7 py7Var2 = sl1Var3.B0;
                        if (py7Var2 != null) {
                            py7Var2.e(emaVar);
                            return;
                        } else {
                            sl1Var3.U(emaVar);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    gx0Var.Z0.logException("OKRTCCall", hr1.j(new StringBuilder("Error apply screen capture stopped state (fast="), this.b, ")"), th3);
                    return;
                }
        }
    }

    public /* synthetic */ t50(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    public /* synthetic */ t50(boolean z, Object obj, int i) {
        this.a = i;
        this.b = z;
        this.c = obj;
    }
}
