package defpackage;

import android.os.Trace;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class bv1 {
    public final StringBuilder a = new StringBuilder();
    public final Object b;
    public int c;
    public final ope d;
    public final HashMap e;
    public int f;

    public bv1(ope opeVar) {
        Object obj = new Object();
        this.b = obj;
        this.e = new HashMap();
        this.c = 1;
        synchronized (obj) {
            this.d = opeVar;
            this.f = this.c;
        }
    }

    public static void c(ms1 ms1Var, gu1 gu1Var) {
        if (kne.a()) {
            Trace.setCounter(am7.C("CX:State[" + ms1Var + "]"), gu1Var.ordinal());
        }
    }

    public final zu1 a(String str) {
        HashMap map = this.e;
        for (ms1 ms1Var : map.keySet()) {
            if (str.equals(ms1Var.a().d())) {
                return (zu1) map.get(ms1Var);
            }
        }
        return null;
    }

    public final void b() {
        boolean zL = hwf.l(3, "CameraStateRegistry");
        StringBuilder sb = this.a;
        if (zL) {
            sb.setLength(0);
            sb.append("Recalculating open cameras:\n");
            sb.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry entry : this.e.entrySet()) {
            if (hwf.l(3, "CameraStateRegistry")) {
                sb.append(String.format(Locale.US, "%-45s%-22s\n", ((ms1) entry.getKey()).toString(), ((zu1) entry.getValue()).a != null ? ((zu1) entry.getValue()).a.toString() : "UNKNOWN"));
            }
            gu1 gu1Var = ((zu1) entry.getValue()).a;
            if (gu1Var != null && gu1Var.a) {
                i++;
            }
        }
        if (hwf.l(3, "CameraStateRegistry")) {
            sb.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb.append(rf0.g("Open count: ", i, " (Max allowed: ", this.c, ")"));
        }
        this.f = Math.max(this.c - i, 0);
    }

    public final boolean d(ms1 ms1Var) {
        boolean z;
        synchronized (this.b) {
            try {
                zu1 zu1Var = (zu1) this.e.get(ms1Var);
                e07.o(zu1Var, "Camera must first be registered with registerCamera()");
                z = true;
                if (hwf.l(3, "CameraStateRegistry")) {
                    this.a.setLength(0);
                    StringBuilder sb = this.a;
                    Locale locale = Locale.US;
                    Integer numValueOf = Integer.valueOf(this.f);
                    gu1 gu1Var = zu1Var.a;
                    sb.append(String.format(locale, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", ms1Var, numValueOf, Boolean.valueOf(gu1Var != null && gu1Var.a), zu1Var.a));
                }
                if (this.f > 0) {
                    gu1 gu1Var2 = gu1.OPENING;
                    zu1Var.a = gu1Var2;
                    c(ms1Var, gu1Var2);
                } else {
                    gu1 gu1Var3 = zu1Var.a;
                    if (gu1Var3 != null && gu1Var3.a) {
                        gu1 gu1Var22 = gu1.OPENING;
                        zu1Var.a = gu1Var22;
                        c(ms1Var, gu1Var22);
                    } else {
                        z = false;
                    }
                }
                if (hwf.l(3, "CameraStateRegistry")) {
                    StringBuilder sb2 = this.a;
                    Locale locale2 = Locale.US;
                    sb2.append(" --> ".concat(z ? "SUCCESS" : "FAIL"));
                    this.a.getClass();
                }
                if (z) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean e(String str, String str2) {
        synchronized (this.b) {
            try {
                boolean z = true;
                if (this.d.b != 2) {
                    return true;
                }
                zu1 zu1VarA = a(str);
                gu1 gu1Var = zu1VarA != null ? zu1VarA.a : null;
                zu1 zu1VarA2 = str2 != null ? a(str2) : null;
                gu1 gu1Var2 = zu1VarA2 != null ? zu1VarA2.a : null;
                gu1 gu1Var3 = gu1.OPEN;
                boolean z2 = gu1Var3.equals(gu1Var) || gu1.CONFIGURED.equals(gu1Var);
                boolean z3 = gu1Var3.equals(gu1Var2) || gu1.CONFIGURED.equals(gu1Var2);
                if (!z2 || !z3) {
                    z = false;
                }
                return z;
            } finally {
            }
        }
    }
}
