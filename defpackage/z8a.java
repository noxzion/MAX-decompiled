package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class z8a extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ a9a o;

    /* JADX WARN: Illegal instructions before constructor call */
    public z8a(a9a a9aVar, int i) {
        this.c = i;
        switch (i) {
            case 1:
                x8a x8aVar = x8a.a;
                this.o = a9aVar;
                super(9, x8aVar);
                break;
            default:
                r8a r8aVar = r8a.a;
                this.o = a9aVar;
                super(9, r8aVar);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                s59 s59Var = km4.y0;
                a9a a9aVar = this.o;
                a9aVar.setIndicatorColor(a9a.d((t8a) obj2, s59Var.r(a9aVar)));
                return;
            default:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                y8a y8aVar = (y8a) obj2;
                boolean zF = hhd.f(y8aVar, u8a.a);
                a9a a9aVar2 = this.o;
                if (zF) {
                    a9aVar2.setIndicatorSize(a24.X(40 * dh4.c().getDisplayMetrics().density));
                    a9aVar2.setTrackThickness(a24.X(4 * dh4.c().getDisplayMetrics().density));
                } else if (hhd.f(y8aVar, v8a.a)) {
                    a9aVar2.setIndicatorSize(a24.X(24 * dh4.c().getDisplayMetrics().density));
                    a9aVar2.setTrackThickness(a24.X(2 * dh4.c().getDisplayMetrics().density));
                } else if (hhd.f(y8aVar, w8a.a)) {
                    a9aVar2.setIndicatorSize(a24.X(16 * dh4.c().getDisplayMetrics().density));
                    a9aVar2.setTrackThickness(a24.X(1 * dh4.c().getDisplayMetrics().density));
                } else if (!hhd.f(y8aVar, x8a.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                a9aVar2.requestLayout();
                a9aVar2.invalidate();
                return;
        }
    }
}
