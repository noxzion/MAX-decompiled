package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class ut5 implements Callable {
    public final /* synthetic */ int X;
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ bd4 o;

    public /* synthetic */ ut5(String str, Context context, bd4 bd4Var, int i, int i2) {
        this.a = i2;
        this.b = str;
        this.c = context;
        this.o = bd4Var;
        this.X = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return wt5.a(this.b, this.c, this.o, this.X);
            default:
                try {
                    return wt5.a(this.b, this.c, this.o, this.X);
                } catch (Throwable unused) {
                    return new vt5(-3);
                }
        }
    }
}
