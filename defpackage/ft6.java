package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class ft6 extends ms6 {
    @Override // defpackage.ms6
    public final /* bridge */ /* synthetic */ ms6 c(Object obj) {
        j(obj);
        return this;
    }

    public final void j(Object obj) {
        obj.getClass();
        a(obj);
    }

    public final void k(Iterable iterable) {
        iterable.getClass();
        e(iterable);
    }

    public final gt6 l() {
        int i = this.b;
        if (i == 0) {
            int i2 = gt6.c;
            return k8c.y0;
        }
        if (i != 1) {
            gt6 gt6VarI = gt6.i(i, this.c);
            this.b = gt6VarI.size();
            this.a = true;
            return gt6VarI;
        }
        Object obj = this.c[0];
        Objects.requireNonNull(obj);
        int i3 = gt6.c;
        return new ejd(obj);
    }
}
