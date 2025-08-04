package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ga0 {
    public Object a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public ga0() {
        nqc nqcVar = nqc.a;
        zy9 zy9VarD = nqcVar.d();
        kp kpVar = ((j2b) nqcVar.q()).c;
        t97 t97Var = mqc.a;
        r7e r7eVarD = nqcVar.getAccessor().d(iz2.class);
        r7e r7eVar = new r7e(new ib7(0));
        r7e r7eVar2 = new r7e(new ib7(1));
        t97 t97Var2 = mqc.a;
        this.a = zy9VarD;
        this.c = kpVar;
        this.b = 5;
        this.d = r7eVarD;
        this.e = r7eVar;
        this.f = r7eVar2;
        this.g = t97Var2;
    }

    public static void e(int i, s16 s16Var) {
        long jNanoTime = System.nanoTime();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "LibraryUpgradeHelper", rf0.f(i, "Upgrade to ", " started"), null);
        }
        s16Var.invoke();
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            tn7 tn7Var = tn7.X;
            int i2 = zp4.o;
            fn6Var2.d(tn7Var, "LibraryUpgradeHelper", "Upgrade to " + i + " complete. It takes " + zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS)), null);
        }
    }

    public ha0 a() {
        String strG = this.b == 0 ? " registrationStatus" : "";
        if (((Long) this.f) == null) {
            strG = strG.concat(" expiresInSecs");
        }
        if (((Long) this.g) == null) {
            strG = hr1.g(strG, " tokenCreationEpochInSecs");
        }
        if (!strG.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strG));
        }
        return new ha0(this.b, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (String) this.a, (String) this.c, (String) this.d, (String) this.e);
    }

    public void b() {
        int iA = ((yac) this.d).a((Context) this.a);
        if (this.b != iA) {
            this.b = iA;
            ((ml4) ((r34) this.c).b).b(this, iA);
        }
    }

    public boolean c() {
        return (this.b < ((List) this.a).size()) || (((ArrayList) this.d).isEmpty() ^ true);
    }

    public void d() {
        qpc qpcVar = (qpc) ((ip) this.c);
        int i = qpcVar.g.getInt("app.library.version", 5);
        int i2 = this.b;
        if (i == i2) {
            udd.q("LibraryUpgradeHelper", "upgrade not needed");
            return;
        }
        if (((zy9) this.a).d()) {
            if (i < 1) {
                final int i3 = 0;
                e(1, new s16(this) { // from class: hb7
                    public final /* synthetic */ ga0 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i3) {
                            case 0:
                                ((iz2) ((t97) this.b.d).getValue()).a();
                                break;
                            case 1:
                                ((iz2) ((t97) this.b.d).getValue()).a();
                                break;
                            case 2:
                                xs7.E(ha6.a, ((n3a) ((pae) y93.i.getValue())).b(), null, new jb7(this.b, null), 2);
                                break;
                            default:
                                xs7.E(ha6.a, ((n3a) ((pae) y93.i.getValue())).b(), null, new kb7(this.b, null), 2);
                                break;
                        }
                        return jue.a;
                    }
                });
            }
            if (i <= 1 && i2 > 1) {
                final int i4 = 1;
                e(2, new s16(this) { // from class: hb7
                    public final /* synthetic */ ga0 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i4) {
                            case 0:
                                ((iz2) ((t97) this.b.d).getValue()).a();
                                break;
                            case 1:
                                ((iz2) ((t97) this.b.d).getValue()).a();
                                break;
                            case 2:
                                xs7.E(ha6.a, ((n3a) ((pae) y93.i.getValue())).b(), null, new jb7(this.b, null), 2);
                                break;
                            default:
                                xs7.E(ha6.a, ((n3a) ((pae) y93.i.getValue())).b(), null, new kb7(this.b, null), 2);
                                break;
                        }
                        return jue.a;
                    }
                });
            }
            if (i <= 3 && i2 > 3) {
                final int i5 = 2;
                e(4, new s16(this) { // from class: hb7
                    public final /* synthetic */ ga0 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i5) {
                            case 0:
                                ((iz2) ((t97) this.b.d).getValue()).a();
                                break;
                            case 1:
                                ((iz2) ((t97) this.b.d).getValue()).a();
                                break;
                            case 2:
                                xs7.E(ha6.a, ((n3a) ((pae) y93.i.getValue())).b(), null, new jb7(this.b, null), 2);
                                break;
                            default:
                                xs7.E(ha6.a, ((n3a) ((pae) y93.i.getValue())).b(), null, new kb7(this.b, null), 2);
                                break;
                        }
                        return jue.a;
                    }
                });
            }
            if (i <= 4 && i2 > 4) {
                final int i6 = 3;
                e(5, new s16(this) { // from class: hb7
                    public final /* synthetic */ ga0 b;

                    {
                        this.b = this;
                    }

                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i6) {
                            case 0:
                                ((iz2) ((t97) this.b.d).getValue()).a();
                                break;
                            case 1:
                                ((iz2) ((t97) this.b.d).getValue()).a();
                                break;
                            case 2:
                                xs7.E(ha6.a, ((n3a) ((pae) y93.i.getValue())).b(), null, new jb7(this.b, null), 2);
                                break;
                            default:
                                xs7.E(ha6.a, ((n3a) ((pae) y93.i.getValue())).b(), null, new kb7(this.b, null), 2);
                                break;
                        }
                        return jue.a;
                    }
                });
            }
        }
        qpcVar.j(i2, "app.library.version");
    }

    public int f() {
        yac yacVar = (yac) this.d;
        Context context = (Context) this.a;
        this.b = yacVar.a(context);
        IntentFilter intentFilter = new IntentFilter();
        int i = yacVar.a;
        if ((i & 1) != 0) {
            if (oze.a >= 24) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                connectivityManager.getClass();
                abc abcVar = new abc(this);
                this.g = abcVar;
                connectivityManager.registerDefaultNetworkCallback(abcVar);
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if ((i & 8) != 0) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if ((i & 4) != 0) {
            if (oze.a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if ((i & 16) != 0) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        an anVar = new an(11, this);
        this.f = anVar;
        context.registerReceiver(anVar, intentFilter, null, (Handler) this.e);
        return this.b;
    }

    public ga0(Context context, r34 r34Var, yac yacVar) {
        this.a = context.getApplicationContext();
        this.c = r34Var;
        this.d = yacVar;
        this.e = oze.p(null);
    }
}
