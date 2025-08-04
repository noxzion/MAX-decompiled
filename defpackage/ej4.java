package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ej4 extends t37 {
    public final /* synthetic */ int b;
    public final Object c;

    public /* synthetic */ ej4(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.t37
    public final boolean c() {
        switch (this.b) {
        }
        return false;
    }

    @Override // defpackage.t37
    public final void d(Throwable th) {
        switch (this.b) {
            case 0:
                ((aj4) this.c).dispose();
                break;
            case 1:
                ((u16) this.c).invoke(th);
                break;
            default:
                ((Continuation) this.c).resumeWith(jue.a);
                break;
        }
    }
}
