package com.my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import defpackage.bq0;
import defpackage.cee;
import defpackage.fja;
import defpackage.gwf;
import defpackage.ib5;
import defpackage.ic0;
import defpackage.j06;
import defpackage.k2e;
import defpackage.m5g;
import defpackage.n6g;
import defpackage.np;
import defpackage.v2b;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class d {
    private final AtomicReference a = new AtomicReference();
    protected boolean b = false;

    public static final class a {
        public static final boolean a;

        /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
        static {
            /*
                java.lang.Class<np> r0 = defpackage.np.class
                java.lang.Class<mp> r1 = defpackage.mp.class
                java.lang.Class<lp> r2 = defpackage.lp.class
                boolean r2 = r2.equals(r2)     // Catch: java.lang.Throwable -> L1a
                if (r2 == 0) goto L2a
                boolean r1 = r1.equals(r1)     // Catch: java.lang.Throwable -> L1a
                if (r1 == 0) goto L2a
                boolean r0 = r0.equals(r0)     // Catch: java.lang.Throwable -> L1a
                if (r0 == 0) goto L2a
                r0 = 1
                goto L2b
            L1a:
                r0 = move-exception
                boolean r1 = r0 instanceof java.lang.NoClassDefFoundError
                if (r1 == 0) goto L25
                java.lang.String r0 = "AppSetIdProvider: App Set library classes not found"
                com.my.tracker.obfuscated.y0.a(r0)
                goto L2a
            L25:
                java.lang.String r1 = "AppSetIdProvider: error occurred while working with App Set library classes"
                com.my.tracker.obfuscated.y0.a(r1, r0)
            L2a:
                r0 = 0
            L2b:
                com.my.tracker.obfuscated.d.a.a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.my.tracker.obfuscated.d.a.<clinit>():void");
        }
    }

    private void b(Context context) {
        n6g n6gVarN;
        p0 p0VarA = p0.a(context);
        String strC = p0VarA.c();
        int iD = p0VarA.d();
        if (!TextUtils.isEmpty(strC)) {
            this.a.set(new c(strC, iD));
        }
        if (!a.a) {
            y0.a("AppSetIdProvider: app set library is not available");
            return;
        }
        Executor executorA = h.a();
        if (executorA == null) {
            y0.b("AppSetIdProvider: background executor is not found");
            return;
        }
        try {
            v2b v2bVar = new v2b(context);
            m5g m5gVar = (m5g) v2bVar.b;
            if (m5gVar.A0.b(m5gVar.z0, 212800000) == 0) {
                bq0 bq0Var = new bq0();
                bq0Var.e = new ib5[]{fja.b};
                bq0Var.d = new j06();
                bq0Var.c = false;
                bq0Var.b = 27601;
                n6gVarN = m5gVar.c(0, bq0Var.a());
            } else {
                n6gVarN = gwf.n(new ApiException(new Status(17, null, null, null)));
            }
            k2e k2eVar = new k2e(v2bVar);
            n6gVarN.getClass();
            n6gVarN.k(cee.a, k2eVar).d(executorA, new ic0(this, iD, p0VarA, strC));
        } catch (Throwable th) {
            y0.a("AppSetIdProvider: error occurred while trying to access app set id info", th);
        }
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, p0 p0Var, String str, np npVar) {
        int i2 = npVar.b;
        if (i2 != i) {
            p0Var.a(i2);
        }
        String str2 = npVar.a;
        if (!str2.equals(str)) {
            p0Var.f(str2);
            y0.a("AppSetIdProvider: new id value has been received: ".concat(str2));
        }
        if (TextUtils.isEmpty(str2) || i2 == -1) {
            this.a.set(null);
        } else {
            this.a.set(new c(str2, i2));
        }
        synchronized (this.a) {
            this.a.notify();
        }
    }

    public c a(Context context) {
        if (!this.b) {
            b(context);
            this.b = true;
        }
        return (c) this.a.get();
    }

    private void a() {
        try {
            c cVar = (c) this.a.get();
            if (cVar != null) {
                y0.a("AppSetIdProvider: app set id has been collected, value: " + cVar.a);
            } else {
                synchronized (this.a) {
                    this.a.wait(300L);
                }
                y0.a("AppSetIdProvider: timeout for collecting id has exceeded");
            }
        } catch (Throwable th) {
            y0.a("AppSetIdProvider: attempt to block thread retrieving app set id finished unsuccessfully", th);
        }
    }
}
