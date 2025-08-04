package defpackage;

import android.text.InputFilter;

/* loaded from: classes2.dex */
public final class lda extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ mda o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lda(mda mdaVar, int i) {
        super(9, (Object) null);
        this.c = i;
        this.o = mdaVar;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    s59 s59Var = km4.y0;
                    mda mdaVar = this.o;
                    mdaVar.onThemeChanged(s59Var.r(mdaVar));
                    break;
                }
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    this.o.a.setHint((String) obj2);
                    break;
                }
                break;
            case 2:
                if (!hhd.f(obj, obj2)) {
                    this.o.a.setFilters((InputFilter[]) obj2);
                    break;
                }
                break;
            case 3:
                if (!hhd.f(obj, obj2)) {
                    ((Number) obj2).intValue();
                    ((Number) obj).intValue();
                    s59 s59Var2 = km4.y0;
                    mda mdaVar2 = this.o;
                    mdaVar2.onThemeChanged(s59Var2.r(mdaVar2));
                    break;
                }
                break;
            case 4:
                if (!hhd.f(obj, obj2)) {
                    ((Number) obj2).intValue();
                    ((Number) obj).intValue();
                    s59 s59Var3 = km4.y0;
                    mda mdaVar3 = this.o;
                    mdaVar3.onThemeChanged(s59Var3.r(mdaVar3));
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    kda kdaVar = (kda) obj2;
                    if (kdaVar != null) {
                        s59 s59Var4 = km4.y0;
                        mda mdaVar4 = this.o;
                        mdaVar4.e(s59Var4.r(mdaVar4), kdaVar);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lda(Object obj, mda mdaVar, int i) {
        super(9, obj);
        this.c = i;
        this.o = mdaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lda(mda mdaVar) {
        super(9, "");
        this.c = 1;
        this.o = mdaVar;
    }
}
