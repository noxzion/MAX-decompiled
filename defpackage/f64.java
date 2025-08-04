package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class f64 implements nz3 {
    public final Context a;
    public final nz3 b;

    public f64(Context context) {
        this(context, new h84());
    }

    @Override // defpackage.nz3
    public final qz3 a() {
        return new h64(this.a, this.b.a());
    }

    public f64(Context context, nz3 nz3Var) {
        this.a = context.getApplicationContext();
        this.b = nz3Var;
    }
}
