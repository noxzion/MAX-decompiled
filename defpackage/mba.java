package defpackage;

import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class mba {
    public final tba a;
    public final WeakReference b;

    public mba(kba kbaVar, tba tbaVar) {
        this.a = tbaVar;
        this.b = new WeakReference(kbaVar);
    }
}
