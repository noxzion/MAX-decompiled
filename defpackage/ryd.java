package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class ryd extends l6c {
    public final RecyclerView X;
    public final f6c b;
    public final syd c;
    public final l83 o;
    public pyd y0;
    public final SparseBooleanArray a = new SparseBooleanArray();
    public final boolean Y = true;
    public final Rect Z = new Rect();
    public final Rect w0 = new Rect();
    public final x3a x0 = new x3a(16);
    public final AtomicBoolean z0 = new AtomicBoolean(true);
    public final oyd A0 = new oyd(this, 0);

    public ryd(RecyclerView recyclerView, f6c f6cVar, syd sydVar) {
        this.b = f6cVar;
        boolean z = f6cVar instanceof syd;
        this.c = sydVar;
        l83 l83Var = new l83();
        l83Var.d = new SparseArray();
        l83Var.e = new SparseArray();
        l83Var.f = new SparseArray();
        l83Var.a = recyclerView;
        l83Var.b = f6cVar;
        l83Var.c = sydVar;
        h6c nydVar = new nyd(l83Var, 0, recyclerView);
        f6cVar.z(nydVar);
        l83Var.g = nydVar;
        this.o = l83Var;
        this.X = recyclerView;
        pyd pydVar = new pyd(this, recyclerView, 0);
        f6cVar.z(pydVar);
        this.y0 = pydVar;
    }

    public static final void i(ryd rydVar) {
        rydVar.a.clear();
        if (rydVar.z0.compareAndSet(true, false)) {
            oyd oydVar = rydVar.A0;
            RecyclerView recyclerView = rydVar.X;
            z3d.L(recyclerView, oydVar);
            recyclerView.post(new oyd(rydVar, 1));
        }
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        recyclerView.getClass();
        int iR = RecyclerView.R(view);
        boolean zK = k(iR);
        x3a x3aVar = this.x0;
        if (zK) {
            l83 l83Var = this.o;
            if (l83Var.n(iR) != null) {
                myd mydVarO = l83Var.o(iR);
                int i = mydVarO.c;
                if (i < 0) {
                    rect.top -= i;
                }
                rect.top = mydVarO.a.getMeasuredHeight() + rect.top;
                x3aVar.E(rect, view, recyclerView);
                return;
            }
        }
        x3aVar.E(rect, view, recyclerView);
    }

    @Override // defpackage.l6c
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        f6c f6cVar = this.b;
        int iJ = f6cVar.j();
        if (childCount <= 0 || iJ <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            if (!(i < recyclerView.getChildCount())) {
                return;
            }
            int i2 = i + 1;
            View childAt = recyclerView.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            int iR = RecyclerView.R(childAt);
            if (iR != -1) {
                l83 l83Var = this.o;
                if (l83Var.n(iR) == null) {
                    continue;
                } else {
                    boolean zK = k(iR);
                    x3a x3aVar = this.x0;
                    Rect rect = this.Z;
                    x3aVar.w(rect, childAt, iR);
                    boolean z = rect.top <= 0 && rect.bottom > 0;
                    if (zK || z) {
                        myd mydVarO = l83Var.o(iR);
                        boolean z2 = z && this.Y;
                        int measuredHeight = l83Var.o(iR).a.getMeasuredHeight();
                        x3aVar.w(rect, childAt, iR);
                        Rect rect2 = this.w0;
                        x3aVar.x(rect2, childAt, iR);
                        if (z2) {
                            if (iR >= f6cVar.j() - 1 || !k(iR + 1)) {
                                this.c.getClass();
                                if (!zK || rect2.top < 0) {
                                    rect2.offsetTo(rect2.left, 0);
                                }
                            } else {
                                int i3 = rect.bottom;
                                if (measuredHeight > i3) {
                                    rect2.offsetTo(rect2.left, i3 - measuredHeight);
                                } else {
                                    rect2.offsetTo(rect2.left, 0);
                                }
                            }
                        }
                        float f = rect2.top;
                        int iSave = canvas.save();
                        canvas.translate(0.0f, f);
                        try {
                            View view = mydVarO.a;
                            if (xy6.w(view)) {
                                canvas.translate((canvas.getWidth() - view.getMeasuredWidth()) - mydVarO.b, 0.0f);
                            } else {
                                canvas.translate(mydVarO.b, 0.0f);
                            }
                            view.draw(canvas);
                        } finally {
                            canvas.restoreToCount(iSave);
                        }
                    }
                }
            }
            i = i2;
        }
    }

    public final void j() {
        l83 l83Var = this.o;
        ((SparseArray) l83Var.e).clear();
        ((SparseArray) l83Var.d).clear();
        ((SparseArray) l83Var.f).clear();
    }

    public final boolean k(int i) {
        Object objN;
        SparseBooleanArray sparseBooleanArray = this.a;
        if (sparseBooleanArray.indexOfKey(i) >= 0) {
            return sparseBooleanArray.get(i);
        }
        l83 l83Var = this.o;
        Object objN2 = l83Var.n(i);
        boolean z = false;
        if (objN2 != null && (i <= 0 || (objN = l83Var.n(i - 1)) == null || !objN2.equals(objN))) {
            z = true;
        }
        sparseBooleanArray.put(i, z);
        return z;
    }
}
