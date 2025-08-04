package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class vi2 extends l6c {
    public final /* synthetic */ int a;
    public final int b;
    public final int c;

    public vi2(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = a24.X(24 * dh4.c().getDisplayMetrics().density);
                this.c = a24.X(16 * dh4.c().getDisplayMetrics().density);
                break;
            default:
                this.b = a24.X(24 * dh4.c().getDisplayMetrics().density);
                this.c = a24.X(16 * dh4.c().getDisplayMetrics().density);
                break;
        }
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        switch (this.a) {
            case 0:
                recyclerView.getClass();
                int iR = RecyclerView.R(view);
                f6c adapter = recyclerView.getAdapter();
                g7d g7dVar = adapter instanceof g7d ? (g7d) adapter : null;
                if (g7dVar != null && iR >= 0 && iR < g7dVar.j()) {
                    e7d e7dVar = (e7d) ((pg7) g7dVar.C(iR));
                    e7d e7dVar2 = (e7d) g7dVar.G(iR + 1);
                    rect.top = iR == 0 ? this.b : 0;
                    rect.bottom = (e7dVar2 == null || e7dVar.u() != e7dVar2.u()) ? this.c : 0;
                    break;
                }
                break;
            case 1:
                recyclerView.getClass();
                int iR2 = RecyclerView.R(view);
                f6c adapter2 = recyclerView.getAdapter();
                g7d g7dVar2 = adapter2 instanceof g7d ? (g7d) adapter2 : null;
                if (g7dVar2 != null && iR2 >= 0 && iR2 < g7dVar2.j()) {
                    rect.top = iR2 == 0 ? this.b : this.c;
                    break;
                }
                break;
            case 2:
                int i = this.b;
                rect.top = i;
                rect.bottom = i;
                if (x6cVar.b() != 1) {
                    recyclerView.getClass();
                    int iR3 = RecyclerView.R(view);
                    int iB = x6cVar.b() - 1;
                    int i2 = this.c;
                    if (iR3 != iB) {
                        if (RecyclerView.R(view) != 0) {
                            int i3 = i2 / 2;
                            rect.left = i3;
                            rect.right = i3;
                            break;
                        } else {
                            rect.left = i;
                            rect.right = i2 / 2;
                            break;
                        }
                    } else {
                        rect.left = i2 / 2;
                        rect.right = i;
                        break;
                    }
                } else {
                    rect.left = i;
                    rect.right = i;
                    break;
                }
            case 3:
                recyclerView.getClass();
                int iR4 = RecyclerView.R(view);
                int i4 = this.b;
                int iMax = iR4 % ((int) Math.max(1.0d, i4));
                int iMax2 = (int) Math.max(1.0d, i4);
                int i5 = this.c;
                rect.left = (iMax * i5) / iMax2;
                rect.right = i5 - (((iMax + 1) * i5) / iMax2);
                if (iR4 >= iMax2) {
                    rect.top = i5;
                    break;
                }
                break;
            case 4:
                int i6 = this.c;
                rect.left = i6;
                rect.right = i6;
                rect.top = this.b;
                break;
            case 5:
                recyclerView.getClass();
                int iR5 = RecyclerView.R(view);
                int i7 = this.b;
                if (iR5 == 0) {
                    rect.right = i7 / 2;
                } else if (iR5 == x6cVar.b() - 1) {
                    rect.left = i7 / 2;
                } else {
                    int i8 = i7 / 2;
                    rect.left = i8;
                    rect.right = i8;
                }
                int i9 = this.c;
                rect.top = i9;
                rect.bottom = i9;
                break;
            default:
                recyclerView.getClass();
                int iR6 = RecyclerView.R(view);
                int iB2 = x6cVar.b() - 1;
                int i10 = this.c;
                int i11 = this.b;
                if (iR6 != iB2) {
                    if (RecyclerView.R(view) != 0) {
                        rect.top = i11;
                        rect.bottom = i11;
                        break;
                    } else {
                        rect.top = i10;
                        rect.bottom = i11;
                        break;
                    }
                } else {
                    rect.top = i11;
                    rect.bottom = i10;
                    break;
                }
        }
    }

    public /* synthetic */ vi2(int i, int i2, int i3) {
        this.a = i3;
        this.b = i;
        this.c = i2;
    }
}
