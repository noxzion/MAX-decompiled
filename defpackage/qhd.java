package defpackage;

/* loaded from: classes2.dex */
public final class qhd implements sy7 {
    public final long a;
    public final String b;
    public final tp6 c;
    public final boolean d;

    public qhd(long j, String str, tp6 tp6Var, boolean z) {
        this.a = j;
        this.b = str;
        this.c = tp6Var;
        this.d = z;
    }

    @Override // defpackage.sy7
    public final boolean c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qhd)) {
            return false;
        }
        qhd qhdVar = (qhd) obj;
        return this.a == qhdVar.a && hhd.f(this.b, qhdVar.b) && hhd.f(this.c, qhdVar.c) && this.d == qhdVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + me4.d(Long.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SingleImageAttach(messageId=");
        sb.append(this.a);
        sb.append(", attachId=");
        sb.append(this.b);
        sb.append(", imageAttach=");
        sb.append(this.c);
        sb.append(", isMediaOrderedFirst=");
        return hr1.j(sb, this.d, ")");
    }
}
