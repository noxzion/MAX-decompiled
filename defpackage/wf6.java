package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class wf6 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final ua6 b;
    public final km7 c;
    public final Context d;

    public wf6(ua6 ua6Var, km7 km7Var, Context context) {
        this.b = ua6Var;
        this.d = context;
        this.c = km7Var;
    }

    public final jm7 a() {
        jm7 jm7Var = new jm7();
        jm7Var.b = 3;
        jm7Var.c = 500L;
        jm7Var.d = 10L;
        return new jm7(jm7Var);
    }
}
