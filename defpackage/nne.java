package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class nne {
    public static volatile boolean b;
    public static kd8 c;
    public static Context d;
    public static i3d e;
    public static u9e f;
    public static final nne a = new nne();
    public static final AtomicBoolean g = new AtomicBoolean();
    public static final r7e h = new r7e(l8.X);
    public static final r7e i = new r7e(l8.o);
    public static volatile Map j = iw4.a;

    public static String a() {
        if (b) {
            return null;
        }
        Object obj = c().get(xie.a);
        if ((obj instanceof cu3 ? (cu3) obj : null) == null) {
            new b2b(13).s();
        }
        Context context = d;
        if (context == null) {
            context = null;
        }
        String strA = iu7.A(context, "tracer_app_token");
        if (strA == null) {
            throw new IllegalStateException("Could not find Tracer's appToken. Is Tracer plugin configured properly?");
        }
        if (strA.equals("0000000000000000000000000000000000000000000")) {
            return null;
        }
        return strA;
    }

    public static dp4 b() {
        return (dp4) i.getValue();
    }

    public static Map c() {
        if (g.get()) {
            return j;
        }
        throw new IllegalStateException("Tracer is not initialized");
    }

    public static List d(ne6 ne6Var) {
        int i2 = 14;
        b2b b2bVar = new b2b(13);
        b2bVar.c = 2147482647;
        cu3 cu3Var = new cu3(b2bVar);
        ov3 ov3Var = new ov3(new g02(9));
        x3a x3aVar = new x3a(8, false);
        Boolean bool = Boolean.TRUE;
        x3aVar.b = bool;
        nv3 nv3Var = new nv3(x3aVar);
        u5g u5gVar = new u5g(i2, (boolean) (0 == true ? 1 : 0));
        u5gVar.b = bool;
        bf6 bf6Var = new bf6(u5gVar);
        lv1 lv1Var = new lv1(i2, (boolean) (0 == true ? 1 : 0));
        lv1Var.b = bool;
        di4 di4Var = new di4(lv1Var);
        akc akcVar = new akc(1);
        akc akcVar2 = new akc(0 == true ? 1 : 0);
        og0 og0Var = new og0(14, (byte) 0);
        og0Var.c = bool;
        og0Var.b = 1000;
        return p23.B(cu3Var, ov3Var, nv3Var, bf6Var, di4Var, akcVar, akcVar2, new tma(og0Var));
    }
}
