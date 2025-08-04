package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class cl6 extends rde {
    public final /* synthetic */ gl6 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ wr0 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl6(String str, gl6 gl6Var, int i, wr0 wr0Var, int i2, boolean z) {
        super(str, true);
        this.e = gl6Var;
        this.f = i;
        this.g = wr0Var;
        this.h = i2;
    }

    @Override // defpackage.rde
    public final long a() {
        try {
            gk9 gk9Var = this.e.A0;
            wr0 wr0Var = this.g;
            int i = this.h;
            gk9Var.getClass();
            wr0Var.R(i);
            this.e.N0.o(this.f, 9);
            synchronized (this.e) {
                this.e.P0.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
