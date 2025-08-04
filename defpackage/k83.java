package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class k83 implements jib {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k83(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.jib
    public final Object get() {
        switch (this.a) {
            case 0:
                l83 l83Var = (l83) this.b;
                l83Var.getClass();
                t73 t73Var = (t73) this.c;
                return t73Var.f.h(new uwb(t73Var, l83Var));
            case 1:
                return new jf6((Context) this.b, (String) this.c);
            default:
                ih5 ih5Var = (ih5) this.b;
                String strC = ih5Var.c();
                return new dz3((Context) this.c, strC);
        }
    }
}
