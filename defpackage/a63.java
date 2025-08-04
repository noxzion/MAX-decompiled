package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class a63 extends m2 {
    public final Object a;
    public int b;
    public final /* synthetic */ b63 c;

    public a63(b63 b63Var, int i) {
        this.c = b63Var;
        Object obj = b63.y0;
        this.a = b63Var.i()[i];
        this.b = i;
    }

    public final void a() {
        int i = this.b;
        Object obj = this.a;
        b63 b63Var = this.c;
        if (i != -1 && i < b63Var.size()) {
            if (am7.j(obj, b63Var.i()[this.b])) {
                return;
            }
        }
        Object obj2 = b63.y0;
        this.b = b63Var.d(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        b63 b63Var = this.c;
        Map mapB = b63Var.b();
        if (mapB != null) {
            return mapB.get(this.a);
        }
        a();
        int i = this.b;
        if (i == -1) {
            return null;
        }
        return b63Var.j()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        b63 b63Var = this.c;
        Map mapB = b63Var.b();
        Object obj2 = this.a;
        if (mapB != null) {
            return mapB.put(obj2, obj);
        }
        a();
        int i = this.b;
        if (i == -1) {
            b63Var.put(obj2, obj);
            return null;
        }
        Object obj3 = b63Var.j()[i];
        b63Var.j()[this.b] = obj;
        return obj3;
    }
}
