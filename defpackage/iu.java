package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class iu implements rl6 {
    public final /* synthetic */ int a;
    public volatile long b;
    public Object c;
    public volatile Object o;

    public iu(mod modVar) {
        this.a = 1;
        this.c = modVar;
        this.b = Long.MIN_VALUE;
    }

    public synchronized void a() {
        c();
        tic.b((xi4) this.o);
        this.o = null;
    }

    public synchronized void b() {
        j6 j6Var = (j6) this.c;
        if (j6Var == null) {
            return;
        }
        j6Var.run();
        this.c = null;
    }

    public synchronized void c() {
        this.b = -1L;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "LoadOperation{operationTime=" + this.b + ", disposable=" + ((xi4) this.o) + ", onComplete=" + ((j6) this.c) + '}';
            default:
                return super.toString();
        }
    }

    @Override // defpackage.rl6
    public Uri u(String str) {
        Uri uriU = ((rl6) this.c).u(str);
        if (!str.equals("api")) {
            return uriU;
        }
        Uri uri = sl.a;
        String string = uriU.toString();
        String string2 = uri.toString();
        if (!string.equals(string2)) {
            int iV = h0e.T(string, '/') ? h0e.V(string) : string.length();
            if (iV != (h0e.T(string2, '/') ? h0e.V(string2) : string2.length()) || !p0e.N(0, 0, iV, string, string2, false)) {
                return uriU;
            }
        }
        if (SystemClock.elapsedRealtime() > this.b) {
            synchronized (this) {
                try {
                    if (SystemClock.elapsedRealtime() > this.b) {
                        long jElapsedRealtime = Long.MAX_VALUE;
                        try {
                            String strP = (String) gk9.i().c;
                            if (h0e.s0(strP, '\"') && h0e.T(strP, '\"')) {
                                strP = strP.substring(1, h0e.V(strP));
                            }
                            if (h0e.R(strP, "\"\"", false)) {
                                strP = p0e.P(strP, "\"\"", "");
                            }
                            String string3 = h0e.B0(strP).toString();
                            if (h0e.S(string3, ' ')) {
                                string3 = string3.substring(h0e.e0(string3, ' ', 0, 6) + 1);
                            }
                            if (h0e.T(string3, '/')) {
                                string3 = string3.substring(0, h0e.V(string3));
                            }
                            Uri uri2 = Uri.parse(string3);
                            this.o = uri2;
                            int iT = hr1.t(2);
                            if (iT != 0) {
                                if (iT == 1) {
                                    jElapsedRealtime = SystemClock.elapsedRealtime() + (r0.b * 1000);
                                } else {
                                    if (iT != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    jElapsedRealtime = Long.MIN_VALUE;
                                }
                            }
                            this.b = jElapsedRealtime;
                            return uri2;
                        } catch (Exception e) {
                            int iT2 = hr1.t(3);
                            if (iT2 == 0) {
                                throw e;
                            }
                            if (iT2 == 1) {
                                jElapsedRealtime = Long.MIN_VALUE;
                            } else if (iT2 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.b = jElapsedRealtime;
                            Uri uri3 = (Uri) this.o;
                            return uri3 == null ? uriU : uri3;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Uri uri4 = (Uri) this.o;
        return uri4 == null ? uriU : uri4;
    }

    public iu() {
        this.a = 0;
        this.b = -1L;
        this.o = null;
        this.c = null;
    }
}
