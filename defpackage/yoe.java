package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class yoe {
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public yoe(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yoe.class != obj.getClass()) {
            return false;
        }
        yoe yoeVar = (yoe) obj;
        return this.a == yoeVar.a && this.c == yoeVar.c && this.d == yoeVar.d && Arrays.equals(this.b, yoeVar.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
