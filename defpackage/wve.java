package defpackage;

/* loaded from: classes2.dex */
public final class wve {
    public final fwe a;
    public final String b;
    public final String c;
    public final String d;
    public final float e;
    public final long f;
    public final rxe g;
    public final qxe h;
    public final long i;

    public wve(vve vveVar) {
        this.a = vveVar.a;
        this.b = vveVar.b;
        this.c = vveVar.c;
        this.d = vveVar.d;
        this.e = vveVar.e;
        this.f = vveVar.f;
        this.g = vveVar.g;
        this.h = vveVar.h;
        this.i = vveVar.i;
    }

    public final boolean a() {
        return this.g == rxe.UPLOADED && this.h != null;
    }

    public final vve b() {
        vve vveVar = new vve();
        rxe rxeVar = rxe.UNKNOWN;
        vveVar.a = this.a;
        vveVar.b = this.b;
        vveVar.c = this.c;
        vveVar.d = this.d;
        vveVar.h = this.h;
        vveVar.g = this.g;
        vveVar.f = this.f;
        vveVar.e = this.e;
        vveVar.i = this.i;
        return vveVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wve.class != obj.getClass()) {
            return false;
        }
        wve wveVar = (wve) obj;
        if (Float.compare(wveVar.e, this.e) != 0 || this.f != wveVar.f || this.i != wveVar.i) {
            return false;
        }
        fwe fweVar = wveVar.a;
        fwe fweVar2 = this.a;
        if (fweVar2 == null ? fweVar != null : !fweVar2.equals(fweVar)) {
            return false;
        }
        String str = wveVar.b;
        String str2 = this.b;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        String str3 = wveVar.c;
        String str4 = this.c;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = wveVar.d;
        String str6 = this.d;
        if (str6 == null ? str5 != null : !str6.equals(str5)) {
            return false;
        }
        if (this.g != wveVar.g) {
            return false;
        }
        qxe qxeVar = wveVar.h;
        qxe qxeVar2 = this.h;
        return qxeVar2 != null ? qxeVar2.equals(qxeVar) : qxeVar == null;
    }

    public final int hashCode() {
        fwe fweVar = this.a;
        int iHashCode = (fweVar != null ? fweVar.hashCode() : 0) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode4 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        long j = this.f;
        int i = (iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31;
        rxe rxeVar = this.g;
        int iHashCode5 = (i + (rxeVar != null ? rxeVar.hashCode() : 0)) * 31;
        qxe qxeVar = this.h;
        int iHashCode6 = qxeVar != null ? qxeVar.hashCode() : 0;
        long j2 = this.i;
        return ((iHashCode5 + iHashCode6) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Upload{uploadData=");
        sb.append(this.a);
        sb.append(", preparedPath='");
        sb.append(this.b);
        sb.append("', fileName='");
        sb.append(this.c);
        sb.append("', uploadUrl='");
        sb.append(this.d);
        sb.append("', uploadProgress=");
        sb.append(this.e);
        sb.append(", totalBytes=");
        sb.append(this.f);
        sb.append(", uploadStatus=");
        sb.append(this.g);
        sb.append(", uploadResult=");
        sb.append(this.h);
        sb.append(", createdTime=");
        return m4b.i(sb, this.i, '}');
    }
}
