package defpackage;

/* loaded from: classes2.dex */
public final class wid implements s1f, sy7 {
    public final long a;
    public final String b;
    public final q1f c;
    public final zqd d;
    public final boolean e;

    public wid(long j, String str, q1f q1fVar, grd grdVar, boolean z) {
        this.a = j;
        this.b = str;
        this.c = q1fVar;
        this.d = grdVar;
        this.e = z;
    }

    @Override // defpackage.s1f
    public final boolean a() {
        return true;
    }

    @Override // defpackage.s1f
    public final q1f b() {
        return this.c;
    }

    @Override // defpackage.sy7
    public final boolean c() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wid)) {
            return false;
        }
        wid widVar = (wid) obj;
        if (this.a != widVar.a) {
            return false;
        }
        if (!hhd.f(this.b, widVar.b)) {
            return false;
        }
        if (hhd.f(this.c, widVar.c)) {
            return this.e == widVar.e;
        }
        return false;
    }

    @Override // defpackage.s1f
    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.c.hashCode() + me4.d(Long.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    @Override // defpackage.s1f
    public final long j() {
        return this.a;
    }
}
