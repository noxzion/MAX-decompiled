package defpackage;

/* loaded from: classes2.dex */
public final class tlc {
    public final String a;
    public final long b;
    public final boolean c;
    public final String d;

    public tlc(long j, String str, ym8 ym8Var, String str2) {
        this.a = ym8Var.Z;
        nd4 nd4Var = ym8Var.H0;
        this.b = nd4Var != null ? nd4Var.a : System.currentTimeMillis();
        this.c = ym8Var.X == ms8.o;
        Object objX = o23.X(ym8Var.w0);
        String str3 = null;
        fpa fpaVar = objX instanceof fpa ? (fpa) objX : null;
        if (fpaVar != null) {
            String str4 = fpaVar.B0;
            str3 = str4 == null ? fpaVar.o : str4;
        }
        this.d = str3;
    }
}
