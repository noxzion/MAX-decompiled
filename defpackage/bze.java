package defpackage;

/* loaded from: classes.dex */
public final class bze implements e7d {
    public final mge a;

    public bze(jge jgeVar) {
        this.a = jgeVar;
    }

    @Override // defpackage.e7d
    public final Integer b() {
        return null;
    }

    @Override // defpackage.e7d
    public final mge c() {
        return null;
    }

    @Override // defpackage.e7d
    public final v6d d() {
        return null;
    }

    @Override // defpackage.e7d
    public final mge e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bze) && hhd.f(this.a, ((bze) obj).a);
    }

    @Override // defpackage.e7d
    public final b7d f() {
        return w6d.a;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return Long.MIN_VALUE;
    }

    @Override // defpackage.e7d
    public final mge getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.e7d, defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return o1a.H0;
    }

    public final String toString() {
        return me4.k(new StringBuilder("UserInWaitingMore(title="), this.a, ")");
    }

    @Override // defpackage.e7d
    public final int u() {
        return 0;
    }
}
