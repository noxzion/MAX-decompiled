package defpackage;

import android.view.ViewGroup;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class v2e extends jgd {
    public final u2e X;

    public v2e(u2e u2eVar, ExecutorService executorService) {
        super(executorService);
        this.X = u2eVar;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void r(y2e y2eVar, int i) {
        x2e x2eVar = (x2e) ((pg7) C(i));
        kh3 kh3Var = (kh3) y2eVar.a;
        kh3Var.setId(y9a.B);
        CharSequence charSequence = x2eVar.b;
        kh3Var.setName(charSequence);
        kh3Var.setMessage(x2eVar.o);
        int i2 = x2eVar.Z;
        if (i2 == 0) {
            throw null;
        }
        if (i2 == 1 || i2 == 2) {
            kh3Var.O(x2eVar.a, charSequence, x2eVar.c);
        } else {
            kh3Var.K0.setVisibility(8);
            kh3Var.K();
        }
        boolean z = !x2eVar.Y.isEmpty();
        u2e u2eVar = this.X;
        if (z) {
            kh3.S(kh3Var, Integer.valueOf(x9a.a), null, new k61(u2eVar, kh3Var, x2eVar, 11), 6);
        } else {
            kh3.S(kh3Var, null, null, null, 6);
        }
        a24.Z(kh3Var, 300L, new p7d(u2eVar, 10, x2eVar));
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        return new y2e(new kh3(viewGroup.getContext(), null));
    }
}
