package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class i4a {
    public static final long e;
    public static final /* synthetic */ int f = 0;
    public final Context a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    static {
        int i = zp4.o;
        e = mt0.P(3, eq4.SECONDS);
    }

    public i4a(t97 t97Var, t97 t97Var2, t97 t97Var3, Context context) {
        this.a = context;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
    }

    public final ml4 a() {
        return (ml4) this.b.getValue();
    }
}
