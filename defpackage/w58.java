package defpackage;

import android.net.Uri;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: classes.dex */
public final class w58 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final UUID a;
    public final Uri b;
    public final zs6 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final ws6 g;
    public final byte[] h;

    static {
        int i2 = oze.a;
        i = Integer.toString(0, 36);
        j = Integer.toString(1, 36);
        k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        m = Integer.toString(4, 36);
        n = Integer.toString(5, 36);
        o = Integer.toString(6, 36);
        p = Integer.toString(7, 36);
    }

    public w58(q44 q44Var) {
        oyb.k((q44Var.c && ((Uri) q44Var.e) == null) ? false : true);
        UUID uuid = (UUID) q44Var.d;
        uuid.getClass();
        this.a = uuid;
        this.b = (Uri) q44Var.e;
        this.c = (zs6) q44Var.f;
        this.d = q44Var.a;
        this.f = q44Var.c;
        this.e = q44Var.b;
        this.g = (ws6) q44Var.g;
        byte[] bArr = (byte[]) q44Var.h;
        this.h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w58)) {
            return false;
        }
        w58 w58Var = (w58) obj;
        return this.a.equals(w58Var.a) && oze.a(this.b, w58Var.b) && oze.a(this.c, w58Var.c) && this.d == w58Var.d && this.f == w58Var.f && this.e == w58Var.e && this.g.equals(w58Var.g) && Arrays.equals(this.h, w58Var.h);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Arrays.hashCode(this.h) + ((this.g.hashCode() + ((((((((this.c.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
