package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class al6 extends rde {
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ al6(String str, Object obj, int i, int i2, int i3) {
        super(str, true);
        this.e = i3;
        this.h = obj;
        this.f = i;
        this.g = i2;
    }

    @Override // defpackage.rde
    public final long a() throws IOException {
        switch (this.e) {
            case 0:
                gl6 gl6Var = (gl6) ((na1) this.h).c;
                int i = this.f;
                int i2 = this.g;
                gl6Var.getClass();
                try {
                    gl6Var.N0.n(i, i2, true);
                    break;
                } catch (IOException e) {
                    gl6Var.a(2, 2, e);
                    return -1L;
                }
            default:
                gl6 gl6Var2 = (gl6) this.h;
                try {
                    gl6Var2.N0.o(this.f, this.g);
                    break;
                } catch (IOException e2) {
                    gl6Var2.a(2, 2, e2);
                    return -1L;
                }
        }
        return -1L;
    }
}
