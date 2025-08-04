package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class ra0 {
    public final xc4 a;
    public final List b;
    public final String c;
    public final int d;
    public final int e;
    public final zq4 f;

    public ra0(xc4 xc4Var, List list, String str, int i, int i2, zq4 zq4Var) {
        this.a = xc4Var;
        this.b = list;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = zq4Var;
    }

    public static pb5 a(xc4 xc4Var) {
        pb5 pb5Var = new pb5();
        if (xc4Var == null) {
            throw new NullPointerException("Null surface");
        }
        pb5Var.a = xc4Var;
        List listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            throw new NullPointerException("Null sharedSurfaces");
        }
        pb5Var.b = listEmptyList;
        pb5Var.c = null;
        pb5Var.o = -1;
        pb5Var.X = -1;
        pb5Var.Y = zq4.d;
        return pb5Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ra0)) {
            return false;
        }
        ra0 ra0Var = (ra0) obj;
        if (this.a.equals(ra0Var.a) && this.b.equals(ra0Var.b)) {
            String str = ra0Var.c;
            String str2 = this.c;
            if (str2 != null ? str2.equals(str) : str == null) {
                if (this.d == ra0Var.d && this.e == ra0Var.e && this.f.equals(ra0Var.f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        return this.f.hashCode() ^ ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003);
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=" + this.c + ", mirrorMode=" + this.d + ", surfaceGroupId=" + this.e + ", dynamicRange=" + this.f + "}";
    }
}
