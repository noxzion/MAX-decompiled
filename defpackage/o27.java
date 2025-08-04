package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class o27 extends l6c implements o6c {
    public final n27 B0;
    public int D0;
    public int F0;
    public RecyclerView G0;
    public VelocityTracker I0;
    public ArrayList J0;
    public ArrayList K0;
    public x3a M0;
    public m27 N0;
    public Rect P0;
    public long Q0;
    public float X;
    public float Y;
    public float Z;
    public float o;
    public float w0;
    public float x0;
    public float y0;
    public float z0;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public b7c c = null;
    public int A0 = -1;
    public int C0 = 0;
    public final ArrayList E0 = new ArrayList();
    public final vp6 H0 = new vp6(3, this);
    public View L0 = null;
    public final u51 O0 = new u51(1, this);

    public o27(n27 n27Var) {
        this.B0 = n27Var;
    }

    public static boolean p(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // defpackage.o6c
    public final void b(View view) {
        r(view);
        b7c b7cVarT = this.G0.T(view);
        if (b7cVarT == null) {
            return;
        }
        b7c b7cVar = this.c;
        if (b7cVar != null && b7cVarT == b7cVar) {
            s(null, 0);
            return;
        }
        m(b7cVarT, false);
        if (this.a.remove(b7cVarT.a)) {
            this.B0.a(this.G0, b7cVarT);
        }
    }

    @Override // defpackage.o6c
    public final void d(View view) {
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        rect.setEmpty();
    }

    @Override // defpackage.l6c
    public final void g(Canvas canvas, RecyclerView recyclerView, x6c x6cVar) {
        float f;
        float f2;
        if (this.c != null) {
            float[] fArr = this.b;
            o(fArr);
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        b7c b7cVar = this.c;
        ArrayList arrayList = this.E0;
        int i = this.C0;
        n27 n27Var = this.B0;
        n27Var.getClass();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            k27 k27Var = (k27) arrayList.get(i2);
            float f4 = k27Var.a;
            float f5 = k27Var.c;
            b7c b7cVar2 = k27Var.e;
            if (f4 == f5) {
                k27Var.i = b7cVar2.a.getTranslationX();
            } else {
                k27Var.i = us8.g(f5, f4, k27Var.m, f4);
            }
            float f6 = k27Var.b;
            float f7 = k27Var.d;
            if (f6 == f7) {
                k27Var.j = b7cVar2.a.getTranslationY();
            } else {
                k27Var.j = us8.g(f7, f6, k27Var.m, f6);
            }
            int iSave = canvas.save();
            n27Var.h(canvas, recyclerView, k27Var.e, k27Var.i, k27Var.j, k27Var.f, false);
            canvas.restoreToCount(iSave);
            i2++;
            arrayList = arrayList;
        }
        if (b7cVar != null) {
            int iSave2 = canvas.save();
            n27Var.h(canvas, recyclerView, b7cVar, f, f2, i, true);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // defpackage.l6c
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            o(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        b7c b7cVar = this.c;
        ArrayList arrayList = this.E0;
        this.B0.getClass();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k27 k27Var = (k27) arrayList.get(i);
            int iSave = canvas.save();
            View view = k27Var.e.a;
            canvas.restoreToCount(iSave);
        }
        if (b7cVar != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i2 = size - 1; i2 >= 0; i2--) {
            k27 k27Var2 = (k27) arrayList.get(i2);
            boolean z2 = k27Var2.l;
            if (z2 && !k27Var2.h) {
                arrayList.remove(i2);
            } else if (!z2) {
                z = true;
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    public final void i(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.G0;
        if (recyclerView2 == recyclerView) {
            return;
        }
        u51 u51Var = this.O0;
        if (recyclerView2 != null) {
            recyclerView2.p0(this);
            this.G0.r0(u51Var);
            this.G0.q0(this);
            ArrayList arrayList = this.E0;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                k27 k27Var = (k27) arrayList.get(0);
                k27Var.g.cancel();
                this.B0.a(this.G0, k27Var.e);
            }
            arrayList.clear();
            this.L0 = null;
            VelocityTracker velocityTracker = this.I0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.I0 = null;
            }
            m27 m27Var = this.N0;
            if (m27Var != null) {
                m27Var.a = false;
                this.N0 = null;
            }
            if (this.M0 != null) {
                this.M0 = null;
            }
        }
        this.G0 = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.Y = resources.getDimension(umb.item_touch_helper_swipe_escape_velocity);
            this.Z = resources.getDimension(umb.item_touch_helper_swipe_escape_max_velocity);
            this.F0 = ViewConfiguration.get(this.G0.getContext()).getScaledTouchSlop();
            this.G0.j(this);
            this.G0.l(u51Var);
            this.G0.k(this);
            this.N0 = new m27(this);
            this.M0 = new x3a(this.G0.getContext(), this.N0);
        }
    }

    public final int j(b7c b7cVar, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.w0 > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.I0;
        n27 n27Var = this.B0;
        if (velocityTracker != null && this.A0 > -1) {
            float f = this.Z;
            n27Var.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.I0.getXVelocity(this.A0);
            float yVelocity = this.I0.getYVelocity(this.A0);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && fAbs >= n27Var.d(this.Y) && fAbs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float fE = n27Var.e() * this.G0.getWidth();
        if ((i & i2) == 0 || Math.abs(this.w0) <= fE) {
            return 0;
        }
        return i2;
    }

    public final void k(int i, int i2, MotionEvent motionEvent) {
        View viewN;
        if (this.c == null && i == 2 && this.C0 != 2) {
            n27 n27Var = this.B0;
            if (n27Var.g() && this.G0.getScrollState() != 1) {
                a layoutManager = this.G0.getLayoutManager();
                int i3 = this.A0;
                b7c b7cVarT = null;
                if (i3 != -1) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                    float x = motionEvent.getX(iFindPointerIndex) - this.o;
                    float y = motionEvent.getY(iFindPointerIndex) - this.X;
                    float fAbs = Math.abs(x);
                    float fAbs2 = Math.abs(y);
                    float f = this.F0;
                    if ((fAbs >= f || fAbs2 >= f) && ((fAbs <= fAbs2 || !layoutManager.e()) && ((fAbs2 <= fAbs || !layoutManager.f()) && (viewN = n(motionEvent)) != null))) {
                        b7cVarT = this.G0.T(viewN);
                    }
                }
                if (b7cVarT == null) {
                    return;
                }
                RecyclerView recyclerView = this.G0;
                int i4 = n27Var.b;
                int i5 = n27Var.c;
                int i6 = (i5 << 16) | (i4 << 8) | i4 | i5;
                WeakHashMap weakHashMap = eaf.a;
                int iB = (n27.b(i6, recyclerView.getLayoutDirection()) & 65280) >> 8;
                if (iB == 0) {
                    return;
                }
                float x2 = motionEvent.getX(i2);
                float y2 = motionEvent.getY(i2);
                float f2 = x2 - this.o;
                float f3 = y2 - this.X;
                float fAbs3 = Math.abs(f2);
                float fAbs4 = Math.abs(f3);
                float f4 = this.F0;
                if (fAbs3 >= f4 || fAbs4 >= f4) {
                    if (fAbs3 > fAbs4) {
                        if (f2 < 0.0f && (iB & 4) == 0) {
                            return;
                        }
                        if (f2 > 0.0f && (iB & 8) == 0) {
                            return;
                        }
                    } else {
                        if (f3 < 0.0f && (iB & 1) == 0) {
                            return;
                        }
                        if (f3 > 0.0f && (iB & 2) == 0) {
                            return;
                        }
                    }
                    this.x0 = 0.0f;
                    this.w0 = 0.0f;
                    this.A0 = motionEvent.getPointerId(0);
                    s(b7cVarT, 1);
                }
            }
        }
    }

    public final int l(b7c b7cVar, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.x0 > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.I0;
        n27 n27Var = this.B0;
        if (velocityTracker != null && this.A0 > -1) {
            float f = this.Z;
            n27Var.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.I0.getXVelocity(this.A0);
            float yVelocity = this.I0.getYVelocity(this.A0);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && fAbs >= n27Var.d(this.Y) && fAbs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float fE = n27Var.e() * this.G0.getHeight();
        if ((i & i2) == 0 || Math.abs(this.x0) <= fE) {
            return 0;
        }
        return i2;
    }

    public final void m(b7c b7cVar, boolean z) {
        ArrayList arrayList = this.E0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            k27 k27Var = (k27) arrayList.get(size);
            if (k27Var.e == b7cVar) {
                k27Var.k |= z;
                if (!k27Var.l) {
                    k27Var.g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View n(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        b7c b7cVar = this.c;
        if (b7cVar != null) {
            float f = this.y0 + this.w0;
            float f2 = this.z0 + this.x0;
            View view = b7cVar.a;
            if (p(view, x, y, f, f2)) {
                return view;
            }
        }
        ArrayList arrayList = this.E0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            k27 k27Var = (k27) arrayList.get(size);
            View view2 = k27Var.e.a;
            if (p(view2, x, y, k27Var.i, k27Var.j)) {
                return view2;
            }
        }
        return this.G0.H(x, y);
    }

    public final void o(float[] fArr) {
        if ((this.D0 & 12) != 0) {
            fArr[0] = (this.y0 + this.w0) - this.c.a.getLeft();
        } else {
            fArr[0] = this.c.a.getTranslationX();
        }
        if ((this.D0 & 3) != 0) {
            fArr[1] = (this.z0 + this.x0) - this.c.a.getTop();
        } else {
            fArr[1] = this.c.a.getTranslationY();
        }
    }

    public final void q(b7c b7cVar) {
        int i;
        int i2;
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int left;
        int iAbs3;
        int iAbs4;
        a aVar;
        int i3;
        int i4;
        int i5;
        char c;
        if (!this.G0.isLayoutRequested() && this.C0 == 2) {
            n27 n27Var = this.B0;
            n27Var.getClass();
            int i6 = (int) (this.y0 + this.w0);
            int i7 = (int) (this.z0 + this.x0);
            float fAbs = Math.abs(i7 - b7cVar.a.getTop());
            View view = b7cVar.a;
            if (fAbs >= view.getHeight() * 0.5f || Math.abs(i6 - view.getLeft()) >= view.getWidth() * 0.5f) {
                ArrayList arrayList = this.J0;
                if (arrayList == null) {
                    this.J0 = new ArrayList();
                    this.K0 = new ArrayList();
                } else {
                    arrayList.clear();
                    this.K0.clear();
                }
                int iRound = Math.round(this.y0 + this.w0);
                int iRound2 = Math.round(this.z0 + this.x0);
                int width = view.getWidth() + iRound;
                int height = view.getHeight() + iRound2;
                int i8 = (iRound + width) / 2;
                int i9 = (iRound2 + height) / 2;
                a layoutManager = this.G0.getLayoutManager();
                int iW = layoutManager.w();
                int i10 = 0;
                while (i10 < iW) {
                    View viewV = layoutManager.v(i10);
                    if (viewV == view) {
                        i3 = iRound;
                        i4 = iRound2;
                        i5 = width;
                        aVar = layoutManager;
                    } else {
                        aVar = layoutManager;
                        if (viewV.getBottom() < iRound2 || viewV.getTop() > height || viewV.getRight() < iRound || viewV.getLeft() > width) {
                            i3 = iRound;
                            i4 = iRound2;
                            i5 = width;
                        } else {
                            b7c b7cVarT = this.G0.T(viewV);
                            c = 2;
                            int iAbs5 = Math.abs(i8 - ((viewV.getRight() + viewV.getLeft()) / 2));
                            int iAbs6 = Math.abs(i9 - ((viewV.getBottom() + viewV.getTop()) / 2));
                            int i11 = (iAbs6 * iAbs6) + (iAbs5 * iAbs5);
                            i3 = iRound;
                            int size = this.J0.size();
                            i4 = iRound2;
                            i5 = width;
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < size) {
                                int i14 = size;
                                if (i11 <= ((Integer) this.K0.get(i12)).intValue()) {
                                    break;
                                }
                                i13++;
                                i12++;
                                size = i14;
                            }
                            this.J0.add(i13, b7cVarT);
                            this.K0.add(i13, Integer.valueOf(i11));
                            i10++;
                            layoutManager = aVar;
                            iRound = i3;
                            iRound2 = i4;
                            width = i5;
                        }
                    }
                    c = 2;
                    i10++;
                    layoutManager = aVar;
                    iRound = i3;
                    iRound2 = i4;
                    width = i5;
                }
                ArrayList arrayList2 = this.J0;
                if (arrayList2.size() == 0) {
                    return;
                }
                int width2 = view.getWidth() + i6;
                int height2 = view.getHeight() + i7;
                int left2 = i6 - view.getLeft();
                int top2 = i7 - view.getTop();
                int size2 = arrayList2.size();
                b7c b7cVar2 = null;
                int i15 = -1;
                int i16 = 0;
                while (i16 < size2) {
                    b7c b7cVar3 = (b7c) arrayList2.get(i16);
                    ArrayList arrayList3 = arrayList2;
                    if (left2 > 0) {
                        int right = b7cVar3.a.getRight() - width2;
                        i = width2;
                        if (right < 0) {
                            i2 = size2;
                            if (b7cVar3.a.getRight() > view.getRight() && (iAbs4 = Math.abs(right)) > i15) {
                                i15 = iAbs4;
                                b7cVar2 = b7cVar3;
                            }
                        }
                        if (left2 < 0 && (left = b7cVar3.a.getLeft() - i6) > 0 && b7cVar3.a.getLeft() < view.getLeft() && (iAbs3 = Math.abs(left)) > i15) {
                            i15 = iAbs3;
                            b7cVar2 = b7cVar3;
                        }
                        if (top2 < 0 && (top = b7cVar3.a.getTop() - i7) > 0 && b7cVar3.a.getTop() < view.getTop() && (iAbs2 = Math.abs(top)) > i15) {
                            i15 = iAbs2;
                            b7cVar2 = b7cVar3;
                        }
                        if (top2 <= 0 && (bottom = b7cVar3.a.getBottom() - height2) < 0 && b7cVar3.a.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i15) {
                            i15 = iAbs;
                            b7cVar2 = b7cVar3;
                        }
                        i16++;
                        arrayList2 = arrayList3;
                        width2 = i;
                        size2 = i2;
                    } else {
                        i = width2;
                    }
                    i2 = size2;
                    if (left2 < 0) {
                        i15 = iAbs3;
                        b7cVar2 = b7cVar3;
                    }
                    if (top2 < 0) {
                        i15 = iAbs2;
                        b7cVar2 = b7cVar3;
                    }
                    if (top2 <= 0) {
                    }
                    i16++;
                    arrayList2 = arrayList3;
                    width2 = i;
                    size2 = i2;
                }
                if (b7cVar2 == null) {
                    this.J0.clear();
                    this.K0.clear();
                    return;
                }
                int iG = b7cVar2.g();
                b7cVar.g();
                if (n27Var.i(b7cVar, b7cVar2)) {
                    RecyclerView recyclerView = this.G0;
                    a layoutManager2 = recyclerView.getLayoutManager();
                    boolean z = layoutManager2 instanceof LinearLayoutManager;
                    View view2 = b7cVar2.a;
                    if (!z) {
                        if (layoutManager2.e()) {
                            if (a.B(view2) <= recyclerView.getPaddingLeft()) {
                                recyclerView.x0(iG);
                            }
                            if (a.E(view2) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                                recyclerView.x0(iG);
                            }
                        }
                        if (layoutManager2.f()) {
                            if (a.F(view2) <= recyclerView.getPaddingTop()) {
                                recyclerView.x0(iG);
                            }
                            if (a.z(view2) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                                recyclerView.x0(iG);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
                    linearLayoutManager.c("Cannot drop a view during a scroll or layout calculation");
                    linearLayoutManager.R0();
                    linearLayoutManager.l1();
                    int iM = a.M(view);
                    int iM2 = a.M(view2);
                    char c2 = iM < iM2 ? (char) 1 : (char) 65535;
                    if (linearLayoutManager.u) {
                        if (c2 == 1) {
                            linearLayoutManager.n1(iM2, linearLayoutManager.r.h() - (linearLayoutManager.r.d(view) + linearLayoutManager.r.f(view2)));
                            return;
                        } else {
                            linearLayoutManager.n1(iM2, linearLayoutManager.r.h() - linearLayoutManager.r.c(view2));
                            return;
                        }
                    }
                    if (c2 == 65535) {
                        linearLayoutManager.n1(iM2, linearLayoutManager.r.f(view2));
                    } else {
                        linearLayoutManager.n1(iM2, linearLayoutManager.r.c(view2) - linearLayoutManager.r.d(view));
                    }
                }
            }
        }
    }

    public final void r(View view) {
        if (view == this.L0) {
            this.L0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(defpackage.b7c r23, int r24) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o27.s(b7c, int):void");
    }

    public final void t(b7c b7cVar) {
        n27 n27Var = this.B0;
        RecyclerView recyclerView = this.G0;
        int i = n27Var.b;
        int i2 = n27Var.c;
        int i3 = i | i2;
        int i4 = (i2 << 16) | (i << 8) | i3;
        WeakHashMap weakHashMap = eaf.a;
        if ((n27.b(i4, recyclerView.getLayoutDirection()) & 16711680) == 0 || b7cVar.a.getParent() != this.G0) {
            return;
        }
        VelocityTracker velocityTracker = this.I0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.I0 = VelocityTracker.obtain();
        this.x0 = 0.0f;
        this.w0 = 0.0f;
        s(b7cVar, 2);
    }

    public final void u(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.o;
        this.w0 = f;
        this.x0 = y - this.X;
        if ((i & 4) == 0) {
            this.w0 = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.w0 = Math.min(0.0f, this.w0);
        }
        if ((i & 1) == 0) {
            this.x0 = Math.max(0.0f, this.x0);
        }
        if ((i & 2) == 0) {
            this.x0 = Math.min(0.0f, this.x0);
        }
    }
}
