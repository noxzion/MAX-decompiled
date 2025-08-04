package defpackage;

import android.os.Trace;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class f4b {
    public final e4b a;

    public f4b(e4b e4bVar) {
        this.a = e4bVar;
    }

    public final void a(mye... myeVarArr) {
        int i;
        e4b e4bVar = this.a;
        e4bVar.getClass();
        Trace.beginSection(am7.C("CX:unbind"));
        try {
            gt0.i();
            hv1 hv1Var = e4bVar.d;
            if (hv1Var == null) {
                i = 0;
            } else {
                zd2 zd2Var = hv1Var.f;
                if (zd2Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                i = ((ope) zd2Var.c).b;
            }
            if (i == 2) {
                throw new UnsupportedOperationException("Unbind usecase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            e4bVar.c.q(p23.B(Arrays.copyOf(myeVarArr, myeVarArr.length)));
        } finally {
            Trace.endSection();
        }
    }
}
