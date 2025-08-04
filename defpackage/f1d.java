package defpackage;

/* loaded from: classes2.dex */
public abstract class f1d extends c0d {
    public final String A0;
    public final long B0;
    public final nd4 C0;
    public final vw6 X;
    public final long Y;
    public final boolean Z;
    public final String b = getClass().getName();
    public final long c;
    public final sq8 o;
    public final String w0;
    public final int x0;
    public long y0;
    public final long z0;

    public f1d(long j, sq8 sq8Var, vw6 vw6Var, long j2, boolean z, int i, String str, long j3, String str2, long j4, nd4 nd4Var) {
        this.c = j;
        this.o = sq8Var;
        this.X = vw6Var;
        this.Y = j2;
        this.Z = z;
        this.x0 = i;
        this.w0 = str;
        this.z0 = j3;
        this.A0 = str2;
        this.B0 = j4;
        this.C0 = nd4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x029b  */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v27, types: [java.util.List] */
    @Override // defpackage.c0d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x() {
        /*
            Method dump skipped, instructions count: 1592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1d.x():void");
    }

    public abstract uo8 y();

    public long z(long j, i22 i22Var) {
        long j2;
        long j3;
        long jN;
        long j4 = i22Var.b.a;
        long jS = ((lqc) i()).s();
        if (i22Var.J()) {
            if (i22Var.b.f(jS)) {
                jN = jS;
            } else {
                tf3 tf3VarK = i22Var.k();
                jN = tf3VarK != null ? tf3VarK.n() : 0L;
            }
            j3 = jN;
            j2 = jN != 0 ? 0L : j4;
        } else {
            j2 = j4;
            j3 = 0;
        }
        t52 t52VarB = b();
        tic.a(new c52(t52VarB, i22Var.a, ((j2b) t52VarB.n).a.m(), 1), t52VarB.z, null, new ak0(21), null);
        if (!i22Var.b.f(jS)) {
            t52 t52VarB2 = b();
            long j5 = this.c;
            t52VarB2.getClass();
            t52VarB2.h(j5, false, new cz0(false, 1));
        }
        String str = this.b;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.i(j, "Service task finish process and call msgSend, msgId = "), null);
        }
        pk pkVarA = a();
        long j6 = i22Var.a;
        long j7 = this.Y;
        boolean z = this.Z;
        long j8 = this.B0;
        gy9 gy9Var = (gy9) pkVarA;
        if (gy9Var.p(j)) {
            return gy9Var.A().c(new d99(((j2b) gy9Var.z()).a.n(), j, j6, j2, j3, z, j8), false, j7, 1);
        }
        return 0L;
    }

    public f1d(e1d e1dVar) {
        this.c = e1dVar.a;
        this.o = e1dVar.b;
        this.X = e1dVar.c;
        this.Y = e1dVar.d;
        this.Z = e1dVar.e;
        this.x0 = e1dVar.g;
        this.w0 = e1dVar.h;
        this.z0 = e1dVar.i;
        this.A0 = e1dVar.j;
        this.B0 = e1dVar.f;
        this.C0 = e1dVar.k;
    }
}
