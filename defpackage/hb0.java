package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class hb0 {
    public final String a;
    public final byte[] b;
    public final t3b c;

    public hb0(String str, byte[] bArr, t3b t3bVar) {
        this.a = str;
        this.b = bArr;
        this.c = t3bVar;
    }

    public static ydc a() {
        ydc ydcVar = new ydc(2, false);
        ydcVar.o = t3b.a;
        return ydcVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hb0)) {
            return false;
        }
        hb0 hb0Var = (hb0) obj;
        return this.a.equals(hb0Var.a) && Arrays.equals(this.b, hb0Var.b) && this.c.equals(hb0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        return "TransportContext(" + this.a + ", " + this.c + ", " + (bArr == null ? "" : Base64.encodeToString(bArr, 2)) + ")";
    }
}
