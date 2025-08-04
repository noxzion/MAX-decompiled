package defpackage;

import android.util.Size;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class ma0 {
    public static final ma0 d;
    public static final ma0 e;
    public static final ma0 f;
    public static final ma0 g;
    public static final ma0 h;
    public static final ma0 i;
    public static final ma0 j;
    public static final HashSet k;
    public static final List l;
    public final int a;
    public final String b;
    public final List c;

    static {
        ma0 ma0Var = new ma0(4, "SD", Collections.unmodifiableList(Arrays.asList(new Size(720, 480), new Size(640, 480))));
        d = ma0Var;
        ma0 ma0Var2 = new ma0(5, "HD", Collections.singletonList(new Size(1280, 720)));
        e = ma0Var2;
        ma0 ma0Var3 = new ma0(6, "FHD", Collections.singletonList(new Size(1920, 1080)));
        f = ma0Var3;
        ma0 ma0Var4 = new ma0(8, "UHD", Collections.singletonList(new Size(3840, 2160)));
        g = ma0Var4;
        ma0 ma0Var5 = new ma0(0, "LOWEST", Collections.emptyList());
        h = ma0Var5;
        ma0 ma0Var6 = new ma0(1, "HIGHEST", Collections.emptyList());
        i = ma0Var6;
        j = new ma0(-1, "NONE", Collections.emptyList());
        k = new HashSet(Arrays.asList(ma0Var5, ma0Var6, ma0Var, ma0Var2, ma0Var3, ma0Var4));
        l = Arrays.asList(ma0Var4, ma0Var3, ma0Var2, ma0Var);
    }

    public ma0(int i2, String str, List list) {
        this.a = i2;
        this.b = str;
        if (list == null) {
            throw new NullPointerException("Null typicalSizes");
        }
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ma0)) {
            return false;
        }
        ma0 ma0Var = (ma0) obj;
        return this.a == ma0Var.a && this.b.equals(ma0Var.b) && this.c.equals(ma0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConstantQuality{value=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", typicalSizes=");
        return hr1.i(sb, this.c, "}");
    }
}
