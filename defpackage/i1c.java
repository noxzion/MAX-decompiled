package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class i1c extends rde {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ k1c f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1c(String str, k1c k1cVar) {
        super(str, true);
        this.f = k1cVar;
    }

    @Override // defpackage.rde
    public final long a() {
        switch (this.e) {
            case 0:
                k1c k1cVar = this.f;
                try {
                    if (k1cVar.h()) {
                    }
                } catch (IOException e) {
                    k1cVar.c(e);
                    break;
                }
                break;
            default:
                this.f.b.d();
                break;
        }
        return -1L;
        return -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1c(k1c k1cVar) {
        super(wn6.l(new StringBuilder(), k1cVar.g, " writer"), true);
        this.f = k1cVar;
    }
}
