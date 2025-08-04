package defpackage;

import androidx.work.WorkRequest;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ftf {
    public final void a(WorkRequest workRequest) {
        List listSingletonList = Collections.singletonList(workRequest);
        itf itfVar = (itf) this;
        if (listSingletonList.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        new wsf(itfVar, null, a35.b, listSingletonList).m();
    }

    public abstract aga b(String str, int i, yma ymaVar);
}
