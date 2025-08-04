package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class t33 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final v1d a;
    public final int b;
    public final int c;
    public final int d;
    public final Uri e;
    public final CharSequence f;
    public final Bundle g;
    public final boolean h;

    static {
        int i2 = oze.a;
        i = Integer.toString(0, 36);
        j = Integer.toString(1, 36);
        k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        m = Integer.toString(4, 36);
        n = Integer.toString(5, 36);
        o = Integer.toString(6, 36);
        p = Integer.toString(7, 36);
    }

    public t33(v1d v1dVar, int i2, int i3, int i4, Uri uri, CharSequence charSequence, Bundle bundle, boolean z) {
        this.a = v1dVar;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = uri;
        this.f = charSequence;
        this.g = new Bundle(bundle);
        this.h = z;
    }

    public static e8c a(List list, w1d w1dVar, eya eyaVar) {
        ts6 ts6Var = new ts6(4);
        for (int i2 = 0; i2 < list.size(); i2++) {
            t33 t33Var = (t33) list.get(i2);
            if (c(t33Var, w1dVar, eyaVar)) {
                ts6Var.a(t33Var);
            } else {
                if (t33Var.h) {
                    Bundle bundle = new Bundle(t33Var.g);
                    t33Var = new t33(t33Var.a, t33Var.b, t33Var.c, t33Var.d, t33Var.e, t33Var.f, bundle, false);
                }
                ts6Var.a(t33Var);
            }
        }
        return ts6Var.j();
    }

    public static t33 b(int i2, Bundle bundle) {
        int i3;
        Bundle bundle2 = bundle.getBundle(i);
        v1d v1dVarA = bundle2 == null ? null : v1d.a(bundle2);
        int i4 = bundle.getInt(j, -1);
        int i5 = bundle.getInt(k, 0);
        CharSequence charSequence = bundle.getCharSequence(l, "");
        Bundle bundle3 = bundle.getBundle(m);
        boolean z = i2 < 3 || bundle.getBoolean(n, true);
        Uri uri = (Uri) bundle.getParcelable(o);
        int i6 = bundle.getInt(p, 0);
        Bundle bundle4 = Bundle.EMPTY;
        if (v1dVarA == null) {
            v1dVarA = null;
        }
        if (i4 != -1) {
            oyb.c("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", v1dVarA == null);
            i3 = i4;
        } else {
            i3 = -1;
        }
        Uri uri2 = uri != null ? uri : null;
        if (bundle3 == null) {
            bundle3 = Bundle.EMPTY;
        }
        Bundle bundle5 = new Bundle(bundle3);
        oyb.j("Exactly one of sessionCommand and playerCommand should be set", (v1dVarA == null) != (i3 == -1));
        return new t33(v1dVarA, i3, i6, i5, uri2, charSequence, bundle5, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(defpackage.t33 r1, defpackage.w1d r2, defpackage.eya r3) {
        /*
            v1d r0 = r1.a
            if (r0 == 0) goto Lf
            r2.getClass()
            gt6 r2 = r2.a
            boolean r2 = r2.contains(r0)
            if (r2 != 0) goto L1a
        Lf:
            r2 = -1
            int r1 = r1.b
            if (r1 == r2) goto L1c
            boolean r1 = r3.a(r1)
            if (r1 == 0) goto L1c
        L1a:
            r1 = 1
            goto L1d
        L1c:
            r1 = 0
        L1d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t33.c(t33, w1d, eya):boolean");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t33)) {
            return false;
        }
        t33 t33Var = (t33) obj;
        return am7.j(this.a, t33Var.a) && this.b == t33Var.b && this.c == t33Var.c && this.d == t33Var.d && am7.j(this.e, t33Var.e) && TextUtils.equals(this.f, t33Var.f) && this.h == t33Var.h;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), this.f, Boolean.valueOf(this.h), this.e});
    }
}
