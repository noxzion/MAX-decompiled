package defpackage;

import one.me.sdk.bottomsheet.BottomSheetWidget;

/* loaded from: classes2.dex */
public final class hq0 implements vr3 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public hq0(rr3 rr3Var, s16 s16Var) {
        this.b = rr3Var.getInstanceId();
        this.c = s16Var;
    }

    private final void c(rr3 rr3Var, rr3 rr3Var2, boolean z) {
    }

    @Override // defpackage.vr3
    public final void a(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        switch (this.a) {
            case 0:
                if (rr3Var2 != null) {
                    ((sgc) this.b).K(this);
                    ((BottomSheetWidget) this.c).r0(true);
                    break;
                }
                break;
            default:
                if (hhd.f(rr3Var2 != null ? rr3Var2.getInstanceId() : null, (String) this.b) && !z) {
                    ((s16) this.c).invoke();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.vr3
    public final void b(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                if (hhd.f(rr3Var2 != null ? rr3Var2.getInstanceId() : null, (String) this.b) && !z) {
                    rr3Var2.getRouter().K(this);
                    break;
                }
                break;
        }
    }

    public hq0(sgc sgcVar, BottomSheetWidget bottomSheetWidget) {
        this.b = sgcVar;
        this.c = bottomSheetWidget;
    }
}
