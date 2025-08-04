package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class qo5 extends ro5 {
    public final /* synthetic */ Iterable[] a;

    public qo5(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        po5 po5Var = new po5(this, this.a.length);
        w27 w27Var = new w27();
        w27Var.b = v27.X;
        w27Var.c = po5Var;
        return w27Var;
    }
}
