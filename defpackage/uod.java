package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class uod extends zxb {
    public final int b;
    public final float c;

    public uod(int i) {
        swb.d("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uod)) {
            return false;
        }
        uod uodVar = (uod) obj;
        return this.b == uodVar.b && this.c == uodVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Float.valueOf(this.c)});
    }

    public uod(int i, float f) {
        boolean z = false;
        swb.d("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        swb.d("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }
}
