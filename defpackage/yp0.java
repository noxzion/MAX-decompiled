package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class yp0 extends iu7 {
    public final /* synthetic */ int r;
    public final /* synthetic */ Object s;

    public /* synthetic */ yp0(int i, Object obj) {
        this.r = i;
        this.s = obj;
    }

    @Override // defpackage.iu7
    public int B(View view) {
        switch (this.r) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.s;
                return sideSheetBehavior.l + sideSheetBehavior.o;
            case 2:
                return view.getWidth();
            default:
                return super.B(view);
        }
    }

    @Override // defpackage.iu7
    public int C(View view) {
        switch (this.r) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.s;
                return bottomSheetBehavior.I ? bottomSheetBehavior.T : bottomSheetBehavior.G;
            default:
                return super.C(view);
        }
    }

    @Override // defpackage.iu7
    public void K(int i) {
        switch (this.r) {
            case 0:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.s;
                    if (bottomSheetBehavior.K) {
                        bottomSheetBehavior.L(1);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.s;
                    if (sideSheetBehavior.g) {
                        sideSheetBehavior.y(1);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.iu7
    public final void L(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object obj = this.s;
        switch (this.r) {
            case 0:
                ((BottomSheetBehavior) obj).A(i2);
                return;
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                WeakReference weakReference = sideSheetBehavior.q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.a.h0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.v;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.a.g(i);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    hr1.r(it.next());
                    throw null;
                }
                return;
            default:
                b7e b7eVar = (b7e) obj;
                if (i <= (-b7eVar.getWidth()) || i >= b7eVar.getWidth()) {
                    b7eVar.b = true;
                    a7e callback = b7eVar.getCallback();
                    if (callback != null) {
                        Handler handler = nba.a;
                        nba.b((kba) ((k40) ((j8e) callback).a).w0, jba.b);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0120  */
    @Override // defpackage.iu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M(android.view.View r5, float r6, float r7) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp0.M(android.view.View, float, float):void");
    }

    @Override // defpackage.iu7
    public final boolean c0(View view, int i) {
        WeakReference weakReference;
        switch (this.r) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.s;
                int i2 = bottomSheetBehavior.L;
                if (i2 != 1 && !bottomSheetBehavior.b0) {
                    if (i2 == 3 && bottomSheetBehavior.Z == i) {
                        WeakReference weakReference2 = bottomSheetBehavior.V;
                        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
                        if (view2 != null && view2.canScrollVertically(-1)) {
                        }
                    }
                    System.currentTimeMillis();
                    WeakReference weakReference3 = bottomSheetBehavior.U;
                    if (weakReference3 != null && weakReference3.get() == view) {
                        break;
                    }
                }
                break;
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.s;
                if (sideSheetBehavior.h != 1 && (weakReference = sideSheetBehavior.p) != null && weakReference.get() == view) {
                    break;
                }
                break;
            default:
                b7e b7eVar = (b7e) this.s;
                a7e callback = b7eVar.getCallback();
                if (view != (callback != null ? (hca) ((j8e) callback).c : null) || b7eVar.b) {
                }
                break;
        }
        return true;
    }

    @Override // defpackage.iu7
    public final int g(View view, int i) {
        switch (this.r) {
            case 0:
                return view.getLeft();
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.s;
                return xy6.j(i, sideSheetBehavior.a.I(), sideSheetBehavior.a.H());
            default:
                return gwf.j(i, -2147483647, Integer.MAX_VALUE);
        }
    }

    @Override // defpackage.iu7
    public int h(View view, int i) {
        switch (this.r) {
            case 0:
                return xy6.j(i, ((BottomSheetBehavior) this.s).E(), C(view));
            case 1:
                return view.getTop();
            default:
                return super.h(view, i);
        }
    }
}
