package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import defpackage.a24;
import defpackage.an6;
import defpackage.c6g;
import defpackage.dzf;
import defpackage.h2d;
import defpackage.ib5;
import defpackage.k2e;
import defpackage.k5g;
import defpackage.lde;
import defpackage.ma6;
import defpackage.mh0;
import defpackage.n2g;
import defpackage.na6;
import defpackage.nd3;
import defpackage.ns8;
import defpackage.oa6;
import defpackage.ok;
import defpackage.p1g;
import defpackage.p2g;
import defpackage.p4g;
import defpackage.pa6;
import defpackage.q3g;
import defpackage.sbf;
import defpackage.v0g;
import defpackage.v3g;
import defpackage.vbe;
import defpackage.x86;
import defpackage.y2g;
import defpackage.z0g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class a implements ok {
    public static final ib5[] N0 = new ib5[0];
    public y2g A0;
    public int B0;
    public final sbf C0;
    public final k2e D0;
    public final int E0;
    public final String F0;
    public volatile String G0;
    public nd3 H0;
    public boolean I0;
    public volatile p4g J0;
    public final AtomicInteger K0;
    public final Set L0;
    public final Account M0;
    public final p1g X;
    public final Object Y;
    public final Object Z;
    public volatile String a;
    public ns8 b;
    public final Context c;
    public final c6g o;
    public z0g w0;
    public mh0 x0;
    public IInterface y0;
    public final ArrayList z0;

    public a(Context context, Looper looper, int i, h2d h2dVar, oa6 oa6Var, pa6 pa6Var) {
        synchronized (c6g.h) {
            try {
                if (c6g.i == null) {
                    c6g.i = new c6g(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c6g c6gVar = c6g.i;
        Object obj = ma6.c;
        a24.o(oa6Var);
        a24.o(pa6Var);
        sbf sbfVar = new sbf(oa6Var);
        k2e k2eVar = new k2e(pa6Var);
        String str = (String) h2dVar.X;
        this.a = null;
        this.Y = new Object();
        this.Z = new Object();
        this.z0 = new ArrayList();
        this.B0 = 1;
        this.H0 = null;
        this.I0 = false;
        this.J0 = null;
        this.K0 = new AtomicInteger(0);
        a24.p(context, "Context must not be null");
        this.c = context;
        a24.p(looper, "Looper must not be null");
        a24.p(c6gVar, "Supervisor must not be null");
        this.o = c6gVar;
        this.X = new p1g(this, looper);
        this.E0 = i;
        this.C0 = sbfVar;
        this.D0 = k2eVar;
        this.F0 = str;
        this.M0 = (Account) h2dVar.a;
        Set set = (Set) h2dVar.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.L0 = set;
    }

    public static /* bridge */ /* synthetic */ boolean u(a aVar, int i, int i2, IInterface iInterface) {
        synchronized (aVar.Y) {
            try {
                if (aVar.B0 != i) {
                    return false;
                }
                aVar.v(i2, iInterface);
                return true;
            } finally {
            }
        }
    }

    @Override // defpackage.ok
    public final Set a() {
        return j() ? this.L0 : Collections.emptySet();
    }

    @Override // defpackage.ok
    public final void b(String str) {
        this.a = str;
        disconnect();
    }

    @Override // defpackage.ok
    public final boolean c() {
        boolean z;
        synchronized (this.Y) {
            int i = this.B0;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.ok
    public final void d() {
        if (!isConnected() || this.b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // defpackage.ok
    public final void disconnect() {
        this.K0.incrementAndGet();
        synchronized (this.z0) {
            try {
                int size = this.z0.size();
                for (int i = 0; i < size; i++) {
                    v0g v0gVar = (v0g) this.z0.get(i);
                    synchronized (v0gVar) {
                        v0gVar.a = null;
                    }
                }
                this.z0.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.Z) {
            this.w0 = null;
        }
        v(1, null);
    }

    @Override // defpackage.ok
    public final void e(mh0 mh0Var) {
        this.x0 = mh0Var;
        v(2, null);
    }

    @Override // defpackage.ok
    public final void f(vbe vbeVar) {
        ((dzf) vbeVar.a).o.B0.post(new lde(13, vbeVar));
    }

    @Override // defpackage.ok
    public final ib5[] h() {
        p4g p4gVar = this.J0;
        if (p4gVar == null) {
            return null;
        }
        return p4gVar.b;
    }

    @Override // defpackage.ok
    public final String i() {
        return this.a;
    }

    @Override // defpackage.ok
    public final boolean isConnected() {
        boolean z;
        synchronized (this.Y) {
            z = this.B0 == 4;
        }
        return z;
    }

    @Override // defpackage.ok
    public boolean j() {
        return false;
    }

    @Override // defpackage.ok
    public final void k(an6 an6Var, Set set) {
        Bundle bundleN = n();
        String str = this.G0;
        int i = na6.a;
        Scope[] scopeArr = x86.D0;
        Bundle bundle = new Bundle();
        int i2 = this.E0;
        ib5[] ib5VarArr = x86.E0;
        x86 x86Var = new x86(6, i2, i, null, null, scopeArr, bundle, null, ib5VarArr, ib5VarArr, true, 0, false, str);
        x86Var.o = this.c.getPackageName();
        x86Var.Z = bundleN;
        if (set != null) {
            x86Var.Y = (Scope[]) set.toArray(new Scope[0]);
        }
        if (j()) {
            Account account = this.M0;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            x86Var.w0 = account;
            if (an6Var != null) {
                x86Var.X = an6Var.asBinder();
            }
        }
        x86Var.x0 = N0;
        x86Var.y0 = m();
        if (t()) {
            x86Var.B0 = true;
        }
        try {
            try {
                synchronized (this.Z) {
                    try {
                        z0g z0gVar = this.w0;
                        if (z0gVar != null) {
                            z0gVar.k(new n2g(this, this.K0.get()), x86Var);
                        }
                    } finally {
                    }
                }
            } catch (DeadObjectException unused) {
                int i3 = this.K0.get();
                p1g p1gVar = this.X;
                p1gVar.sendMessage(p1gVar.obtainMessage(6, i3, 3));
            } catch (SecurityException e) {
                throw e;
            }
        } catch (RemoteException | RuntimeException unused2) {
            int i4 = this.K0.get();
            q3g q3gVar = new q3g(this, 8, null, null);
            p1g p1gVar2 = this.X;
            p1gVar2.sendMessage(p1gVar2.obtainMessage(1, i4, -1, q3gVar));
        }
    }

    public abstract IInterface l(IBinder iBinder);

    public ib5[] m() {
        return N0;
    }

    public Bundle n() {
        return new Bundle();
    }

    public final IInterface o() {
        IInterface iInterface;
        synchronized (this.Y) {
            try {
                if (this.B0 == 5) {
                    throw new DeadObjectException();
                }
                if (!isConnected()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.y0;
                a24.p(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String p();

    public abstract String q();

    public boolean r() {
        return g() >= 211700000;
    }

    public void s() {
        System.currentTimeMillis();
    }

    public boolean t() {
        return this instanceof p2g;
    }

    public final void v(int i, IInterface iInterface) {
        ns8 ns8Var;
        if ((i == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.Y) {
            try {
                this.B0 = i;
                this.y0 = iInterface;
                if (i == 1) {
                    y2g y2gVar = this.A0;
                    if (y2gVar != null) {
                        c6g c6gVar = this.o;
                        String str = this.b.c;
                        a24.o(str);
                        this.b.getClass();
                        if (this.F0 == null) {
                            this.c.getClass();
                        }
                        c6gVar.a(str, y2gVar, this.b.b);
                        this.A0 = null;
                    }
                } else if (i == 2 || i == 3) {
                    y2g y2gVar2 = this.A0;
                    if (y2gVar2 != null && (ns8Var = this.b) != null) {
                        String str2 = ns8Var.c;
                        c6g c6gVar2 = this.o;
                        a24.o(str2);
                        this.b.getClass();
                        if (this.F0 == null) {
                            this.c.getClass();
                        }
                        c6gVar2.a(str2, y2gVar2, this.b.b);
                        this.K0.incrementAndGet();
                    }
                    y2g y2gVar3 = new y2g(this, this.K0.get());
                    this.A0 = y2gVar3;
                    String strQ = q();
                    boolean zR = r();
                    this.b = new ns8(strQ, zR, 2);
                    if (zR && g() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.b.c)));
                    }
                    c6g c6gVar3 = this.o;
                    String str3 = this.b.c;
                    a24.o(str3);
                    this.b.getClass();
                    String name = this.F0;
                    if (name == null) {
                        name = this.c.getClass().getName();
                    }
                    if (!c6gVar3.b(new k5g(str3, this.b.b), y2gVar3, name)) {
                        String str4 = this.b.c;
                        int i2 = this.K0.get();
                        v3g v3gVar = new v3g(this, 16);
                        p1g p1gVar = this.X;
                        p1gVar.sendMessage(p1gVar.obtainMessage(7, i2, -1, v3gVar));
                    }
                } else if (i == 4) {
                    a24.o(iInterface);
                    System.currentTimeMillis();
                }
            } finally {
            }
        }
    }
}
