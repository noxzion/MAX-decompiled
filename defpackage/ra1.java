package defpackage;

/* loaded from: classes.dex */
public final class ra1 implements ua1 {
    public static final ra1 a = new ra1();
    public static final long b = i1a.c;
    public static final hge c = new hge(j1a.h);
    public static final Integer o = Integer.valueOf(h1a.h);

    @Override // defpackage.ua1, defpackage.e7d
    public final Integer b() {
        return o;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ra1);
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
        return 520811127;
    }

    @Override // defpackage.e7d, defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return i1a.l;
    }

    public final String toString() {
        return "SendToChat";
    }

    @Override // defpackage.e7d
    public final int u() {
        return 0;
    }

    @Override // defpackage.ua1
    public final int v() {
        return 2;
    }
}
