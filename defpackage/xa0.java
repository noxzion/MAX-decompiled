package defpackage;

import android.util.Size;

/* loaded from: classes.dex */
public final class xa0 {
    public final int a;
    public final j4e b;
    public final long c;

    public xa0(int i, j4e j4eVar, long j) {
        if (i == 0) {
            throw new NullPointerException("Null configType");
        }
        this.a = i;
        this.b = j4eVar;
        this.c = j;
    }

    public static int a(int i) {
        if (i == 35) {
            return 2;
        }
        if (i == 256) {
            return 3;
        }
        if (i == 4101) {
            return 4;
        }
        return i == 32 ? 5 : 1;
    }

    public static xa0 b(int i, int i2, Size size, db0 db0Var) {
        int iA = a(i2);
        j4e j4eVar = j4e.NOT_SUPPORT;
        int iA2 = hjd.a(size);
        if (i == 1) {
            if (iA2 <= hjd.a((Size) db0Var.b.get(Integer.valueOf(i2)))) {
                j4eVar = j4e.s720p;
            } else {
                if (iA2 <= hjd.a((Size) db0Var.d.get(Integer.valueOf(i2)))) {
                    j4eVar = j4e.s1440p;
                }
            }
        } else if (iA2 <= hjd.a(db0Var.a)) {
            j4eVar = j4e.VGA;
        } else if (iA2 <= hjd.a(db0Var.c)) {
            j4eVar = j4e.PREVIEW;
        } else if (iA2 <= hjd.a(db0Var.e)) {
            j4eVar = j4e.RECORD;
        } else {
            if (iA2 <= hjd.a((Size) db0Var.f.get(Integer.valueOf(i2)))) {
                j4eVar = j4e.MAXIMUM;
            } else {
                Size size2 = (Size) db0Var.g.get(Integer.valueOf(i2));
                if (size2 != null) {
                    if (iA2 <= size2.getHeight() * size2.getWidth()) {
                        j4eVar = j4e.ULTRA_MAXIMUM;
                    }
                }
            }
        }
        return new xa0(iA, j4eVar, 0L);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xa0)) {
            return false;
        }
        xa0 xa0Var = (xa0) obj;
        return hr1.c(this.a, xa0Var.a) && this.b.equals(xa0Var.b) && this.c == xa0Var.c;
    }

    public final int hashCode() {
        int iT = (((hr1.t(this.a) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        return ((int) (j ^ (j >>> 32))) ^ iT;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceConfig{configType=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "RAW" : "JPEG_R" : "JPEG" : "YUV" : "PRIV");
        sb.append(", configSize=");
        sb.append(this.b);
        sb.append(", streamUseCase=");
        return wn6.k(sb, this.c, "}");
    }
}
