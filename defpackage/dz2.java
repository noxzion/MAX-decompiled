package defpackage;

import android.content.Context;
import com.jakewharton.processphoenix.ProcessPhoenix;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class dz2 {
    public final /* synthetic */ ez2 a;

    public dz2(ez2 ez2Var) {
        this.a = ez2Var;
    }

    @a1e
    public final void onEvent(mp7 mp7Var) {
        ez2 ez2Var = this.a;
        try {
            try {
                b9e b9eVar = (b9e) ((t97) ez2Var.X).getValue();
                b9eVar.getClass();
                y63 y63Var = new y63(0, new nic(bw4.a, new x8e(b9eVar, null)));
                TimeUnit timeUnit = TimeUnit.SECONDS;
                qmc qmcVarA = cnc.a();
                Objects.requireNonNull(timeUnit, "unit is null");
                Objects.requireNonNull(qmcVarA, "scheduler is null");
                new m73(y63Var, timeUnit, qmcVarA).a();
            } finally {
                try {
                } finally {
                }
            }
        } catch (Exception e) {
            udd.s((String) ez2Var.b, "error while delete token", e);
        }
        ProcessPhoenix.b((Context) ez2Var.a);
    }
}
