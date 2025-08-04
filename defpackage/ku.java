package defpackage;

/* loaded from: classes.dex */
public final class ku extends hhd {
    public final /* synthetic */ lu e;

    public ku(lu luVar) {
        this.e = luVar;
    }

    @Override // defpackage.hhd
    public final int B() {
        return this.e.b.size();
    }

    @Override // defpackage.hhd
    public final int C() {
        return this.e.a.size();
    }

    @Override // defpackage.hhd
    public final boolean e(int i, int i2) {
        lu luVar = this.e;
        Object obj = luVar.a.get(i);
        Object obj2 = luVar.b.get(i2);
        if (obj != null && obj2 != null) {
            return ((urd) luVar.X.b.c).c(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    @Override // defpackage.hhd
    public final boolean g(int i, int i2) {
        lu luVar = this.e;
        Object obj = luVar.a.get(i);
        Object obj2 = luVar.b.get(i2);
        return (obj == null || obj2 == null) ? obj == null && obj2 == null : ((urd) luVar.X.b.c).d(obj, obj2);
    }

    @Override // defpackage.hhd
    public final Object z(int i, int i2) {
        lu luVar = this.e;
        Object obj = luVar.a.get(i);
        Object obj2 = luVar.b.get(i2);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        return ((urd) luVar.X.b.c).s(obj, obj2);
    }
}
