package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ry6 extends u12 {
    public final View c;
    public int d;
    public int e;
    public final int[] f;

    public ry6(View view) {
        super(0);
        this.f = new int[2];
        this.c = view;
    }

    @Override // defpackage.u12
    public final void b(asf asfVar) {
        this.c.setTranslationY(0.0f);
    }

    @Override // defpackage.u12
    public final void c(asf asfVar) {
        View view = this.c;
        int[] iArr = this.f;
        view.getLocationOnScreen(iArr);
        this.d = iArr[1];
    }

    @Override // defpackage.u12
    public final nsf d(nsf nsfVar, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((asf) it.next()).a.c() & 8) != 0) {
                this.c.setTranslationY(og.c(this.e, r0.a.b(), 0));
                break;
            }
        }
        return nsfVar;
    }

    @Override // defpackage.u12
    public final s5c e(asf asfVar, s5c s5cVar) {
        View view = this.c;
        int[] iArr = this.f;
        view.getLocationOnScreen(iArr);
        int i = this.d - iArr[1];
        this.e = i;
        view.setTranslationY(i);
        return s5cVar;
    }
}
