package defpackage;

import androidx.media3.common.util.GlUtil$GlException;

/* loaded from: classes.dex */
public final /* synthetic */ class hn0 implements i4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ jn0 b;

    public /* synthetic */ hn0(jn0 jn0Var, int i) {
        this.a = i;
        this.b = jn0Var;
    }

    @Override // defpackage.i4f
    public final void run() throws GlUtil$GlException {
        switch (this.a) {
            case 0:
                jn0 jn0Var = this.b;
                if (!jn0Var.o.isEmpty()) {
                    jn0Var.y0 = true;
                    break;
                } else {
                    Object obj = jn0Var.Z;
                    obj.getClass();
                    ((lh0) obj).c();
                    b24.a();
                    break;
                }
            case 1:
                jn0 jn0Var2 = this.b;
                jn0Var2.x0++;
                jn0Var2.A();
                break;
            default:
                jn0 jn0Var3 = this.b;
                p96 p96Var = jn0Var3.w0;
                if (p96Var != null) {
                    p96Var.a();
                }
                jn0Var3.o.clear();
                break;
        }
    }
}
