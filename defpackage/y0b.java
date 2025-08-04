package defpackage;

import android.view.View;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class y0b extends iu7 {
    public int r;
    public final /* synthetic */ z0b s;

    public y0b(z0b z0bVar) {
        this.s = z0bVar;
    }

    @Override // defpackage.iu7
    public final int C(View view) {
        return view.getHeight();
    }

    @Override // defpackage.iu7
    public final void L(View view, int i, int i2) {
        float f;
        int i3;
        z0b z0bVar = this.s;
        z0bVar.getHalfExpandedViewHelper().a(i2);
        t0b callback = z0bVar.getCallback();
        if (callback == null) {
            return;
        }
        if (z0bVar.x0.a == 2 && z0bVar.getScrollState() == x0b.a) {
            int iE = callback.e();
            if (z0bVar.getStackFromBottom()) {
                int i4 = this.r;
                f = i2 - i4;
                i3 = iE - i4;
            } else {
                int i5 = this.r;
                f = i5 - i2;
                i3 = i5 - iE;
            }
            z0bVar.setBackgroundAlpha(1 - Math.abs(f / i3));
            if (z0bVar.getStackFromBottom() && i2 >= iE) {
                callback.h();
            }
            if (!z0bVar.getStackFromBottom() && i2 <= iE) {
                callback.h();
            }
        }
        callback.m(i2);
    }

    @Override // defpackage.iu7
    public final void M(View view, float f, float f2) {
        x0b scrollState;
        this.r = view.getTop();
        z0b z0bVar = this.s;
        t0b callback = z0bVar.getCallback();
        if (callback == null) {
            return;
        }
        double d = f2;
        if (Math.abs(d) > 200.0d) {
            if (Math.abs(d) < 8000.0d) {
                int iB = callback.b();
                if (iB == 0) {
                    throw null;
                }
                int i = u0b.$EnumSwitchMapping$0[hr1.t(iB)];
                if (i == 1) {
                    scrollState = z0bVar.getStackFromBottom() ? this.r < callback.c() ? f2 > 0.0f ? x0b.b : x0b.c : f2 > 0.0f ? x0b.a : x0b.b : this.r > callback.c() ? f2 < 0.0f ? x0b.b : x0b.c : f2 < 0.0f ? x0b.a : x0b.b;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    scrollState = z0bVar.getScrollState();
                }
            } else {
                scrollState = z0bVar.getStackFromBottom() ? f2 > 0.0f ? x0b.a : x0b.c : f2 < 0.0f ? x0b.a : x0b.c;
            }
        } else if (z0bVar.getStackFromBottom()) {
            if (this.r < callback.c() / 2) {
                scrollState = x0b.c;
            } else {
                scrollState = this.r > ((callback.e() - callback.c()) / 2) + callback.c() ? x0b.a : x0b.b;
            }
        } else if (this.r > callback.c() / 2) {
            scrollState = x0b.c;
        } else {
            scrollState = this.r < ((callback.e() - callback.c()) / 2) + callback.c() ? x0b.a : x0b.b;
        }
        z0bVar.setScrollState(callback.g(z0bVar.getScrollState(), scrollState));
        if (this.r == z0bVar.getScrollStateOffset() && z0bVar.getScrollState() == x0b.a) {
            callback.h();
            z0bVar.setBackgroundAlpha(0.0f);
        } else {
            z0bVar.x0.n(view.getLeft(), z0bVar.getScrollStateOffset());
            callback.l(z0bVar.getScrollState());
            z0bVar.invalidate();
        }
    }

    @Override // defpackage.iu7
    public final boolean c0(View view, int i) {
        z0b z0bVar = this.s;
        t0b callback = z0bVar.getCallback();
        return view == (callback != null ? callback.f() : null) && z0bVar.o;
    }

    @Override // defpackage.iu7
    public final int h(View view, int i) {
        int iE;
        Integer numValueOf;
        int iA;
        z0b z0bVar = this.s;
        Integer numValueOf2 = null;
        if (z0bVar.getStackFromBottom()) {
            t0b callback = z0bVar.getCallback();
            if (callback != null) {
                iE = callback.a();
                numValueOf = Integer.valueOf(iE);
            }
            numValueOf = null;
        } else {
            t0b callback2 = z0bVar.getCallback();
            if (callback2 != null) {
                iE = callback2.e();
                numValueOf = Integer.valueOf(iE);
            }
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        boolean stackFromBottom = z0bVar.getStackFromBottom();
        t0b callback3 = z0bVar.getCallback();
        if (stackFromBottom) {
            if (callback3 != null) {
                iA = callback3.e();
                numValueOf2 = Integer.valueOf(iA);
            }
        } else if (callback3 != null) {
            iA = callback3.a();
            numValueOf2 = Integer.valueOf(iA);
        }
        return gwf.j(i, iIntValue, numValueOf2 != null ? numValueOf2.intValue() : 0);
    }

    @Override // defpackage.iu7
    public final int y(int i) {
        Object kccVar;
        View viewF;
        z0b z0bVar = this.s;
        try {
            t0b callback = z0bVar.getCallback();
            kccVar = (callback == null || (viewF = callback.f()) == null) ? null : Integer.valueOf(z0bVar.indexOfChild(viewF));
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s("PopupLayout", "getOrderedChildIndex fail, issue ONEME-9645", thA);
        }
        Integer num = (Integer) (kccVar instanceof kcc ? null : kccVar);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
