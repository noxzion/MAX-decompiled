package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class acf {
    public Interpolator c;
    public bcf d;
    public boolean e;
    public long b = -1;
    public final bme f = new bme(this);
    public final ArrayList a = new ArrayList();

    public final void a() {
        if (this.e) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((zbf) it.next()).b();
            }
            this.e = false;
        }
    }

    public final void b() {
        View view;
        if (this.e) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            zbf zbfVar = (zbf) it.next();
            long j = this.b;
            if (j >= 0) {
                zbfVar.c(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = (View) zbfVar.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.d != null) {
                zbfVar.d(this.f);
            }
            View view2 = (View) zbfVar.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}
