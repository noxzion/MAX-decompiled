package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class nb0 implements zx4 {
    public final int a;
    public final int b;
    public final List c;
    public final List d;
    public final e90 e;
    public final g90 f;

    public nb0(int i, int i2, List list, List list2, e90 e90Var, g90 g90Var) {
        this.a = i;
        this.b = i2;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.d = list2;
        this.e = e90Var;
        if (g90Var == null) {
            throw new NullPointerException("Null defaultVideoProfile");
        }
        this.f = g90Var;
    }

    @Override // defpackage.zx4
    public final int a() {
        return this.a;
    }

    @Override // defpackage.zx4
    public final int b() {
        return this.b;
    }

    @Override // defpackage.zx4
    public final List c() {
        return this.c;
    }

    @Override // defpackage.zx4
    public final List d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nb0)) {
            return false;
        }
        nb0 nb0Var = (nb0) obj;
        if (this.a == nb0Var.a && this.b == nb0Var.b && this.c.equals(nb0Var.c) && this.d.equals(nb0Var.d)) {
            e90 e90Var = nb0Var.e;
            e90 e90Var2 = this.e;
            if (e90Var2 != null ? e90Var2.equals(e90Var) : e90Var == null) {
                if (this.f.equals(nb0Var.f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        e90 e90Var = this.e;
        return this.f.hashCode() ^ ((iHashCode ^ (e90Var == null ? 0 : e90Var.hashCode())) * 1000003);
    }

    public final String toString() {
        return "VideoValidatedEncoderProfilesProxy{defaultDurationSeconds=" + this.a + ", recommendedFileFormat=" + this.b + ", audioProfiles=" + this.c + ", videoProfiles=" + this.d + ", defaultAudioProfile=" + this.e + ", defaultVideoProfile=" + this.f + "}";
    }
}
