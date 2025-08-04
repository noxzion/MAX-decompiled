package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class s4b {
    public final int a;
    public final Rect b;
    public final int c;
    public final int d;
    public final Matrix e;
    public final xac f;
    public final String g;
    public final ch7 i;
    public int j = -1;
    public final ArrayList h = new ArrayList();

    public s4b(nw1 nw1Var, Rect rect, int i, int i2, Matrix matrix, xac xacVar, vn1 vn1Var, int i3) {
        this.a = i3;
        this.d = i2;
        this.c = i;
        this.b = rect;
        this.e = matrix;
        this.f = xacVar;
        this.g = String.valueOf(nw1Var.hashCode());
        List<xw1> list = nw1Var.a;
        Objects.requireNonNull(list);
        for (xw1 xw1Var : list) {
            ArrayList arrayList = this.h;
            xw1Var.getClass();
            arrayList.add(0);
        }
        this.i = vn1Var;
    }
}
