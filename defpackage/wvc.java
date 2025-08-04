package defpackage;

import kotlinx.coroutines.internal.Segment;

/* loaded from: classes.dex */
public final class wvc {
    public final Object a;
    public final k26 b;
    public final k26 c;
    public final Object d;
    public final Object e;
    public final k26 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ yvc i;

    public wvc(yvc yvcVar, Object obj, k26 k26Var, k26 k26Var2, Object obj2, l5e l5eVar, k26 k26Var3) {
        this.i = yvcVar;
        this.a = obj;
        this.b = k26Var;
        this.c = k26Var2;
        this.d = obj2;
        this.e = l5eVar;
        this.f = k26Var3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof Segment) {
            ((Segment) obj).onCancellation(this.h, null, this.i.a);
            return;
        }
        aj4 aj4Var = obj instanceof aj4 ? (aj4) obj : null;
        if (aj4Var != null) {
            aj4Var.dispose();
        }
    }
}
