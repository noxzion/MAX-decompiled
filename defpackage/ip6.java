package defpackage;

import android.util.Size;

/* loaded from: classes.dex */
public final class ip6 {
    public static final np6 a;

    static {
        Object size = new Size(640, 480);
        zq4 zq4Var = zq4.d;
        ii5 ii5Var = ii5.c;
        Size size2 = hjd.c;
        jbc jbcVar = new jbc();
        jbcVar.a = size2;
        jbcVar.b = 1;
        Object ibcVar = new ibc(ii5Var, jbcVar, 0);
        hp6 hp6Var = new hp6(0);
        z80 z80Var = br6.G;
        fc9 fc9Var = hp6Var.b;
        fc9Var.j(z80Var, size);
        fc9Var.j(pye.o0, 1);
        fc9Var.j(br6.B, 0);
        fc9Var.j(br6.J, ibcVar);
        if (!zq4Var.equals(zq4Var)) {
            throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
        }
        fc9Var.j(qq6.A, zq4Var);
        a = new np6(hga.a(fc9Var));
    }
}
