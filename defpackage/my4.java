package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;
import one.me.sdk.gallery.MediaGalleryWidget;

/* loaded from: classes2.dex */
public final class my4 extends r6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ my4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.r6c
    public void a(RecyclerView recyclerView, int i) {
        switch (this.a) {
            case 0:
                Iterator it = ((ty4) this.b).d2.iterator();
                while (it.hasNext()) {
                    ((r6c) it.next()).a(recyclerView, i);
                }
                break;
        }
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                Iterator it = ((ty4) obj).d2.iterator();
                while (it.hasNext()) {
                    ((r6c) it.next()).b(recyclerView, i, i2);
                }
                break;
            case 1:
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                s85 s85Var = (s85) obj;
                int iComputeVerticalScrollRange = s85Var.H0.computeVerticalScrollRange();
                int i3 = s85Var.G0;
                int i4 = iComputeVerticalScrollRange - i3;
                int i5 = s85Var.a;
                s85Var.I0 = i4 > 0 && i3 >= i5;
                int iComputeHorizontalScrollRange = s85Var.H0.computeHorizontalScrollRange();
                int i6 = s85Var.F0;
                boolean z = iComputeHorizontalScrollRange - i6 > 0 && i6 >= i5;
                s85Var.J0 = z;
                boolean z2 = s85Var.I0;
                if (!z2 && !z) {
                    if (s85Var.K0 != 0) {
                        s85Var.l(0);
                        break;
                    }
                } else {
                    if (z2) {
                        float f = i3;
                        s85Var.A0 = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
                        s85Var.z0 = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
                    }
                    if (s85Var.J0) {
                        float f2 = i6;
                        s85Var.D0 = (int) ((((f2 / 2.0f) + iComputeHorizontalScrollOffset) * f2) / iComputeHorizontalScrollRange);
                        s85Var.C0 = Math.min(i6, (i6 * i6) / iComputeHorizontalScrollRange);
                    }
                    int i7 = s85Var.K0;
                    if (i7 == 0 || i7 == 1) {
                        s85Var.l(1);
                        break;
                    }
                }
                break;
            case 2:
                if (i != 0 || i2 != 0) {
                    taf.o(((u68) ((KeyboardStickersWidget) obj).b.getValue()).X, q68.a);
                    break;
                }
            default:
                k77[] k77VarArr = MediaGalleryWidget.Z;
                f56 f56VarM0 = ((MediaGalleryWidget) obj).m0();
                f56VarM0.getClass();
                taf.o(f56VarM0.c, new d56(-recyclerView.computeVerticalScrollOffset()));
                break;
        }
    }
}
