package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class l11 {
    public final Context a;
    public final t97 b = ez3.O(3, new c6(18, this));

    public l11(Context context) {
        this.a = context;
    }

    public final y11 a(k11 k11Var) {
        CharSequence charSequence;
        Long l = k11Var.d;
        return new y11(k11Var.a, k11Var.b, new mc0((l == null || (charSequence = k11Var.e) == null) ? null : new ub0(charSequence, l.longValue()), k11Var.c), k11Var.f ? (oc0) this.b.getValue() : null);
    }
}
