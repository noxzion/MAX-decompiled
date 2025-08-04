package defpackage;

/* loaded from: classes.dex */
public final class j3g extends k3g {
    public final /* synthetic */ k3g X;
    public final transient int c;
    public final transient int o;

    public j3g(k3g k3gVar, int i, int i2) {
        this.X = k3gVar;
        this.c = i;
        this.o = i2;
    }

    @Override // defpackage.h3g
    public final Object[] a() {
        return this.X.a();
    }

    @Override // defpackage.h3g
    public final int b() {
        return this.X.b() + this.c;
    }

    @Override // defpackage.h3g
    public final int c() {
        return this.X.b() + this.c + this.o;
    }

    @Override // defpackage.h3g
    public final boolean d() {
        return true;
    }

    @Override // defpackage.k3g, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final k3g subList(int i, int i2) {
        fja.G(i, i2, this.o);
        int i3 = this.c;
        return this.X.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        fja.F(i, this.o);
        return this.X.get(i + this.c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o;
    }
}
