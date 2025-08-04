package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class fl6 extends rde {
    public final /* synthetic */ gl6 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl6(String str, gl6 gl6Var, int i, long j) {
        super(str, true);
        this.e = gl6Var;
        this.f = i;
        this.g = j;
    }

    @Override // defpackage.rde
    public final long a() throws IOException {
        gl6 gl6Var = this.e;
        try {
            gl6Var.N0.S(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            gl6Var.d(e);
            return -1L;
        }
    }
}
