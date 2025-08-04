package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class mic extends d0 {
    public final /* synthetic */ int a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mic(hu3 hu3Var, AtomicReference atomicReference, int i) {
        super(hu3Var, false, true);
        this.a = i;
        this.b = atomicReference;
    }

    @Override // defpackage.d0
    public final void onCancelled(Throwable th, boolean z) {
        switch (this.a) {
            case 0:
                try {
                    if (((x63) ((b73) this.b)).a(th)) {
                    }
                } catch (Throwable th2) {
                    jjd.d(th, th2);
                }
                x87.g0(getContext(), th);
                break;
            default:
                try {
                    if (((ihd) ((nhd) this.b)).c(th)) {
                    }
                } catch (Throwable th3) {
                    jjd.d(th, th3);
                }
                x87.g0(getContext(), th);
                break;
        }
    }

    @Override // defpackage.d0
    public final void onCompleted(Object obj) {
        switch (this.a) {
            case 0:
                try {
                    ((x63) ((b73) this.b)).b();
                    break;
                } catch (Throwable th) {
                    x87.g0(getContext(), th);
                }
            default:
                try {
                    ((ihd) ((nhd) this.b)).a(obj);
                    break;
                } catch (Throwable th2) {
                    x87.g0(getContext(), th2);
                    return;
                }
        }
    }
}
