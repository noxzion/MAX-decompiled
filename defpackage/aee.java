package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class aee {
    public final long a;
    public final una b;
    public final lee c;
    public final int d;
    public final long e;
    public final int f;
    public final byte[] g;
    public final long h;

    public aee(long j, una unaVar, lee leeVar, int i, long j2, int i2, byte[] bArr, long j3) {
        this.a = j;
        this.b = unaVar;
        this.c = leeVar;
        this.d = i;
        this.e = j2;
        this.f = i2;
        this.g = bArr;
        this.h = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aee)) {
            return false;
        }
        aee aeeVar = (aee) obj;
        return this.a == aeeVar.a && this.b == aeeVar.b && this.c == aeeVar.c && this.d == aeeVar.d && this.e == aeeVar.e && this.f == aeeVar.f && hhd.f(this.g, aeeVar.g) && this.h == aeeVar.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + ((Arrays.hashCode(this.g) + c3d.d(this.f, sxe.m(c3d.d(this.d, (this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31, 31), 31, this.e), 31)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.g);
        StringBuilder sb = new StringBuilder("TaskEntity(id=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", failsCount=");
        sb.append(this.d);
        sb.append(", dependsRequestId=");
        sb.append(this.e);
        sb.append(", dependencyType=");
        sb.append(this.f);
        sb.append(", data=");
        sb.append(string);
        sb.append(", createdTime=");
        return wn6.k(sb, this.h, ")");
    }
}
