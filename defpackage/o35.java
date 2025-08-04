package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public final /* synthetic */ class o35 implements p3e {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ o35(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // defpackage.p3e
    public final Object get() {
        f54 f54Var;
        g54 g54Var;
        switch (this.a) {
            case 0:
                return new ea4(this.b);
            case 1:
                return new n94(this.b, new t74());
            case 2:
                new HashMap();
                this.b.getApplicationContext();
                m94 m94Var = new m94();
                new HashMap();
                new HashSet();
                new HashMap();
                return m94Var;
            case 3:
                return new ac4(this.b, new zl3());
            case 4:
                return new n94(this.b, new t74());
            case 5:
                return new bc4(this.b);
            case 6:
                Context context = this.b;
                e8c e8cVar = f54.n;
                synchronized (f54.class) {
                    try {
                        if (f54.t == null) {
                            ex exVar = new ex(context, 3);
                            f54.t = new f54((Context) exVar.o, (HashMap) exVar.X, exVar.c, (y7e) exVar.Y, exVar.b);
                        }
                        f54Var = f54.t;
                    } finally {
                    }
                }
                return f54Var;
            default:
                Context context2 = this.b;
                e8c e8cVar2 = g54.n;
                synchronized (g54.class) {
                    try {
                        if (g54.t == null) {
                            ex exVar2 = new ex(context2, 4);
                            g54.t = new g54((Context) exVar2.o, (HashMap) exVar2.X, exVar2.c, (z7e) exVar2.Y, exVar2.b);
                        }
                        g54Var = g54.t;
                    } finally {
                    }
                }
                return g54Var;
        }
    }
}
