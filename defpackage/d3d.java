package defpackage;

/* loaded from: classes2.dex */
public final class d3d {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final z9d g;
    public final boolean h;

    public d3d(long j, String str, String str2, String str3, String str4, int i, z9d z9dVar, boolean z) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = z9dVar;
        this.h = z;
    }

    public static d3d a(d3d d3dVar, int i, z9d z9dVar, boolean z, int i2) {
        long j = d3dVar.a;
        String str = d3dVar.b;
        String str2 = d3dVar.c;
        String str3 = d3dVar.d;
        String str4 = d3dVar.e;
        if ((i2 & 64) != 0) {
            z9dVar = d3dVar.g;
        }
        z9d z9dVar2 = z9dVar;
        if ((i2 & 128) != 0) {
            z = d3dVar.h;
        }
        d3dVar.getClass();
        return new d3d(j, str, str2, str3, str4, i, z9dVar2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d3d)) {
            return false;
        }
        d3d d3dVar = (d3d) obj;
        return this.a == d3dVar.a && hhd.f(this.b, d3dVar.b) && hhd.f(this.c, d3dVar.c) && hhd.f(this.d, d3dVar.d) && hhd.f(this.e, d3dVar.e) && this.f == d3dVar.f && hhd.f(this.g, d3dVar.g) && this.h == d3dVar.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iD = me4.d(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iD2 = me4.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        String str2 = this.e;
        int iH = us8.h(this.f, (iD2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        z9d z9dVar = this.g;
        int iHashCode = (iH + (z9dVar != null ? z9dVar.a.hashCode() : 0)) * 31;
        boolean z = this.h;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionState(versionCode=");
        sb.append(this.a);
        sb.append(", versionName=");
        sb.append(this.b);
        sb.append(", environment=");
        sb.append(this.c);
        sb.append(", sessionUuid=");
        sb.append(this.d);
        sb.append(", processName=");
        sb.append(this.e);
        sb.append(", status=");
        int i = this.f;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "NATIVE" : "ANR" : "CRASH" : "BLANK");
        sb.append(", maxSeverity=");
        sb.append(this.g);
        sb.append(", isInBackground=");
        sb.append(this.h);
        sb.append(')');
        return sb.toString();
    }
}
