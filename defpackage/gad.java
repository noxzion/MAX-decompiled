package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class gad extends mad {
    public final /* synthetic */ List c;
    public final /* synthetic */ Matrix d;

    public gad(ArrayList arrayList, Matrix matrix) {
        this.c = arrayList;
        this.d = matrix;
    }

    @Override // defpackage.mad
    public final void a(Matrix matrix, cad cadVar, int i, Canvas canvas) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((mad) it.next()).a(this.d, cadVar, i, canvas);
        }
    }
}
