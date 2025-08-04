package defpackage;

/* loaded from: classes.dex */
public final class i68 implements k68 {
    public final String X;
    public final long Y;
    public final int Z;
    public final long a;
    public final long b;
    public final rz c;
    public final q1f o;

    public i68(long j, long j2, rz rzVar, q1f q1fVar, String str) {
        this.a = j;
        this.b = j2;
        this.c = rzVar;
        this.o = q1fVar;
        this.X = str;
        this.Y = q1fVar.g != null ? r1.hashCode() : 0L;
        this.Z = a2a.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i68)) {
            return false;
        }
        i68 i68Var = (i68) obj;
        return this.a == i68Var.a && this.b == i68Var.b && hhd.f(this.c, i68Var.c) && hhd.f(this.o, i68Var.o) && hhd.f(this.X, i68Var.X);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.Y;
    }

    @Override // defpackage.k68
    public final long h() {
        return this.b;
    }

    public final int hashCode() {
        int iM = sxe.m(Long.hashCode(this.a) * 31, 31, this.b);
        rz rzVar = this.c;
        return this.X.hashCode() + ((this.o.hashCode() + ((iM + (rzVar == null ? 0 : rzVar.hashCode())) * 31)) * 31);
    }

    @Override // defpackage.k68
    public final long j() {
        return this.a;
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.Z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Video(messageId=");
        sb.append(this.a);
        sb.append(", attachId=");
        sb.append(this.b);
        sb.append(", attachModel=");
        sb.append(this.c);
        sb.append(", videoAttachConfig=");
        sb.append(this.o);
        sb.append(", localId=");
        return wn6.l(sb, this.X, ")");
    }

    @Override // defpackage.k68
    public final String x() {
        return this.X;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i68(long j, long j2, rz rzVar, q1f q1fVar) {
        String str = q1fVar.g;
        this(j, j2, rzVar, q1fVar, str == null ? "" : str);
    }
}
