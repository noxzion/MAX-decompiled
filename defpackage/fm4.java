package defpackage;

/* loaded from: classes2.dex */
public final class fm4 {
    public final yl4 a;
    public final String b;
    public final long c;
    public final int d;
    public final f3f e;

    public fm4(yl4 yl4Var, String str, long j, int i, f3f f3fVar) {
        this.a = yl4Var;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = f3fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm4)) {
            return false;
        }
        fm4 fm4Var = (fm4) obj;
        return hhd.f(this.a, fm4Var.a) && hhd.f(this.b, fm4Var.b) && this.c == fm4Var.c && this.d == fm4Var.d && hhd.f(this.e, fm4Var.e);
    }

    public final int hashCode() {
        int iH = us8.h(this.d, sxe.m(me4.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
        f3f f3fVar = this.e;
        return iH + (f3fVar == null ? 0 : f3fVar.hashCode());
    }

    public final String toString() {
        return "DraftUpload(draftMediaUploadKey=" + this.a + ", path=" + this.b + ", lastModified=" + this.c + ", uploadType=" + sxe.s(this.d) + ", videoConvertOptions=" + this.e + ")";
    }
}
