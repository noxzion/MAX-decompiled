package defpackage;

/* loaded from: classes.dex */
public final class b68 implements k68 {
    public final boolean X;
    public final String Y;
    public final long Z;
    public final long a;
    public final long b;
    public final rz c;
    public final tp6 o;
    public final int w0;

    public b68(long j, long j2, rz rzVar, tp6 tp6Var, String str, int i) {
        boolean z = tp6Var.e;
        if ((i & 32) != 0 && (str = tp6Var.k) == null) {
            str = "";
        }
        this.a = j;
        this.b = j2;
        this.c = rzVar;
        this.o = tp6Var;
        this.X = z;
        this.Y = str;
        this.Z = tp6Var.k != null ? r2.hashCode() : 0L;
        this.w0 = a2a.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b68)) {
            return false;
        }
        b68 b68Var = (b68) obj;
        return this.a == b68Var.a && this.b == b68Var.b && hhd.f(this.c, b68Var.c) && hhd.f(this.o, b68Var.o) && this.X == b68Var.X && hhd.f(this.Y, b68Var.Y);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.Z;
    }

    @Override // defpackage.k68
    public final long h() {
        return this.b;
    }

    public final int hashCode() {
        return this.Y.hashCode() + th2.f((this.o.hashCode() + ((this.c.hashCode() + sxe.m(Long.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31, 31, this.X);
    }

    @Override // defpackage.k68
    public final long j() {
        return this.a;
    }

    @Override // defpackage.pg7
    public final int l() {
        return this.w0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Photo(messageId=");
        sb.append(this.a);
        sb.append(", attachId=");
        sb.append(this.b);
        sb.append(", attachModel=");
        sb.append(this.c);
        sb.append(", imageAttachConfig=");
        sb.append(this.o);
        sb.append(", isGif=");
        sb.append(this.X);
        sb.append(", localId=");
        return wn6.l(sb, this.Y, ")");
    }

    @Override // defpackage.k68
    public final String x() {
        return this.Y;
    }
}
