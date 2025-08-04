package defpackage;

import android.util.Range;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class mb0 {
    public static final Range e = new Range(0, Integer.MAX_VALUE);
    public static final Range f = new Range(0, Integer.MAX_VALUE);
    public static final v2b g;
    public final v2b a;
    public final Range b;
    public final Range c;
    public final int d;

    static {
        ma0 ma0Var = ma0.f;
        g = v2b.j(Arrays.asList(ma0Var, ma0.e, ma0.d), new k90(ma0Var, 1));
    }

    public mb0(v2b v2bVar, Range range, Range range2, int i) {
        this.a = v2bVar;
        this.b = range;
        this.c = range2;
        this.d = i;
    }

    public static lb0 a() {
        lb0 lb0Var = new lb0();
        lb0Var.b(g);
        Range range = e;
        if (range == null) {
            throw new NullPointerException("Null frameRate");
        }
        lb0Var.b = range;
        Range range2 = f;
        if (range2 == null) {
            throw new NullPointerException("Null bitrate");
        }
        lb0Var.c = range2;
        lb0Var.d = -1;
        return lb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mb0)) {
            return false;
        }
        mb0 mb0Var = (mb0) obj;
        return this.a.equals(mb0Var.a) && this.b.equals(mb0Var.b) && this.c.equals(mb0Var.c) && this.d == mb0Var.d;
    }

    public final int hashCode() {
        return this.d ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoSpec{qualitySelector=");
        sb.append(this.a);
        sb.append(", frameRate=");
        sb.append(this.b);
        sb.append(", bitrate=");
        sb.append(this.c);
        sb.append(", aspectRatio=");
        return wn6.j(sb, this.d, "}");
    }
}
