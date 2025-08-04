package defpackage;

/* loaded from: classes.dex */
public final class hv7 extends zw5 {
    public static final Object X = new Object();
    public final Object c;
    public final Object o;

    public hv7(uje ujeVar, Object obj, Object obj2) {
        super(ujeVar);
        this.c = obj;
        this.o = obj2;
    }

    @Override // defpackage.zw5, defpackage.uje
    public final int b(Object obj) {
        Object obj2;
        if (X.equals(obj) && (obj2 = this.o) != null) {
            obj = obj2;
        }
        return this.b.b(obj);
    }

    @Override // defpackage.zw5, defpackage.uje
    public final pje g(int i, pje pjeVar, boolean z) {
        this.b.g(i, pjeVar, z);
        if (mze.a(pjeVar.b, this.o) && z) {
            pjeVar.b = X;
        }
        return pjeVar;
    }

    @Override // defpackage.zw5, defpackage.uje
    public final Object m(int i) {
        Object objM = this.b.m(i);
        return mze.a(objM, this.o) ? X : objM;
    }

    @Override // defpackage.zw5, defpackage.uje
    public final sje n(int i, sje sjeVar, long j) {
        this.b.n(i, sjeVar, j);
        if (mze.a(sjeVar.a, this.c)) {
            sjeVar.a = sje.G0;
        }
        return sjeVar;
    }
}
