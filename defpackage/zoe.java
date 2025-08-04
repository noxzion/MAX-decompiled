package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zoe {
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public zoe(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zoe.class != obj.getClass()) {
            return false;
        }
        zoe zoeVar = (zoe) obj;
        return this.a == zoeVar.a && this.c == zoeVar.c && this.d == zoeVar.d && Arrays.equals(this.b, zoeVar.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
