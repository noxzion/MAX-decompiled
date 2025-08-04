package defpackage;

import android.os.Looper;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class n9f implements View.OnClickListener, xi4 {
    public final AtomicBoolean a = new AtomicBoolean();
    public final View b;
    public final bw9 c;

    public n9f(View view, bw9 bw9Var) {
        this.b = view;
        this.c = bw9Var;
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.a.compareAndSet(false, true)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.b.setOnClickListener(null);
            } else {
                de.a().b(new eq6(5, this));
            }
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.a.get();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.a.get()) {
            return;
        }
        this.c.c(jue.a);
    }
}
