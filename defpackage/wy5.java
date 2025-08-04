package defpackage;

/* loaded from: classes2.dex */
public abstract class wy5 {
    public final mbe a;
    public final g15 b;
    public int c;
    public int d;
    public u2f e;

    public wy5(mbe mbeVar, g15 g15Var) {
        this.a = mbeVar;
        this.b = g15Var;
    }

    public void a(u2f u2fVar, int i, int i2) {
        if (u2fVar.equals(this.e)) {
            return;
        }
        this.e = u2fVar;
        this.c = i;
        this.d = i2;
    }
}
