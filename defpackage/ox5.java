package defpackage;

import android.os.Bundle;
import androidx.fragment.app.c;

/* loaded from: classes.dex */
public final class ox5 implements dc7 {
    public final /* synthetic */ String a;
    public final /* synthetic */ yx5 b;
    public final /* synthetic */ pc7 c;
    public final /* synthetic */ c o;

    public ox5(c cVar, String str, yx5 yx5Var, pc7 pc7Var) {
        this.o = cVar;
        this.a = str;
        this.b = yx5Var;
        this.c = pc7Var;
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) {
        Bundle bundle;
        nb7 nb7Var2 = nb7.ON_START;
        c cVar = this.o;
        String str = this.a;
        if (nb7Var == nb7Var2 && (bundle = (Bundle) cVar.l.get(str)) != null) {
            this.b.b(str, bundle);
            cVar.l.remove(str);
        }
        if (nb7Var == nb7.ON_DESTROY) {
            this.c.f(this);
            cVar.m.remove(str);
        }
    }
}
