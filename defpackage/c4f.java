package defpackage;

import android.content.Context;
import java.io.File;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class c4f {
    public final Context a;
    public final t97 b;
    public final f03 c;
    public final pk d;
    public final bf5 e;
    public final x2f f;
    public final String g = c4f.class.getName();
    public final ContextScope h;

    public c4f(Context context, t97 t97Var, f03 f03Var, pk pkVar, bf5 bf5Var, x2f x2fVar, pae paeVar) {
        this.a = context;
        this.b = t97Var;
        this.c = f03Var;
        this.d = pkVar;
        this.e = bf5Var;
        this.f = x2fVar;
        this.h = n1g.a(((n3a) paeVar).b().plus(x87.c()).plus(new qj(this)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.o10 r13, long r14, long r16, kotlin.coroutines.Continuation r18) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c4f.a(o10, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.o10 r26, long r27, long r29, kotlin.coroutines.Continuation r31) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c4f.b(o10, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String c(o10 o10Var) {
        long j;
        boolean zL = ete.L(o10Var);
        boolean zI = o10Var.i();
        String str = o10Var.r;
        if (zI) {
            j = o10Var.d.a;
        } else {
            if (!zL) {
                str = "";
            }
            j = 0;
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        if (zl3.e(new File(str))) {
            return str;
        }
        if (j == 0) {
            return null;
        }
        File fileS = ((mg5) this.e).s(j);
        if (zl3.e(fileS)) {
            return fileS.getAbsolutePath();
        }
        return null;
    }
}
