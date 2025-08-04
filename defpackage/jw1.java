package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class jw1 extends View implements x1e {
    public final ArrayList a;
    public List b;
    public int c;
    public float o;
    public mw1 w0;
    public float x0;

    public jw1(Context context) {
        super(context, null);
        this.a = new ArrayList();
        this.b = Collections.emptyList();
        this.c = 0;
        this.o = 0.0533f;
        this.w0 = mw1.g;
        this.x0 = 0.08f;
    }

    @Override // defpackage.x1e
    public final void a(List list, mw1 mw1Var, float f, int i, float f2) {
        this.b = list;
        this.w0 = mw1Var;
        this.o = f;
        this.c = i;
        this.x0 = f2;
        while (true) {
            ArrayList arrayList = this.a;
            if (arrayList.size() >= list.size()) {
                invalidate();
                return;
            }
            arrayList.add(new r1e(getContext()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04ab  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dispatchDraw(android.graphics.Canvas r39) {
        /*
            Method dump skipped, instructions count: 1247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.dispatchDraw(android.graphics.Canvas):void");
    }
}
