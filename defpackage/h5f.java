package defpackage;

/* loaded from: classes2.dex */
public final class h5f implements s1f {
    public final long a;
    public final String b;
    public final q1f c;
    public final zqd d;
    public final ez e;
    public final zqd f;

    public h5f(long j, String str, q1f q1fVar, t0c t0cVar, ez ezVar, t0c t0cVar2) {
        this.a = j;
        this.b = str;
        this.c = q1fVar;
        this.d = t0cVar;
        this.e = ezVar;
        this.f = t0cVar2;
    }

    @Override // defpackage.s1f
    public final boolean a() {
        return false;
    }

    @Override // defpackage.s1f
    public final q1f b() {
        return this.c;
    }

    public final boolean d() {
        zqd zqdVar = this.d;
        return (zqdVar.getValue() instanceof az) || (zqdVar.getValue() instanceof dz);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h5f)) {
            return false;
        }
        h5f h5fVar = (h5f) obj;
        if (this.a != h5fVar.a) {
            return false;
        }
        if (hhd.f(this.b, h5fVar.b)) {
            return hhd.f(this.c, h5fVar.c);
        }
        return false;
    }

    @Override // defpackage.s1f
    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        return this.c.hashCode() + me4.d(Long.hashCode(this.a) * 31, 31, this.b);
    }

    @Override // defpackage.s1f
    public final long j() {
        return this.a;
    }
}
