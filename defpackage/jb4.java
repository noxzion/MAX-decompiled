package defpackage;

/* loaded from: classes.dex */
public final class jb4 implements Comparable {
    public final boolean a;
    public final boolean b;

    public jb4(vu5 vu5Var, int i) {
        this.a = (vu5Var.o & 1) != 0;
        this.b = ac4.d(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        jb4 jb4Var = (jb4) obj;
        return g63.a.d(this.b, jb4Var.b).d(this.a, jb4Var.a).f();
    }
}
