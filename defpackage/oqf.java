package defpackage;

/* loaded from: classes.dex */
public final class oqf implements Comparable {
    public final int a;
    public final gqf b;

    public oqf(int i, gqf gqfVar) {
        this.a = i;
        this.b = gqfVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((oqf) obj).a);
    }
}
