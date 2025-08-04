package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class i64 implements mz3 {
    public final Context a;
    public final bqe b;
    public final mz3 c;

    public i64(Context context, String str, f54 f54Var) {
        g84 g84Var = new g84();
        g84Var.b = str;
        this.a = context.getApplicationContext();
        this.b = f54Var;
        this.c = g84Var;
    }

    @Override // defpackage.mz3
    public final oz3 a() {
        g64 g64Var = new g64(this.a, this.c.a());
        bqe bqeVar = this.b;
        if (bqeVar != null) {
            g64Var.O(bqeVar);
        }
        return g64Var;
    }
}
