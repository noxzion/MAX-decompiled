package defpackage;

import java.util.Arrays;
import java.util.Set;

/* loaded from: classes2.dex */
public interface qyb {
    /* JADX WARN: Multi-variable type inference failed */
    static void a(ol olVar, uae uaeVar) {
        pl plVar = olVar.c;
        if (plVar == null) {
            plVar = null;
        }
        if (((Set) ((vqc) ((xzc) plVar.d.getValue())).j.getValue()).contains(uaeVar.b)) {
            udd.R(olVar.getClass().getName(), null, "detect common reaction error, call onMaxFailCount() for task", Arrays.copyOf(new Object[]{uaeVar}, 1));
            ((tna) olVar).f();
        }
    }
}
