package one.me.messages.list.ui.recycler;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.b7c;
import defpackage.dh4;
import defpackage.ht8;
import defpackage.hw8;
import defpackage.iw8;
import defpackage.kc9;
import defpackage.mlc;
import defpackage.px9;
import defpackage.x62;
import defpackage.x6c;
import defpackage.z65;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lone/me/messages/list/ui/recycler/MessagesLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "hw8", "iw8", "message-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class MessagesLayoutManager extends LinearLayoutManager {
    public final float E;
    public boolean F;
    public RecyclerView G;
    public final Rect H;
    public final kc9 I;

    public MessagesLayoutManager() {
        super(1, false);
        this.E = 2.0f;
        this.H = new Rect();
        int i = mlc.a;
        this.I = new kc9();
        p1(true);
        this.h = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void I0(RecyclerView recyclerView, int i) {
        int iW0 = W0();
        int iY0 = Y0();
        if (iW0 == -1 || iY0 == -1) {
            y0(i);
            return;
        }
        boolean z = true;
        if (iW0 > i || i > iY0) {
            int i2 = (iY0 + iW0) / 2 <= i ? 1 : -1;
            if (i >= iW0) {
                iW0 = iY0;
            }
            if (Math.abs(iW0 - i) > 10) {
                n1(i, a24.X(i2 * this.E * recyclerView.getHeight()));
            }
        }
        Context context = recyclerView.getContext();
        int iW02 = W0();
        boolean z2 = iW02 == Y0();
        boolean z3 = G() - 1 == i;
        boolean z4 = iW02 == i;
        if ((!z2 || !z3 || !z4) && !this.F) {
            z = false;
        }
        J0(new hw8(i, context, z));
    }

    @Override // androidx.recyclerview.widget.a
    public final void S(View view, int i, int i2, int i3, int i4) {
        b7c b7cVarT;
        RecyclerView recyclerView = this.G;
        if (recyclerView == null || (b7cVarT = recyclerView.T(view)) == null) {
            return;
        }
        boolean z = b7cVarT instanceof x62;
        if (!ht8.a(b7cVarT.Y, 0) && !z) {
            super.S(view, i, i2, i3, i4);
            return;
        }
        int i5 = i3 - i;
        int width = ((recyclerView.getWidth() - i5) / 2) + recyclerView.getLeft();
        super.S(view, width, i2, width + i5, i4);
    }

    @Override // androidx.recyclerview.widget.a
    public final void W(RecyclerView recyclerView) {
        this.G = recyclerView;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void X(RecyclerView recyclerView) {
        this.G = null;
        this.H.setEmpty();
    }

    @Override // androidx.recyclerview.widget.a
    public final void d0(int i, int i2) {
        kc9 kc9Var = this.I;
        Object[] objArr = kc9Var.b;
        long[] jArr = kc9Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        ((iw8) objArr[(i3 << 3) + i5]).a();
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void e0() {
        kc9 kc9Var = this.I;
        Object[] objArr = kc9Var.b;
        long[] jArr = kc9Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        ((iw8) objArr[(i << 3) + i3]).a();
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void f0(int i, int i2) {
        kc9 kc9Var = this.I;
        Object[] objArr = kc9Var.b;
        long[] jArr = kc9Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        ((iw8) objArr[(i3 << 3) + i5]).a();
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void g0(int i, int i2) {
        kc9 kc9Var = this.I;
        Object[] objArr = kc9Var.b;
        long[] jArr = kc9Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        ((iw8) objArr[(i3 << 3) + i5]).a();
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void h0(int i) {
        kc9 kc9Var = this.I;
        Object[] objArr = kc9Var.b;
        long[] jArr = kc9Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        ((iw8) objArr[(i2 << 3) + i4]).a();
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.a
    public final void i0(RecyclerView recyclerView, int i, int i2) {
        h0(i);
        kc9 kc9Var = this.I;
        Object[] objArr = kc9Var.b;
        long[] jArr = kc9Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        ((iw8) objArr[(i3 << 3) + i5]).a();
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void k0(x6c x6cVar) {
        super.k0(x6cVar);
        if (W0() == -1 || Y0() == -1) {
            return;
        }
        kc9 kc9Var = this.I;
        Object[] objArr = kc9Var.b;
        long[] jArr = kc9Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        ((iw8) objArr[(i << 3) + i3]).b();
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t1(defpackage.iw8 r15) {
        /*
            r14 = this;
            kc9 r14 = r14.I
            java.lang.Object[] r0 = r14.b
            long[] r1 = r14.a
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L55
            r3 = 0
            r4 = r3
        Ld:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L50
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L4e
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4a
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            iw8 r11 = (defpackage.iw8) r11
            java.lang.String r11 = r11.getTag()
            java.lang.String r12 = r15.getTag()
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L4a
            r14.g(r10)
        L4a:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L4e:
            if (r7 != r8) goto L55
        L50:
            if (r4 == r2) goto L55
            int r4 = r4 + 1
            goto Ld
        L55:
            r14.a(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.messages.list.ui.recycler.MessagesLayoutManager.t1(iw8):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.a
    public final void y0(int i) {
        View viewR = r(i);
        if (viewR != null) {
            if (!this.F) {
                n1(i, a24.X(30 * dh4.c().getDisplayMetrics().density));
                return;
            }
            Rect rect = this.H;
            RecyclerView.V(rect, viewR);
            RecyclerView recyclerView = this.G;
            int height = (recyclerView != null ? recyclerView.getHeight() : 0) - rect.height();
            n1(i, height >= 0 ? height : 0);
            return;
        }
        super.y0(i);
        RecyclerView recyclerView2 = this.G;
        if (recyclerView2 != null) {
            px9 px9Var = new px9(recyclerView2, true, new z65(i, 2, this));
            ViewTreeObserver viewTreeObserver = recyclerView2.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnPreDrawListener(px9Var);
            }
            recyclerView2.addOnAttachStateChangeListener(px9Var);
        }
    }
}
