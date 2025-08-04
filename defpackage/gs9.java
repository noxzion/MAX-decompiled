package defpackage;

import java.lang.ref.SoftReference;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class gs9 extends kr0 {
    public LinkedList f;

    @Override // defpackage.kr0
    public final void a(Object obj) {
        fs9 fs9Var = (fs9) this.f.poll();
        if (fs9Var == null) {
            fs9Var = new fs9();
            fs9Var.a = null;
            fs9Var.b = null;
            fs9Var.c = null;
        }
        fs9Var.a = new SoftReference(obj);
        fs9Var.b = new SoftReference(obj);
        fs9Var.c = new SoftReference(obj);
        this.c.add(fs9Var);
    }

    @Override // defpackage.kr0
    public final Object b() {
        fs9 fs9Var = (fs9) this.c.poll();
        fs9Var.getClass();
        SoftReference softReference = fs9Var.a;
        Object obj = softReference == null ? null : softReference.get();
        SoftReference softReference2 = fs9Var.a;
        if (softReference2 != null) {
            softReference2.clear();
            fs9Var.a = null;
        }
        SoftReference softReference3 = fs9Var.b;
        if (softReference3 != null) {
            softReference3.clear();
            fs9Var.b = null;
        }
        SoftReference softReference4 = fs9Var.c;
        if (softReference4 != null) {
            softReference4.clear();
            fs9Var.c = null;
        }
        this.f.add(fs9Var);
        return obj;
    }
}
