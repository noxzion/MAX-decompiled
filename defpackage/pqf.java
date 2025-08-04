package defpackage;

/* loaded from: classes.dex */
public final class pqf implements Comparable {
    public final int a;
    public final hqf b;

    public pqf(int i, hqf hqfVar) {
        this.a = i;
        this.b = hqfVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((pqf) obj).a);
    }
}
