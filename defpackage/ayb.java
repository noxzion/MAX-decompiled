package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public abstract class ayb {
    public static final String a;

    static {
        int i = oze.a;
        a = Integer.toString(0, 36);
    }

    public static ayb a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = lf6.d;
            oyb.d(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(lf6.d, false) ? new lf6(bundle.getBoolean(lf6.e, false)) : new lf6();
        }
        if (i == 1) {
            String str3 = kma.c;
            oyb.d(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(kma.c, -1.0f);
            return f == -1.0f ? new kma() : new kma(f);
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalArgumentException(wn6.h(i, "Unknown RatingType: "));
            }
            String str4 = uie.d;
            oyb.d(bundle.getInt(str, -1) == 3);
            return bundle.getBoolean(uie.d, false) ? new uie(bundle.getBoolean(uie.e, false)) : new uie();
        }
        String str5 = vod.d;
        oyb.d(bundle.getInt(str, -1) == 2);
        int i2 = bundle.getInt(vod.d, 5);
        float f2 = bundle.getFloat(vod.e, -1.0f);
        return f2 == -1.0f ? new vod(i2) : new vod(i2, f2);
    }

    public abstract boolean b();

    public abstract Bundle c();
}
