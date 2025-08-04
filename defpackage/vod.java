package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class vod extends ayb {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        int i = oze.a;
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
    }

    public vod(int i) {
        oyb.c("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }

    @Override // defpackage.ayb
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // defpackage.ayb
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ayb.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vod)) {
            return false;
        }
        vod vodVar = (vod) obj;
        return this.b == vodVar.b && this.c == vodVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Float.valueOf(this.c)});
    }

    public vod(int i, float f) {
        boolean z = false;
        oyb.c("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        oyb.c("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }
}
