package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final /* synthetic */ class oo8 implements j6 {
    public final /* synthetic */ to8 a;
    public final /* synthetic */ xm8 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zs8 d;

    public /* synthetic */ oo8(to8 to8Var, xm8 xm8Var, String str, zs8 zs8Var) {
        this.a = to8Var;
        this.b = xm8Var;
        this.c = str;
        this.d = zs8Var;
    }

    @Override // defpackage.j6
    public final void run() {
        to8 to8Var = this.a;
        to8Var.getClass();
        xm8 xm8Var = this.b;
        int iV = xm8Var.a.D0.v();
        String str = this.c;
        vo8 vo8Var = xm8Var.a;
        if (iV == 1) {
            long j = vo8Var.x0;
            xhd xhdVar = md4.o;
            to8Var.e.a(new j0d(j, Collections.singletonList(Long.valueOf(vo8Var.b)), null, true, vo8Var.Y0));
        } else {
            ((hz3) to8Var.a).c.n(vo8Var.b, new q52(str, 2));
        }
        long j2 = vo8Var.b;
        uc5 uc5Var = (uc5) this.d.c.getValue();
        uc5Var.getClass();
        StringBuilder sb = new StringBuilder("UploadFileAttachWorker:");
        long j3 = vo8Var.x0;
        sb.append(j3);
        hr1.s(sb, ":", j2, ":");
        sb.append(str);
        uc5Var.a.c(sb.toString());
        to8Var.b.c(new ove(j3, vo8Var.b, 0));
    }
}
