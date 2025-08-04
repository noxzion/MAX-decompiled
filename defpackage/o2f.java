package defpackage;

import android.os.Bundle;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final /* synthetic */ class o2f implements yx5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ qf3 c;

    public /* synthetic */ o2f(Runnable runnable, qf3 qf3Var, int i) {
        this.a = i;
        this.b = runnable;
        this.c = qf3Var;
    }

    @Override // defpackage.yx5
    public final void b(String str, Bundle bundle) {
        switch (this.a) {
            case 0:
                r2f r2fVar = (r2f) bundle.getParcelable("VideoCompressionModeDialog:result:key");
                if (r2fVar == null) {
                    return;
                }
                if (r2fVar.equals(p2f.a)) {
                    Runnable runnable = this.b;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                if (!(r2fVar instanceof q2f)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.c.accept(((q2f) r2fVar).a);
                return;
            default:
                w7f w7fVar = (w7f) bundle.getParcelable("VideoQualityPickerDialog:result:key");
                if (w7fVar == null) {
                    return;
                }
                if (w7fVar.equals(u7f.a)) {
                    Runnable runnable2 = this.b;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                if (!(w7fVar instanceof v7f)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.c.accept(((v7f) w7fVar).a);
                return;
        }
    }
}
