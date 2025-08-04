package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public abstract class jgd extends ig7 {
    public jgd(Executor executor) {
        super(new qe4(executor, 4, new w04(9)));
        super.A(true);
    }

    public final pg7 G(int i) {
        if (i < 0 || i >= this.o.f.size()) {
            return null;
        }
        return (pg7) C(i);
    }

    @Override // defpackage.f6c
    /* renamed from: H */
    public void r(chd chdVar, int i) {
        chdVar.A((pg7) C(i));
    }

    @Override // defpackage.f6c
    /* renamed from: I */
    public void y(chd chdVar) {
        chdVar.D();
    }

    @Override // defpackage.f6c
    public long k(int i) {
        return ((pg7) C(i)).getItemId();
    }

    @Override // defpackage.f6c
    public int l(int i) {
        return ((pg7) C(i)).getL0();
    }
}
