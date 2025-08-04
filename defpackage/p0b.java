package defpackage;

/* loaded from: classes.dex */
public final class p0b extends o0b {
    public final Object c;

    public p0b(int i) {
        super(i);
        this.c = new Object();
    }

    @Override // defpackage.o0b, defpackage.n0b
    public final boolean g(Object obj) {
        boolean zG;
        synchronized (this.c) {
            zG = super.g(obj);
        }
        return zG;
    }

    @Override // defpackage.o0b, defpackage.n0b
    public final Object h() {
        Object objH;
        synchronized (this.c) {
            objH = super.h();
        }
        return objH;
    }
}
