package defpackage;

/* loaded from: classes.dex */
public final class sa1 implements ua1 {
    public static final sa1 a = new sa1();
    public static final long b = i1a.d;
    public static final hge c = new hge(j1a.i);
    public static final Integer o = Integer.valueOf(h1a.i);

    @Override // defpackage.ua1, defpackage.e7d
    public final Integer b() {
        return o;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof sa1);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return b;
    }

    @Override // defpackage.e7d
    public final mge getTitle() {
        return c;
    }

    public final int hashCode() {
        return 357815453;
    }

    @Override // defpackage.e7d, defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return i1a.l;
    }

    public final String toString() {
        return "ShareLink";
    }

    @Override // defpackage.e7d
    public final int u() {
        return 0;
    }

    @Override // defpackage.ua1
    public final int v() {
        return 3;
    }
}
