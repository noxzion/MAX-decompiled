package defpackage;

/* loaded from: classes.dex */
public final class vpe implements Comparable {
    public final Runnable a;
    public final long b;
    public final int c;
    public volatile boolean o;

    public vpe(Runnable runnable, Long l, int i) {
        this.a = runnable;
        this.b = l.longValue();
        this.c = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        vpe vpeVar = (vpe) obj;
        int iCompare = Long.compare(this.b, vpeVar.b);
        return iCompare == 0 ? Integer.compare(this.c, vpeVar.c) : iCompare;
    }
}
