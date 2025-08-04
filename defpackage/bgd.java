package defpackage;

/* loaded from: classes2.dex */
public final class bgd {
    public final long a;
    public final m5c b;
    public final ge1 c;
    public final long d;
    public final String e;
    public final String f;

    public bgd(long j, m5c m5cVar, ge1 ge1Var, long j2, String str, String str2) {
        this.a = j;
        this.b = m5cVar;
        this.c = ge1Var;
        this.d = j2;
        this.e = str;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bgd)) {
            return false;
        }
        bgd bgdVar = (bgd) obj;
        return this.a == bgdVar.a && this.b == bgdVar.b && hhd.f(this.c, bgdVar.c) && this.d == bgdVar.d && hhd.f(this.e, bgdVar.e) && hhd.f(this.f, bgdVar.f);
    }

    public final int hashCode() {
        int iM = sxe.m((this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31, 31, this.d);
        String str = this.e;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SignalingRecordInfo(recordMovieId=");
        sb.append(this.a);
        sb.append(", recordType=");
        sb.append(this.b);
        sb.append(", initiator=");
        sb.append(this.c);
        sb.append(", recordStartTime=");
        sb.append(this.d);
        sb.append(", recordExternalMovieId=");
        sb.append(this.e);
        sb.append(", recordExternalOwnerId=");
        return wn6.l(sb, this.f, ")");
    }
}
