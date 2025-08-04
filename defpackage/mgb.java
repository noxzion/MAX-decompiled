package defpackage;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager$PriorityTooLowException;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class mgb implements tl4 {
    public final Executor a;
    public final yz3 b;
    public final iv0 c;
    public final zv0 d;
    public sl4 e;
    public volatile lgb f;
    public volatile boolean g;

    public mgb(l68 l68Var, gv0 gv0Var, Executor executor) {
        executor.getClass();
        this.a = executor;
        a68 a68Var = l68Var.b;
        a68Var.getClass();
        Map mapEmptyMap = Collections.emptyMap();
        Uri uri = a68Var.a;
        oyb.m(uri, "The uri must be set.");
        yz3 yz3Var = new yz3(uri, 0L, 1, null, mapEmptyMap, 0L, -1L, a68Var.f, 4, null);
        this.b = yz3Var;
        iv0 iv0VarC = gv0Var.c();
        this.c = iv0VarC;
        this.d = new zv0(iv0VarC, yz3Var, null, new ss8(22, this));
    }

    @Override // defpackage.tl4
    public final void a(sl4 sl4Var) {
        this.e = sl4Var;
        boolean z = false;
        while (!z) {
            try {
                if (this.g) {
                    break;
                }
                this.f = new lgb(this);
                this.a.execute(this.f);
                try {
                    this.f.get();
                    z = true;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    cause.getClass();
                    if (!(cause instanceof PriorityTaskManager$PriorityTooLowException)) {
                        if (cause instanceof IOException) {
                            throw ((IOException) cause);
                        }
                        int i = oze.a;
                        throw cause;
                    }
                }
            } finally {
                lgb lgbVar = this.f;
                lgbVar.getClass();
                lgbVar.a();
            }
        }
    }

    @Override // defpackage.tl4
    public final void cancel() {
        this.g = true;
        lgb lgbVar = this.f;
        if (lgbVar != null) {
            lgbVar.cancel(true);
        }
    }

    @Override // defpackage.tl4
    public final void remove() {
        iv0 iv0Var = this.c;
        ((mgd) iv0Var.a).l(iv0Var.X.g(this.b));
    }
}
