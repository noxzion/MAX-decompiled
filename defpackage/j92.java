package defpackage;

/* loaded from: classes2.dex */
public final class j92 {
    public final t97 a;
    public final t97 b;
    public final String c = j92.class.getName();

    public j92(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public static void a(j92 j92Var, long j, long j2, long j3, long j4, md4 md4Var) {
        j92Var.getClass();
        StringBuilder sbJ = m4b.j("from: chatId = ", j, ", time = ", ez3.T(Long.valueOf(j3)));
        sbJ.append(", chatAccessToken=");
        sbJ.append(true);
        udd.q(j92Var.c, sbJ.toString());
        sce.b((sce) j92Var.b.getValue(), new e92(((lqc) ((qac) j92Var.a.getValue())).n(), j, j2, j3, j4, null, 0, 40, 0L, md4Var, 3776));
    }

    public static long b(j92 j92Var, long j, long j2, long j3, long j4, long j5, md4 md4Var) {
        j92Var.getClass();
        String strT = ez3.T(Long.valueOf(j3));
        String strT2 = ez3.T(Long.valueOf(j4));
        StringBuilder sbJ = m4b.j("from-to: chatId = ", j, ", time = ", strT);
        sbJ.append(", backwardTime = ");
        sbJ.append(strT2);
        sbJ.append(", chatAccessToken=");
        sbJ.append(true);
        udd.q(j92Var.c, sbJ.toString());
        return sce.b((sce) j92Var.b.getValue(), new e92(((lqc) ((qac) j92Var.a.getValue())).n(), j, j2, j3, j5, null, 40, 40, j4, md4Var, 3200));
    }

    public static long c(j92 j92Var, long j, long j2, long j3, long j4, long j5, md4 md4Var) {
        j92Var.getClass();
        String strT = ez3.T(Long.valueOf(j3));
        String strT2 = ez3.T(Long.valueOf(j4));
        StringBuilder sbJ = m4b.j("to: chatId = ", j, ", time = ", strT);
        sbJ.append(", backwardTime = ");
        sbJ.append(strT2);
        sbJ.append(", chatAccessToken=");
        sbJ.append(true);
        udd.q(j92Var.c, sbJ.toString());
        return sce.b((sce) j92Var.b.getValue(), new e92(((lqc) ((qac) j92Var.a.getValue())).n(), j, j2, j3, j5, null, 0, 40, j4, md4Var, 3264));
    }
}
