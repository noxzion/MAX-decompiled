package defpackage;

/* loaded from: classes2.dex */
public final class tjd {
    public static final /* synthetic */ k77[] g = {new hc9(tjd.class, "from", "getFrom$common_release()F"), c3d.g(m7c.a, tjd.class, "to", "getTo$common_release()F"), new hc9(tjd.class, "stepSize", "getStepSize$common_release()F")};
    public final sjd a = new sjd(this, 0);
    public final sjd b;
    public final sjd c;
    public float d;
    public int e;
    public float f;

    public tjd() {
        sjd sjdVar = new sjd(this, 1);
        this.b = sjdVar;
        this.c = new sjd(this, 2);
        this.e = a();
        float fB = this.d - b();
        k77 k77Var = g[1];
        this.f = gwf.i(fB / (((Number) sjdVar.b).floatValue() - b()), 0.0f, 1.0f);
    }

    public final int a() {
        k77[] k77VarArr = g;
        k77 k77Var = k77VarArr[1];
        float fFloatValue = ((Number) this.b.b).floatValue() - b();
        k77 k77Var2 = k77VarArr[2];
        return a24.X(fFloatValue / ((Number) this.c.b).floatValue()) + 1;
    }

    public final float b() {
        k77 k77Var = g[0];
        return ((Number) this.a.b).floatValue();
    }

    public final void c(float f) {
        float fB = b();
        k77[] k77VarArr = g;
        k77 k77Var = k77VarArr[1];
        sjd sjdVar = this.b;
        float fI = gwf.i(f, fB, ((Number) sjdVar.b).floatValue());
        this.d = fI;
        float fB2 = fI - b();
        k77 k77Var2 = k77VarArr[1];
        this.f = gwf.i(fB2 / (((Number) sjdVar.b).floatValue() - b()), 0.0f, 1.0f);
    }
}
