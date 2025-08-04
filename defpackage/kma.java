package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class kma extends ayb {
    public static final String c;
    public final float b;

    static {
        int i = oze.a;
        c = Integer.toString(1, 36);
    }

    public kma() {
        this.b = -1.0f;
    }

    @Override // defpackage.ayb
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // defpackage.ayb
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ayb.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kma) {
            return this.b == ((kma) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.b)});
    }

    public kma(float f) {
        oyb.c("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }
}
