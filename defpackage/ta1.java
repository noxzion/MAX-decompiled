package defpackage;

/* loaded from: classes.dex */
public final class ta1 implements ua1 {
    public static final ta1 a = new ta1();
    public static final long b = i1a.e;
    public static final hge c = new hge(j1a.j);

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ta1);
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
        return -189720060;
    }

    @Override // defpackage.e7d, defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return i1a.l;
    }

    public final String toString() {
        return "StartCall";
    }

    @Override // defpackage.e7d
    public final int u() {
        return 0;
    }
}
