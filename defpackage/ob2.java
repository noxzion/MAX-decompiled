package defpackage;

/* loaded from: classes.dex */
public final class ob2 {
    public final long a;
    public final long b;
    public final String c;
    public final ak4 d;
    public final boolean e;

    public ob2(long j, long j2, String str, ak4 ak4Var, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = ak4Var;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob2)) {
            return false;
        }
        ob2 ob2Var = (ob2) obj;
        return this.a == ob2Var.a && this.b == ob2Var.b && hhd.f(this.c, ob2Var.c) && this.d == ob2Var.d && this.e == ob2Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + me4.d(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadData(msgId=");
        sb.append(this.a);
        sb.append(", attachId=");
        sb.append(this.b);
        sb.append(", localAttachId=");
        sb.append(this.c);
        sb.append(", cause=");
        sb.append(this.d);
        sb.append(", completed=");
        return hr1.j(sb, this.e, ")");
    }
}
