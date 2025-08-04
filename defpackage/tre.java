package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public final class tre {
    public static volatile ay3 e;
    public final eye a;
    public final eye b;
    public final pmc c;
    public final vxe d;

    public tre(eye eyeVar, eye eyeVar2, pmc pmcVar, vxe vxeVar, etf etfVar) {
        this.a = eyeVar;
        this.b = eyeVar2;
        this.c = pmcVar;
        this.d = vxeVar;
        etfVar.getClass();
        etfVar.a.execute(new pfe(17, etfVar));
    }

    public static tre a() {
        ay3 ay3Var = e;
        if (ay3Var != null) {
            return (tre) ay3Var.Z.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (tre.class) {
                try {
                    if (e == null) {
                        lhd lhdVar = new lhd(11, (byte) 0);
                        context.getClass();
                        lhdVar.b = context;
                        e = lhdVar.m();
                    }
                } finally {
                }
            }
        }
    }

    public final sre c(zw4 zw4Var) {
        Set setSingleton;
        byte[] bytes;
        if (zw4Var instanceof zw4) {
            ((zu0) zw4Var).getClass();
            setSingleton = Collections.unmodifiableSet(zu0.d);
        } else {
            setSingleton = Collections.singleton(new cy4("proto"));
        }
        ydc ydcVarA = hb0.a();
        zw4Var.getClass();
        ydcVarA.b = "cct";
        zu0 zu0Var = (zu0) zw4Var;
        String str = zu0Var.a;
        String str2 = zu0Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = me4.j("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        ydcVarA.c = bytes;
        return new sre(setSingleton, ydcVarA.r(), this);
    }
}
