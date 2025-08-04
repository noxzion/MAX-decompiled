package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class s80 {
    public final String a;
    public final Class b;
    public final c2d c;
    public final pye d;
    public final Size e;
    public final va0 f;
    public final List g;

    public s80(String str, Class cls, c2d c2dVar, pye pyeVar, Size size, va0 va0Var, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.a = str;
        this.b = cls;
        if (c2dVar == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.c = c2dVar;
        if (pyeVar == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.d = pyeVar;
        this.e = size;
        this.f = va0Var;
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s80)) {
            return false;
        }
        s80 s80Var = (s80) obj;
        if (this.a.equals(s80Var.a) && this.b.equals(s80Var.b) && this.c.equals(s80Var.c) && this.d.equals(s80Var.d)) {
            Size size = s80Var.e;
            Size size2 = this.e;
            if (size2 != null ? size2.equals(size) : size == null) {
                va0 va0Var = s80Var.f;
                va0 va0Var2 = this.f;
                if (va0Var2 != null ? va0Var2.equals(va0Var) : va0Var == null) {
                    List list = s80Var.g;
                    List list2 = this.g;
                    if (list2 == null) {
                        if (list == null) {
                            return true;
                        }
                    } else if (list2.equals(list)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        Size size = this.e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        va0 va0Var = this.f;
        int iHashCode3 = (iHashCode2 ^ (va0Var == null ? 0 : va0Var.hashCode())) * 1000003;
        List list = this.g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UseCaseInfo{useCaseId=");
        sb.append(this.a);
        sb.append(", useCaseType=");
        sb.append(this.b);
        sb.append(", sessionConfig=");
        sb.append(this.c);
        sb.append(", useCaseConfig=");
        sb.append(this.d);
        sb.append(", surfaceResolution=");
        sb.append(this.e);
        sb.append(", streamSpec=");
        sb.append(this.f);
        sb.append(", captureTypes=");
        return hr1.i(sb, this.g, "}");
    }
}
