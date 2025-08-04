package defpackage;

/* loaded from: classes.dex */
public final class kb4 implements Comparable {
    public final boolean a;
    public final boolean b;

    public kb4(int i, xu5 xu5Var) {
        this.a = (xu5Var.e & 1) != 0;
        this.b = qi0.o(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        kb4 kb4Var = (kb4) obj;
        return g63.a.d(this.b, kb4Var.b).d(this.a, kb4Var.a).f();
    }
}
