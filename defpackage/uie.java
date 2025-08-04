package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class uie extends ayb {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        int i = oze.a;
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
    }

    public uie() {
        this.b = false;
        this.c = false;
    }

    @Override // defpackage.ayb
    public final boolean b() {
        return this.b;
    }

    @Override // defpackage.ayb
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ayb.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uie)) {
            return false;
        }
        uie uieVar = (uie) obj;
        return this.c == uieVar.c && this.b == uieVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public uie(boolean z) {
        this.b = true;
        this.c = z;
    }
}
