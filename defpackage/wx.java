package defpackage;

/* loaded from: classes.dex */
public final class wx implements jl0 {
    public int a;
    public int b;
    public Object c;
    public Object o;

    public wx(int i, int i2, float[] fArr, float[] fArr2) {
        this.a = i;
        swb.e(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.c = fArr;
        this.o = fArr2;
        this.b = i2;
    }

    public iqe a() {
        int i = this.a;
        return new iqe((String) this.c, i, this.b, (String) this.o);
    }

    public void b(String str) {
        String strL = c49.l(str);
        oyb.c("Not an audio MIME type: " + strL, strL == null || c49.h(strL));
        this.c = strL;
    }

    @Override // defpackage.jl0
    public void c() {
        byte[] bArr = mze.f;
        yze yzeVar = (yze) this.o;
        yzeVar.getClass();
        yzeVar.F(bArr.length, bArr);
    }

    public void d(String str) {
        String strL = c49.l(str);
        oyb.c("Not a video MIME type: " + strL, strL == null || c49.k(strL));
        this.o = strL;
    }

    @Override // defpackage.jl0
    public il0 g(q74 q74Var, long j) {
        long j2 = q74Var.o;
        int iMin = (int) Math.min(this.b, q74Var.c - j2);
        yze yzeVar = (yze) this.o;
        yzeVar.E(iMin);
        q74Var.r(yzeVar.a, 0, iMin, false);
        int i = yzeVar.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (yzeVar.c() >= 188) {
            byte[] bArr = yzeVar.a;
            int i2 = yzeVar.b;
            while (i2 < i && bArr[i2] != 71) {
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long jH = urd.H(yzeVar, i2, this.a);
            if (jH != -9223372036854775807L) {
                long jB = ((bke) this.c).b(jH);
                if (jB > j) {
                    return j5 == -9223372036854775807L ? new il0(-1, jB, j2) : new il0(0, -9223372036854775807L, j2 + j4);
                }
                if (100000 + jB > j) {
                    return new il0(0, -9223372036854775807L, j2 + i2);
                }
                j5 = jB;
                j4 = i2;
            }
            yzeVar.H(i3);
            j3 = i3;
        }
        return j5 != -9223372036854775807L ? new il0(-2, j5, j2 + j3) : il0.d;
    }
}
